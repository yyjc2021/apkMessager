package com.google.common.base;

/* loaded from: classes9.dex */
public enum Functions$IdentityFunction implements Function {
    INSTANCE;

    @Override // com.google.common.base.Function
    public Object apply(Object o) {
        return o;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "Functions.identity()";
    }
}
