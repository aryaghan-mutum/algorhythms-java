package com.algorhythms.interfaces;

/**
 * Contract for encoding and decoding systems.
 * Implementations (e.g. MorseCode) must provide an encode and decode method.
 */
public interface Codec<T, E> {
    E encode(T input);
    T decode(E input);
}