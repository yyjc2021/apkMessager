package p000X;

/* loaded from: classes11.dex */
public final class TN6 {
    public static final TN6 A08 = AbstractC57390SmU.A00(0.0f, 0.0f, 0.0f, 0.0f, 0);
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public long A04;
    public long A05;
    public long A06;
    public long A07;

    public static String A00(long j) {
        String strA00;
        float fA00 = AbstractC36440HSv.A00(j);
        float fA03 = AbstractC56224RyX.A03(j);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        if (fA00 == fA03) {
            sbA0k.append("CornerRadius.circular(");
            strA00 = C4T9.A00(fA00);
        } else {
            sbA0k.append("CornerRadius.elliptical(");
            sbA0k.append(C4T9.A00(fA00));
            AnonymousClass001.A1G(sbA0k);
            strA00 = C4T9.A00(fA03);
        }
        sbA0k.append(strA00);
        return AnonymousClass001.A0g(sbA0k, ')');
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof TN6) {
                TN6 tn6 = (TN6) obj;
                if (Float.compare(this.A01, tn6.A01) != 0 || Float.compare(this.A03, tn6.A03) != 0 || Float.compare(this.A02, tn6.A02) != 0 || Float.compare(this.A00, tn6.A00) != 0 || this.A06 != tn6.A06 || this.A07 != tn6.A07 || this.A05 != tn6.A05 || this.A04 != tn6.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A02(this.A04, AnonymousClass002.A01(this.A05, AnonymousClass002.A01(this.A07, AnonymousClass002.A01(this.A06, C18N.A01(C18N.A01(C18N.A01(AbstractC36435HSq.A09(this.A01), this.A03), this.A02), this.A00)))));
    }

    public String toString() {
        StringBuilder sbA0n;
        String strA00;
        long j = this.A06;
        long j2 = this.A07;
        long j3 = this.A05;
        long j4 = this.A04;
        String strA15 = AbstractC10760Rg.A15(C4T9.A00(this.A01), ", ", C4T9.A00(this.A03), ", ", C4T9.A00(this.A02), ", ", C4T9.A00(this.A00));
        if (AnonymousClass001.A1O((j > j2 ? 1 : (j == j2 ? 0 : -1))) && j2 == j3 && j3 == j4) {
            float fA00 = AbstractC36440HSv.A00(j);
            float fA03 = AbstractC56224RyX.A03(j);
            sbA0n = AnonymousClass001.A0n("RoundRect(rect=");
            if (fA00 == fA03) {
                sbA0n.append(strA15);
                sbA0n.append(AbstractC36434HSp.A00(69));
                strA00 = C4T9.A00(fA00);
            } else {
                sbA0n.append(strA15);
                sbA0n.append(", x=");
                sbA0n.append(C4T9.A00(fA00));
                sbA0n.append(", y=");
                strA00 = C4T9.A00(fA03);
            }
            sbA0n.append(strA00);
        } else {
            sbA0n = AnonymousClass001.A0n("RoundRect(rect=");
            sbA0n.append(strA15);
            sbA0n.append(", topLeft=");
            sbA0n.append((Object) A00(j));
            sbA0n.append(", topRight=");
            sbA0n.append((Object) A00(j2));
            sbA0n.append(AbstractC36434HSp.A00(141));
            sbA0n.append((Object) A00(j3));
            sbA0n.append(AbstractC36434HSp.A00(140));
            sbA0n.append((Object) A00(j4));
        }
        return AnonymousClass001.A0g(sbA0n, ')');
    }
}
