package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Bee, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24367Bee extends C1H4 {
    public FbUserSession A00;
    public BTC A01;
    public C26881Cl5 A02;
    public MigColorScheme A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        DRS drsA00;
        String str;
        C27464CvY c27464CvYA0T = AbstractC22361AkM.A0T(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        DBB dbbA00 = c27464CvYA0T.A00(c41681s6, this.A03);
        if (this.A01.A00) {
            int iA04 = AbstractC93754aD.A0O().A04(EnumC34131dQ.A1h);
            int iCsG = this.A03.CsG(EnumC45781zm.A0F);
            Context contextA00 = C41681s6.A00(c41681s6);
            String strA08 = AbstractC480029j.A08(c479229a, 2132022151);
            Drawable drawable = contextA00.getDrawable(iA04);
            C24750yX.A0F(drawable);
            dbbA00.A0F(new C27378Ctr(C158027b5.A00(drawable, strA08, iCsG, iA04), null, null, null, CJ8.REGULAR, AbstractC480029j.A08(c479229a, 2132022152), "", C0RG.A00, null, null, 0L, true, false, false));
            dbbA00.A0B();
        } else {
            Context contextA002 = C41681s6.A00(c41681s6);
            dbbA00.A0D(2132022148);
            BTC btc = this.A01;
            boolean zA1Y = C18O.A1Y(btc.A02, false);
            String strA082 = AbstractC480029j.A08(c479229a, 2132022150);
            C22430AlU c22430AlU = new C22430AlU(11, this, zA1Y);
            if (this.A01.A01) {
                c22430AlU = null;
            }
            boolean z = !btc.A01;
            UBW ubwA00 = UBW.A01;
            if (c22430AlU != null) {
                ubwA00 = DRS.A00(c22430AlU, 93);
            }
            C5BJ c5bjA01 = D12.A01(dbbA00.A02, "setting_component_key", "", zA1Y, z);
            CJ8 cj8 = CJ8.REGULAR;
            Integer num = C0RG.A00;
            InterfaceC163557ke interfaceC163557keA09 = dbbA00.A09(new C27378Ctr(null, null, ubwA00, c5bjA01, cj8, strA082, "", num, "android.widget.Switch", null, 0L, z, true, zA1Y));
            ImmutableList.Builder builder = dbbA00.A03;
            builder.add((Object) interfaceC163557keA09);
            SpannableString spannableStringA00 = D0T.A00(contextA002, new C22580Anz(this, C29690Dwj.A01(this, 39), 14), c479229a, 2132022182, 2132022179);
            int i = D9Y.A00;
            int iA03 = AbstractC22355AkG.A03(spannableStringA00, 0);
            MigColorScheme migColorScheme = this.A03;
            C24750yX.A0G(migColorScheme, 0);
            builder.add((Object) D9Y.A01(migColorScheme, spannableStringA00, iA03, i, iA03));
            String strA083 = AbstractC480029j.A08(c479229a, 2132022189);
            C29690Dwj c29690DwjA01 = C29690Dwj.A01(this, 40);
            if (this.A01.A01) {
                str = null;
                drsA00 = null;
            } else {
                drsA00 = DRS.A00(c29690DwjA01, 92);
                str = "android.widget.Button";
            }
            dbbA00.A0F(new C27378Ctr(null, null, drsA00, null, cj8, strA083, "", num, str, null, 0L, true, false, false));
        }
        return dbbA00.A0A();
    }
}
