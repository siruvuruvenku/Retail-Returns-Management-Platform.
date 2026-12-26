# Snowflake integration boundary

The reporting modules emit tenant-qualified, append-only datasets through a future JDBC or Kafka connector.
Cloud credentials are not included. Before enabling production integration, grant least-privilege Snowflake
ingestion credentials, define warehouse/database/schema settings and publish partitioned return and recovery facts.
