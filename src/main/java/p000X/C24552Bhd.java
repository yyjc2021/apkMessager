package p000X;

import android.text.Layout;
import android.text.TextUtils;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Bhd, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24552Bhd extends C1H4 {
    public FbUserSession A00;
    public C27026Cnc A01;
    public MigColorScheme A02;
    public Function0 A03;
    public boolean A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        int iBHB = this.A02.BHB();
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, AbstractC165607oQ.A0f(iBHB), 2));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        c2h4A0V.A00(new C25126Bqt(null, this.A02, EnumC93924aW.A02, EnumC34121dP.A02, C28260DSg.A00(this, 61), null, null, null, zA1b ? 1 : 0, zA1b, zA1b, zA1b, true));
        MigColorScheme migColorScheme = this.A02;
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132032536);
        C29T c29t = C29T.A07;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        C29V c29v = C29V.A09;
        C28u c28u = C28u.FLEX_START;
        C29X c29xA01 = C61692qy.A01(null, num, c28u, 1);
        long jA06 = AbstractC165617oR.A06();
        Integer num2 = C0RG.A1G;
        C29X c29xA00 = C61682qx.A00(c29xA01, num2, zA1b ? 1 : 0, jA06);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c2h4A0V.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA00, null, enumC49722Gy, c29v, null, c29t, migColorScheme, null, strA08, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, true, zA1b));
        MigColorScheme migColorScheme2 = this.A02;
        String strA082 = AbstractC480029j.A08(c2h4A0V, 2132032542);
        C29T c29t2 = C29T.A0C;
        C41681s6 c41681s6A0M = AbstractC22352AkD.A0M(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, AbstractC22362AkN.A0W(C61692qy.A01(null, num, c28u, 1), AbstractC165607oQ.A0s(num2, zA1b ? 1 : 0, jA06), zA1b ? 1 : 0, AbstractC22358AkJ.A08()), null, enumC49722Gy, C29V.A0B, null, c29t2, migColorScheme2, null, strA082, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b), c2h4A0V);
        C113425Ts c113425TsA05 = C113415Tr.A05(c41681s6A0M);
        c113425TsA05.A2S(AbstractC480029j.A08(c2h4A0V, 2132032540));
        c113425TsA05.A11(16.0f);
        c113425TsA05.A0y(36.0f);
        c113425TsA05.A2D(true);
        c113425TsA05.A2R(this.A02);
        C113415Tr c113415TrA2N = c113425TsA05.A2N();
        C24750yX.A0C(c113415TrA2N);
        c2h4A0V.A00(c113415TrA2N);
        List<C0MK> listA1H = AbstractC16250gj.A1H(new C0MK(AbstractC480029j.A08(c2h4A0V, 2132032538), EnumC34131dQ.A1h, "https://www.facebook.com/help/messenger-app/833709093422928/?helpref=uf_share?ref=uf_share"), new C0MK(AbstractC480029j.A08(c2h4A0V, 2132032541), EnumC34131dQ.A5e, this.A04 ? "https://takeitdown.ncmec.org/" : "https://stopncii.org/"), new C0MK(AbstractC480029j.A08(c2h4A0V, 2132032537), EnumC34131dQ.A50, "https://about.meta.com/actions/safety/crisis-support-resources"), new C0MK(AbstractC480029j.A08(c2h4A0V, 2132032539), EnumC34131dQ.A4V, "https://about.meta.com/actions/safety/topics/safety-basics/tools/stay-safe"));
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6A0M);
        for (C0MK c0mk : listA1H) {
            String str = (String) c0mk.first;
            EnumC34131dQ enumC34131dQ = (EnumC34131dQ) c0mk.second;
            String str2 = (String) c0mk.third;
            Integer num3 = C0RG.A01;
            C29X c29xA012 = C61692qy.A01(AbstractC22362AkN.A0N(AbstractC22362AkN.A0I(C61692qy.A01(C61692qy.A01(null, num3, "android.widget.Button", zA1b ? 1 : 0), C0RG.A0C, "Link", zA1b ? 1 : 0), 12.0d, zA1b ? 1 : 0), 10.0d, zA1b ? 1 : 0), num2, new HK8(c2h4A0V2, this, str2, 20), 2);
            C41681s6 c41681s62 = c2h4A0V2.A00;
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
            MigColorScheme migColorScheme3 = this.A02;
            c2h4A0V3.A00(new C4A4(ImageView.ScaleType.CENTER_INSIDE, enumC34131dQ, EnumC45771zl.SIZE_32, null, EnumC45781zm.A0J, migColorScheme3, num3));
            AbstractC22359AkK.A1J(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, C61682qx.A00(C61692qy.A01(null, num, c28u, 1), num2, zA1b ? 1 : 0, jA06), null, enumC49722Gy, c29v, null, c29t2, migColorScheme3, null, str, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b), c41681s62, c2h4A0V3, c2h4A0V2, c29xA012);
        }
        AbstractC22353AkE.A1I(c41681s6A0M, c2h4A0V2, c2h4A0V);
        C29X c29xA0I = AbstractC165637oT.A0I(AbstractC22361AkM.A0L(AbstractC22362AkN.A0Q(null, 10.0d, zA1b ? 1 : 0), 1), 0.0d, 1);
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s6A0M);
        AbstractC165627oS.A1I(new C25080Bq9(AbstractC22359AkK.A0L(this, 12), null, EnumC112645Ps.A03, EnumC94054aj.A02, this.A02, AbstractC480029j.A08(c2h4A0V4, 2132032535), "button that exits the safety tips resources screen", true), c41681s6A0M, c2h4A0V4, c2h4A0V, c29xA0I);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0d);
    }
}
