package p000X;

import android.content.Context;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bip, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24626Bip extends C1H4 {
    public int A00;
    public FbUserSession A01;
    public C26967CmV A02;
    public S2B A03;
    public MigColorScheme A04;
    public ImmutableList A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C26969CmX c26969CmX = (C26969CmX) AbstractC272018e.A05(82097);
        C41681s6 c41681s6 = c479229a.A06;
        C22826AsK c22826AsKA05 = C22827AsL.A05(c41681s6);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A01;
        MigColorScheme migColorScheme = this.A04;
        C29Y c29y = C29X.A02;
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        C29X c29xA0J = AbstractC165637oT.A0J(C61682qx.A00(null, C0RG.A06, 0, C18O.A05(enumC45451zD)), 56.0d, 0);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C29T c29t = C29T.A08;
        C29V c29v = C29V.A09;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        String strA08 = AbstractC480029j.A08(c2h4A0V2, 2132030091);
        C29X c29xA00 = C61672qw.A00(null, C0RG.A01, 1.0f, 1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        AbstractC22358AkJ.A1B(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA00, null, enumC49722Gy, c29v, null, c29t, migColorScheme, null, strA08, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false), c41681s62, c2h4A0V2, c2h4A0V, c29xA0J);
        C29T c29t2 = C29T.A02;
        C29V c29v2 = C29V.A0B;
        Context contextA00 = C41681s6.A00(c41681s62);
        C273418w.A0G(c26969CmX.A00);
        String strA0t = C18N.A0t(contextA00, 2132017918);
        c2h4A0V.A00(new C2H1(Layout.Alignment.ALIGN_NORMAL, truncateAt, interfaceC90634Ku, null, AbstractC22363AkO.A0M(AbstractC22362AkN.A0Q(null, AbstractC22352AkD.A00(enumC45451zD), 0), EnumC45451zD.A04, 0), null, enumC49722Gy, c29v2, null, c29t2, migColorScheme, null, strA0t, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
        C25351BvD c25351BvD = new C25351BvD();
        C24010BXj c24010BXj = new C24010BXj(c25351BvD, c41681s62, 0, 0);
        String[] strArr = {"colorScheme", "defaultSelectedOption", "fbUserSession", "optionsData", "pauseDialogOptionListener"};
        c24010BXj.A03 = strArr;
        BitSet bitSetA1D = AbstractC93734aB.A1D(5);
        c24010BXj.A02 = bitSetA1D;
        c24010BXj.A01 = c25351BvD;
        c24010BXj.A00 = c41681s62;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c25351BvD.A01 = fbUserSession;
        bitSetA1D.set(2);
        c25351BvD.A03 = migColorScheme;
        bitSetA1D.set(0);
        c25351BvD.A00 = this.A00;
        bitSetA1D.set(1);
        c25351BvD.A04 = this.A05;
        bitSetA1D.set(3);
        c25351BvD.A02 = this.A02;
        bitSetA1D.set(4);
        AbstractC88894Cm.A04(bitSetA1D, strArr);
        c24010BXj.A0D();
        c2h4A0V.A00(c24010BXj.A01);
        c22826AsKA05.A2R(AbstractC165617oR.A0H(new C25098BqR(C61682qx.A00(null, C0RG.A03, 0, AbstractC22352AkD.A04(AbstractC165607oQ.A02(EnumC45451zD.A06) * 2.0f)), c29v2, this.A03, EnumC94054aj.A02, migColorScheme, AbstractC480029j.A08(c2h4A0V, 2132030095), null, null, null, true), c41681s6, c2h4A0V));
        return c22826AsKA05.A2N();
    }
}
