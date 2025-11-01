package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.6iF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C140766iF extends C0JW implements InterfaceC118405he {
    public static final C1296968u A02 = C1296968u.A00;
    public final Float A00;
    public final String A01;

    @NeverInline
    public C140766iF(String str, Float f) {
        this.A00 = f;
        this.A01 = str;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C140766iF) {
                C140766iF c140766iF = (C140766iF) obj;
                if (!C24750yX.areEqual(this.A00, c140766iF.A00) || !C24750yX.areEqual(this.A01, c140766iF.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Float f = this.A00;
        int iHashCode = (f == null ? 0 : f.hashCode()) * 31;
        String str = this.A01;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }
}
