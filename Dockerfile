FROM debian:bookworm-slim

RUN apt-get update \
    && apt-get install -y --no-install-recommends ca-certificates \
    && rm -rf /var/lib/apt/lists/* \
    && useradd --system --no-create-home appuser

WORKDIR /app

COPY --chmod=755 target/venda /app/venda

USER appuser

EXPOSE 8081

ENTRYPOINT ["/app/venda"]