package p000X;

/* renamed from: X.5yt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C127125yt extends C0JW {
    public long A00;
    public long A01;
    public long A02;
    public String A03;
    public String A04;
    public final String A05;
    public final String A06;
    public final String A07;

    public C127125yt(String str, String str2, String str3, String str4, long j, long j2, long j3) {
        C18Q.A0J(1, str, str2, str3, str4);
        this.A05 = str;
        this.A07 = str2;
        this.A03 = str3;
        this.A06 = str4;
        this.A04 = "";
        this.A02 = j;
        this.A01 = j2;
        this.A00 = j3;
    }

    public final String A00() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("nid=");
        sbA0k.append(this.A05);
        sbA0k.append(";uid=");
        sbA0k.append(this.A07);
        sbA0k.append(";tid=");
        sbA0k.append(this.A06);
        sbA0k.append(";nc=");
        sbA0k.append(this.A02);
        sbA0k.append(";fc=");
        sbA0k.append(this.A01);
        sbA0k.append(";bc=");
        sbA0k.append(this.A00);
        sbA0k.append(";cid=");
        sbA0k.append(this.A03);
        String str = this.A04;
        if (str.length() != 0) {
            sbA0k.append(str);
        }
        return C24750yX.A03(sbA0k);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C127125yt) {
                C127125yt c127125yt = (C127125yt) obj;
                if (!C24750yX.areEqual(this.A05, c127125yt.A05) || !C24750yX.areEqual(this.A07, c127125yt.A07) || !C24750yX.areEqual(this.A03, c127125yt.A03) || !C24750yX.areEqual(this.A06, c127125yt.A06) || !C24750yX.areEqual(this.A04, c127125yt.A04) || this.A02 != c127125yt.A02 || this.A01 != c127125yt.A01 || this.A00 != c127125yt.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A02(this.A00, AnonymousClass002.A01(this.A01, AnonymousClass002.A01(this.A02, AnonymousClass001.A04(this.A04, AnonymousClass001.A04(this.A06, AnonymousClass001.A04(this.A03, AnonymousClass001.A04(this.A07, AbstractC93734aB.A03(this.A05))))))));
    }
}
