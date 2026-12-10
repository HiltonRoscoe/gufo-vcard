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
cq/                              competency questions the gate executes
docs/clause-map.md               edition, errata, reference rows, and leaf table
```
