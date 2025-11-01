package p000X;

import android.content.res.Resources;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.neue.nux.phoneconfirmation.ConfirmPhoneFragment;
import com.facebook.messaging.phoneconfirmation.protocol.RequestConfirmationCodeParams;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableMap;
import java.util.BitSet;
import java.util.HashMap;

/* loaded from: classes9.dex */
public final class Ls7 extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public long A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public long A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC44205Ksn A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C47740MnP A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public AbstractC48665NFq A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C47770Mnu A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public CharSequence A08;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A09;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0A;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0B;

    public Ls7() {
        super("AccountRegPinRootComponent");
        this.A0B = false;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0M(C41681s6 c41681s6, int i, int i2) throws Resources.NotFoundException {
        FbUserSession fbUserSession = this.A03;
        MigColorScheme migColorScheme = this.A07;
        AbstractC48665NFq abstractC48665NFq = this.A05;
        C47740MnP c47740MnP = this.A04;
        InterfaceC44205Ksn interfaceC44205Ksn = this.A02;
        long j = this.A01;
        long j2 = this.A00;
        String string = this.A0A;
        String string2 = this.A09;
        C272118f.A01(69194);
        int size = View.MeasureSpec.getSize(i2);
        if (string == null) {
            string = c41681s6.A0C.getResources().getString(2132017850);
        }
        if (string2 == null) {
            string2 = c41681s6.A0C.getResources().getString(2132017849);
        }
        C22826AsK c22826AsKA05 = C22827AsL.A05(c41681s6);
        c22826AsKA05.A15(migColorScheme.BHB());
        c22826AsKA05.A01.A01 = interfaceC44205Ksn;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
        EnumC45451zD enumC45451zD = EnumC45451zD.A06;
        AnonymousClass277 anonymousClass277A0V = AbstractC44815L6u.A0V(c26uA01, enumC45451zD, anonymousClass277, size);
        C46134Lro c46134LroA07 = C46134Lro.A07(fbUserSession, c41681s6, abstractC48665NFq);
        LsD lsD = c46134LroA07.A01;
        lsD.A03 = string;
        c46134LroA07.A02.set(2);
        lsD.A02 = migColorScheme;
        c26uA01.A2P(c46134LroA07.A2N());
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        C2HE c2heA0c = AbstractC44812L6r.A0c(c41681s6, migColorScheme);
        c2heA0c.A2Q();
        AbstractC22358AkJ.A1R(c2heA0c, string2);
        AbstractC22355AkG.A1C(c26uA012, c26uA01, c2heA0c.A2N());
        float fA02 = AbstractC165607oQ.A02(enumC45451zD);
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A04;
        float fA022 = AbstractC165607oQ.A02(enumC45451zD2);
        C26u c26uA013 = C26D.A01(c41681s6, null, 0);
        C38384IJh c38384IJhA05 = IV2.A05(c41681s6);
        c38384IJhA05.A2P(fbUserSession);
        c38384IJhA05.A2A("pin_filed");
        c38384IJhA05.A01.A04 = c47740MnP.A00;
        c38384IJhA05.A01.A02 = c41681s6.A0E(Ls7.class, "AccountRegPinRootComponent", 677066169);
        c38384IJhA05.A2Q(migColorScheme);
        c26uA013.A2P(c38384IJhA05.A2N());
        c26uA013.A2U();
        c26uA013.A1s(anonymousClass277, fA02);
        c26uA013.A1s(anonymousClass277A0V, fA022);
        AbstractC44815L6u.A1H(c26uA01, c26uA013.A00, c41681s6);
        BZL bzlA0J = AbstractC44815L6u.A0J(fbUserSession, c41681s6);
        bzlA0J.A2P(2132017848);
        bzlA0J.A2A("change_number_button");
        AbstractC44812L6r.A1P(c26uA01, c41681s6.A0E(Ls7.class, "AccountRegPinRootComponent", -1733638550), bzlA0J);
        float fA023 = AbstractC165607oQ.A02(enumC45451zD2);
        LrZ lrZA05 = C46153LsO.A05(c41681s6);
        lrZA05.A2A("resend_button");
        C46153LsO c46153LsO = lrZA05.A01;
        c46153LsO.A01 = j;
        c46153LsO.A00 = j2;
        C41731sB c41731sB = ((AbstractC88894Cm) lrZA05).A02;
        c46153LsO.A05 = c41731sB.A0C(2132017845);
        lrZA05.A02.set(2);
        lrZA05.A01.A04 = c41731sB.A0C(2132017851);
        lrZA05.A02.set(0);
        lrZA05.A01.A02 = c41681s6.A0E(Ls7.class, "AccountRegPinRootComponent", -417937898);
        lrZA05.A1s(anonymousClass277, fA023);
        lrZA05.A1s(anonymousClass277A0V, 0.0f);
        lrZA05.A01.A03 = migColorScheme;
        BitSet bitSet = lrZA05.A02;
        bitSet.set(1);
        AbstractC88894Cm.A03(bitSet, lrZA05.A03);
        lrZA05.A0D();
        c26uA01.A2P(lrZA05.A01);
        return AbstractC44814L6t.A0P(c26uA01, c22826AsKA05);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        switch (c89744Gn.A01) {
            case -1733638550:
                C47770Mnu c47770Mnu = ((Ls7) c89744Gn.A00.A01).A06;
                if (c47770Mnu != null) {
                    c47770Mnu.A00.A1e("go_back_to_phone_confirmation", "confirm_phone_go_back_to_request_code");
                    return null;
                }
                return null;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case -417937898:
            case 1998236502:
                C47770Mnu c47770Mnu2 = ((Ls7) c89744Gn.A00.A01).A06;
                if (c47770Mnu2 != null) {
                    ConfirmPhoneFragment confirmPhoneFragment = c47770Mnu2.A00;
                    confirmPhoneFragment.A00++;
                    if (!confirmPhoneFragment.A05.A1T()) {
                        GD0 gd0 = confirmPhoneFragment.A08;
                        AnonymousClass066.A00(gd0);
                        LL8 ll8 = gd0.A01;
                        if (ll8 != null && ll8.A1T()) {
                            return null;
                        }
                        C48395N2m c48395N2m = confirmPhoneFragment.A0P;
                        String strA00 = c48395N2m.A00("");
                        String strA01 = c48395N2m.A01("");
                        C106444zJ c106444zJ = confirmPhoneFragment.A0A;
                        AbstractC44814L6t.A1G(confirmPhoneFragment, c106444zJ);
                        String strA04 = c106444zJ.A00.A04(C1QL.A2e);
                        String str = confirmPhoneFragment.A0F;
                        String str2 = confirmPhoneFragment.A0E;
                        RequestConfirmationCodeParams requestConfirmationCodeParams = confirmPhoneFragment.A09;
                        confirmPhoneFragment.A09 = RequestConfirmationCodeParams.A01(strA00, strA01, strA04, str, str2, requestConfirmationCodeParams == null ? 1 : requestConfirmationCodeParams.A00 + 1);
                        GD0 gd02 = confirmPhoneFragment.A08;
                        AnonymousClass066.A00(gd02);
                        RequestConfirmationCodeParams requestConfirmationCodeParams2 = confirmPhoneFragment.A09;
                        FbUserSession fbUserSession = confirmPhoneFragment.A03;
                        AnonymousClass066.A00(fbUserSession);
                        gd02.A02(fbUserSession, requestConfirmationCodeParams2);
                        ImmutableMap.Builder builderA0O = C18O.A0O();
                        HashMap mapA0w = AnonymousClass001.A0w();
                        builderA0O.put("attempt_count", Integer.toString(confirmPhoneFragment.A09.A00));
                        AbstractC44810L6p.A1M("attempt_count", mapA0w, confirmPhoneFragment.A09.A00);
                        N3U n3u = confirmPhoneFragment.A07;
                        AbstractC44814L6t.A1G(confirmPhoneFragment, n3u);
                        N3U.A00(n3u, "confirm_phone_request_code", builderA0O.build());
                        confirmPhoneFragment.A0O.A05("confirm_phone", "phone_confirmation_confirm_code_send_again_click", mapA0w);
                        if (confirmPhoneFragment.A00 >= 1) {
                            confirmPhoneFragment.A0G = true;
                        }
                        confirmPhoneFragment.A01 = C18P.A0D(confirmPhoneFragment.A0J);
                        ConfirmPhoneFragment.A01(confirmPhoneFragment);
                        return null;
                    }
                }
                return null;
            case 677066169:
                C4AQ c4aq = c89744Gn.A00.A01;
                String str3 = ((C47745MnU) obj).A00;
                Ls7 ls7 = (Ls7) c4aq;
                C47740MnP c47740MnP = ls7.A04;
                C47770Mnu c47770Mnu3 = ls7.A06;
                c47740MnP.A00 = str3;
                if (c47770Mnu3 != null) {
                    ConfirmPhoneFragment confirmPhoneFragment2 = c47770Mnu3.A00;
                    ConfirmPhoneFragment.A03(confirmPhoneFragment2, str3);
                    ConfirmPhoneFragment.A04(confirmPhoneFragment2, str3);
                    return null;
                }
                return null;
            default:
                return null;
        }
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A07, Long.valueOf(this.A00), Long.valueOf(this.A01), this.A09, this.A03, Boolean.valueOf(this.A0B), this.A06, this.A05, this.A02, this.A08, this.A04, this.A0A};
    }
}
