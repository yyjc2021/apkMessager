package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.R;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.IVn */
/* loaded from: classes8.dex */
public final class C38698IVn extends AbstractC63432tz {
    public static final CallerContext A06 = CallerContext.A0B("AirbenderStickerKeyboardEditAvatarComponent");

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ThreadKey A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC44134Kre A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC39946IxT A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Boolean A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Boolean A05;

    public C38698IVn() {
        super("AirbenderStickerKeyboardEditAvatarComponent");
    }

    public static IJZ A05(C41681s6 c41681s6) {
        C38698IVn c38698IVn = new C38698IVn();
        IJZ ijz = new IJZ(c38698IVn, c41681s6, 0, 0);
        ijz.A03 = new String[]{"fbUserSession"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        ijz.A02 = bitSetA1D;
        ijz.A01 = c38698IVn;
        ijz.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ijz;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A06(FbUserSession fbUserSession, EnumC39946IxT enumC39946IxT, boolean z) {
        EnumC39761IuU enumC39761IuU;
        EnumC39821IvS enumC39821IvS;
        if (enumC39946IxT != EnumC39946IxT.A03) {
            if (enumC39946IxT == null) {
                enumC39761IuU = EnumC39761IuU.A03;
                enumC39821IvS = EnumC39821IvS.A03;
            } else {
                int iOrdinal = enumC39946IxT.ordinal();
                if (iOrdinal == 6) {
                    enumC39761IuU = EnumC39761IuU.A04;
                    enumC39821IvS = EnumC39821IvS.A07;
                } else if (iOrdinal == 5) {
                    enumC39761IuU = EnumC39761IuU.A04;
                    enumC39821IvS = EnumC39821IvS.A06;
                }
            }
            C03R c03rA17 = C18N.A17(enumC39761IuU, enumC39821IvS);
            EnumC39761IuU enumC39761IuU2 = (EnumC39761IuU) c03rA17.first;
            EnumC39821IvS enumC39821IvS2 = (EnumC39821IvS) c03rA17.second;
            J68 j68 = (J68) AbstractC29061Hl.A06(fbUserSession, 115569);
            C24750yX.A0I(enumC39761IuU2, enumC39821IvS2);
            JXZ jxz = (JXZ) C273418w.A0D(j68.A05);
            Integer num = C0RG.A00;
            String str = j68.A06;
            if (z) {
                jxz.A01(enumC39761IuU2, enumC39821IvS2, num, str);
            } else {
                jxz.A00(enumC39761IuU2, enumC39821IvS2, num, str);
            }
        }
    }

    public static final void A07(C476427v c476427v, C41961JsW c41961JsW, C42028Ju8 c42028Ju8, C41681s6 c41681s6, ThreadKey threadKey, String str, String str2, String str3) {
        AbstractC22361AkM.A0z(6, c41961JsW, c42028Ju8, c476427v);
        c476427v.A03(new K5S());
        Context context = c41681s6.A0C;
        context.getApplicationContext().getPackageName();
        String strA00 = AbstractC22351AkC.A00(169);
        c42028Ju8.A02.A00 = C18O.A0e();
        JU8 ju8A02 = C42028Ju8.A02(context, c42028Ju8, threadKey, strA00, str);
        ju8A02.A03 = str2;
        ju8A02.A05 = str3;
        c41961JsW.A03(context, new JYF(ju8A02));
    }

    @Override // p000X.AbstractC63432tz
    public void A0U(C41681s6 c41681s6) {
        ((AbstractC36448HTg) C272118f.A01(67690)).A08(((C38711IWa) AbstractC165617oR.A0K(c41681s6)).A00);
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0a() {
        return true;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        AbstractC36437HSs.A1R(c45111yWA00, 946709759111584L);
        return c45111yWA00;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:102:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0118  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int iOrdinal;
        boolean zA1X;
        String str;
        EnumC39761IuU enumC39761IuU;
        EnumC39821IvS enumC39821IvS;
        C62112rg c62112rgA00;
        switch (c89744Gn.A01) {
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case -1044966933:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C41681s6 c41681s6 = c1gf.A00;
                Object[] objArr = c89744Gn.A03;
                boolean zA1b = AbstractC165617oR.A1b(objArr, 0);
                EnumC39946IxT enumC39946IxT = (EnumC39946IxT) objArr[1];
                Object obj2 = objArr[2];
                C38698IVn c38698IVn = (C38698IVn) c4aq;
                FbUserSession fbUserSession = c38698IVn.A00;
                ThreadKey threadKey = c38698IVn.A01;
                C24750yX.A0G(c41681s6, 0);
                C24750yX.A0G(fbUserSession, 2);
                AbstractC272018e.A05(82816);
                InterfaceC12540aG interfaceC12540aGA0K = AbstractC93754aD.A0K();
                String strA00 = C18M.A00(1751);
                C1OD c1od = C1OD.A02;
                C62112rg c62112rgA002 = C1NF.A00((C1NF) interfaceC12540aGA0K, c1od, strA00);
                if (c62112rgA002.isSampled()) {
                    c62112rgA002.A6X("client_timestamp_ms", Long.valueOf(System.currentTimeMillis()));
                    c62112rgA002.A5N("social_stickers_in_sticker_tray", Boolean.valueOf(zA1b));
                    c62112rgA002.Beo();
                }
                C271918d c271918dA00 = C271918d.A00(132830);
                Context contextA00 = C41681s6.A00(c41681s6);
                C27801Bb c27801BbA0U = ECF.A0U(contextA00, 115562);
                AbstractC272018e.A05(68672);
                C24750yX.areEqual(contextA00.getPackageName(), "com.facebook.orca");
                InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                C1DO c1do = C1DO.A0A;
                if (C18N.A1V(c1do, interfaceC90164IoA08, 36326468317437044L)) {
                    FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession;
                    ((JXZ) AbstractC272018e.A05(115572)).A00(EnumC39761IuU.A02, EnumC39821IvS.A02, C0RG.A0C, fbUserSessionImpl.A00);
                    D8w.A00.A01(contextA00, fbUserSessionImpl.A02, "messenger_thread", AbstractC22351AkC.A00(746));
                    return null;
                }
                EnumC39946IxT enumC39946IxT2 = EnumC39946IxT.A07;
                if (enumC39946IxT != enumC39946IxT2 && enumC39946IxT != EnumC39946IxT.A08) {
                    if (!C18N.A1X(C1CO.A03(), 72342114146459895L)) {
                        zA1X = C18N.A1X(C1CO.A03(), 72342114146525432L);
                    }
                    if (enumC39946IxT == EnumC39946IxT.A03) {
                        if (enumC39946IxT != enumC39946IxT2 && enumC39946IxT != EnumC39946IxT.A08) {
                            C42028Ju8.A08((C42028Ju8) c27801BbA0U.get(), "comments_avatar_sticker_tab", "sticker_more_options", null, null, "avatar_viewer", null);
                        }
                        D8w.A00.A01(contextA00, ((FbUserSessionImpl) fbUserSession).A02, "comments_avatar_sticker_tab", "sticker_more_options");
                    } else {
                        C41961JsW c41961JsW = (C41961JsW) c271918dA00.get();
                        C42028Ju8 c42028Ju8 = (C42028Ju8) c27801BbA0U.get();
                        C476427v c476427v = (C476427v) C272118f.A01(67668);
                        String strA002 = AbstractC76793hO.A00(29);
                        C18P.A1K(c41961JsW, c42028Ju8);
                        C24750yX.A0G(c476427v, 6);
                        A07(c476427v, c41961JsW, c42028Ju8, c41681s6, threadKey, strA002, "default", "unspecified");
                    }
                    if (C18O.A1Y(obj2, true)) {
                        A06(fbUserSession, enumC39946IxT, false);
                    }
                    if (enumC39946IxT != EnumC39946IxT.A03) {
                        if (enumC39946IxT == null) {
                            enumC39761IuU = EnumC39761IuU.A03;
                            enumC39821IvS = EnumC39821IvS.A03;
                            C03R c03rA17 = C18N.A17(enumC39761IuU, enumC39821IvS);
                            EnumC39761IuU enumC39761IuU2 = (EnumC39761IuU) c03rA17.first;
                            EnumC39821IvS enumC39821IvS2 = (EnumC39821IvS) c03rA17.second;
                            J68 j68 = (J68) C1C7.A02(null, fbUserSession, 115569);
                            C24750yX.A0G(enumC39761IuU2, 0);
                            C24750yX.A0G(enumC39821IvS2, 1);
                            C40973Ja3 c40973Ja3 = (C40973Ja3) C273418w.A0D(j68.A01);
                            String str2 = j68.A06;
                            Integer num = C0RG.A00;
                            C24750yX.A0G(str2, 0);
                            C24750yX.A0G(num, 1);
                            c62112rgA00 = C1NF.A00((C1NF) C273418w.A03(c40973Ja3.A00), c1od, "avatar_stickers_measurement_more_options_avatar_sticker_tray_click");
                            C37674Hun c37674Hun = new C37674Hun();
                            AbstractC42029Ju9.A05(c37674Hun, enumC39761IuU2, enumC39821IvS2);
                            if (c62112rgA00.isSampled()) {
                                AbstractC42029Ju9.A03(c37674Hun, c62112rgA00, num, str2);
                                c62112rgA00.Beo();
                                return null;
                            }
                        } else {
                            int iOrdinal2 = enumC39946IxT.ordinal();
                            if (iOrdinal2 == 6) {
                                enumC39761IuU = EnumC39761IuU.A04;
                                enumC39821IvS = EnumC39821IvS.A07;
                            } else if (iOrdinal2 == 5) {
                                enumC39761IuU = EnumC39761IuU.A04;
                                enumC39821IvS = EnumC39821IvS.A06;
                            }
                            C03R c03rA172 = C18N.A17(enumC39761IuU, enumC39821IvS);
                            EnumC39761IuU enumC39761IuU22 = (EnumC39761IuU) c03rA172.first;
                            EnumC39821IvS enumC39821IvS22 = (EnumC39821IvS) c03rA172.second;
                            J68 j682 = (J68) C1C7.A02(null, fbUserSession, 115569);
                            C24750yX.A0G(enumC39761IuU22, 0);
                            C24750yX.A0G(enumC39821IvS22, 1);
                            C40973Ja3 c40973Ja32 = (C40973Ja3) C273418w.A0D(j682.A01);
                            String str22 = j682.A06;
                            Integer num2 = C0RG.A00;
                            C24750yX.A0G(str22, 0);
                            C24750yX.A0G(num2, 1);
                            c62112rgA00 = C1NF.A00((C1NF) C273418w.A03(c40973Ja32.A00), c1od, "avatar_stickers_measurement_more_options_avatar_sticker_tray_click");
                            C37674Hun c37674Hun2 = new C37674Hun();
                            AbstractC42029Ju9.A05(c37674Hun2, enumC39761IuU22, enumC39821IvS22);
                            if (c62112rgA00.isSampled()) {
                            }
                        }
                    }
                    return null;
                }
                if (C18N.A1V(c1do, C1CO.A03(), 72342114146590969L) || C18N.A1V(c1do, C1CO.A03(), 72342114146656506L)) {
                    zA1X = true;
                    str = "story_header_viewer_button";
                } else {
                    zA1X = false;
                    str = "story_header_home_button";
                }
                C42028Ju8.A06((C42028Ju8) c27801BbA0U.get(), "avatar_sticker_story_editor", str);
                if (zA1X) {
                    if (enumC39946IxT == EnumC39946IxT.A03) {
                    }
                    if (C18O.A1Y(obj2, true)) {
                    }
                    if (enumC39946IxT != EnumC39946IxT.A03) {
                    }
                }
                return null;
            case -520005169:
                C1GF c1gf2 = c89744Gn.A00;
                C4AQ c4aq2 = c1gf2.A01;
                C41681s6 c41681s62 = c1gf2.A00;
                EnumC39946IxT enumC39946IxT3 = (EnumC39946IxT) c89744Gn.A03[0];
                C38698IVn c38698IVn2 = (C38698IVn) c4aq2;
                FbUserSession fbUserSession2 = c38698IVn2.A00;
                ThreadKey threadKey2 = c38698IVn2.A01;
                C24750yX.A0G(c41681s62, 0);
                C24750yX.A0G(fbUserSession2, 1);
                if (enumC39946IxT3 != null && ((iOrdinal = enumC39946IxT3.ordinal()) == 1 || iOrdinal == 0)) {
                    C40151J2p c40151J2p = (C40151J2p) AbstractC22356AkH.A0m(c41681s62, 115564);
                    AbstractC93754aD.A14(c40151J2p.A00);
                    C42028Ju8.A05((C42028Ju8) C273418w.A0D(c40151J2p.A01), "composer_sticker_list", "composer_edit_avatar_button");
                }
                A07((C476427v) C272118f.A01(67668), (C41961JsW) AbstractC272018e.A05(132830), (C42028Ju8) AbstractC22356AkH.A0m(c41681s62, 115562), c41681s62, threadKey2, "edit_avatar_button", "editor", "close_all");
                return null;
            case 1758558308:
                C24750yX.A0G(((C26741Cio) obj).A00, 2);
                return null;
            default:
                return null;
        }
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C37842Hyd c37842Hyd = ((C38711IWa) AbstractC165617oR.A0K(c41681s6)).A00;
        FbUserSession fbUserSession = this.A00;
        EnumC39946IxT enumC39946IxT = this.A03;
        Boolean bool = this.A04;
        Boolean bool2 = this.A05;
        int iA0A = AbstractC165627oS.A0A(c37842Hyd, fbUserSession, 2);
        C272118f.A01(67690);
        boolean zA00 = JC7.A00(fbUserSession);
        Context contextA00 = C41681s6.A00(c41681s6);
        AbstractC272018e.A05(68672);
        C24750yX.areEqual(contextA00.getPackageName(), "com.facebook.orca");
        boolean z = true;
        if (!C18N.A1X(C1CO.A08(), 36326468317437044L) && !C18N.A1X(C1CO.A03(), 72342307420709478L) && !C18N.A1X(C1CO.A03(), 72342307420775015L)) {
            z = false;
        }
        boolean zA1X = AbstractC22359AkK.A1X(bool);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A012.A0K();
        anonymousClass273A01.A2O(anonymousClass273A012);
        C2IM c2imA05 = C2IK.A05(c41681s6, 0);
        c2imA05.A1B(1);
        AbstractC165607oQ.A1M(c2imA05);
        c2imA05.A2r(z ? 2132022578 : 2132022575);
        c2imA05.A2j(15.0f);
        c2imA05.A2a(18.0f);
        c2imA05.A2u(1);
        c2imA05.A2p(R.attr._name_removed__res_0x7f040424);
        c2imA05.A10(8.0f);
        c2imA05.A11(11.0f);
        c2imA05.A31(EnumC49722Gy.A03);
        AbstractC36438HSt.A1O(c2imA05);
        c2imA05.A2l(1);
        c2imA05.A1a(c41681s6.A0G(C38698IVn.class, "AirbenderStickerKeyboardEditAvatarComponent", new Object[]{Boolean.valueOf(zA1X), enumC39946IxT, bool2}, -1044966933));
        C29Y c29y = C29X.A02;
        AbstractC49322Fi.A00(c2imA05, AbstractC22360AkL.A0V(C61692qy.A01(null, C0RG.A08, "edit_avatar", 2), new C29733DxR(iA0A, bool2, c41681s6, enumC39946IxT, fbUserSession, zA00)));
        AbstractC36436HSr.A1Q(anonymousClass273A01, c2imA05);
        c26uA01.A2O(anonymousClass273A01);
        return c26uA01.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C38711IWa();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C38711IWa c38711IWa = (C38711IWa) abstractC64162vT;
        C24750yX.A0G(c41681s6, 0);
        C37842Hyd c37842Hyd = new C37842Hyd();
        c37842Hyd.A00 = c41681s6;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c38711IWa.A01 = null;
        c38711IWa.A00 = c37842Hyd;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A04, "edit_avatar_button", 1, null, null, this.A00, this.A05, this.A03, this.A02, this.A01};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
