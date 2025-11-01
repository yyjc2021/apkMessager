package p000X;

import android.text.Layout;
import android.text.TextUtils;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bpf, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25050Bpf extends C1H4 {
    public final long A00;
    public final FbUserSession A01;
    public final ThreadKey A02;
    public final C2QP A03;
    public final Integer A04;
    public final EnumC50882Mq A05;
    public final MigColorScheme A06;

    public C25050Bpf(FbUserSession fbUserSession, ThreadKey threadKey, EnumC50882Mq enumC50882Mq, C2QP c2qp, MigColorScheme migColorScheme, Integer num, long j) {
        C18P.A1I(migColorScheme, fbUserSession);
        C24750yX.A0G(c2qp, 6);
        this.A06 = migColorScheme;
        this.A01 = fbUserSession;
        this.A00 = j;
        this.A02 = threadKey;
        this.A05 = enumC50882Mq;
        this.A03 = c2qp;
        this.A04 = num;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        boolean zA1W = C18O.A1W(this.A05, EnumC50882Mq.A06);
        String strA08 = AbstractC480029j.A08(c479229a, 2132034684);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C28u c28u = C28u.CENTER;
        C29Y c29y = C29X.A02;
        long jA08 = AbstractC22358AkJ.A08();
        Integer num = C0RG.A0C;
        C29X c29xA00 = C61682qx.A00(null, num, 0, jA08);
        Integer num2 = C0RG.A00;
        C29X c29xA01 = C61692qy.A01(c29xA00, num2, c28u, 1);
        MigColorScheme migColorScheme = this.A06;
        long jA0G = AbstractC165627oS.A0G();
        C29X c29xA0Y = AbstractC165627oS.A0Y(C61692qy.A01(c29xA01, num2, AbstractC50172Iv.A01(EnumC41021qm.A02, migColorScheme, AbstractC22358AkJ.A01(c2h4A0V, jA0G)), 2), num2, new C22409Al9(13, this, zA1W));
        C22409Al9 c22409Al9 = new C22409Al9(14, this, zA1W);
        Integer num3 = C0RG.A1G;
        C29X c29xA012 = C61692qy.A01(c29xA0Y, num3, c22409Al9, 2);
        EnumC45451zD enumC45451zD = EnumC45451zD.A07;
        C29X c29xA0U = AbstractC165637oT.A0U(AbstractC22363AkO.A0K(AbstractC22362AkN.A0U(c29xA012, AbstractC165607oQ.A0s(num3, 0, C18O.A05(enumC45451zD)), 0, C18O.A05(enumC45451zD)), EnumC45451zD.A04, 0), strA08, 0);
        Integer num4 = C0RG.A01;
        C29X c29xA013 = C61692qy.A01(c29xA0U, num4, "android.widget.Button", 0);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        EnumC34131dQ enumC34131dQ = zA1W ? EnumC34131dQ.A1Y : EnumC34131dQ.A5b;
        EnumC45771zl enumC45771zl = EnumC45771zl.SIZE_32;
        C29V c29v = C29V.A0G;
        c2h4A0V2.A00(new C4A4(ImageView.ScaleType.CENTER_INSIDE, enumC34131dQ, enumC45771zl, AbstractC22360AkL.A0U(AbstractC22362AkN.A0O(C61682qx.A00(C61682qx.A00(null, num2, 0, jA0G), num, 0, jA0G), AbstractC22352AkD.A00(enumC45451zD), 0), num, 1), c29v, migColorScheme, num4));
        AbstractC22358AkJ.A1B(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, null, null, EnumC49722Gy.A04, c29v, null, C29T.A0B, migColorScheme, null, strA08, null, null, 1.0f, 12.0f, 1, true, false, true, false, false, false, false), c41681s62, c2h4A0V2, c2h4A0V, c29xA013);
        return C2H5.A03(c41681s6, c2h4A0V);
    }
}
