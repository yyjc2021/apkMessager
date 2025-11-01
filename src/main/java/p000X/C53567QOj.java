package p000X;

import java.util.concurrent.TimeUnit;

/* renamed from: X.QOj */
/* loaded from: classes10.dex */
public final class C53567QOj {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public String A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;

    static {
        TimeUnit.SECONDS.toSeconds(2147483647L);
    }

    public String toString() {
        String string = this.A04;
        if (string == null) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            if (this.A09) {
                sbA0k.append("no-cache, ");
            }
            if (this.A0A) {
                sbA0k.append("no-store, ");
            }
            int i = this.A00;
            if (i != -1) {
                AbstractC50864Ofz.A1R("max-age=", ", ", sbA0k, i);
            }
            int i2 = this.A03;
            if (i2 != -1) {
                AbstractC50864Ofz.A1R("s-maxage=", ", ", sbA0k, i2);
            }
            if (this.A06) {
                sbA0k.append("private, ");
            }
            if (this.A07) {
                sbA0k.append("public, ");
            }
            if (this.A08) {
                sbA0k.append("must-revalidate, ");
            }
            int i3 = this.A01;
            if (i3 != -1) {
                AbstractC50864Ofz.A1R("max-stale=", ", ", sbA0k, i3);
            }
            int i4 = this.A02;
            if (i4 != -1) {
                AbstractC50864Ofz.A1R("min-fresh=", ", ", sbA0k, i4);
            }
            if (this.A0C) {
                sbA0k.append("only-if-cached, ");
            }
            if (this.A0B) {
                sbA0k.append("no-transform, ");
            }
            if (this.A05) {
                sbA0k.append("immutable, ");
            }
            if (sbA0k.length() == 0) {
                string = "";
            } else {
                sbA0k.delete(sbA0k.length() - 2, sbA0k.length());
                string = sbA0k.toString();
            }
            this.A04 = string;
        }
        return string;
    }
}
