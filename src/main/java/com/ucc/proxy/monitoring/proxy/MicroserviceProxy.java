package com.ucc.proxy.monitoring.proxy;

// Patrón estructural Proxy
public interface MicroserviceProxy<T> {
    /**
     * Executes a service operation.
     * @param operation Operation name.
     * @param params Operation parameters.
     * @return Operation result.
     */
    T execute(String operation, Object... params);
}
