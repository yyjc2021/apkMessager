package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;

/* loaded from: classes11.dex */
public final class TF8 {
    public int A00 = -1;
    public SX0 A01;
    public TWD A02;
    public C57257Sjp A03;
    public Integer A04;

    public String toString() {
        StringBuilder sbA0l = AnonymousClass001.A0l(200);
        sbA0l.append("<<\n");
        sbA0l.append(" mode: ");
        sbA0l.append(this.A01);
        sbA0l.append("\n ecLevel: ");
        Integer num = this.A04;
        sbA0l.append(num != null ? TKF.A00(num) : StrictModeDI.empty);
        sbA0l.append("\n version: ");
        sbA0l.append(this.A02);
        sbA0l.append("\n maskPattern: ");
        sbA0l.append(this.A00);
        C57257Sjp c57257Sjp = this.A03;
        if (c57257Sjp == null) {
            sbA0l.append("\n matrix: null\n");
        } else {
            sbA0l.append("\n matrix:\n");
            sbA0l.append(c57257Sjp);
        }
        return AnonymousClass001.A0e(">>\n", sbA0l);
    }
}
