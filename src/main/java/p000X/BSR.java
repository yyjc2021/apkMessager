package p000X;

/* loaded from: classes6.dex */
public final class BSR extends C0JW {
    public final EnumC34131dQ A00;
    public final C29V A01;
    public final C29T A02;
    public final CharSequence A03;
    public final CharSequence A04;
    public final String A05;

    public BSR(EnumC34131dQ enumC34131dQ, C29V c29v, C29T c29t, CharSequence charSequence, CharSequence charSequence2, String str) {
        this.A00 = enumC34131dQ;
        this.A04 = charSequence;
        this.A03 = charSequence2;
        this.A05 = str;
        this.A01 = c29v;
        this.A02 = c29t;
        if ((charSequence == null || AbstractC18130li.A0Q(charSequence)) && (charSequence2 == null || AbstractC18130li.A0Q(charSequence2))) {
            throw AnonymousClass001.A0P("Check failed.");
        }
        if (enumC34131dQ == null) {
            if (str == null || AbstractC18130li.A0Q(str)) {
                throw AnonymousClass001.A0P("Check failed.");
            }
        }
    }

    public static BSR A00(EnumC34131dQ enumC34131dQ, C29V c29v, C29T c29t, CharSequence charSequence) {
        return new BSR(enumC34131dQ, c29v, c29t, null, charSequence, null);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BSR) {
                BSR bsr = (BSR) obj;
                if (this.A00 != bsr.A00 || !C24750yX.areEqual(this.A04, bsr.A04) || !C24750yX.areEqual(this.A03, bsr.A03) || !C24750yX.areEqual(this.A05, bsr.A05) || this.A01 != bsr.A01 || this.A02 != bsr.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A02, AnonymousClass002.A03(this.A01, ((((((AnonymousClass001.A00(this.A00) * 31) + AnonymousClass001.A00(this.A04)) * 31) + AnonymousClass001.A00(this.A03)) * 31) + AbstractC93734aB.A04(this.A05)) * 31));
    }

    public BSR() {
        this(null, C29V.A09, C29T.A0D, null, null, null);
        throw C0RU.createAndThrow();
    }
}
