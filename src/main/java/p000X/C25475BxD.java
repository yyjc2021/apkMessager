package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.business.common.calltoaction.model.CTACustomerFeedback;
import com.facebook.messaging.business.customerfeedback.model.CustomerFeedbackFollowUpData;
import com.facebook.messaging.business.customerfeedback.model.CustomerFeedbackPageData;
import com.facebook.messaging.business.customerfeedback.model.CustomerFeedbackPrivacy;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.BxD, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25475BxD extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public View.OnClickListener A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public DialogC39082Ift A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public CTACustomerFeedback A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public HU6 A05;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A06;

    public C25475BxD() {
        super("CustomerFeedbackRootComponent");
    }

    public static final C2H9 A05(C41681s6 c41681s6, MigColorScheme migColorScheme, String str) {
        if (str == null) {
            return null;
        }
        C2HE c2heA0i = AbstractC22359AkK.A0i(c41681s6, str, false);
        c2heA0i.A0q(80.0f);
        c2heA0i.A0G();
        c2heA0i.A2p(migColorScheme);
        c2heA0i.A1N(EnumC45451zD.A06.sizeRes);
        c2heA0i.A2Q();
        c2heA0i.A2U();
        c2heA0i.A2X();
        return c2heA0i.A2N();
    }

    public static void A06(C41681s6 c41681s6, String str, boolean z) {
        if (c41681s6.A02 != null) {
            c41681s6.A0T(AbstractC22352AkD.A0U(new Object[]{Boolean.valueOf(z), str}, 0), "updateState:CustomerFeedbackRootComponent.updateIsReadyToSubmitStateAndPayload");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0252  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        String str;
        CustomerFeedbackPageData customerFeedbackPageData;
        CustomerFeedbackPrivacy customerFeedbackPrivacy;
        C26u c26uA00;
        String str2;
        EnumC25964CLk enumC25964CLk;
        C24331Be4 c24331Be4;
        int length;
        C25575Byp c25575Byp = (C25575Byp) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A01;
        View.OnClickListener onClickListener = this.A00;
        CTACustomerFeedback cTACustomerFeedback = this.A03;
        boolean z = this.A06;
        HU6 hu6 = this.A05;
        MigColorScheme migColorScheme = this.A04;
        DialogC39082Ift dialogC39082Ift = this.A02;
        boolean z2 = c25575Byp.A03;
        boolean z3 = c25575Byp.A02;
        String str3 = c25575Byp.A00;
        String str4 = c25575Byp.A01;
        int iA04 = AbstractC93754aD.A04(fbUserSession, onClickListener, 1);
        int iA03 = AbstractC22357AkI.A03(cTACustomerFeedback, hu6, 3);
        C24750yX.A0G(migColorScheme, 6);
        AbstractC165617oR.A1V(str3, 10, str4);
        Context contextA00 = C41681s6.A00(c41681s6);
        C271918d c271918dA0J = AbstractC22352AkD.A0J(contextA00, 82563);
        String str5 = cTACustomerFeedback.A06;
        if (str5 == null || (str = cTACustomerFeedback.A05) == null || (customerFeedbackPageData = cTACustomerFeedback.A03) == null || (customerFeedbackPrivacy = cTACustomerFeedback.A04) == null) {
            return null;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        float dimension = contextA00.getResources().getDimension(C01882._name_removed__res_0x7f19000d);
        float[] fArr = new float[8];
        fArr[0] = dimension;
        AbstractC22353AkE.A1W(fArr, dimension, 1, iA04, 3);
        AbstractC22353AkE.A1W(fArr, 0.0f, 4, iA03, 6);
        fArr[7] = 0.0f;
        gradientDrawable.setCornerRadii(fArr);
        gradientDrawable.setColor(migColorScheme.AeB());
        hu6.A04(new DW6(dialogC39082Ift, c41681s6, 0));
        C26u c26uA002 = C26D.A00(c41681s6);
        c26uA002.A0K();
        c26uA002.A1Q(gradientDrawable);
        C24077BZy c24077BZy = new C24077BZy();
        c24077BZy.A00 = migColorScheme;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c26uA002.A2P(c24077BZy);
        String str6 = customerFeedbackPageData.A03;
        int i = cTACustomerFeedback.A00;
        ViewOnClickListenerC34494GaS viewOnClickListenerC34494GaS = new ViewOnClickListenerC34494GaS(onClickListener, fbUserSession, (G38) c271918dA0J.get(), str, str6, str5, str3, str4, i, customerFeedbackPageData.A00 != null);
        C24750yX.A0G(str5, iA04);
        C24719BkK c24719BkK = new C24719BkK();
        c24719BkK.A02 = fbUserSession;
        c24719BkK.A05 = str5;
        c24719BkK.A04 = str;
        c24719BkK.A03 = migColorScheme;
        c24719BkK.A00 = onClickListener;
        c24719BkK.A01 = viewOnClickListenerC34494GaS;
        c24719BkK.A06 = z3;
        c24719BkK.A07 = z2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c26uA002.A2P(c24719BkK);
        if (z) {
            G38 g38 = (G38) c271918dA0J.get();
            String str7 = customerFeedbackPageData.A03;
            if (str7 == null || str7.length() <= 0 || str7.charAt(0) != 'm' || (length = str.length()) == 15) {
                str2 = str;
                c26uA00 = C26D.A00(c41681s6);
                c26uA00.A0Z(0.0f);
                c26uA00.A2P(A05(c41681s6, migColorScheme, customerFeedbackPageData.A04));
                C25496BxY c25496BxY = new C25496BxY();
                C23999BWy c23999BWy = new C23999BWy(c25496BxY, c41681s6, 0, 0);
                String[] strArr = {"colorScheme", "fbUserSession", "indicator", "ratingSelectedListener", "scoreOption", "textChangedListener"};
                c23999BWy.A03 = strArr;
                BitSet bitSetA1D = AbstractC93734aB.A1D(6);
                c23999BWy.A02 = bitSetA1D;
                c23999BWy.A01 = c25496BxY;
                c23999BWy.A00 = c41681s6;
                bitSetA1D.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c25496BxY.A00 = fbUserSession;
                bitSetA1D.set(1);
                c25496BxY.A05 = migColorScheme;
                bitSetA1D.set(0);
                enumC25964CLk = customerFeedbackPageData.A02;
                c25496BxY.A02 = enumC25964CLk;
                bitSetA1D.set(4);
                c25496BxY.A01 = customerFeedbackPageData.A01;
                bitSetA1D.set(iA04);
                c25496BxY.A04 = new C27104Cov(c41681s6, str3);
                bitSetA1D.set(3);
                c25496BxY.A03 = new C28058DKd(c41681s6);
                AbstractC93744aC.A1G(c23999BWy, bitSetA1D, strArr, iA03, 6);
                c26uA00.A2P(c23999BWy.A01);
                if (enumC25964CLk != EnumC25964CLk.A04) {
                    c24331Be4 = null;
                } else {
                    CustomerFeedbackFollowUpData customerFeedbackFollowUpData = customerFeedbackPageData.A00;
                    C28059DKe c28059DKe = new C28059DKe(c41681s6);
                    c24331Be4 = new C24331Be4();
                    c24331Be4.A00 = fbUserSession;
                    c24331Be4.A03 = migColorScheme;
                    c24331Be4.A01 = customerFeedbackFollowUpData;
                    c24331Be4.A02 = c28059DKe;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
                c26uA00.A2P(c24331Be4);
                boolean zA1S = AnonymousClass001.A1S(customerFeedbackPageData.A00);
                C24067BZo c24067BZoA05 = C25457Bwv.A05(c41681s6);
                c24067BZoA05.A2M(z2);
                c24067BZoA05.A2L("");
                c24067BZoA05.A2P(2132021264);
                EnumC45451zD enumC45451zD = EnumC45451zD.A03;
                AbstractC165617oR.A1H(c24067BZoA05, enumC45451zD);
                AbstractC165617oR.A1G(c24067BZoA05, enumC45451zD);
                c24067BZoA05.A2R(migColorScheme);
                c24067BZoA05.A1A(C01882._name_removed__res_0x7f19005b);
                C25457Bwv c25457BwvA06 = C24067BZo.A06(new ViewOnClickListenerC34494GaS(onClickListener, fbUserSession, g38, str2, str7, str5, str3, str4, i, zA1S), c24067BZoA05);
                C24750yX.A0C(c25457BwvA06);
                c26uA00.A2P(c25457BwvA06);
                C25349BvB c25349BvB = new C25349BvB();
                C23998BWx c23998BWx = new C23998BWx(c25349BvB, c41681s6, 0, 0);
                String[] strArr2 = {"colorScheme", "fbUserSession", "privacyInfo"};
                c23998BWx.A03 = strArr2;
                BitSet bitSetA1D2 = AbstractC93734aB.A1D(3);
                c23998BWx.A02 = bitSetA1D2;
                c23998BWx.A01 = c25349BvB;
                c23998BWx.A00 = c41681s6;
                bitSetA1D2.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c25349BvB.A00 = fbUserSession;
                bitSetA1D2.set(1);
                c25349BvB.A02 = migColorScheme;
                bitSetA1D2.set(0);
                c25349BvB.A01 = customerFeedbackPrivacy;
                AbstractC93744aC.A1G(c23998BWx, bitSetA1D2, strArr2, iA04, 3);
                c26uA00.A2P(c23998BWx.A01);
            } else {
                str2 = str7;
                if (length == 16) {
                }
                c26uA00 = C26D.A00(c41681s6);
                c26uA00.A0Z(0.0f);
                c26uA00.A2P(A05(c41681s6, migColorScheme, customerFeedbackPageData.A04));
                C25496BxY c25496BxY2 = new C25496BxY();
                C23999BWy c23999BWy2 = new C23999BWy(c25496BxY2, c41681s6, 0, 0);
                String[] strArr3 = {"colorScheme", "fbUserSession", "indicator", "ratingSelectedListener", "scoreOption", "textChangedListener"};
                c23999BWy2.A03 = strArr3;
                BitSet bitSetA1D3 = AbstractC93734aB.A1D(6);
                c23999BWy2.A02 = bitSetA1D3;
                c23999BWy2.A01 = c25496BxY2;
                c23999BWy2.A00 = c41681s6;
                bitSetA1D3.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c25496BxY2.A00 = fbUserSession;
                bitSetA1D3.set(1);
                c25496BxY2.A05 = migColorScheme;
                bitSetA1D3.set(0);
                enumC25964CLk = customerFeedbackPageData.A02;
                c25496BxY2.A02 = enumC25964CLk;
                bitSetA1D3.set(4);
                c25496BxY2.A01 = customerFeedbackPageData.A01;
                bitSetA1D3.set(iA04);
                c25496BxY2.A04 = new C27104Cov(c41681s6, str3);
                bitSetA1D3.set(3);
                c25496BxY2.A03 = new C28058DKd(c41681s6);
                AbstractC93744aC.A1G(c23999BWy2, bitSetA1D3, strArr3, iA03, 6);
                c26uA00.A2P(c23999BWy2.A01);
                if (enumC25964CLk != EnumC25964CLk.A04) {
                }
                c26uA00.A2P(c24331Be4);
                boolean zA1S2 = AnonymousClass001.A1S(customerFeedbackPageData.A00);
                C24067BZo c24067BZoA052 = C25457Bwv.A05(c41681s6);
                c24067BZoA052.A2M(z2);
                c24067BZoA052.A2L("");
                c24067BZoA052.A2P(2132021264);
                EnumC45451zD enumC45451zD2 = EnumC45451zD.A03;
                AbstractC165617oR.A1H(c24067BZoA052, enumC45451zD2);
                AbstractC165617oR.A1G(c24067BZoA052, enumC45451zD2);
                c24067BZoA052.A2R(migColorScheme);
                c24067BZoA052.A1A(C01882._name_removed__res_0x7f19005b);
                C25457Bwv c25457BwvA062 = C24067BZo.A06(new ViewOnClickListenerC34494GaS(onClickListener, fbUserSession, g38, str2, str7, str5, str3, str4, i, zA1S2), c24067BZoA052);
                C24750yX.A0C(c25457BwvA062);
                c26uA00.A2P(c25457BwvA062);
                C25349BvB c25349BvB2 = new C25349BvB();
                C23998BWx c23998BWx2 = new C23998BWx(c25349BvB2, c41681s6, 0, 0);
                String[] strArr22 = {"colorScheme", "fbUserSession", "privacyInfo"};
                c23998BWx2.A03 = strArr22;
                BitSet bitSetA1D22 = AbstractC93734aB.A1D(3);
                c23998BWx2.A02 = bitSetA1D22;
                c23998BWx2.A01 = c25349BvB2;
                c23998BWx2.A00 = c41681s6;
                bitSetA1D22.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c25349BvB2.A00 = fbUserSession;
                bitSetA1D22.set(1);
                c25349BvB2.A02 = migColorScheme;
                bitSetA1D22.set(0);
                c25349BvB2.A01 = customerFeedbackPrivacy;
                AbstractC93744aC.A1G(c23998BWx2, bitSetA1D22, strArr22, iA04, 3);
                c26uA00.A2P(c23998BWx2.A01);
            }
        } else {
            c26uA00 = C26D.A00(c41681s6);
            c26uA00.A2P(A05(c41681s6, migColorScheme, contextA00.getResources().getString(2132021262)));
            c26uA00.A1M(C01882._name_removed__res_0x7f19005b);
        }
        AbstractC22352AkD.A1G(c26uA00, c26uA002);
        return c26uA002.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25575Byp();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C25575Byp c25575Byp = (C25575Byp) abstractC64162vT;
        c25575Byp.A03 = false;
        c25575Byp.A02 = false;
        c25575Byp.A00 = "";
        c25575Byp.A01 = "";
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A03, this.A01, Boolean.valueOf(this.A06), this.A04, this.A00, this.A05};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
