# SNAPSHOT

Under development in `master` branch.

- Faults 0.11.0 breaking changes:
  - `SCHEMA_VALID_INPUT_REJECTED` from 207 to 200
  - `SCHEMA_VALIDATION_BYPASS` from 206 to 209
  - `SCHEMA_INVALID_RESPONSE` is split into `SCHEMA_INVALID_RESPONSE_STATUS`, `SCHEMA_INVALID_RESPONSE_BODY` and `SCHEMA_INVALID_RESPONSE_HEADERS`

- Faults 0.11.0: added new categories
  - 126 `HTTP_2_INTERNAL_ERROR`

# 0.13.0 

- Faults 0.10.0: added new categories
  - 123 (broken read after fuzzing)
  - 124 (update/read state inconsistency)
  - 125 (stale ETag accepted)
  - 313 (command injection)
  - 314 (NoSQL injection)
  - 315 (excessive data exposure)
  - 316 (missing security headers)
  - 317 (LDAP injection)

- Web Report 0.9.0: added new output JS script to convert report.json into a MD file (useful for example in CI)

# 0.12.1

- Fixed broken JDK 8 bytecode compatibility for POJOs uploaded to Maven Central. 

# 0.12.0

- Auth 0.8.0: fixed invalid use `min` instead of `minimum`.

- Auth 0.8.0: fixed `CreateUsers.generators` to use `minItems` instead of `minLength`, which does not apply to arrays.

- Added automated checks to conform to Draft 2020-12 dialect for all schemas.

# 0.11.0

- Automated releases to PyPi, in new `webfuzzing-commons` Python module. 

# 0.10.0

- Report 0.8.0: fixed `FoundFault` to require `operationId`, and `FaultCategoryId` to accept codes 105-120 and 300-310.

- Faults 0.9.0: added 121 (5xx other than 500 and 501), 122 (created resource not found), 207 (valid inputs rejected), 311 (declared authentication not enforced) and 312 (call timeout).

- Faults (0.9.0) and Report (0.8.0): added string `id` to all fault categories, besides existing `code`.  

# 0.9.0

- Added markdown documentation for the defined fault categories.

# 0.8.0

- Faults 0.8.0: add new oracles, and refactored code families into 1xx HTTP, 2xx Schema and 3xx Security.

- Web Report 0.8.0: updated oracle family codes.  

# 0.7.0

- Now each component in WFC has its own version number, so that they can be upgraded independently (e.g., a change in the report schema would not force a change in the auth schema version number)

- Web Report: showing calls not in schema that find faults. E.g., a case for this are OPTIONS calls. Such endpoints are displayed with special color to distinguish from regular endpoints in the schema. 

- Web Report: fixed issue in which test comments wrongly appear in the low-code view

# 0.6.0

- Added CreateUsers option in auth specs. This is useful to specify how to create new users on the fly during the fuzzing process.  

# 0.5.1

- Web Report: fixed bug in which low-code view did not work for test comments written in Python and JavaScript

# 0.5.0

- Web Report: added new "Warnings" tab to show all general warnings reported by the fuzzer
- Web Report: added new "Examples" tab to filter tests by the named examples they use (if any)
- Web Report: fixed bug in which accordions' state was not saved when changing tab.

# 0.4.1

- Fixed bugs in Web Report related to endpoint filters when changing tab.

# 0.4.0

- Auth Schema: replaced 'required' with 'x-required' in few places to deal with issue with template resolution
- Web Report: added first version of test case manual validation

# 0.3.0

- Web Report: displayed icon, and fixed some coloring and description issues
- Added 4 new fault categories related to latest security work

# 0.2.0

- breaking changes: refactored how _TokenHandling_ is defined in auth schema
- in report, added info on _executionTimeInSeconds_ and _evaluatedHttpCalls_

# 0.1.0

- first public release
- integration with Zenodo

# 0.0.6

- removed yarn
- HTTP status can now be optional (needed when HTTP calls timeout)
- better description for schema errors

# 0.0.5

- New security fault categories

# 0.0.4

- Fixed camelCase in schemas
- Fixed handling of timestamp
- Provided fault category descriptions

# 0.0.3
- Removing all annotations in generated DTOs

# 0.0.2
- Support for auth

# 0.0.1
- First draft version