package p000X;

import android.view.animation.AccelerateDecelerateInterpolator;
import redex.C$StoreFenceHelper;

/* renamed from: X.ILu */
/* loaded from: classes8.dex */
public final class C38449ILu extends C1H4 {
    public float A00;
    public long A01;
    public C29X A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        float f = this.A00;
        AccelerateDecelerateInterpolator accelerateDecelerateInterpolator = new AccelerateDecelerateInterpolator();
        C2JG c2jgA00 = C2JB.A00(c479229a, C43638Kii.A00);
        Object objA00 = C2J4.A00(c479229a, new C29110DnJ(15, 100L, accelerateDecelerateInterpolator, c2jgA00), new Object[0]);
        C2S1.A01(c479229a, new C43771Kkt(objA00, f, 2), new Object[]{Float.valueOf(f)});
        C29X c29x = this.A02;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29Y c29y = C29X.A02;
        long j = this.A01;
        Integer num = C0RG.A00;
        C29X c29xA00 = C61682qx.A00(null, num, 0, j);
        Integer num2 = C0RG.A0Y;
        C29X c29xA0O = AbstractC22361AkM.A0O(c29xA00, num2, 1);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        float fA00 = C18N.A00(c2jgA00.A00());
        C29X c29xA002 = C61672qw.A00(null, num, 100.0f, 0);
        Integer num3 = C0RG.A01;
        C29X c29xA003 = C61672qw.A00(c29xA002, num3, 100.0f, 0);
        int iA03 = AbstractC42038JuL.A03(c2h4A0V2, EnumC40033Iyx.A2q, null);
        int iA032 = AbstractC42038JuL.A03(c2h4A0V2, EnumC40033Iyx.A2G, null);
        long jA0F = AbstractC165627oS.A0F();
        C38473IMs c38473IMs = new C38473IMs();
        c38473IMs.A00 = fA00;
        c38473IMs.A03 = jA0F;
        c38473IMs.A02 = iA03;
        c38473IMs.A01 = iA032;
        c38473IMs.A04 = c29xA003;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V2.A00(c38473IMs);
        C29X c29xA0Q = AbstractC165647oU.A0Q(C61692qy.A01(null, num2, C2GD.ABSOLUTE, 1), num, num3, 100.0f, 0);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        String strA09 = AbstractC10760Rg.A09('%', C09670Ly.A01(f * 100.0f));
        EnumC40028Iys enumC40028Iys = EnumC40028Iys.A04;
        c2h4A0V3.A00(new IQY(null, null, EnumC65342xb.CENTER, null, EnumC40033Iyx.A2Q, enumC40028Iys, C39687ItF.A00, strA09, null, null, null, 1, 0, false));
        AbstractC165627oS.A1I(C2H5.A0C(c41681s63, c2h4A0V3, c29xA0Q), c41681s62, c2h4A0V2, c2h4A0V, c29xA0O);
        return C2H5.A0B(c41681s6, c2h4A0V, c29x);
    }
}
