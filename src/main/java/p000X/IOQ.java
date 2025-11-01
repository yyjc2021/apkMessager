package p000X;

import android.content.Context;
import android.content.Intent;
import android.text.SpannableStringBuilder;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fds.text.FDSText;
import com.facebook.orca.R;

/* loaded from: classes8.dex */
public final class IOQ extends C1H4 {
    public Context A00;
    public Integer A01;

    public static final void A05(IOQ ioq) {
        Intent intent = new Intent();
        Context context = ioq.A00;
        intent.setClassName(context, ECE.A00(144));
        intent.putExtra(ECE.A00(134), ECE.A00(188));
        intent.putExtra(AnonymousClass000.A00(137), FL2.A06);
        AbstractC10200Or.A09(context, intent);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(c41681s6.A0C);
        long jA06 = AbstractC22357AkI.A06();
        C29X c29xA0K = AbstractC165637oT.A0K(null, AbstractC165607oQ.A0s(C0RG.A06, 0, jA06), 0, AbstractC22358AkJ.A08());
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        Integer num = C0RG.A1O;
        C29X c29xA00 = C61682qx.A00(null, num, 0, jA06);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        String strA08 = AbstractC480029j.A08(c2h4A0V2, R.string._name_removed__res_0x7f140039);
        EnumC39850Ivv enumC39850Ivv = EnumC39850Ivv.A0F;
        EnumC41571rt enumC41571rt = EnumC41571rt.A1X;
        I1H i1h = HTO.A00;
        AbstractC165627oS.A1H(new FDSText(enumC41571rt, (HTO) i1h.A0O(), enumC39850Ivv, null, null, strA08), c41681s62, c2h4A0V2, c2h4A0V, c29xA00);
        C29X c29xA0O = AbstractC165637oT.A0O(null, num, 15.0d, 0);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        Integer num2 = this.A01;
        Integer num3 = C0RG.A01;
        c2h4A0V3.A00(new IRE(num2 == num3 ? SY2.AFv : SY2.AFy, EnumC40079Izt.SIZE_20, EnumC40081Izv.FILLED, EnumC41571rt.A1A, null));
        AbstractC22359AkK.A1J(new FDSText(enumC41571rt, (HTO) I1I.A0G(i1h, null, null, null, null, null, null, null, AbstractC22352AkD.A0f(AbstractC165627oS.A0G()), null), EnumC39850Ivv.A0H, null, null, num2 == num3 ? AbstractC480029j.A08(c2h4A0V3, R.string._name_removed__res_0x7f140024) : AbstractC480029j.A08(c2h4A0V3, R.string._name_removed__res_0x7f140020)), c41681s62, c2h4A0V3, c2h4A0V, c29xA0O);
        C29X c29xA0W = AbstractC22360AkL.A0W(C61692qy.A01(AbstractC165637oT.A0N(C61682qx.A00(null, C0RG.A04, 0, AbstractC165627oS.A0D()), AbstractC165607oQ.A0t(C0RG.A0u, true, 2), num3, true, 2), num3, "android.widget.Button", 0), new C43772Kku(23, this, fbUserSessionA0G), 0);
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s62);
        C22580Anz c22580Anz = new C22580Anz(this, fbUserSessionA0G, 1);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        Integer num4 = this.A01;
        int i = R.string._name_removed__res_0x7f14001f;
        if (num4 == num3) {
            i = R.string._name_removed__res_0x7f140022;
        }
        spannableStringBuilder.append((CharSequence) AbstractC480029j.A08(c2h4A0V4, i));
        spannableStringBuilder.append(' ');
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) AbstractC480029j.A08(c2h4A0V4, R.string._name_removed__res_0x7f140023));
        spannableStringBuilder.setSpan(c22580Anz, length, spannableStringBuilder.length(), 33);
        AbstractC165627oS.A1H(new FDSText(EnumC41571rt.A20, (HTO) I1I.A07(i1h, AbstractC22352AkD.A0f(AbstractC22357AkI.A05())), EnumC39850Ivv.A06, null, null, spannableStringBuilder), c41681s62, c2h4A0V4, c2h4A0V, c29xA0W);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0K);
    }
}
