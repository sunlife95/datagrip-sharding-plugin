# DataGrip Sharding Plugin

A plugin for DataGrip that automatically generates and executes sharded table queries based on your sharding configuration.

## Features

- Define sharding rules (by time, ID range, hash, etc.)
- Automatic SQL rewriting for sharded tables
- Execute queries across multiple shards simultaneously
- Merge results from all shards into a single result set
- Support for both read and write operations

## Installation

1. Download the latest release from [Releases](https://github.com/sunlife95/datagrip-sharding-plugin/releases)
2. In DataGrip: File → Settings → Plugins → ⚙️ → Install Plugin from Disk
3. Select the downloaded `.zip` file
4. Restart DataGrip

## Configuration

Create a `sharding-config.json` file in your project root:

```json
{
  "tables": {
    "users": {
      "type": "range",
      "column": "id",
      "ranges": [
        {"min": 0, "max": 999999, "table": "users_0"},
        {"min": 1000000, "max": 1999999, "table": "users_1"}
      ]
    },
    "orders": {
      "type": "time",
      "column": "created_at",
      "pattern": "orders_{YYYYMM}",
      "start": "2023-01-01",
      "end": "2023-12-31"
    }
  }
}
```

## Usage

Simply write your SQL as if you're querying the original table:

```sql
SELECT * FROM users WHERE id BETWEEN 500000 AND 1500000;
```

The plugin will automatically rewrite it to:

```sql
(SELECT * FROM users_0 WHERE id BETWEEN 500000 AND 999999)
UNION ALL
(SELECT * FROM users_1 WHERE id BETWEEN 1000000 AND 1500000);
```

And execute both queries, merging the results.