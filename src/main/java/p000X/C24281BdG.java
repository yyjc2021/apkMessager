package p000X;

import android.net.Uri;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.rollcall.presentation.viewer.model.ContributionReactionsViewState;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.BdG */
/* loaded from: classes6.dex */
public final class C24281BdG extends C1H4 {
    public FbUserSession A00;
    public BQU A01;
    public MigColorScheme A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        FbUserSession fbUserSession = this.A00;
        List<C23902BQf> list = this.A01.A07;
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        for (C23902BQf c23902BQf : list) {
            String str = c23902BQf.A0D;
            Uri uri = c23902BQf.A05;
            if (uri == null) {
                uri = c23902BQf.A04;
            }
            int i = c23902BQf.A01;
            int i2 = c23902BQf.A00;
            Integer numA0t = AbstractC22354AkF.A0t(c23902BQf.A0J ? 1 : 0);
            long j = c23902BQf.A03;
            ContributionReactionsViewState contributionReactionsViewState = c23902BQf.A07;
            long j2 = c23902BQf.A02;
            C18P.A1I(fbUserSession, str);
            C24750yX.A0G(numA0t, 6);
            BQT bqt = new BQT();
            bqt.A05 = fbUserSession;
            bqt.A08 = str;
            bqt.A04 = uri;
            bqt.A01 = i;
            bqt.A00 = i2;
            bqt.A07 = numA0t;
            bqt.A03 = j;
            bqt.A06 = contributionReactionsViewState;
            bqt.A02 = j2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA1R.add(bqt);
        }
        BQ4 bq4 = new BQ4();
        bq4.A02 = 16;
        bq4.A03 = 8;
        bq4.A00 = 0.75f;
        bq4.A01 = 18;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        BTS bts = new BTS(35, 42, bq4, arrayListA1R);
        BQ4 bq42 = (BQ4) bts.A01;
        C2JG c2jgA0T = AbstractC22352AkD.A0T(c479229a, C22605AoO.A01(bts, 24));
        long jA05 = AbstractC22352AkD.A05(bq42.A02);
        C29X c29xA0L = AbstractC165637oT.A0L(null, AbstractC165607oQ.A0s(C0RG.A06, 0, jA05), 0, AbstractC22352AkD.A05(bq42.A03));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132034599);
        C29T c29t = C29T.A02;
        C29V c29v = C29V.A09;
        MigColorScheme migColorScheme = this.A02;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        Integer num = C0RG.A00;
        C29X c29xA00 = C61672qw.A00(null, num, 100.0f, 0);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        C2H1 c2h1 = new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA00, null, enumC49722Gy, c29v, null, c29t, migColorScheme, null, strA08, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false);
        CharSequence charSequence = (CharSequence) c2jgA0T.A00();
        C2H1 c2h12 = new C2H1(alignment, truncateAt, interfaceC90634Ku, null, C61672qw.A00(null, num, 100.0f, 0), null, enumC49722Gy, c29v, null, C29T.A08, migColorScheme, null, charSequence, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false);
        C29X c29xA002 = C61672qw.A00(null, num, 100.0f, 0);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(90.0d);
        Integer num2 = C0RG.A0C;
        C29X c29xA003 = C61682qx.A00(c29xA002, num2, 0, jDoubleToRawLongBits);
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.FLEX_START;
        C41681s6 c41681s62 = c2h4A0V.A00;
        c2h4A0V.A00(AbstractC22354AkF.A0Z(c2h12, c41681s62, AbstractC22360AkL.A0O(c2h1, c41681s62), c29xA003, enumC49622Gn));
        C23206Ayy c23206Ayy = new C23206Ayy(c2jgA0T, bts, 1);
        C29X c29xA0O = AbstractC165637oT.A0O(null, num2, 405.0d, 0);
        long jA04 = AbstractC165617oR.A04();
        EnumC44251wz enumC44251wz = EnumC44251wz.A04;
        C4FK c4fk = C120885mr.A0S;
        AnonymousClass050 anonymousClass050 = c41681s62.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z = anonymousClass050.A0Y;
        AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s62);
        AnonymousClass655.A02(anonymousClass655A0Y, AbstractC12100Xa.A11((Iterable) bts.A00), E1S.A00, new C22449Alp(15, bq42, this));
        return AbstractC165607oQ.A0Z(new C120995n2(c4fk, null, null, c23206Ayy, null, c29xA0O, null, AnonymousClass657.A09(c41681s62, c77983jn, enumC44251wz, 1, -1, AbstractC165617oR.A02(c2h4A0V, jA04), z), anonymousClass655A0Y.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false), c41681s6, c2h4A0V, c29xA0L);
    }
}
