/**
 * ****************************************************************************
 *  Copyright 2017 Francesco Cina'
 *
 *  Licensed under the Apache License, Version 2.0 (the "License");
 *  you may not use this file except in compliance with the License.
 *  You may obtain a copy of the License at
 *
 *    http://www.apache.org/licenses/LICENSE-2.0
 *
 *  Unless required by applicable law or agreed to in writing, software
 *  distributed under the License is distributed on an "AS IS" BASIS,
 *  WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *  See the License for the specific language governing permissions and
 *  limitations under the License.
 * ****************************************************************************
 */
package com.ufoscout.properlty;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;
import com.ufoscout.properlty.reader.PropertyValue;

public class Properlty {

    private final Map<String, PropertyValue> properties;

    private final boolean caseSensitive;

    public static ProperltyBuilder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Properlty(boolean caseSensitive, Map<String, PropertyValue> properties) {
        this.properties = properties;
        this.caseSensitive = caseSensitive;
    }

    /**
     * Return the property value associated with the given key.
     *
     * @param key
     * @return
     */
    public Optional<String> get(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return the property value associated with the given key or the defaultValue if the key cannot be resolved.
     *
     * @param key
     * @param defaultValue
     * @return
     */
    public String get(String key, String defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return the property value associated with the given key and apply the map function to it.
     *
     * @param key
     * @param map
     * @return
     */
    public <T> Optional<T> get(String key, Function<String, T> map) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return the property value associated with the given key and apply the map function to it.
     * The defaultValue if the key cannot be resolved.
     *
     * @param key
     * @param defaultValue
     * @param map
     * @return
     */
    public <T> T get(String key, T defaultValue, Function<String, T> map) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return the property value associated with the given key.
     *
     * @param key
     * @return
     */
    public Optional<Integer> getInt(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return the property value associated with the given key or the defaultValue if the key cannot be resolved.
     * @param key
     * @param defaultValue
     * @return
     */
    public int getInt(String key, int defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return the property value associated with the given key.
     *
     * @param key
     * @return
     */
    public Optional<Boolean> getBoolean(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return the property value associated with the given key or the defaultValue if the key cannot be resolved.
     * @param key
     * @param defaultValue
     * @return
     */
    public boolean getBoolean(String key, boolean defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return the property value associated with the given key.
     *
     * @param key
     * @return
     */
    public Optional<Double> getDouble(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return the property value associated with the given key or the defaultValue if the key cannot be resolved.
     * @param key
     * @param defaultValue
     * @return
     */
    public double getDouble(String key, double defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return the property value associated with the given key.
     *
     * @param key
     * @return
     */
    public Optional<Float> getFloat(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return the property value associated with the given key or the defaultValue if the key cannot be resolved.
     * @param key
     * @param defaultValue
     * @return
     */
    public float getFloat(String key, float defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return the property value associated with the given key.
     *
     * @param key
     * @return
     */
    public Optional<Long> getLong(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return the property value associated with the given key or the defaultValue if the key cannot be resolved.
     * @param key
     * @param defaultValue
     * @return
     */
    public long getLong(String key, long defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return the property value associated with the given key.
     *
     * @param key
     * @return
     */
    public Optional<BigDecimal> getBigDecimal(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return the property value associated with the given key or the defaultValue if the key cannot be resolved.
     * @param key
     * @param defaultValue
     * @return
     */
    public BigDecimal getBigDecimal(String key, BigDecimal defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return the property value associated with the given key.
     *
     * @param key
     * @return
     */
    public Optional<BigInteger> getBigInteger(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return the property value associated with the given key or the defaultValue if the key cannot be resolved.
     * @param key
     * @param defaultValue
     * @return
     */
    public BigInteger getBigInteger(String key, BigInteger defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return the property value associated with the given key.
     *
     * @param key
     * @return
     */
    public <T extends Enum<T>> Optional<T> getEnum(String key, Class<T> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return the property value associated with the given key or the defaultValue if the key cannot be resolved.
     * @param key
     * @param defaultValue
     * @return
     */
    public <T extends Enum<T>> T getEnum(String key, T defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return the property value associated with the given key split with the default separator.
     * The default separator is {@value Default#LIST_SEPARATOR}}
     *
     * @param key
     * @return
     */
    public String[] getArray(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return the property value associated with the given key split with the specific separator.
     *
     * @param key
     * @param separator
     * @return
     */
    public String[] getArray(String key, String separator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return the property value associated with the given key split with the default separator.
     * The default separator is {@value Default#LIST_SEPARATOR}}
     *
     * @param key
     * @return
     */
    public List<String> getList(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return the property value associated with the given key split with the specific separator.
     *
     * @param key
     * @param separator
     * @return
     */
    public List<String> getList(String key, String separator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return the property value associated with the given key split with the default separator
     * and apply the map function to elements in the resulting list.
     * The default separator is {@value Default#LIST_SEPARATOR}}
     *
     * @param key
     * @return
     */
    public <T> List<T> getList(String key, Function<String, T> map) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return the property value associated with the given key split with the specific separator
     * and apply the map function to elements in the resulting list.
     *
     * @param key
     * @param separator
     * @return
     */
    public <T> List<T> getList(String key, String separator, Function<String, T> map) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
