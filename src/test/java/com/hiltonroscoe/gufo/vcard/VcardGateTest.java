package com.hiltonroscoe.gufo.vcard;

import com.hiltonroscoe.gufo.harness.Bundled;
import com.hiltonroscoe.gufo.harness.gate.CoverageSpec;
import com.hiltonroscoe.gufo.harness.gate.CqCatalog;
import com.hiltonroscoe.gufo.harness.gate.CqSpec;
import com.hiltonroscoe.gufo.harness.gate.Gate;
import com.hiltonroscoe.gufo.harness.gate.PublicationTransform;
import com.hiltonroscoe.gufo.harness.gate.SupportOntology;
import org.apache.jena.rdf.model.Model;
import org.apache.jena.rdf.model.ModelFactory;
import org.apache.jena.rdf.model.ResIterator;
import org.apache.jena.vocabulary.OWL;
import org.apache.jena.vocabulary.RDF;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.regex.Pattern;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Phase 2. RFC 6350, August 2011. The card module imports the owners named
 * in its opening comment. Upstream checkouts are sibling directories named
 * in {@code ci/upstream.lock}, each at that repository's default branch.
 */
class VcardGateTest {

    private static final String NS = "https://hiltonroscoe.com/ns/gufo/vcard#";
    private static final String CARD = "https://hiltonroscoe.com/ns/gufo/vcard/card#";
    private static final Path ROOT = Path.of(System.getProperty("project.root", ".")).toAbsolutePath();
    private static final Pattern SHA = Pattern.compile("[0-9a-fA-F]{40}");

    @Test
    void upstreamsAreBranchTips() throws Exception {
        for (String line : Files.readAllLines(ROOT.resolve("ci/upstream.lock"))) {
            String trimmed = line.trim();
            if (trimmed.isEmpty() || trimmed.startsWith("#")) {
                continue;
            }
            int eq = trimmed.indexOf('=');
            assertTrue(eq > 0, trimmed);
            String ref = trimmed.substring(eq + 1).trim();
            assertFalse(SHA.matcher(ref).matches(), trimmed);
        }
    }

    @Test
    void cardPassesTheGlobalGate() throws Exception {
        var files = List.of(
                ROOT.resolve("ontology/vcard.ttl"),
                ROOT.resolve("ontology/vcard-abox.ttl"));
        assertEquals(0, PublicationTransform.countSpecQuotes(NS + "specQuote", files));
        assertEquals(80, domainClassCount(files));
        String card = Files.readString(ROOT.resolve("ontology/vcard.ttl"), StandardCharsets.UTF_8);
        assertFalse(card.contains("owl:imports <https://hiltonroscoe.com/ns/gufo/markup#requirement-levels>"));
        assertFalse(card.contains("vcard:Document"));
        assertFalse(card.contains("does not exist yet"));

        var catalog = ROOT.resolve("cq/vcard-cq.ttl");
        var cqs = CqCatalog.read(catalog);
        var ids = cqs.stream().map(CqSpec::id).toList();
        for (String id : List.of(
                "format-is-language",
                "card-has-formatted-name",
                "photo-reference-is-uri",
                "extension-element-is-element",
                "language-uses-language-tag",
                "publication-not-language",
                "property-not-card",
                "value-not-card",
                "organization-forbids-member",
                "xml-property-not-element",
                "resource-not-uri")) {
            assertTrue(ids.contains(id), ids.toString());
        }
        var openWorld = cqs.stream().filter(CqSpec::openWorldNegative).map(CqSpec::id).toList();
        assertTrue(openWorld.isEmpty(), "open-world negative does not count: " + openWorld);

        var support = List.of(
                new SupportOntology(Bundled.GUFO_IRI, Bundled.gufoOntology()),
                sibling("https://hiltonroscoe.com/ns/gufo/markup#",
                        "gufo-markup", "ontology/foundational.ttl"),
                sibling("https://hiltonroscoe.com/ns/gufo/markup#requirement-levels",
                        "gufo-markup", "ontology/requirement-levels.ttl"),
                new SupportOntology(NS, ROOT.resolve("ontology/foundational.ttl")),
                sibling("https://hiltonroscoe.com/ns/gufo/uri#",
                        "gufo-rfc3986-uri", "ontology/foundational.ttl"),
                sibling("https://hiltonroscoe.com/ns/gufo/abnf#",
                        "gufo-rfc5234-abnf", "ontology/foundational.ttl"),
                sibling("https://hiltonroscoe.com/ns/gufo/abnf#language",
                        "gufo-rfc5234-abnf", "ontology/language.ttl"),
                sibling("https://hiltonroscoe.com/ns/gufo/bcp47#",
                        "gufo-bcp47-langtags", "ontology/foundational.ttl"),
                sibling("https://hiltonroscoe.com/ns/gufo/bcp47#grammar",
                        "gufo-bcp47-langtags", "ontology/grammar.ttl"),
                sibling("https://hiltonroscoe.com/ns/gufo/utf8#well-formedness",
                        "gufo-rfc3629-utf8", "ontology/well-formedness.ttl"),
                sibling("https://hiltonroscoe.com/ns/gufo/xml#",
                        "gufo-xml1.0", "ontology/foundational.ttl"));

        var coverage = new CoverageSpec(
                ROOT.resolve("ontology/clauses.ttl"),
                ROOT.resolve("ontology/coverage.ttl"),
                null, null, null,
                ROOT.resolve("ontology/provisions.tsv"));
        var gate = new Gate(CARD, files, support, List.of(Bundled.gufoShapes()), cqs, coverage);
        var result = gate.run();
        assertTrue(result.passed(), result.report());
    }

    private static SupportOntology sibling(String iri, String repo, String relative) {
        Path path = ROOT.resolve("..").resolve(repo).resolve(relative).normalize();
        assertTrue(Files.isRegularFile(path), "sibling ontology is required and was not found: " + path);
        return new SupportOntology(iri, path);
    }

    private static int domainClassCount(List<Path> files) {
        int count = 0;
        for (Path file : files) {
            Model model = ModelFactory.createDefaultModel();
            model.read(file.toUri().toString(), "TTL");
            ResIterator classes = model.listSubjectsWithProperty(RDF.type, OWL.Class);
            while (classes.hasNext()) {
                var resource = classes.next();
                if (resource.isURIResource() && resource.getURI().startsWith(NS)) {
                    count++;
                }
            }
        }
        return count;
    }
}
