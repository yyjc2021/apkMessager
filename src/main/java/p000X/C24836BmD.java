package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.BmD */
/* loaded from: classes6.dex */
public final class C24836BmD extends C1H4 {
    public C0X0 A00;
    public EnumC26007CNh A01;
    public FbUserSession A02;
    public C41681s6 A03;
    public ThreadKey A04;
    public C6BA A05;
    public MigColorScheme A06;
    public C168337u4 A07;
    public Integer A08;
    public Integer A09;
    public List A0A;
    public Function1 A0B;
    public boolean A0C;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c1gbA0P;
        C24750yX.A0G(c479229a, 0);
        C1075453g c1075453gA00 = C5EN.A00(c479229a, C29381Dri.A00);
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A01;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 100.0f, 0));
        Integer num2 = C0RG.A00;
        C29X c29xA00 = C61672qw.A00(c29xA0d, num2, 100.0f, 0);
        Integer num3 = this.A08;
        if (num3 != null) {
            new C480229l(num3.intValue());
            C24750yX.A0G(num2, 1);
        }
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (this.A0C) {
            C29T c29t = C29T.A0D;
            C29V c29v = C29V.A09;
            MigColorScheme migColorScheme = this.A06;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
            String strA0C = c2h4A0V.A00.A0E.A0C(2132030549);
            c2h4A0V.A00(new C2H1(alignment, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, AbstractC22363AkO.A0M(null, EnumC45451zD.A04, 0), null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, strA0C, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
        }
        int iIntValue = this.A09.intValue();
        if (iIntValue == 0) {
            c1gbA0P = AbstractC22352AkD.A0P();
        } else if (iIntValue == 1) {
            C29X c29xA0O = AbstractC22361AkM.A0O(null, num, 1);
            c1gbA0P = AbstractC165607oQ.A0a(new C24936Bnp(null, EnumC45781zm.A02, this.A06, null), c41681s6, AbstractC165627oS.A0V(c41681s6), c29xA0O);
        } else {
            if (iIntValue != 2) {
                throw C18N.A16();
            }
            List list = this.A0A;
            if (list.isEmpty()) {
                D9f d9fA0T = AbstractC22359AkK.A0T();
                MigColorScheme migColorScheme2 = this.A06;
                int iA03 = d9fA0T.A03(COA.A11, migColorScheme2);
                C29X c29xA0O2 = AbstractC22361AkM.A0O(null, num, 1);
                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
                C41681s6 c41681s6A0M = AbstractC22352AkD.A0M(new C24935Bno(AbstractC165637oT.A0J(null, 200.0d, 0), 1.5f, iA03, 0), c2h4A0V2);
                C2HE c2heA05 = C2H9.A05(c41681s6A0M, 0);
                c2heA05.A2h(2132030548);
                c2heA05.A2p(migColorScheme2);
                c2heA05.A2U();
                c2heA05.A2d();
                AbstractC165617oR.A1B(c2heA05, EnumC45451zD.A05);
                C2HE c2heA0e = AbstractC22360AkL.A0e(c41681s6A0M, c2h4A0V2, c2heA05, 0);
                c2heA0e.A2h(2132030547);
                c2heA0e.A2p(migColorScheme2);
                AbstractC22357AkI.A1N(c2heA0e);
                c2heA0e.A10(60.0f);
                AbstractC93744aC.A1H(c2h4A0V2, c2heA0e);
                c1gbA0P = C2H5.A0B(c41681s6, c2h4A0V2, c29xA0O2);
            } else {
                C0CN c0cn = new C0CN();
                Object objA0u = AbstractC22354AkF.A0u();
                Object objA0m = AbstractC22356AkH.A0m(c41681s6, 68519);
                long jA04 = AbstractC165617oR.A04();
                C4FK c4fk = C120885mr.A0S;
                AnonymousClass050 anonymousClass050 = c41681s6.A03.A01;
                C77983jn c77983jn = anonymousClass050.A02;
                boolean z = anonymousClass050.A0Y;
                AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s6);
                AnonymousClass655.A02(anonymousClass655A0Y, list, E0Q.A00, new E4C(3, objA0u, this, c0cn, c1075453gA00, objA0m));
                c1gbA0P = new C120995n2(c4fk, null, null, null, null, null, null, AnonymousClass657.A06(c41681s6, c77983jn, AbstractC165617oR.A02(c479229a, jA04), z), anonymousClass655A0Y.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false);
            }
        }
        return AbstractC165607oQ.A0Y(c1gbA0P, c41681s6, c2h4A0V, c29xA00);
    }
}
