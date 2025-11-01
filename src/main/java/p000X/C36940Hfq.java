package p000X;

import java.util.List;

/* renamed from: X.Hfq, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36940Hfq extends C45T {
    public final /* synthetic */ AbstractC36820Hdo A00;
    public final /* synthetic */ List A01;

    public C36940Hfq(AbstractC36820Hdo abstractC36820Hdo, List list) {
        this.A00 = abstractC36820Hdo;
        this.A01 = list;
    }

    @Override // p000X.C45T
    public int A02() {
        return this.A00.A03.size();
    }

    @Override // p000X.C45T
    public int A03() {
        return this.A01.size();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0051  */
    @Override // p000X.C45T
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A04(int i, int i2) {
        boolean z;
        C36825Hdu c36825Hdu = (C36825Hdu) this.A01.get(i);
        AbstractC36820Hdo abstractC36820Hdo = this.A00;
        C36825Hdu c36825Hdu2 = (C36825Hdu) abstractC36820Hdo.A03.get(i2);
        C41587Jk3 c41587Jk3 = ((C36821Hdp) abstractC36820Hdo).A00;
        if (c41587Jk3 == null) {
            return c36825Hdu.A00(c36825Hdu2);
        }
        boolean zA0V = C24750yX.A0V(c36825Hdu, c36825Hdu2);
        boolean zA00 = c36825Hdu.A00(c36825Hdu2);
        C88974Cx c88974Cx = (C88974Cx) c41587Jk3.A00.A06(c36825Hdu.A01.A04);
        if (c88974Cx != null) {
            if (c88974Cx.A05) {
                if (zA00) {
                    HYP hypA04 = HYL.A04(c41587Jk3.A01);
                    C2IO.A02("Evaluation Context can only be gotten from the UI Thread");
                    C41973Jsq c41973Jsq = hypA04.A07;
                    z = c41973Jsq != null && C41587Jk3.A00(c88974Cx, c36825Hdu, c36825Hdu2, c41973Jsq);
                }
                c88974Cx.A04 = z;
                return !z;
            }
            c88974Cx.A00 = c36825Hdu;
            c88974Cx.A01 = c36825Hdu2;
            c88974Cx.A04 = zA0V;
        }
        return zA00;
    }

    @Override // p000X.C45T
    public boolean A05(int i, int i2) {
        return ((long) ((C36825Hdu) this.A01.get(i)).A01.A04) == ((long) ((C36825Hdu) this.A00.A03.get(i2)).A01.A04);
    }
}
