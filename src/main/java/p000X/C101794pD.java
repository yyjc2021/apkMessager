package p000X;

/* renamed from: X.4pD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C101794pD {
    public static final String A01;
    public final Object A00;

    static {
        String strA00 = C101804pE.A00("NetworkRequestCompat");
        C24750yX.A0C(strA00);
        A01 = strA00;
    }

    public C101794pD(Object obj) {
        this.A00 = obj;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C101794pD) && C24750yX.areEqual(this.A00, ((C101794pD) obj).A00));
    }

    public int hashCode() {
        Object obj = this.A00;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("NetworkRequestCompat(wrapped=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }

    public C101794pD() {
        this(null);
    }
}
