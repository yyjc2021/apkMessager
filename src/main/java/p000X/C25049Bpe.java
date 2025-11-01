package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;

/* renamed from: X.Bpe */
/* loaded from: classes6.dex */
public final class C25049Bpe extends C1H4 {
    public FbUserSession A00;
    public C34196GBz A01;
    public MigColorScheme A02;
    public String A03;
    public List A04;
    public boolean A05;
    public boolean A06;

    private final AnonymousClass271 A05(FbUserSession fbUserSession, C23944BRv c23944BRv, InterfaceC881248q interfaceC881248q, int i) {
        C29Y c29y = C29X.A02;
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        long jA05 = C18O.A05(enumC45451zD);
        C29X c29xA0L = AbstractC165637oT.A0L(null, AbstractC165607oQ.A0s(C0RG.A06, 0, jA05), 0, C18O.A05(enumC45451zD));
        C22691Apr c22691Apr = new C22691Apr(i, 15, this);
        Integer num = C0RG.A1G;
        C29X c29xA0T = AbstractC165637oT.A0T(c29xA0L, num, c22691Apr);
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        String str = c23944BRv.A01;
        C29T c29t = C29T.A09;
        C29V c29v = C29V.A09;
        MigColorScheme migColorScheme = this.A02;
        C29W c29w = C29W.A02;
        C29X c29xA01 = C61692qy.A01(null, C0RG.A00, C28u.STRETCH, 1);
        C24059BZg c24059BZgA05 = C25400Bw0.A05(AbstractC22352AkD.A0M(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, c29xA01, c29w, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, str, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false), c2h4A0V));
        c24059BZgA05.A2P(fbUserSession);
        c24059BZgA05.A01.A03 = Boolean.valueOf(c23944BRv.A00);
        c24059BZgA05.A2Q(migColorScheme);
        c24059BZgA05.A2M(true);
        c24059BZgA05.A28("android.widget.RadioButton");
        c24059BZgA05.A2E(true);
        AbstractC49322Fi.A00(c24059BZgA05, AbstractC22362AkN.A0c(null, enumC45451zD, num, 0));
        AbstractC165617oR.A1L(c24059BZgA05, new C22691Apr(i, 16, this));
        c2h4A0V.A00(c24059BZgA05.A2N());
        return C2H5.A0b(c41681s6AgU, c2h4A0V, c29xA0T);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00a2  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        boolean z;
        C1GB c1gbA03;
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.SPACE_BETWEEN;
        C41681s6 c41681s6 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V2.A00;
        C22934Au6 c22934Au6A05 = C22933Au5.A05(c41681s62);
        MigColorScheme migColorScheme = this.A02;
        c22934Au6A05.A2R(migColorScheme);
        C22934Au6.A08(c22934Au6A05, c2h4A0V2, 2132029163);
        c22934Au6A05.A2Q(new ViewOnClickListenerC34509Gah(this, 1));
        c2h4A0V2.A00(c22934Au6A05.A2N());
        String str = this.A03;
        C29T c29t = C29T.A08;
        C29V c29v = C29V.A09;
        C29W c29w = C29W.A02;
        C29Y c29y = C29X.A02;
        C28u c28u = C28u.STRETCH;
        Integer num = C0RG.A00;
        C29X c29xA01 = C61692qy.A01(null, num, c28u, 1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c2h4A0V2.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA01, c29w, enumC49722Gy, c29v, null, c29t, migColorScheme, null, str, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, true, false));
        FbUserSession fbUserSession = this.A00;
        C22934Au6 c22934Au6A052 = C22933Au5.A05(c41681s62);
        c22934Au6A052.A2R(this.A02);
        C22934Au6.A08(c22934Au6A052, c2h4A0V2, 2132029164);
        c22934Au6A052.A2Q(DFH.A01(this, 119));
        if (!this.A05) {
            z = this.A06;
        }
        c22934Au6A052.A2M(z);
        c2h4A0V2.A00(c22934Au6A052.A2N());
        c2h4A0V.A00(C2H5.A0p(c41681s6, c2h4A0V2, enumC49622Gn));
        int i = 0;
        C480129k c480129kA05 = C29h.A05(c41681s6);
        c480129kA05.A2P(fbUserSession);
        MigColorScheme migColorScheme2 = this.A02;
        C24750yX.A0G(migColorScheme2, 0);
        AbstractC22356AkH.A1I(c480129kA05, migColorScheme2);
        c480129kA05.A2Q(DQ6.A00);
        DQA dqa = new DQA(this, 1);
        C29h c29h = c480129kA05.A01;
        c29h.A06 = dqa;
        c29h.A0C = false;
        c29h.A05 = new C35293Gpa(c2h4A0V, this, 1);
        c2h4A0V.A00(c480129kA05.A2N());
        if (this.A04.isEmpty() && this.A06) {
            C29X c29xA0S = AbstractC22362AkN.A0S(C61692qy.A01(null, num, C28u.CENTER, 1), AbstractC165607oQ.A0q(num, 75.0f, 0), 1.0f, 1);
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s6);
            String strA08 = AbstractC480029j.A08(c2h4A0V3, 2132029170);
            C29T c29t2 = C29T.A0C;
            MigColorScheme migColorScheme3 = this.A02;
            Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
            c2h4A0V3.A00(new C2H1(alignment2, truncateAt, interfaceC90634Ku, null, null, null, enumC49722Gy, c29v, null, c29t2, migColorScheme3, null, strA08, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, true, false));
            String strA082 = AbstractC480029j.A08(c2h4A0V3, 2132029169);
            c1gbA03 = AbstractC165607oQ.A0a(new C2H1(alignment2, truncateAt, interfaceC90634Ku, null, AbstractC22363AkO.A0K(null, EnumC45451zD.A04, 0), null, enumC49722Gy, C29V.A0B, null, C29T.A09, migColorScheme3, null, strA082, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false), c41681s6, c2h4A0V3, c29xA0S);
        } else if (this.A06) {
            C22862Asu c22862Asu = new C22862Asu(this, 13);
            long jA04 = AbstractC165617oR.A04();
            C4FK c4fk = C120885mr.A0S;
            AnonymousClass050 anonymousClass050 = c41681s6.A03.A01;
            C77983jn c77983jn = anonymousClass050.A02;
            boolean z2 = anonymousClass050.A0Y;
            AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s6);
            for (Object obj : this.A04) {
                int i2 = i + 1;
                if (i < 0) {
                    AbstractC16250gj.A1L();
                    throw C0RU.createAndThrow();
                }
                AnonymousClass655.A00(A05(fbUserSession, (C23944BRv) obj, anonymousClass655A0Y, i), anonymousClass655A0Y, Integer.valueOf(i), false);
                i = i2;
            }
            c1gbA03 = new C120995n2(c4fk, null, null, c22862Asu, null, null, null, AnonymousClass657.A06(c41681s6, c77983jn, AbstractC165617oR.A02(c2h4A0V, jA04), z2), anonymousClass655A0Y.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false);
        } else {
            C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s6);
            for (Object obj2 : this.A04) {
                int i3 = i + 1;
                if (i < 0) {
                    AbstractC16250gj.A1L();
                    throw C0RU.createAndThrow();
                }
                c2h4A0V4.A00(A05(fbUserSession, (C23944BRv) obj2, c2h4A0V4, i));
                i = i3;
            }
            c1gbA03 = C2H5.A03(c41681s6, c2h4A0V4);
        }
        return AbstractC165617oR.A0H(c1gbA03, c41681s6A0N, c2h4A0V);
    }
}
