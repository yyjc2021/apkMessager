package p000X;

/* renamed from: X.GsN, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35445GsN implements HPQ {
    public final String A00;
    public final String A01;
    public final String A02;

    public C35445GsN(String str, String str2, String str3) {
        this.A01 = str;
        this.A00 = str2;
        this.A02 = str3;
    }

    @Override // p000X.HPQ
    public String BLd() {
        return this.A02;
    }

    @Override // p000X.HPQ
    public String getId() {
        StringBuilder sb = new StringBuilder(this.A01);
        String str = this.A00;
        if (str != null) {
            sb.append(str);
        }
        return sb.toString();
    }
}
