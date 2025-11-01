package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.text.Layout;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.accountlogin.helper.SSOAccountModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$drawable.C01903;
import java.util.List;

/* renamed from: X.LsI */
/* loaded from: classes9.dex */
public final class C46147LsI extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public N1T A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public List A03;
    public static final int A08 = EnumC45451zD.A07.A00();
    public static final int A06 = AbstractC22353AkE.A00();
    public static final int A05 = AbstractC22353AkE.A02();
    public static final int A04 = EnumC45451zD.A03.A00();
    public static final int A07 = EnumC45451zD.A06.A00();

    public C46147LsI() {
        super("AccountLoginMultiSSOComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0M(C41681s6 c41681s6, int i, int i2) throws Resources.NotFoundException {
        C1GB c1gbA2N;
        C1GB c1gb;
        FbUserSession fbUserSession = this.A00;
        List list = this.A03;
        MigColorScheme migColorScheme = this.A02;
        AbstractC272018e.A05(132700);
        int size = View.MeasureSpec.getSize(i2);
        Context context = c41681s6.A0C;
        boolean zA1W = AbstractC165627oS.A1W(context.getResources().getDimensionPixelSize(2132344973), size);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.BOTTOM;
        EnumC45451zD enumC45451zD = EnumC45451zD.A06;
        C18O.A13(c26uA01, enumC45451zD, anonymousClass277);
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.HORIZONTAL;
        C18O.A13(c26uA01, enumC45451zD, anonymousClass2772);
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        int i3 = 0;
        while (true) {
            if (i3 >= 3 || i3 >= list.size()) {
                break;
            }
            SSOAccountModel sSOAccountModel = (SSOAccountModel) list.get(i3);
            float f = i3 == 0 ? 0.0f : A05;
            C6G4 c6g4A05 = C6G3.A05(c41681s6);
            C6G3 c6g3 = c6g4A05.A01;
            C41731sB c41731sB = ((AbstractC88894Cm) c6g4A05).A02;
            c6g3.A04 = c41731sB.A03(C01872._name_removed__res_0x7f180003);
            float fA00 = AbstractC44815L6u.A00(c6g4A05, c6g3, c41731sB, f, c41731sB.A03(C01872._name_removed__res_0x7f180003));
            C26u c26uA013 = C26D.A01(c41681s6, null, 0);
            c26uA013.A0b(fA00);
            c26uA013.A2V();
            AnonymousClass273 anonymousClass273A05 = AnonymousClass271.A05(c41681s6);
            anonymousClass273A05.A2U();
            anonymousClass273A05.A0w(12.0f);
            anonymousClass273A05.A0t(12.0f);
            C53402Zq c53402ZqA05 = C53382Zo.A05(c41681s6);
            c53402ZqA05.A2P(fbUserSession);
            c53402ZqA05.A0p(56.0f);
            c53402ZqA05.A0a(56.0f);
            c53402ZqA05.A2S(C18N.A0a(sSOAccountModel.A06));
            c53402ZqA05.A2R(migColorScheme);
            anonymousClass273A05.A2P(c53402ZqA05.A2N());
            C26u c26uA014 = C26D.A01(c41681s6, null, 0);
            c26uA014.A0w(6.0f);
            c26uA014.A0t(6.0f);
            C2HE c2heA0c = AbstractC44812L6r.A0c(c41681s6, migColorScheme);
            c2heA0c.A2q(sSOAccountModel.A03);
            c2heA0c.A28(C18M.A00(158));
            c2heA0c.A2d();
            c2heA0c.A2U();
            c2heA0c.A0w(12.0f);
            AbstractC165607oQ.A1L(c26uA014, c2heA0c);
            float f2 = A08;
            float f3 = A06;
            int i4 = sSOAccountModel.A00;
            if (i4 == 0) {
                c1gb = C26D.A01(c41681s6, null, 0).A00;
            } else {
                C29T c29t = C29T.A09;
                String strA00 = AbstractC139756gQ.A00(context, i4);
                String quantityString = context.getResources().getQuantityString(R.plurals._name_removed__res_0x7f120004, sSOAccountModel.A00);
                AnonymousClass273 anonymousClass273A052 = AnonymousClass271.A05(c41681s6);
                C2IM c2imA0H = AbstractC44815L6u.A0H(c41681s6, c29t, strA00);
                c2imA0H.A1t(anonymousClass2772, AbstractC44815L6u.A01(c2imA0H, i4));
                c2imA0H.A16(C01903.orca_settings_row_badge);
                Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                c2imA0H.A2w(alignment);
                c2imA0H.A31(EnumC49722Gy.A03);
                c2imA0H.A0Z(0.0f);
                anonymousClass273A052.A2P(c2imA0H.A2N());
                C2HE c2heA0c2 = AbstractC44812L6r.A0c(c41681s6, migColorScheme);
                c2heA0c2.A2q(quantityString);
                c2heA0c2.A2o(c29t);
                c2heA0c2.A2V();
                c2heA0c2.A2O(alignment);
                c2heA0c2.A1s(AnonymousClass277.LEFT, f3);
                c2heA0c2.A0Z(0.0f);
                AbstractC22355AkG.A1O(anonymousClass273A052, c2heA0c2);
                anonymousClass273A052.A0K();
                anonymousClass273A052.A0s(f2);
                anonymousClass273A052.A1s(anonymousClass277, f2);
                anonymousClass273A052.A0w(A05);
                c1gb = anonymousClass273A052.A00;
            }
            AbstractC44814L6t.A1F(c26uA014, c1gb, anonymousClass273A05);
            c26uA013.A2O(anonymousClass273A05);
            c6g4A05.A2d(c26uA013.A00);
            c6g4A05.A1a(c41681s6.A0G(C46147LsI.class, "AccountLoginMultiSSOComponent", new Object[]{sSOAccountModel}, -1774171139));
            c26uA012.A2P(c6g4A05.A2N());
            i3++;
        }
        C22826AsK c22826AsKA05 = C22827AsL.A05(c41681s6);
        C26u c26uA0h = AbstractC36436HSr.A0h(c41681s6, null, 0);
        C26u c26uA015 = C26D.A01(c41681s6, null, 0);
        c26uA015.A0s(AbstractC22358AkJ.A04(context) == 2 ? 0.0f : 40.0f);
        if (zA1W) {
            c1gbA2N = C26D.A01(c41681s6, null, 0).A00;
        } else {
            C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
            c49312FhA05.A2S(AbstractC47244Mer.A00(context, migColorScheme));
            c49312FhA05.A0s(0.0f);
            c49312FhA05.A1s(anonymousClass277, 0.0f);
            c49312FhA05.A0a(62.0f);
            c1gbA2N = c49312FhA05.A2N();
        }
        AbstractC22355AkG.A1C(c26uA015, c26uA0h, c1gbA2N);
        C26u c26uA016 = C26D.A01(c41681s6, null, 0);
        C2HE c2heA0d = AbstractC44812L6r.A0d(c41681s6, migColorScheme);
        c2heA0d.A2h(2132024904);
        c2heA0d.A2d();
        c2heA0d.A2U();
        c2heA0d.A0s(0.0f);
        c2heA0d.A1s(anonymousClass277, 0.0f);
        c2heA0d.A2Q();
        AbstractC165607oQ.A1L(c26uA016, c2heA0d);
        C2HE c2heA0d2 = AbstractC44812L6r.A0d(c41681s6, migColorScheme);
        c2heA0d2.A2h(2132024894);
        c2heA0d2.A2Z();
        c2heA0d2.A2V();
        c2heA0d2.A0s(0.0f);
        c2heA0d2.A1s(anonymousClass277, 0.0f);
        c2heA0d2.A2Q();
        AbstractC165607oQ.A1L(c26uA016, c2heA0d2);
        float f4 = A04;
        c26uA016.A0s(f4);
        AbstractC22352AkD.A1G(c26uA016, c26uA0h);
        C26u c26uA017 = C26D.A01(c41681s6, null, 0);
        AbstractC22352AkD.A1G(c26uA012, c26uA017);
        c26uA017.A0s(32.0f);
        c26uA017.A1u(anonymousClass2772, AbstractC22358AkJ.A04(context) == 2 ? 20.0f : 0.0f);
        AbstractC44815L6u.A1H(c26uA0h, c26uA017.A00, c41681s6);
        C26u c26uA018 = C26D.A01(c41681s6, null, 0);
        float f5 = A07;
        BZL bzlA0J = AbstractC44815L6u.A0J(fbUserSession, c41681s6);
        bzlA0J.A2P(2132024893);
        bzlA0J.A2A("skip_button");
        bzlA0J.A0s(f5);
        bzlA0J.A1s(anonymousClass277, f4);
        AbstractC44812L6r.A1P(c26uA018, c41681s6.A0E(C46147LsI.class, "AccountLoginMultiSSOComponent", 2037761066), bzlA0J);
        AbstractC22352AkD.A1G(c26uA018, c26uA0h);
        c26uA01.A2P(AbstractC44814L6t.A0P(c26uA0h, c22826AsKA05));
        c26uA01.A19(View.MeasureSpec.getSize(i2));
        return c26uA01.A00;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1774171139) {
            C4AQ c4aq = c89744Gn.A00.A01;
            ((C46147LsI) c4aq).A01.A01((SSOAccountModel) c89744Gn.A03[0]);
            return null;
        }
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == 2037761066) {
            ((C46147LsI) c89744Gn.A00.A01).A01.A00();
        }
        return null;
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A03, this.A00, this.A02};
    }
}
