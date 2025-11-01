package p000X;

import android.text.Layout;
import android.text.TextUtils;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.StringLocaleUtil;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Ble, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24801Ble extends C1H4 {
    public FbUserSession A00;
    public C29X A01;
    public C29X A02;
    public MigColorScheme A03;
    public Integer A04;
    public String A05;
    public Function0 A06;
    public Function0 A07;
    public Function0 A08;
    public Function0 A09;
    public boolean A0A;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C33331bj c33331bj = C5NW.A01;
        MigColorScheme migColorScheme = this.A03;
        C5NW c5nwA0j = AbstractC22355AkG.A0j(migColorScheme);
        C29X c29x = this.A01;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C28u c28u = C28u.CENTER;
        C29X c29x2 = this.A02;
        C61692qy c61692qyA0t = AbstractC165607oQ.A0t(C0RG.A1G, C29967E3i.A00(this, 39), 2);
        if (c29x2 == C29X.A02) {
            c29x2 = null;
        }
        C29X c29xA0d = AbstractC165607oQ.A0d(c29x2, c61692qyA0t);
        C29967E3i c29967E3iA00 = C29967E3i.A00(this, 40);
        Integer num = C0RG.A00;
        C29X c29xA0Y = AbstractC165627oS.A0Y(c29xA0d, num, c29967E3iA00);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        String strA00 = StringLocaleUtil.A00(AbstractC480029j.A08(c2h4A0V2, 2132029667), this.A05);
        C29T c29t = C29T.A09;
        AbstractC22359AkK.A1J(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, C61692qy.A01(C61692qy.A01(null, num, c28u, 1), C0RG.A08, "ai_bot_composer_start_text", 2), null, EnumC49722Gy.A04, C29V.A08, null, c29t, migColorScheme, null, strA00, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false), c41681s62, c2h4A0V2, c2h4A0V, c29xA0Y);
        if (this.A0A) {
            Integer num2 = C0RG.A0C;
            C29X c29xA00 = C61672qw.A00(AbstractC22361AkM.A0N(C61672qw.A00(null, num2, 0.0f, 1), c2h4A0V, num, C01882._name_removed__res_0x7f190009, 0), C0RG.A0Y, 1.0f, 1);
            C29X c29xA0T = AbstractC22360AkL.A0T(AbstractC22362AkN.A0H(C61672qw.A00(null, num2, 0.0f, 1), AbstractC22353AkE.A00(), 0), 0, AbstractC480029j.A04(c2h4A0V));
            C25113Bqg c25113Bqg = new C25113Bqg(ImageView.ScaleType.CENTER, this.A00, c29xA00, C29T.A0C, migColorScheme, C29684Dwd.A01(this, 27), C29684Dwd.A01(this, 28), c5nwA0j.CsH(C0RG.A0l), false, true, false);
            Integer num3 = this.A04;
            c2h4A0V.A00(new C24949Bo2(c25113Bqg, c29xA0T, Integer.valueOf(num3 != null ? num3.intValue() : c5nwA0j.CsH(C0RG.A0L)), C01882._name_removed__res_0x7f190002));
        }
        return C2H5.A0Y(c41681s6, c2h4A0V, c29x);
    }
}
