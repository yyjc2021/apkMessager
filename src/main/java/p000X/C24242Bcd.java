package p000X;

import android.text.Layout;
import android.text.SpannableString;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.magicwords.model.MagicWord;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.Bcd, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24242Bcd extends C1H4 {
    public FbUserSession A00;
    public C26917Clg A01;
    public MigColorScheme A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C272118f.A01(67916);
        C41681s6 c41681s6 = c479229a.A06;
        C22826AsK c22826AsKA05 = C22827AsL.A05(c41681s6);
        c22826AsKA05.A0Y(1.0f);
        c22826AsKA05.A2S(true);
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.CENTER;
        C29Y c29y = C29X.A02;
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(27.0d);
        long jA06 = AbstractC22359AkK.A06();
        Integer num = C0RG.A06;
        C29X c29xA00 = C61672qw.A00(AbstractC165637oT.A0L(null, AbstractC165607oQ.A0s(num, 0, jDoubleToRawLongBits), 0, jA06), C0RG.A01, 1.0f, 1);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132025039);
        C29T c29t = C29T.A08;
        C29V c29v = C29V.A09;
        MigColorScheme migColorScheme = this.A02;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        C29X c29xA0L = AbstractC22363AkO.A0L(null, EnumC45451zD.A04, 0);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c2h4A0V.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA0L, null, enumC49722Gy, c29v, null, c29t, migColorScheme, null, strA08, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
        SpannableString spannableStringA00 = AbstractC26435CdQ.A00(AbstractC480329m.A00(c2h4A0V), migColorScheme, 2132025038);
        c2h4A0V.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, null, enumC49722Gy, C29V.A0B, null, C29T.A09, migColorScheme, null, spannableStringA00, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
        C26917Clg c26917Clg = this.A01;
        C27758D2t c27758D2t = (C27758D2t) C272118f.A01(82126);
        EnumC25949CKv enumC25949CKv = EnumC25949CKv.WRAP;
        long jA05 = C18O.A05(EnumC45451zD.A06);
        C29X c29xA0W = AbstractC22362AkN.A0W(null, AbstractC165607oQ.A0s(num, 0, jA05), 0, Double.doubleToRawLongBits(28.0d));
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        Iterator it = c27758D2t.A01.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(it);
            C22765ArH c22765ArHA05 = C22766ArI.A05(c2h4A0V2.A00);
            c22765ArHA05.A2T(AbstractC10760Rg.A0k(((MagicWord) entryA13.getValue()).A02, "  ", ((MagicWord) entryA13.getValue()).A03));
            c22765ArHA05.A2R(migColorScheme);
            AbstractC165617oR.A1J(c22765ArHA05, EnumC45451zD.A07, AnonymousClass277.ALL);
            c22765ArHA05.A29(((MagicWord) entryA13.getValue()).A03);
            c2h4A0V2.A00(C22765ArH.A06(DFI.A01(c26917Clg, entryA13, 37), c22765ArHA05));
        }
        c22826AsKA05.A2R(AbstractC165607oQ.A0a(C2H5.A0g(c41681s62, c2h4A0V2, c29xA0W, null, null, null, enumC49622Gn, enumC25949CKv, false), c41681s6, c2h4A0V, c29xA00));
        return c22826AsKA05.A2N();
    }
}
