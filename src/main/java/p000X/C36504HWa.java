package p000X;

/* renamed from: X.HWa */
/* loaded from: classes8.dex */
public final class C36504HWa {
    public final long A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final String A04;

    public C36504HWa(String str, String str2, long j, String str3, String str4) {
        this.A00 = j;
        this.A04 = str;
        this.A02 = str2;
        this.A03 = str3;
        this.A01 = str4;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("timestamp=");
        sbA0k.append(this.A00);
        String str = this.A04;
        if (str != null && str.length() > 0) {
            sbA0k.append(", videoId=");
            sbA0k.append(str);
        }
        sbA0k.append(", errorDomain=");
        sbA0k.append(this.A02);
        sbA0k.append(", reliabilityLabel=");
        sbA0k.append(this.A03);
        sbA0k.append(", details=");
        String strA0e = AnonymousClass001.A0e(this.A01, sbA0k);
        C24750yX.A0C(strA0e);
        return strA0e;
    }
}
