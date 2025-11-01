package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.9IT, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9IT extends C0JW implements InterfaceC118405he {
    public final EnumC198369Yr A00;
    public final String A01;
    public final String A02;
    public final String A03;

    @NeverInline
    public C9IT(EnumC198369Yr enumC198369Yr, String str, String str2, String str3) {
        this.A01 = str;
        this.A00 = enumC198369Yr;
        this.A02 = str2;
        this.A03 = str3;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C9IT) {
                C9IT c9it = (C9IT) obj;
                if (!C24750yX.areEqual(this.A01, c9it.A01) || this.A00 != c9it.A00 || !C24750yX.areEqual(this.A02, c9it.A02) || !C24750yX.areEqual(this.A03, c9it.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((C18P.A05(this.A01) * 31) + AnonymousClass001.A00(this.A00)) * 31) + C18P.A05(this.A02)) * 31) + AbstractC93734aB.A04(this.A03);
    }

    public C9IT() {
        this.A01 = null;
        this.A00 = null;
        this.A02 = null;
        this.A03 = null;
    }
}
