package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapArchiveReaction;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.user.model.UserKey;

/* renamed from: X.Bd2, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24267Bd2 extends C1H4 {
    public FbUserSession A00;
    public MsgrQuicksnapArchiveReaction A01;
    public MigColorScheme A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        long jA05 = AbstractC480029j.A05(c479229a, 2132344901);
        C29Y c29y = C29X.A02;
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(70.0d);
        Integer num = C0RG.A0C;
        C29X c29xA00 = C61682qx.A00(null, num, 0, jDoubleToRawLongBits);
        Integer num2 = C0RG.A00;
        C29X c29xA002 = C61682qx.A00(c29xA00, num2, 0, jDoubleToRawLongBits);
        C28u c28u = C28u.CENTER;
        C29X c29xA01 = C61692qy.A01(c29xA002, num2, c28u, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA012 = C61692qy.A01(null, num2, c28u, 1);
        long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(60.0d);
        C29X c29xA003 = C61682qx.A00(C61682qx.A00(c29xA012, num2, 0, jDoubleToRawLongBits2), num, 0, jDoubleToRawLongBits2);
        C2GD c2gd = C2GD.ABSOLUTE;
        Integer num3 = C0RG.A0Y;
        C29X c29xA013 = C61692qy.A01(c29xA003, num3, c2gd, 1);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        MsgrQuicksnapArchiveReaction msgrQuicksnapArchiveReaction = this.A01;
        UserKey userKeyA0a = C18N.A0a(msgrQuicksnapArchiveReaction.A00);
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A02;
        C53292Zf c53292Zf = AbstractC53282Ze.A0A;
        C24750yX.A0D(c53292Zf);
        EnumC53342Zk enumC53342Zk = EnumC53342Zk.A0G;
        AbstractC22358AkJ.A1D(new C64792wc(fbUserSession, null, c53292Zf, null, enumC53342Zk, enumC53342Zk, EnumC53392Zp.A04, migColorScheme, userKeyA0a, null, 0), c41681s62, c2h4A0V2, c2h4A0V, c29xA013);
        C29X c29xA0N = AbstractC165637oT.A0N(AbstractC165637oT.A0O(null, num2, 50.0d, 0), AbstractC22355AkG.A0f(C0RG.A01, 0), num3, c2gd, 1);
        C28u c28u2 = C28u.FLEX_END;
        C29X c29xA014 = C61692qy.A01(c29xA0N, num2, c28u2, 1);
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.FLEX_END;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        C29X c29xA0T = AbstractC165637oT.A0T(C61682qx.A00(C61682qx.A00(null, num2, 0, jA05), num, 0, jA05), num2, AbstractC480029j.A07(c2h4A0V3, C01903.msgr_quicksnap_archive_card_viewer_reaction_background));
        C41681s6 c41681s63 = c2h4A0V3.A00;
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s63);
        C29X c29xA004 = C61682qx.A00(C61682qx.A00(null, num2, 0, jA05), num, 0, jA05);
        C41681s6 c41681s64 = c2h4A0V4.A00;
        C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s64);
        Drawable drawableAlc = ((C2IP) ((InterfaceC77103i2) C272118f.A01(66287))).Alc(msgrQuicksnapArchiveReaction.A01, AbstractC143086mX.A01);
        if (drawableAlc == null) {
            throw AnonymousClass001.A0O();
        }
        AbstractC165607oQ.A1Q(c2h4A0V5, AbstractC165637oT.A0X(drawableAlc, c2h4A0V5.A00));
        AbstractC165627oS.A1I(C2H5.A0B(c41681s64, c2h4A0V5, c29xA004), c41681s63, c2h4A0V4, c2h4A0V3, c29xA0T);
        return AbstractC165607oQ.A0Y(C2H5.A0K(c41681s62, c2h4A0V3, c29xA014, c28u2, c28u2, enumC49622Gn), c41681s6, c2h4A0V, c29xA01);
    }
}
