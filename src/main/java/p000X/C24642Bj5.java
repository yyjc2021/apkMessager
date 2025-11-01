package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Bj5, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24642Bj5 extends C1H4 {
    public FbUserSession A00;
    public CV9 A01;
    public MigColorScheme A02;
    public Function0 A03;
    public Function1 A04;
    public boolean A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        List listA07;
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C93994ad c93994adA05 = C93974ab.A05(c41681s6);
        FbUserSession fbUserSession = this.A00;
        c93994adA05.A2P(fbUserSession);
        c93994adA05.A2T(C28260DSg.A00(this, 54));
        MigColorScheme migColorScheme = this.A02;
        c93994adA05.A2R(migColorScheme);
        c93994adA05.A2S(EnumC34121dP.A06);
        c93994adA05.A0T();
        C93974ab c93974ab = c93994adA05.A01;
        c93974ab.A0C = false;
        c93994adA05.A2W(false);
        c93974ab.A0F = true;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C50202Iy c50202Iy = C50202Iy.A01;
        C24750yX.A0C(c50202Iy);
        C41681s6 c41681s62 = c2h4A0V.A00;
        Context contextA00 = C41681s6.A00(c41681s62);
        C24750yX.A0G(fbUserSession, 0);
        Drawable drawableA04 = c50202Iy.A04(contextA00, fbUserSession, C2J0.A0B);
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(AbstractC22362AkN.A0e(C61682qx.A00(null, C0RG.A00, 0, AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f190014)), c2h4A0V, C01882._name_removed__res_0x7f190014, 0), C0RG.A0B, 0, AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f190004));
        C49312Fh c49312FhA0g = AbstractC165607oQ.A0g(drawableA04, c41681s62, 0);
        AbstractC22357AkI.A19(scaleType, c29xA00, c49312FhA0g);
        AbstractC165607oQ.A1Q(c2h4A0V, c49312FhA0g);
        C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s62, migColorScheme, 0);
        AbstractC165607oQ.A1S(c2heA0n, c2h4A0V, 2132034529);
        c2heA0n.A2d();
        c2heA0n.A2D(true);
        c2heA0n.A2U();
        AbstractC93744aC.A1H(c2h4A0V, c2heA0n);
        c93994adA05.A2Q(C2H5.A0V(c41681s6, c2h4A0V));
        if (this.A05) {
            int i = AbstractC93944aY.A00;
            C141436jZ c141436jZA0W = AbstractC22363AkO.A0W(c479229a, 2132022741);
            AbstractC22353AkE.A1E(EnumC34131dQ.A2l, AbstractC22355AkG.A0F(), c141436jZA0W);
            c141436jZA0W.A00(migColorScheme);
            listA07 = C24750yX.A07(DSI.A00(c141436jZA0W, this, 98));
        } else {
            listA07 = C17700kr.A00;
        }
        c93994adA05.A2V(listA07);
        return c93994adA05.A2N();
    }
}
