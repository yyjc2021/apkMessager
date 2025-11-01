package p000X;

import java.util.HashMap;
import java.util.Map;

/* renamed from: X.20M, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C20M {
    public int A00;
    public final Map A01;

    public C20M(C20M c20m) {
        this.A00 = c20m != null ? c20m.A00 : -1;
        this.A01 = new HashMap(c20m != null ? c20m.A01 : C05A.A0E());
    }

    public C20M() {
        this(null);
    }
}
