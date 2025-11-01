package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.profile.bottomsheet.dialog.AcceptFriendRequestBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BrU, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25163BrU extends C1H4 {
    public FbUserSession A00;
    public AcceptFriendRequestBottomSheetDialogFragment A01;
    public MigColorScheme A02;
    public String A03;
    public static final long A06 = C18O.A05(EnumC45451zD.A06);
    public static final float A07 = AbstractC165607oQ.A02(EnumC45451zD.A07);
    public static final float A04 = AbstractC22353AkE.A01();
    public static final float A05 = AbstractC165607oQ.A00();

    private final C2H1 A05(InterfaceC881248q interfaceC881248q, int i, int i2) {
        String strA08 = AbstractC480029j.A08(interfaceC881248q, i2);
        C29T c29t = C29T.A09;
        C29V c29v = i == 1 ? C29V.A06 : C29V.A09;
        MigColorScheme migColorScheme = this.A02;
        C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(new C22691Apr(i, 13, this));
        C29Y c29y = C29X.A02;
        return new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, c49332FjA0b, C61672qw.A00(C61682qx.A00(null, C0RG.A1O, 0, AbstractC22352AkD.A04(A07)), C0RG.A01, 1.0f, 1), null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, strA08, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, false, false, true, false, false, false, false);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        String strA09 = AbstractC480029j.A09(c2h4A0V, this.A03, 2132020876);
        C29T c29t = C29T.A09;
        C29V c29v = C29V.A0B;
        MigColorScheme migColorScheme = this.A02;
        C29Y c29y = C29X.A02;
        long jA04 = AbstractC22352AkD.A04(A04);
        C29X c29xA00 = C61672qw.A00(AbstractC22362AkN.A0W(null, AbstractC165607oQ.A0r(0, jA04), 0, AbstractC22352AkD.A04(A05)), C0RG.A01, 1.0f, 1);
        c2h4A0V.A00(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, c29xA00, null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, strA09, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, false, false, true, false, false, false, false));
        long j = A06;
        C29X c29xA002 = C61682qx.A00(null, C0RG.A0I, 0, j);
        C41681s6 c41681s6 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        AbstractC165627oS.A1H(A05(c2h4A0V2, 0, 2132020909), c41681s6, c2h4A0V2, c2h4A0V, c29xA002);
        Integer num = C0RG.A0G;
        C29X c29xA003 = C61682qx.A00(null, num, 0, j);
        Integer num2 = C0RG.A0D;
        C29X c29xA004 = C61682qx.A00(c29xA003, num2, 0, j);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s6);
        AbstractC165627oS.A1H(A05(c2h4A0V3, 1, 2132020912), c41681s6, c2h4A0V3, c2h4A0V, c29xA004);
        C29X c29xA005 = C61682qx.A00(C61682qx.A00(null, num, 0, j), num2, 0, j);
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s6);
        AbstractC165627oS.A1H(A05(c2h4A0V4, 2, 2132020910), c41681s6, c2h4A0V4, c2h4A0V, c29xA005);
        return C2H5.A03(c41681s6A0N, c2h4A0V);
    }
}
