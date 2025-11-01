package p000X;

/* loaded from: classes7.dex */
public final class GCA {
    public String A00;
    public String A01;

    public GCA() {
        synchronized (this) {
            String strA0e = C18O.A0e();
            this.A00 = strA0e;
            C24750yX.A0F(strA0e);
        }
    }

    public final synchronized String A00() {
        String strA0e;
        strA0e = this.A01;
        if (strA0e == null) {
            strA0e = C18O.A0e();
            this.A01 = strA0e;
        }
        C24750yX.A0F(strA0e);
        return strA0e;
    }

    public final synchronized String A01() {
        String str;
        str = this.A00;
        if (str == null) {
            throw AnonymousClass001.A0O();
        }
        return str;
    }
}
