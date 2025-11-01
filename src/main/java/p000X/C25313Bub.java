package p000X;

import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.mediapipeline.arengineservices.interfaces.EffectAttribution;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Bub, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25313Bub extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EffectAttribution A01;

    @Comparable(type = 12)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C89744Gn A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    public C25313Bub() {
        super("EffectProfileCardLicenseComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
        } else if (i == -1025242482) {
            C41681s6 c41681s6 = c89744Gn.A00.A00;
            String str = (String) c89744Gn.A03[0];
            C24750yX.A0G(c41681s6, 0);
            if (str != null) {
                AbstractC10200Or.A0B(c41681s6.A0C, new Intent("android.intent.action.VIEW", C0C4.A04(str)));
                return null;
            }
        } else if (i == 132246060) {
            C2QO c2qo = (C2QO) obj;
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq = c1gf.A01;
            C41681s6 c41681s62 = c1gf.A00;
            EffectAttribution.License license = (EffectAttribution.License) c2qo.A01;
            int i2 = c2qo.A00;
            int iA01 = AnonymousClass001.A01(c89744Gn.A03[0]);
            MigColorScheme migColorScheme = ((C25313Bub) c4aq).A03;
            C24750yX.A0G(c41681s62, 0);
            C18O.A1L(migColorScheme, 2, license);
            C26u c26uA01 = C26D.A01(c41681s62, null, 0);
            c26uA01.A1a(c41681s62.A0G(C25313Bub.class, "EffectProfileCardLicenseComponent", new Object[]{license.mUrl}, -1025242482));
            C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s62, migColorScheme, 0);
            c2heA0n.A2q(license.mName);
            c2heA0n.A2U();
            c2heA0n.A2X();
            c2heA0n.A2g(2);
            AbstractC165617oR.A1G(c2heA0n, EnumC45451zD.A09);
            c26uA01.A2O(c2heA0n);
            C09U c09uA00 = C09T.A00(license.mAttributedAssets);
            while (c09uA00.hasNext()) {
                EffectAttribution.AttributedAsset attributedAsset = (EffectAttribution.AttributedAsset) c09uA00.next();
                AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s62, null);
                anonymousClass273A01.A00.A03 = EnumC25949CKv.WRAP;
                C2HE c2heA0n2 = AbstractC165607oQ.A0n(c41681s62, migColorScheme, 0);
                c2heA0n2.A2q(attributedAsset.mTitle);
                c2heA0n2.A2U();
                c2heA0n2.A2b();
                AbstractC165617oR.A1J(c2heA0n2, EnumC45451zD.A07, AnonymousClass277.RIGHT);
                anonymousClass273A01.A2O(c2heA0n2);
                C2HE c2heA0n3 = AbstractC165607oQ.A0n(c41681s62, migColorScheme, 0);
                c2heA0n3.A2w(new Object[]{attributedAsset.mAuthor}, 2132021968);
                c2heA0n3.A2V();
                c2heA0n3.A2Z();
                anonymousClass273A01.A2O(c2heA0n3);
                c26uA01.A2O(anonymousClass273A01);
            }
            if (i2 < iA01 - 1) {
                C22722AqS c22722AqSA05 = C22723AqT.A05(c41681s62);
                c22722AqSA05.A2P(migColorScheme);
                AbstractC165617oR.A1F(c22722AqSA05, EnumC45451zD.A05);
                c26uA01.A2P(c22722AqSA05.A2N());
            }
            return AbstractC22354AkF.A0d(c26uA01.A00, AbstractC22352AkD.A0X());
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A03;
        EffectAttribution effectAttribution = this.A01;
        C89744Gn c89744Gn = this.A02;
        C24750yX.A0G(c41681s6, 0);
        AbstractC22363AkO.A1U(fbUserSession, migColorScheme, effectAttribution, c89744Gn);
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A1A(C01882._name_removed__res_0x7f190156);
        c26uA01.A0T();
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A0Y(1.0f);
        anonymousClass273A01.A0L();
        anonymousClass273A01.A0a(36.0f);
        anonymousClass273A01.A0T();
        C2GG c2ggA05 = C2GF.A05(c41681s6);
        AbstractC165617oR.A16(c2ggA05, EnumC34131dQ.A1t, c45761zkA0O);
        AbstractC22354AkF.A1C(c2ggA05, migColorScheme);
        c2ggA05.A1A(C01882._name_removed__res_0x7f190091);
        c2ggA05.A1K(C01882._name_removed__res_0x7f190091);
        c2ggA05.A2O();
        c2ggA05.A17(2132021979);
        AbstractC165617oR.A1L(c2ggA05, new C43993Koo(27, fbUserSession, c41681s6));
        AnonymousClass277 anonymousClass277 = AnonymousClass277.BOTTOM;
        c2ggA05.A1z(anonymousClass277, 2132344911);
        c2ggA05.A0R();
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.START;
        EnumC45451zD enumC45451zD = EnumC45451zD.A07;
        AbstractC22355AkG.A1G(c2ggA05, enumC45451zD, anonymousClass2772);
        AnonymousClass277 anonymousClass2773 = AnonymousClass277.TOP;
        c2ggA05.A1v(anonymousClass2773, -AbstractC165607oQ.A02(enumC45451zD));
        c2ggA05.A1a(c89744Gn);
        anonymousClass273A01.A2P(AbstractC165617oR.A0C(c2ggA05));
        C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s6, migColorScheme, 0);
        c2heA0n.A2h(2132021983);
        c2heA0n.A2U();
        c2heA0n.A2Y();
        c2heA0n.A2Q();
        c2heA0n.A0G();
        c2heA0n.A0T();
        AbstractC22355AkG.A1O(anonymousClass273A01, c2heA0n);
        anonymousClass273A01.A2V();
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A06;
        AbstractC165617oR.A1J(anonymousClass273A01, enumC45451zD2, anonymousClass2773);
        AbstractC165607oQ.A1K(c26uA01, anonymousClass273A01);
        C2Sd c2SdA05 = C2SV.A05(c41681s6);
        c2SdA05.A2Y(new C51982Sb(null, null, new C2SY(new C44241wy(null, null, null, EnumC44251wz.A03, null, null, 2.0f, 0, 0, 0, false, false, false, false, false), null, null, false, false), 1, Integer.MIN_VALUE, false, false));
        c2SdA05.A2a(true);
        c2SdA05.A01.A0W = false;
        AbstractC165617oR.A1H(c2SdA05, enumC45451zD2);
        AbstractC165617oR.A1J(c2SdA05, EnumC45451zD.A04, anonymousClass2773);
        C18O.A13(c2SdA05, EnumC45451zD.A05, anonymousClass277);
        c2SdA05.A0Z(1.0f);
        AbstractC22352AkD.A1I(c41681s6);
        C2Q0 c2q0 = new C2Q0();
        c2q0.A05 = ImmutableList.copyOf(effectAttribution.mLicenses);
        c2q0.A02 = c41681s6.A06(C1GE.A02, C25313Bub.class, "EffectProfileCardLicenseComponent", AnonymousClass001.A1Z(effectAttribution.mLicenses.length), 132246060);
        c2SdA05.A2W(c2q0);
        return AbstractC165607oQ.A0X(c26uA01, c2SdA05.A2N());
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A03, this.A01, this.A00};
    }
}
