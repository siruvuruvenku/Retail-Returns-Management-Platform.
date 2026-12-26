CREATE TABLE tenants (id UUID PRIMARY KEY, code VARCHAR(50) UNIQUE NOT NULL, name VARCHAR(255) NOT NULL, status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE');
CREATE TABLE products (id UUID PRIMARY KEY, tenant_id VARCHAR(50) NOT NULL, sku VARCHAR(100) NOT NULL, name VARCHAR(255) NOT NULL, barcode VARCHAR(100), rfid VARCHAR(100), category VARCHAR(100), supplier VARCHAR(255), price NUMERIC(19,2), UNIQUE(tenant_id,sku));
CREATE TABLE inventory (id UUID PRIMARY KEY, tenant_id VARCHAR(50) NOT NULL, warehouse_id UUID NOT NULL, product_id UUID NOT NULL, available INTEGER NOT NULL DEFAULT 0, reserved INTEGER NOT NULL DEFAULT 0, damaged INTEGER NOT NULL DEFAULT 0, unsellable INTEGER NOT NULL DEFAULT 0, version BIGINT NOT NULL DEFAULT 0, UNIQUE(tenant_id,warehouse_id,product_id));
CREATE TABLE return_requests (id UUID PRIMARY KEY, tenant_id VARCHAR(50) NOT NULL, reference VARCHAR(100) UNIQUE NOT NULL, reason VARCHAR(100) NOT NULL, status VARCHAR(30) NOT NULL, customer_id VARCHAR(100), warehouse_id VARCHAR(100), created_at TIMESTAMP NOT NULL, updated_at TIMESTAMP NOT NULL);
CREATE INDEX idx_products_tenant_sku ON products(tenant_id,sku);
CREATE INDEX idx_inventory_tenant ON inventory(tenant_id);
CREATE INDEX idx_returns_tenant_status ON return_requests(tenant_id,status);
