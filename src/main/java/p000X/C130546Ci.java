package p000X;

import java.util.Map;

/* renamed from: X.6Ci, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C130546Ci extends C0JW {
    public static final C130546Ci A01 = new C130546Ci(C05A.A0E());
    public final Map A00;

    public C130546Ci(Map map) {
        this.A00 = map;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C130546Ci) && C24750yX.areEqual(this.A00, ((C130546Ci) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public C130546Ci() {
        this(C05A.A0E());
    }
}
