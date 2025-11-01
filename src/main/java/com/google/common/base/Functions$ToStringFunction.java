package com.google.common.base;

import p000X.C0RU;

/* loaded from: classes4.dex */
public enum Functions$ToStringFunction implements Function {
    INSTANCE;

    @Override // com.google.common.base.Function
    public /* bridge */ /* synthetic */ Object apply(Object o) {
        if (o != null) {
            return o.toString();
        }
        Preconditions.checkNotNull(o);
        throw C0RU.createAndThrow();
    }

    @Override // java.lang.Enum
    public String toString() {
        return "Functions.toStringFunction()";
    }
}
