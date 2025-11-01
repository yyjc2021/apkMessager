package p000X;

/* renamed from: X.JnC, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41767JnC {
    public final float A00;
    public final float A01;
    public final long A02;
    public final String A03;
    public final String A04;
    public final String A05;

    public C41767JnC(String str, String str2, String str3, float f, float f2, long j) {
        this.A03 = str;
        this.A04 = str2;
        this.A05 = str3;
        this.A01 = f;
        this.A00 = f2;
        this.A02 = j;
    }

    public static String A00(C41767JnC c41767JnC) {
        return AbstractC26616Cgg.A00(Long.valueOf(c41767JnC.A02), c41767JnC.A03, c41767JnC.A04);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C41767JnC) {
                C41767JnC c41767JnC = (C41767JnC) obj;
                if (!C24750yX.areEqual(this.A03, c41767JnC.A03) || !C24750yX.areEqual(this.A04, c41767JnC.A04) || !C24750yX.areEqual(this.A05, c41767JnC.A05) || Float.compare(this.A01, c41767JnC.A01) != 0 || Float.compare(this.A00, c41767JnC.A00) != 0 || this.A02 != c41767JnC.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A01(C18N.A01(((((C18P.A05(this.A03) * 31) + C18P.A05(this.A04)) * 31) + AbstractC93734aB.A04(this.A05)) * 31, this.A01), this.A00) + C18O.A00(this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("RichResponseMediaImage(uri=");
        sbA0k.append(this.A03);
        sbA0k.append(", uriFallback=");
        sbA0k.append(this.A04);
        sbA0k.append(AbstractC93724aA.A00(18));
        sbA0k.append(this.A05);
        sbA0k.append(", width=");
        sbA0k.append(this.A01);
        sbA0k.append(", height=");
        sbA0k.append(this.A00);
        sbA0k.append(", expirationTimestampMs=");
        sbA0k.append(this.A02);
        return C18P.A0o(sbA0k);
    }
}
