package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.9IQ, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9IQ extends C0JW implements InterfaceC118405he {
    public final String A00;
    public final String A01;

    @NeverInline
    public C9IQ(String str, String str2) {
        this.A01 = str;
        this.A00 = str2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C9IQ) {
                C9IQ c9iq = (C9IQ) obj;
                if (!C24750yX.areEqual(this.A01, c9iq.A01) || !C24750yX.areEqual(this.A00, c9iq.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C18P.A05(this.A01) * 31) + AbstractC93734aB.A04(this.A00);
    }

    public C9IQ() {
        this.A01 = null;
        this.A00 = null;
    }
}
