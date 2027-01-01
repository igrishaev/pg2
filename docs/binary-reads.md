# Binary parameters and reads

With `:binary-encode? true`, a bytea parameter sends the bytes from
`position` (inclusive) to `limit` (exclusive), including on slices.
Flip a buffer after writing into it. PG2 preserves its position and limit.
Keep its contents stable during execution. You may reuse it as soon as
the synchronous call returns. Heap arrays go directly to the output stream.
Direct and read-only buffers use an 8 KiB connection-local scratch array.
This applies to ordinary Bind parameters. COPY and nested arrays have
separate encoders.
