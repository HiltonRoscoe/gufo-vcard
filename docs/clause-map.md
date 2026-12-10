# Clause map

Modeled edition: **RFC 6350**, August 2011, the vCard Format Specification. The pinned text is `references/rfc6350.txt`.

The ontology license is [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/legalcode).

## Documents in force for this edition

RFC 6350 itself. Verified errata that change a reading used here:

- 3086. ANNIVERSARY may carry a language parameter. `vcard:Anniversary` does not forbid one.
- 3136. The character classes QSAFE-CHAR, SAFE-CHAR, and VALUE-CHAR are inconsistent. Section 3.3 records the grammar match and does not axiomatize that class.
- 3377. A component value is defined on the same footing as text. `vcard:ComponentValue` is that class.
- 3484. Truncated time points at ISO 8601:2000 clause 5.3.1.4, which the date text already cites. The lexical profile stays recorded.

Example-only verified errata (3713, 3845, 3846, 7316) and editorial errata (2964, 3000, 3137, 3368, 3748, 4246) do not add classes. Reported errata (4901, 6746, 6812, 6864, 7061, 8092, 8109) are not in force. Rejected errata (3199, 7856) are not applied.

RFC 6868, RFC 9554, and RFC 9555 update this memo. They are not the modeled edition. They are citation individuals only.

IETF errata are not `markup:Erratum`. That class corrects a recommendation and is disjoint with an IETF RFC.

## Reference rows

Decided before the axioms in `ontology/vcard.ttl`. The spine imports only gUFO and markup. Those two imports are not rows. `markup:alignsWith` is not redeclared and no alignment triple is asserted.

| Cited work | Row | What this ontology does |
|---|---|---|
| RFC 5234, January 2008 | T5, same construct | Import `https://hiltonroscoe.com/ns/gufo/abnf#language`. Productions are `abnf:Rule` individuals. The character match is recorded. |
| RFC 3986, January 2005 | T5, same construct | Import `https://hiltonroscoe.com/ns/gufo/uri#` and use `uri:URI` for the identifier. The denoted resource is `vcard:ExternalResource`, not a subclass of `uri:URI`. |
| RFC 3629, November 2003 | T5, same construct | Import `https://hiltonroscoe.com/ns/gufo/utf8#well-formedness`. A stream is encoded as `utf8:WellFormedUtf8Sequence`. |
| RFC 5646, September 2009 | T5, same construct | Import `https://hiltonroscoe.com/ns/gufo/bcp47#grammar` and use `bcp47:LanguageTag`. RFC 4647 ranges in that module are not used. |
| XML 1.0 Fifth Edition, 26 November 2008 | T5, narrowing | Import `https://hiltonroscoe.com/ns/gufo/xml#`. `vcard:ExtensionXmlElement` subclasses `xml1:Element`. The property is not an element and not a document. |
| RFC 2119, March 1997 | T2 | Citation in `ontology/references.ttl`. The requirement-level module models BCP 14 as clarified by RFC 8174. This ontology does not import it as a vCard constraint. The UTF-8 module's own import is not that constraint. |
| RFC 2045, RFC 2046, RFC 2739, RFC 3966, RFC 4122, RFC 4288, RFC 5322, RFC 5545, RFC 5546, RFC 5870, RFC 6351, X.520 (1988), IEEE 754-2008, ISO 8601:2000, ISO 8601:2004, ISO/IEC 10646, XFN | T4 | Citation individuals. No import and no class of the cited work. |
| RFC 2425, RFC 2426, RFC 4770 | T4 | Obsoleted texts. Informative citations. |
| RFC 6868, RFC 9554, RFC 9555 | T4 | Later updates. Not this edition. |

## Phases

| Phase | Module | What it holds |
|---|---|---|
| P1 | `ontology/foundational.ttl` | Spine. No domain class. No leaves. |
| P2 | `ontology/vcard.ttl` | The language, the card, properties, parameters, and values. |

A numbered section with no children is a leaf. Sections 3, 4, 4.3, and 5 are also leaves because their openings define a construct or state a requirement. Appendices A, A.1, A.2, and A.3 are leaves. The text extractor does not see appendix headings, so they are added in `ontology/clauses.ttl`.

One coverage entry per leaf is in `ontology/coverage.ttl`. A recorded leaf names the expressivity limit in that file.

| Clause | Status | Term |
|---|---|---|
| 1 | recorded |  |
| 2 | recorded |  |
| 3 | encoded | VCard |
| 3.1 | encoded | VCardStream |
| 3.2 | recorded |  |
| 3.3 | recorded |  |
| 3.4 | recorded |  |
| 4 | encoded | DataValue |
| 4.1 | recorded |  |
| 4.2 | encoded | ExternalResource |
| 4.3 | recorded |  |
| 4.3.1 | recorded |  |
| 4.3.2 | recorded |  |
| 4.3.3 | recorded |  |
| 4.3.4 | recorded |  |
| 4.3.5 | recorded |  |
| 4.4 | encoded | BooleanValue |
| 4.5 | encoded | IntegerValue |
| 4.6 | recorded |  |
| 4.7 | recorded |  |
| 4.8 | encoded | hasLanguageTag |
| 5 | recorded |  |
| 5.1 | encoded | LanguageParameter |
| 5.2 | recorded |  |
| 5.3 | recorded |  |
| 5.4 | recorded |  |
| 5.5 | encoded | PidParameter |
| 5.6 | encoded | TypeParameter |
| 5.7 | encoded | MediaTypeParameter |
| 5.8 | recorded |  |
| 5.9 | recorded |  |
| 5.10 | encoded | GeoParameter |
| 5.11 | encoded | TzParameter |
| 6.1.1 | encoded | Begin |
| 6.1.2 | encoded | End |
| 6.1.3 | encoded | Source |
| 6.1.4 | recorded |  |
| 6.1.5 | encoded | XmlProperty |
| 6.2.1 | encoded | FormattedName |
| 6.2.2 | encoded | Name |
| 6.2.3 | encoded | Nickname |
| 6.2.4 | encoded | Photo |
| 6.2.5 | encoded | Birthday |
| 6.2.6 | encoded | Anniversary |
| 6.2.7 | encoded | Gender |
| 6.3.1 | recorded |  |
| 6.4.1 | encoded | Telephone |
| 6.4.2 | encoded | Email |
| 6.4.3 | encoded | InstantMessaging |
| 6.4.4 | encoded | Language |
| 6.5.1 | encoded | TimeZone |
| 6.5.2 | encoded | Geo |
| 6.6.1 | encoded | Title |
| 6.6.2 | encoded | Role |
| 6.6.3 | encoded | Logo |
| 6.6.4 | encoded | OrganizationName |
| 6.6.5 | encoded | Member |
| 6.6.6 | encoded | Related |
| 6.7.1 | encoded | Categories |
| 6.7.2 | encoded | Note |
| 6.7.3 | encoded | ProductIdentifier |
| 6.7.4 | encoded | Revision |
| 6.7.5 | encoded | Sound |
| 6.7.6 | encoded | Uid |
| 6.7.7 | encoded | ClientPidMap |
| 6.7.8 | encoded | Url |
| 6.7.9 | recorded |  |
| 6.8.1 | encoded | Key |
| 6.9.1 | encoded | FreeBusyUrl |
| 6.9.2 | encoded | CalendarAddressUri |
| 6.9.3 | encoded | CalendarUri |
| 6.10 | encoded | ExperimentalName , IanaRegisteredName |
| 7.1.1 | recorded |  |
| 7.1.2 | recorded |  |
| 7.1.3 | recorded |  |
| 7.2.1 | recorded |  |
| 7.2.2 | recorded |  |
| 7.2.3 | recorded |  |
| 7.2.4 | recorded |  |
| 7.2.5 | recorded |  |
| 8 | recorded |  |
| 9 | recorded |  |
| 10.1 | recorded |  |
| 10.2.1 | recorded |  |
| 10.2.2 | recorded |  |
| 10.2.3 | recorded |  |
| 10.2.4 | recorded |  |
| 10.2.5 | recorded |  |
| 10.2.6 | recorded |  |
| 10.3.1 | recorded |  |
| 10.3.2 | recorded |  |
| 10.3.3 | recorded |  |
| 10.3.4 | recorded |  |
| 11 | recorded |  |
| 12.1 | recorded |  |
| 12.2 | recorded |  |
| A | recorded |  |
| A.1 | recorded |  |
| A.2 | recorded |  |
| A.3 | recorded |  |

Encoded terms carry `cov:clauseNumber`. Cardinalities from the table in section 3.3 are qualified cardinalities on `vcard:VCard`. Section 3.3 itself stays recorded because the production match is a character induction.

