package p000X;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Bna, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24921Bna extends C1H4 {
    public final MigColorScheme A00;
    public final Function0 A01;
    public final int A02;

    public C24921Bna(MigColorScheme migColorScheme, Function0 function0, int i) {
        this.A00 = migColorScheme;
        this.A01 = function0;
        this.A02 = i;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        ColorDrawable colorDrawableA06 = AbstractC22352AkD.A06(this.A02);
        Integer num = C0RG.A00;
        C29X c29xA00 = C61682qx.A00(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, colorDrawableA06, 2)), C0RG.A08, zA1b ? 1 : 0, AbstractC480029j.A04(c479229a));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2HE c2heA05 = C2H9.A05(c41681s62, zA1b ? 1 : 0);
        Context context = c41681s62.A0C;
        c2heA05.A2q(AbstractC22362AkN.A0x(context, c2h4A0V, 2132025401));
        c2heA05.A2U();
        c2heA05.A2o(C29T.A0A);
        MigColorScheme migColorSchemeA00 = this.A00;
        MigColorScheme migColorSchemeA002 = migColorSchemeA00;
        if (migColorSchemeA00 == null) {
            migColorSchemeA00 = AbstractC78693lA.A00(c41681s62);
        }
        c2heA05.A2p(migColorSchemeA00);
        c2heA05.A2H(true);
        AbstractC93744aC.A1H(c2h4A0V, c2heA05);
        C29X c29xA0K = AbstractC22361AkM.A0K(null, zA1b ? 1 : 0);
        MigColorScheme migColorSchemeA003 = migColorSchemeA002;
        if (migColorSchemeA002 == null) {
            migColorSchemeA003 = AbstractC78693lA.A00(c41681s62);
        }
        int iBCJ = migColorSchemeA003.BCJ();
        MigColorScheme migColorSchemeA004 = migColorSchemeA002;
        if (migColorSchemeA002 == null) {
            migColorSchemeA004 = AbstractC78693lA.A00(c41681s62);
        }
        C29X c29xA0W = AbstractC22360AkL.A0W(AbstractC22360AkL.A0U(AbstractC165637oT.A0L(C61682qx.A00(C61692qy.A01(c29xA0K, num, new HXF(iBCJ, migColorSchemeA004.BCJ(), 15, context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19000e), zA1b ? 1 : 0, zA1b), 2), C0RG.A09, zA1b ? 1 : 0, AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f19000e)), AbstractC165607oQ.A0r(zA1b ? 1 : 0, AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f19000e)), zA1b ? 1 : 0, AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f19000c)), C0RG.A0C, 1), new C22405Al5(this, 4), 2);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2HE c2heA052 = C2H9.A05(c41681s63, zA1b ? 1 : 0);
        AbstractC165607oQ.A1S(c2heA052, c2h4A0V2, 2132025400);
        c2heA052.A2U();
        c2heA052.A2b();
        if (migColorSchemeA002 == null) {
            migColorSchemeA002 = AbstractC78693lA.A00(c41681s63);
        }
        c2heA052.A2p(migColorSchemeA002);
        c2heA052.A2g(1);
        c2heA052.A2m(EnumC49722Gy.A03);
        AbstractC165627oS.A1H(c2heA052.A2N(), c41681s62, c2h4A0V2, c2h4A0V, c29xA0W);
        return C2H5.A0W(c41681s6, c2h4A0V, c29xA00);
    }
}
