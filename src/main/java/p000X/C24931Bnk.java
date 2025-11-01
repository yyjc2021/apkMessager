package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.profile.bottomsheet.dialog.UnfriendBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bnk, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24931Bnk extends C1H4 {
    public FbUserSession A00;
    public UnfriendBottomSheetDialogFragment A01;
    public MigColorScheme A02;
    public static final long A04 = C18O.A05(EnumC45451zD.A04);
    public static final float A03 = AbstractC165607oQ.A02(EnumC45451zD.A07);

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        C29Y c29y = C29X.A02;
        long j = A04;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0I, 0, j);
        C41681s6 c41681s6 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA002 = C61682qx.A00(null, C0RG.A0G, 0, j);
        C41681s6 c41681s62 = c2h4A0V2.A00;
        AbstractC165627oS.A1I(new C79043ls(EnumC34141dR.A1c, C2JK.SIZE_36, null, null, null, null, null, EnumC45781zm.A0J, EnumC79033lr.A02, null, this.A02, "", true), c41681s62, AbstractC165627oS.A0V(c41681s62), c2h4A0V2, c29xA002);
        String strA08 = AbstractC480029j.A08(c2h4A0V2, 2132020913);
        C29T c29t = C29T.A09;
        C29V c29v = C29V.A09;
        MigColorScheme migColorScheme = this.A02;
        AbstractC165627oS.A1H(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, AbstractC165607oQ.A0b(C22404Al4.A0B(this, 9)), C61672qw.A00(AbstractC22362AkN.A0J(null, A03, 0), C0RG.A01, 1.0f, 1), null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, strA08, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, false, false, true, false, false, false, false), c41681s6, c2h4A0V2, c2h4A0V, c29xA00);
        return C2H5.A03(c41681s6A0N, c2h4A0V);
    }
}
