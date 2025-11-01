package p000X;

import android.app.Application;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IM6 extends C1H4 {
    public AnonymousClass473 A00;
    public C41782JnS A01;
    public C37465HrF A02;

    /* JADX WARN: Removed duplicated region for block: B:38:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0349  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        Drawable drawableA09;
        EnumC40032Iyw enumC40032Iyw;
        Application application;
        int i;
        JZ6 jz6;
        String strA0t;
        C03R[] c03rArrA1b;
        String string;
        String str;
        C24750yX.A0G(c479229a, 0);
        C37465HrF c37465HrF = this.A02;
        Integer num = c37465HrF.A08;
        Integer num2 = C0RG.A01;
        if (num == num2) {
            EnumC40032Iyw enumC40032IywA0A = c37465HrF.A0A();
            EnumC39908Iwr enumC39908Iwr = c37465HrF.A07;
            drawableA09 = AbstractC42038JuL.A09(c479229a, enumC40032IywA0A, null, (enumC39908Iwr == EnumC39908Iwr.A08 || enumC39908Iwr == EnumC39908Iwr.A0A || enumC39908Iwr == EnumC39908Iwr.A02 || enumC39908Iwr == EnumC39908Iwr.A09) ? null : AbstractC42038JuL.A0B(c479229a, EnumC40033Iyx.A2u, null));
        } else {
            drawableA09 = null;
        }
        C29Y c29y = C29X.A02;
        long jA0B = AbstractC165627oS.A0B();
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0I, 0, jA0B);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (!C37465HrF.A03(c37465HrF) && !C37465HrF.A05(c37465HrF)) {
            long jA09 = c37465HrF.A09();
            Integer num3 = C0RG.A00;
            C29X c29xA01 = C61692qy.A01(AbstractC36438HSt.A0i(C61682qx.A00(null, num3, 0, jA09), 0, c37465HrF.A08()), num3, C28u.CENTER, 1);
            long jA0G = AbstractC165627oS.A0G();
            Integer num4 = C0RG.A0A;
            C29X c29xA002 = C61682qx.A00(c29xA01, num4, 0, jA0G);
            if (drawableA09 == null) {
                throw AnonymousClass001.A0O();
            }
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_CROP;
            C49312Fh c49312FhA0g = AbstractC165607oQ.A0g(drawableA09, c2h4A0V.A00, 0);
            c49312FhA0g.A2T(scaleType);
            c49312FhA0g.A2P();
            AbstractC49322Fi.A00(c49312FhA0g, c29xA002);
            AbstractC165607oQ.A1Q(c2h4A0V, c49312FhA0g);
            String strA0B = c37465HrF.A0B();
            EnumC40028Iys enumC40028Iys = EnumC40028Iys.A0R;
            EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A2Q;
            long jA0F = AbstractC165627oS.A0F();
            c2h4A0V.A00(new IQY(null, AbstractC22362AkN.A0Y(null, AbstractC165607oQ.A0s(num4, 0, AbstractC22358AkJ.A08()), 0, jA0F), EnumC65342xb.CENTER, null, enumC40033Iyx, enumC40028Iys, new C39688ItG(jA0F, jA0B), strA0B, null, null, null, 0, 0, false));
        }
        if (C37465HrF.A03(c37465HrF)) {
            enumC40032Iyw = EnumC40032Iyw.A1b;
            application = c37465HrF.A00;
            i = 2132026645;
        } else if (C37465HrF.A05(c37465HrF)) {
            enumC40032Iyw = EnumC40032Iyw.A1b;
            application = c37465HrF.A00;
            i = 2132026657;
        } else if (C37465HrF.A04(c37465HrF)) {
            enumC40032Iyw = EnumC40032Iyw.A1b;
            application = c37465HrF.A00;
            i = 2132026654;
        } else {
            enumC40032Iyw = EnumC40032Iyw.A0J;
            application = c37465HrF.A00;
            i = 2132026619;
        }
        String strA0t2 = C18N.A0t(application, i);
        IM5 im5 = new IM5();
        im5.A00 = enumC40032Iyw;
        im5.A01 = strA0t2;
        im5.A02 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(im5);
        Application application2 = c37465HrF.A00;
        String strA0t3 = C18N.A0t(application2, 2132026644);
        String string2 = application2.getString(2132026610);
        C41782JnS c41782JnS = c37465HrF.A03;
        List listA1H = AbstractC16250gj.A1H(C18N.A17(string2, c41782JnS.A07), C18N.A17(application2.getString(2132026607), c41782JnS.A0A), C18N.A17(application2.getString(2132026609), c41782JnS.A06), C18N.A17(application2.getString(2132026606), c41782JnS.A05));
        if (C37465HrF.A07(c37465HrF)) {
            C24750yX.A0G(c37465HrF.A02, 0);
            if (AbstractC33121bL.A0O()) {
                Application application3 = c37465HrF.A00;
                strA0t = C18N.A0t(application3, 2132026617);
                String string3 = application3.getString(2132026613);
                C41782JnS c41782JnS2 = c37465HrF.A03;
                c03rArrA1b = AbstractC22356AkH.A1b(application3.getString(2132026605), c41782JnS2.A00, C18N.A17(string3, c41782JnS2.A08));
            } else {
                C37465HrF.A02(c37465HrF);
                if (C37465HrF.A07(c37465HrF)) {
                    C24750yX.A0G(c37465HrF.A02, 0);
                    if (AbstractC33121bL.A0M()) {
                        Application application4 = c37465HrF.A00;
                        strA0t = C18N.A0t(application4, 2132026611);
                        c03rArrA1b = new C03R[3];
                        String string4 = application4.getString(2132026613);
                        C41782JnS c41782JnS3 = c37465HrF.A03;
                        AbstractC36436HSr.A1V(string4, c41782JnS3.A02, c03rArrA1b, 0);
                        AbstractC36436HSr.A1V(application4.getString(2132026605), c41782JnS3.A00, c03rArrA1b, 1);
                        string = application4.getString(2132026608);
                        str = c41782JnS3.A05;
                    } else {
                        C37465HrF.A02(c37465HrF);
                        if (C37465HrF.A07(c37465HrF)) {
                            C24750yX.A0G(c37465HrF.A02, 0);
                            if (AbstractC33121bL.A0N()) {
                                Application application5 = c37465HrF.A00;
                                strA0t = C18N.A0t(application5, 2132026612);
                                c03rArrA1b = new C03R[3];
                                String string5 = application5.getString(2132026613);
                                C41782JnS c41782JnS4 = c37465HrF.A03;
                                AbstractC36436HSr.A1V(string5, c41782JnS4.A03, c03rArrA1b, 0);
                                AbstractC36436HSr.A1V(application5.getString(2132026605), c41782JnS4.A00, c03rArrA1b, 1);
                                string = application5.getString(2132026608);
                                str = c41782JnS4.A06;
                            }
                        }
                        C37465HrF.A02(c37465HrF);
                        Application application6 = c37465HrF.A00;
                        jz6 = new JZ6(null, C18N.A0t(application6, 2132026642), C24750yX.A07(C18N.A17(application6.getString(2132026616), c37465HrF.A03.A04)));
                    }
                    AbstractC36436HSr.A1V(string, str, c03rArrA1b, 2);
                }
            }
            jz6 = new JZ6(null, strA0t, AbstractC16250gj.A1H(c03rArrA1b));
        }
        if (!C37465HrF.A07(c37465HrF)) {
            C37465HrF.A02(c37465HrF);
            if (!C37465HrF.A05(c37465HrF)) {
                long jA0F2 = AbstractC165627oS.A0F();
                C29X c29xA012 = C61692qy.A01(AbstractC22362AkN.A0X(null, AbstractC22353AkE.A0n(0, AbstractC22363AkO.A03()), 0, jA0F2), C0RG.A00, C28u.CENTER, 1);
                C41681s6 c41681s62 = c2h4A0V.A00;
                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
                ArrayList arrayListA1S = AnonymousClass177.A1S(listA1H);
                Iterator it = listA1H.iterator();
                while (it.hasNext()) {
                    C03R c03rA12 = AbstractC22353AkE.A12(it);
                    arrayListA1S.add(JGP.A00(c2h4A0V2, new HK9(AbstractC480329m.A00(c2h4A0V2), this, C43984Kob.A00(c03rA12, 47), (String) c03rA12.second, 23)));
                }
                CharSequence charSequenceA0C = AbstractC36441HSw.A0C(strA0t3, arrayListA1S);
                if (charSequenceA0C == null) {
                    charSequenceA0C = jz6.A01;
                }
                AbstractC165627oS.A1I(new IQY(null, null, EnumC65342xb.CENTER, null, EnumC40033Iyx.A2w, EnumC40028Iys.A0E, C39688ItG.A00(jA0F2), charSequenceA0C, null, null, null, 0, 0, false), c41681s62, c2h4A0V2, c2h4A0V, c29xA012);
            }
        }
        if (!C37465HrF.A05(c37465HrF)) {
            C29X c29xA013 = C61692qy.A01(AbstractC22362AkN.A0Z(null, AbstractC22353AkE.A0n(0, AbstractC22363AkO.A03()), 0, AbstractC165617oR.A06()), C0RG.A00, C28u.CENTER, 1);
            C41681s6 c41681s63 = c2h4A0V.A00;
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
            List list = jz6.A02;
            if (list != null) {
                String str2 = jz6.A01;
                ArrayList arrayListA1R = AnonymousClass177.A1R(list);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    C03R c03rA122 = AbstractC22353AkE.A12(it2);
                    arrayListA1R.add(JGP.A00(c2h4A0V3, new HK9(AbstractC480329m.A00(c2h4A0V3), this, C43984Kob.A00(c03rA122, 48), (String) c03rA122.second, 23)));
                }
                CharSequence charSequenceA0C2 = AbstractC36441HSw.A0C(str2, arrayListA1R);
                if (charSequenceA0C2 == null) {
                    charSequenceA0C2 = jz6.A01;
                }
                AbstractC165627oS.A1I(new IQY(null, null, EnumC65342xb.CENTER, null, EnumC40033Iyx.A2w, EnumC40028Iys.A0E, C39688ItG.A00(AbstractC165627oS.A0F()), charSequenceA0C2, null, null, null, 0, 0, false), c41681s63, c2h4A0V3, c2h4A0V, c29xA013);
            }
        }
        long jA06 = AbstractC165617oR.A06();
        C29X c29xA003 = new C29X(null, null).A00(AbstractC22362AkN.A0Z(null, AbstractC22353AkE.A0n(0, jA06), 0, jA06));
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132026620);
        Integer num5 = C0RG.A0Y;
        C43765Kkn c43765KknA03 = C43765Kkn.A03(this, 41);
        Integer numA0n = AbstractC36436HSr.A0n();
        return AbstractC165607oQ.A0Y(new C38563IQe(c29xA003, null, null, null, null, null, null, strA08, num2, num5, num2, numA0n, numA0n, c43765KknA03, true), c41681s6, c2h4A0V, c29xA00);
    }
}
