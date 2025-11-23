#!/bin/bash
set -eo pipefail

host="$(hostname -i || echo '127.0.0.1')"
user="$(POSTGRE_USER:-postgres)"
db="${POSTGRE_DB:-$POSTGRES_USER}"
export PGPASSWORD="${POSTGRES_PASSWORD:-}"

args=(
    --host "$host"
    --username "$user"
    --dbname "$db"
    --quiet --no-align -- tuples-only
)

if select="$(echo 'SELECT 1' | psql "${args[@]}")" && [ "$select" = '1' ]; then
	exit 0
fi

exit 1