package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.text.Layout;
import android.text.TextUtils;
import android.text.format.Formatter;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.BdJ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24284BdJ extends C1H4 {
    public FbUserSession A00;
    public CXp A01;
    public MigColorScheme A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) throws Resources.NotFoundException {
        String strA0k;
        C24750yX.A0G(c479229a, 0);
        CXp cXp = this.A01;
        List<AbstractC26205CYm> listA0f = AbstractC22364AkP.A0f(((CVj) C273418w.A0D(cXp.A0C)).A02, c479229a);
        AbstractC41083Jbs.A00(((CVj) C273418w.A0D(cXp.A0C)).A01, c479229a);
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A08, 0, AbstractC480029j.A01(c479229a));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        long jA05 = AbstractC480029j.A05(c2h4A0V, 2132344901);
        Integer num = C0RG.A0C;
        C29X c29xA002 = C61682qx.A00(null, num, 0, jA05);
        long jA02 = AbstractC480029j.A02(c2h4A0V);
        Integer num2 = C0RG.A0B;
        C29X c29xA003 = C61682qx.A00(c29xA002, num2, 0, jA02);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        Context context = c2h4A0V2.A00.A0C;
        CXp cXp2 = this.A01;
        CVj cVj = (CVj) C273418w.A0D(cXp2.A0C);
        CLK clk = CLK.A03;
        List listA07 = C24750yX.A07(clk);
        Iterator itA10 = AbstractC22353AkE.A10(cVj.A02.getValue());
        long j = 0;
        while (itA10.hasNext()) {
            AbstractC26205CYm abstractC26205CYm = (AbstractC26205CYm) itA10.next();
            if (!listA07.contains(abstractC26205CYm.A01())) {
                j += abstractC26205CYm.A00;
            }
        }
        String fileSize = Formatter.formatFileSize(context, j);
        Iterator itA102 = AbstractC22353AkE.A10(((CVj) C273418w.A0D(cXp2.A0C)).A02.getValue());
        long j2 = 0;
        while (itA102.hasNext()) {
            j2 += ((AbstractC26205CYm) itA102.next()).A00;
        }
        String strA0t = AbstractC22356AkH.A0t(c2h4A0V2, fileSize, Formatter.formatShortFileSize(context, j2), 2132033559);
        C29T c29t = C29T.A0D;
        C29V c29v = C29V.A09;
        MigColorScheme migColorScheme = this.A02;
        C28u c28u = C28u.FLEX_START;
        Integer num3 = C0RG.A00;
        C29X c29xA01 = C61692qy.A01(null, num3, c28u, 1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c2h4A0V2.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA01, null, enumC49722Gy, c29v, null, c29t, migColorScheme, null, strA0t, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
        c2h4A0V.A00(C2H5.A0b(c41681s62, c2h4A0V2, c29xA003));
        C29X c29xA0N = AbstractC22361AkM.A0N(null, c2h4A0V, num, 2132344901, 0);
        long jA00 = AbstractC480029j.A00(c2h4A0V);
        Integer num4 = C0RG.A0D;
        C29X c29xA004 = C61682qx.A00(c29xA0N, num4, 0, jA00);
        C1287564u c1287564uA0K = AbstractC22356AkH.A0K(c41681s62, 0);
        c1287564uA0K.A02(6.0f);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.ALL;
        c1287564uA0K.A07(anonymousClass277, 3.0f);
        c1287564uA0K.A08(anonymousClass277, this.A02.BHB());
        C1287664v c1287664vA01 = c1287564uA0K.A01();
        Integer num5 = C0RG.A01;
        C29X c29xA012 = C61692qy.A01(c29xA004, num5, c1287664vA01, 1);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        for (AbstractC26205CYm abstractC26205CYm2 : listA0f) {
            long j3 = abstractC26205CYm2.A00;
            if (j3 != 0) {
                float f = j3;
                Iterator itA103 = AbstractC22353AkE.A10(((CVj) C273418w.A0D(this.A01.A0C)).A02.getValue());
                long j4 = 0;
                while (itA103.hasNext()) {
                    j4 += ((AbstractC26205CYm) itA103.next()).A00;
                }
                float f2 = (f / j4) * 100.0f;
                if (f2 < 1.0f) {
                    f2 = 1.0f;
                }
                C41681s6 c41681s63 = c2h4A0V3.A00;
                AbstractC22355AkG.A1K(c41681s63, c2h4A0V3, AbstractC22361AkM.A0N(AbstractC165637oT.A0Q(C61672qw.A00(null, num3, f2, 0), num3, abstractC26205CYm2.A00(C41681s6.A00(c41681s63)), 2), c2h4A0V3, num2, C01882._name_removed__res_0x7f19002f, 0));
            }
        }
        AbstractC22353AkE.A1J(c41681s62, c2h4A0V3, c2h4A0V, c29xA012);
        C29X c29xA005 = C61682qx.A00(null, C0RG.A09, 0, AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f190008));
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s62);
        for (AbstractC26205CYm abstractC26205CYm3 : listA0f) {
            if (abstractC26205CYm3.A01() != clk) {
                C41681s6 c41681s64 = c2h4A0V4.A00;
                Context contextA00 = C41681s6.A00(c41681s64);
                int iA00 = abstractC26205CYm3.A00(contextA00);
                if (abstractC26205CYm3 instanceof C7D) {
                    C7D c7d = (C7D) abstractC26205CYm3;
                    strA0k = AbstractC22359AkK.A11(contextA00.getResources(), Formatter.formatFileSize(contextA00, ((AbstractC26205CYm) c7d).A00), c7d.A03.valueResId);
                } else if (abstractC26205CYm3 instanceof C7F) {
                    C7F c7f = (C7F) abstractC26205CYm3;
                    strA0k = AbstractC165617oR.A0t(contextA00.getResources(), AbstractC22360AkL.A0q(contextA00), Formatter.formatFileSize(contextA00, ((AbstractC26205CYm) c7f).A00), c7f.A02.valueResId);
                    C24750yX.A0C(strA0k);
                } else {
                    strA0k = AbstractC93744aC.A0k(contextA00.getResources(), abstractC26205CYm3.A01().valueResId);
                }
                C29X c29xA006 = C61682qx.A00(C61682qx.A00(null, num2, 0, AbstractC480029j.A04(c2h4A0V4)), num4, 0, AbstractC480029j.A05(c2h4A0V4, C01882._name_removed__res_0x7f190004));
                C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s64);
                C78993ln c78993lnA05 = C78983lm.A05(c2h4A0V5.A00);
                c78993lnA05.A2R(iA00);
                c78993lnA05.A2Q(8.0f);
                c78993lnA05.A0t(4.0f);
                c2h4A0V5.A00(c78993lnA05.A2O());
                AbstractC165627oS.A1H(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, C61672qw.A00(null, num5, 1.0f, 1), null, enumC49722Gy, C29V.A0B, null, C29T.A02, this.A02, null, strA0k, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false), c41681s64, c2h4A0V5, c2h4A0V4, c29xA006);
            }
        }
        AbstractC22354AkF.A1J(c41681s62, c2h4A0V4, c2h4A0V, c29xA005);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA00);
    }
}
