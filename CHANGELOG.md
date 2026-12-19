
## 0.1.60-SNAPSHOT

- ?
- ?
- ?

## 0.1.59-SNAPSHOT

- ?
- ?
- ?

## 0.1.58-SNAPSHOT

- ?
- ?
- ?

## 0.1.57-SNAPSHOT

- ?
- ?
- ?

## 0.1.56-SNAPSHOT

- ?
- ?
- ?

## 0.1.55-SNAPSHOT

- ?
- ?
- ?

## 0.1.54

- Add `await-notifications` (`Connection.awaitNotifications`): block until
  notifications arrive or a timeout expires, without polling @jgdavey

## 0.1.53

- Default `:so-timeout` to 0 (no read timeout). Since 0.1.34, TCP queries
  running longer than 15s failed and closed the connection @jgdavey
- Add `:connect-timeout` (default 10s) for opening the socket and for reads
  during the TLS handshake and authentication. In connection URIs, the JDBC
  `connectTimeout` now maps to it (converted from seconds), and JDBC
  `socketTimeout` maps to `:so-timeout` (converted from seconds) @jgdavey
- test against Postgres 12 through 19 @jgdavey
- Unix domain sockets honor `:so-timeout` and `:connect-timeout`; reads wait
  on a selector instead of blocking forever @jgdavey

## 0.1.52

- update docker images #67

## 0.1.51

- Compare microseconds @jlesquembre #64
- Bump 3rd-party deps @jlesquembre #65
- Remove unused cheshire dep @jlesquembre #66

## 0.1.50

- ErrorResponse supports Serializable @jlesquembre #62

## 0.1.49

- fix pool issues when connection is broken (reported by Max Penzin)
- better Java suppressors
- macros indentation

## 0.1.48

- Fix RowMap select-keys #59 @jlesquembre

## 0.1.47

- rework socket flushing
- minor tweaks to IO
- add tests

## 0.1.46

- rewrite IO; close on IO error
- detect disconnection
- pool health check
- docs and tests

## 0.1.45

- global kebab-keys and fn-key
- update docs

## 0.1.44

- better readTypesProcess: query instead of copy
- alter SQL_TYPE_COMMON query template
- PGType from row map constructor
- better notification polling: handle all messages

## 0.1.43

- add void processor (empty strings become nil)
- when processing types, handle notices, notifications, parameters
- handle notifications without passing result (use counter)
- udpate tests

## 0.1.42

- fix migrations list command (long ID case)
- fix migrations create command (path)
- add todos

## 0.1.41

- remove map from DataRow
- faster toClojure and toJava methods
- add ArrayTool class
- custom map type in Processors

## 0.1.40

- get and set runtime parameters #58
- and pg-settings doc

## 0.1.39

- prep. statement cache flag on/off #46
- prep. statement cache key with oids #46

## 0.1.38

- hstore type support
- citext type support
- drop unused code

## 0.1.37

- read Postgres types on startup
- fix redundant .oid in config
- type-map support removed

## 0.1.36

- add test-client-many-columns-read
- #53 Preserve column order

## 0.1.35

- #48 Prepared statement doesn't exist

## 0.1.34

- #36 Introduce PGIOChannel interface @jgdavey
- minor refactoring (final, etc) and todos
- #39 Introduce error hierarchy and PGErrorIO @jgdavey
- #45 better notifications and notices processing
- refactor clojure API calls;
- slightly boost the Default reducer
- RowMap: do not share the Connection's TryLock instance
- RowMap: implement Indexed interface
- #50 Use Executor rather than ExecutorService @jgdavey
- Refactor CodecParams class (make it mutable)
- #49 Update pollNotifications to avoid sending query @jgdavey

## 0.1.33

- #43 Data source abstraction

## 0.1.32

- handle the case: AuthenticationSASLFinal[serverFinalMessage=e=...]
- #42 fix log info(f) formatting @jarppe

## 0.1.31

- #34 add basic JDBC URL support via :connection-uri @jgdavey

## 0.1.30

- #33 generative tests for binary round-trips @jgdavey
- SSL no validation by default, tested with AWS
- Config.ConnType -> to enum

## 0.1.29

- #31 fix order of fields in the config @jgdavey
- migrations --config and --path params are resource/file
- migrations copy & paste reduced
- migrations GraalVM resource URL case
- migrations docs updated

## 0.1.28

- #30 refactor inet/unix connection code @jgdavey
- pg/poll-notification function added
- notification payload: add self? field
- change the order of Flush and Sync
- add and fix tests

## 0.1.27

- #27 better BigDecimal binary decoding logic @jgdavey
- prepared statement cache for execute
- bench: extra case for execute
- demo ns commented
- sendBytes debug tag
- common wrap buffered in/out streams methods
- wrap unix socket streams

## 0.1.26

- #26 better BigDecimal binary encoding logic @jgdavey

## 0.1.25

- unix socket support
- check password empty with scram sha-256
- better BIND debug format

## 0.1.24

- #25 Fix Hugsql rendering with nested snippets

## 0.1.23

- show SQL expression in PGErrorResponse (if possible)
- make PGErrorResponse compatible with ex-data

## 0.1.22

- bump less-awful-ssl and fix pg.ssl
- point type support
- line type support
- box type support
- polygon type support
- circle type support
- fromString when intput is a string
- path type support
- fix Int4 binary encoding(!)
- lseg type support

## 0.1.21

- pg.ssl namespace
- tested with neon.tech and supabase
- ssl-context param sets ssl true
- docs: ssl
- docs: services tested with

## 0.1.20

- scram plus auth #22

## 0.1.19

- fix scram branching #21

## 0.1.18

- more tests for jsonb functions
- better message render for debug
- postgis + pgvector images for docker
- docker pg11 is turned off
- pgvector support
- type processors
- bit type support
- integer OIDs
- connection init type mapping
- better tests

## 0.1.17

- nested transactions

## 0.1.16

- fix migrations name parsing #14

## 0.1.15

- better pool locking
- pool blocking queue
- tests updated
- folders/reducers refactored
- Clojure/Lazy Vectors removed
- pool/with-conn
- core/with-conn

## 0.1.14

- hugsql: def-sqlvec-fns

## 0.1.13

- refactor BIN/TXT constants
- refactor Connection constructor
- refactor Pool constructor
- pool lifetime opt renamed
- docker pg 16beta -> 16stable
- log-level removed
- connection debug
- pool logging refactored
- pool locking refactored

## 0.1.12

- pg.integration: config-txt and config-bin vars
- pg.honey: on-connection wrapper
- test json namespaces
- rename Accum to Result
- begin extended syntax (level, read only)
- column reducer
- ClojureVector type & default reducer
- lazy ToC and DataRow
- lazymap: lock passed
- read-only? conn param

## 0.1.11

- HugSQL support via pg2-hugsql package
- minor changes in readme
- future todos added

## 0.1.10

- unused imports
- KW class
- on-connection macro in pg.core
- IConnectable protocol on pg.core
- fix concurrent tests
- fix bpchar decoding

## 0.1.9

- Matrix class added
- array encode/decode bin/text support
- tests added
- JSON wrapper is idempotent
- JSON encode: default is IPersistentMap
- OID.toElementOID method
- array readme section
- todo updated

## 0.1.8

- remove type hint class
- jsonb version encoding and decoding
- bpchar encoding and decoding
- pass json(b) as a string
- refactor txt and bin encoder
- refactor server message dispatch
- remove phase enum

## 0.1.7

- migrations
  - fix file names in readme
  - fix file parser (dot vs hyphen)
  - rename files (in jar as well)

## 0.1.6

- msg package split on msg.server and msg.client
- ClientMessage and ServerMessage interfaces
- PGError and PGErrorResponse extend RuntimeException
- fixed offset/limit bug when parsing binary json
- make CodecParams class immutable
- ObjectMapper support in:
  - connection,
  - codec params,
  - pg.json ns,
  - encode/decode-bin/text,
  - JSON middleware

## 0.1.5

- migrations
- toc depth
- honey queries function

## 0.1.4

- pg-honey helpers
- pg-honey demo and reamde

## 0.1.3

- Next.JDBC wrapper
- more docs
- with-tx macro refactored
- error! function added
- msCancelTimeout renamed
- requireNonNull messages added
- connection isClosed refactored
- org.pg.proto package
- int to float encoding support
- oids type hints bug fixed
- concurrency tests

## 0.1.2

- new benchmarks
- Makefile java path
- LazyMap and LazyVector
- prg.pg.clojure package
- reducers refactored

## 0.1.1

- plan/reduce benchmarks
- reducer init() method accepts keys
- matrix header row added
- with-tx reflection warning removed

## 0.1.0

- initial release
