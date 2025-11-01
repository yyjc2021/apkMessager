package p000X;

import java.util.Map;

/* renamed from: X.6Cf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C130516Cf extends C0JW {
    public static final C130516Cf A01 = new C130516Cf(C05A.A0E());
    public final Map A00;

    public C130516Cf(Map map) {
        this.A00 = map;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C130516Cf) && C24750yX.areEqual(this.A00, ((C130516Cf) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public C130516Cf() {
        this(C05A.A0E());
    }
}
