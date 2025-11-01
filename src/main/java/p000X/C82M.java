package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.82M, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C82M extends C0JW implements InterfaceC118405he {
    public final String A00;
    public final String A01;
    public final String A02;

    @NeverInline
    public C82M(String str, String str2, String str3) {
        this.A00 = str;
        this.A02 = str2;
        this.A01 = str3;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C82M) {
                C82M c82m = (C82M) obj;
                if (!C24750yX.areEqual(this.A00, c82m.A00) || !C24750yX.areEqual(this.A02, c82m.A02) || !C24750yX.areEqual(this.A01, c82m.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass001.A04(this.A02, AbstractC93734aB.A03(this.A00)) + C18P.A05(this.A01);
    }
}
