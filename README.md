# gUFO-vCard

A gUFO specification ontology of the vCard Format Specification, RFC 6350 (August 2011). Namespace `https://hiltonroscoe.com/ns/gufo/vcard#`. Turtle prefix `vcard`. The ontology license is [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/legalcode).

The pinned edition is `references/rfc6350.txt`. Verified errata that change a reading used here are 3086, 3136, 3377, and 3484. Reported errata are not in force. RFC 6868, RFC 9554, and RFC 9555 update this memo and are not the modeled edition. The clause map is `docs/clause-map.md`.

The spine imports only gUFO and markup and declares no domain class. Classes are in `ontology/vcard.ttl`. That module imports the ABNF, URI, UTF-8, BCP 47 language-tag, and XML 1.0 owners and uses their classes. It does not declare a second URI class, a second language tag, or a second XML element. Citation records that are not imports are in `ontology/references.ttl`, which the reasoner does not load.

The gate is `com.hiltonroscoe.gufo:gufo-harness`. This repository does not vendor gUFO or the gUFO shapes. `Bundled.gufoOntology()` and `Bundled.gufoShapes()` supply them. Sibling checkouts named in `ci/upstream.lock` are fetched at each repository's default branch.

```powershell
.\ci\gate.ps1
```

The gate is the OWL 2 DL profile, HermiT consistency and coherence, gUFO SHACL, the competency catalog, and a coverage entry for every leaf. `cq/foundational-cq.ttl` is the Phase 1 catalog. `cq/vcard-cq.ttl` is the card catalog. A negative is an inconsistency probe or an asserted `owl:disjointWith`.

Definitions in the Turtle are original wording. `vcard:specQuote` is declared and unused.

## Event-B

Read with `skills/eventb-spec-reading/SKILL.md` against RFC 6350, August 2011, in `references/rfc6350.txt`.

The spine `https://hiltonroscoe.com/ns/gufo/vcard#` declares no domain class, so no machine is published at that IRI. Domain classes are declared in `ontology/vcard.ttl` (`https://hiltonroscoe.com/ns/gufo/vcard/card#`). That document imports the spine, gUFO, markup, `https://hiltonroscoe.com/ns/gufo/uri#`, `https://hiltonroscoe.com/ns/gufo/abnf#language`, `https://hiltonroscoe.com/ns/gufo/bcp47#grammar`, `https://hiltonroscoe.com/ns/gufo/utf8#well-formedness`, and `https://hiltonroscoe.com/ns/gufo/xml#`. `ontology/references.ttl` records citations and is not an import.

A coverage leaf selects that document when `cov:addressedBy` names a term declared there, or when a class declared there carries the leaf's clause number. Five transitions in that closure are Camille developments. Each development is one context, one abstract machine, and one concrete machine that refines it. The source is Camille text. Rodin saves are not committed.

| Development | Clause | After-state |
|---|---|---|
| `eventb/kind-default/` | 6.1.4 | `individualKind` when KIND is absent |
| `eventb/telephone-type/` | 6.4.1 | `voice` when TYPE is absent |
| `eventb/xml-preserve/` | 6.1.5 | `preserved` while a card is propagated |
| `eventb/xml-backslash/` | 6.1.5 | `backslashEscaped` |
| `eventb/xml-newline/` | 6.1.5 | `newlineEscaped`, only after backslashes are doubled |

`eventb/behavior-coverage.ttl` imports `https://hiltonroscoe.com/ns/gufo/eventb-coverage#` and does not import the card module. No reasoned module names that vocabulary.

A leaf with no addressed term and no class of that clause number has no closure document. The sentence is recorded, and the rationale lists every document IRI. There are none. Each such row begins `event: none; carrier: none; class: Undetermined; claim: unresolved.` The clauses are 1, 2, 3.2, 3.3, 3.4, 4.1, 4.3, 4.3.1, 4.3.2, 4.3.3, 4.3.4, 4.3.5, 4.6, 4.7, 5, 5.2, 5.3, 5.4, 5.8, 5.9, 7.1.1, 7.1.2, 7.1.3, 7.2.1, 7.2.2, 7.2.3, 7.2.4, 7.2.5, 8, 9, 10.1, 10.2.1, 10.2.2, 10.2.3, 10.2.4, 10.2.5, 10.2.6, 10.3.1, 10.3.2, 10.3.3, 10.3.4, 11, 12.1, 12.2, A, A.1, A.2, and A.3.

Other sentences in the closure that are not transitions stay in that registry as `left-in-owl` or `recorded`. Cardinality, disjointness, a functional link, a closed or open enumeration, and an order of parts that are present together are not phases. A passage with no single after-state is `recorded` and its claim is `unresolved`.

`ontology/`, `cq/`, and `ci/upstream.lock` are unchanged. The ontology license remains [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/legalcode).

```
references/rfc6350.txt           pinned edition
ontology/foundational.ttl        Phase 1 spine. Imports gUFO and markup. No domain class
ontology/vcard.ttl               Phase 2. The card, properties, parameters, and values
ontology/vcard-abox.ttl          the publication, one card, and the grammar productions
ontology/references.ttl          citation records, not loaded by the reasoner
ontology/clauses.ttl             clause manifest, including appendices A through A.3
ontology/coverage.ttl            one coverage entry per leaf
ontology/extracted-manifest.txt  re-extraction of references/
ontology/provisions.tsv          requirement rows from that extraction
eventb/                          Camille sources and the Event-B coverage registry
cq/                              competency questions the gate executes
docs/clause-map.md               edition, errata, reference rows, and leaf table
```
