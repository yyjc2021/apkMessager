package p000X;

import java.util.Map;

/* renamed from: X.6Ca, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C130466Ca extends C0JW {
    public static final C130466Ca A01 = new C130466Ca(C05A.A0E());
    public final Map A00;

    public C130466Ca(Map map) {
        this.A00 = map;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C130466Ca) && C24750yX.areEqual(this.A00, ((C130466Ca) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public C130466Ca() {
        this(C05A.A0E());
    }
}
