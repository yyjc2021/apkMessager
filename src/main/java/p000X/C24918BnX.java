package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.BnX, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24918BnX extends C1H4 {
    public final String A00;
    public final int A01;
    public final MigColorScheme A02;

    public C24918BnX(MigColorScheme migColorScheme, String str, int i) {
        C24750yX.A0G(migColorScheme, 2);
        this.A00 = str;
        this.A02 = migColorScheme;
        this.A01 = i;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C29V c29v;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, new C22443Alj(this, 39));
        C2JG c2jgA002 = C2JB.A00(c479229a, C29490DtT.A00);
        C1075453g c1075453gA00 = C5EN.A00(c479229a, C29489DtS.A00);
        int i = this.A01;
        String strA08 = i == 0 ? AbstractC480029j.A08(c479229a, 2132034685) : AbstractC22355AkG.A0t(c479229a, i, 2132034686);
        boolean zAreEqual = C24750yX.areEqual(c2jgA00.A00(), this.A00);
        RunnableC28825DhO runnableC28825DhO = new RunnableC28825DhO(c1075453gA00, c2jgA002, new C29114DnN(c2jgA00, this, strA08, 4, zAreEqual));
        Object objA00 = c2jgA00.A00();
        int iA08 = AbstractC165627oS.A08(c2jgA002);
        boolean z = false;
        C2JI.A00(c479229a, new C22500Ame(iA08, 11, c1075453gA00, runnableC28825DhO), new Object[]{objA00, Integer.valueOf(iA08)});
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        String strA0q = AbstractC22352AkD.A0q(c2jgA00);
        MigColorScheme migColorScheme = this.A02;
        if (zAreEqual) {
            c29v = C29V.A09;
        } else {
            c29v = C29V.A0B;
            if (i > 0) {
                z = true;
            }
        }
        C24750yX.A0G(strA0q, 1);
        C24750yX.A0G(migColorScheme, 2);
        C24432Bfh c24432Bfh = new C24432Bfh();
        c24432Bfh.A02 = strA0q;
        c24432Bfh.A01 = migColorScheme;
        c24432Bfh.A00 = c29v;
        c24432Bfh.A03 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC165617oR.A0H(c24432Bfh, c41681s6, c2h4A0V);
    }
}
