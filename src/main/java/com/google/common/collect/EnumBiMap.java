package com.google.common.collect;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.Enum;
import p000X.C0RU;

/* loaded from: classes10.dex */
public abstract class EnumBiMap<K extends Enum<K>, V extends Enum<V>> extends AbstractBiMap<K, V> {
    public static final long serialVersionUID = 0;

    private void readObject(ObjectInputStream stream) {
        throw C0RU.createAndThrow();
    }

    private void writeObject(ObjectOutputStream stream) {
        throw C0RU.createAndThrow();
    }
}
