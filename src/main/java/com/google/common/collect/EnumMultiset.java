package com.google.common.collect;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.Enum;
import p000X.AbstractC51025Oij;
import p000X.C0RU;

/* loaded from: classes10.dex */
public abstract class EnumMultiset<E extends Enum<E>> extends AbstractC51025Oij<E> implements Serializable {
    public static final long serialVersionUID = 0;

    private void readObject(ObjectInputStream stream) {
        throw C0RU.createAndThrow();
    }

    private void writeObject(ObjectOutputStream stream) {
        throw C0RU.createAndThrow();
    }
}
