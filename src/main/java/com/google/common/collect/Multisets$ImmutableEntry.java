package com.google.common.collect;

import java.io.Serializable;
import p000X.C0RU;
import p000X.L76;
import p000X.QRh;

/* loaded from: classes4.dex */
public class Multisets$ImmutableEntry extends QRh implements Serializable {
    public static final long serialVersionUID = 0;
    public final int count;
    public final Object element;

    public Multisets$ImmutableEntry(Object element, int count) {
        this.element = element;
        this.count = count;
        if (count >= 0) {
            return;
        }
        L76.A00(count, "count");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.QRh
    public final int A00() {
        return this.count;
    }

    @Override // p000X.QRh
    public final Object A01() {
        return this.element;
    }
}
