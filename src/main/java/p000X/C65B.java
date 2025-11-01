package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.util.TriState;
import com.facebook.inject.FbInjector;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.business.common.calltoaction.model.AdCallToAction;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.business.inboxads.common.InboxAdsData;
import com.facebook.messaging.business.inboxads.common.InboxAdsImage;
import com.facebook.messaging.business.inboxads.common.InboxAdsItem;
import com.facebook.messaging.business.inboxads.common.InboxAdsMediaInfo;
import com.facebook.messaging.business.inboxads.postclick.fragment.InboxAdsPostClickFragment;
import com.facebook.messaging.business.inboxads.renderstate.InboxAdsPostclickRenderState;
import com.facebook.messaging.dialog.MenuDialogItem;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.quicklog.reliability.CancelReason;
import com.facebook.quicklog.reliability.UserFlowConfig;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import redex.C$StoreFenceHelper;

/* renamed from: X.65B, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C65B extends AbstractC63432tz {
    public static final CallerContext A05 = CallerContext.A0C("InboxAdsSingleLineAdComponentSpec", "InboxAdsSingleLineAdComponent");

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InboxAdsItem A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C65D A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C120375lr A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A04;

    public C65B() {
        super("InboxAdsSingleLineAdComponent");
    }

    public static final AnonymousClass273 A05(C41681s6 c41681s6, MigColorScheme migColorScheme) {
        int iAqa = C18N.A1X(C1CO.A03(), 72341585865547017L) ? migColorScheme.Aqa() : migColorScheme.AjU();
        AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
        C2IJ c2ijA05 = C2II.A05(c41681s6, 0);
        c2ijA05.A2T(2132026176);
        c2ijA05.A2U(C2I4.A02.A00(C41681s6.A00(c41681s6)));
        c2ijA05.A2Q(11.0f);
        c2ijA05.A00.A0L = migColorScheme.BOd();
        c2ijA05.A2R(1);
        c2ijA05.A1Q(new C64X(C0CS.A00(r3, 4.0f), iAqa));
        c2ijA05.A10(4.0f);
        c2ijA05.A11(1.0f);
        anonymousClass273A00.A2O(c2ijA05);
        anonymousClass273A00.A2A("inbox_ad_sponsored");
        A06(anonymousClass273A00, c41681s6, C65K.A0M);
        return anonymousClass273A00;
    }

    public static void A06(AbstractC88894Cm abstractC88894Cm, C41681s6 c41681s6, C65K c65k) {
        abstractC88894Cm.A1a(c41681s6.A0F(C65B.class, "InboxAdsSingleLineAdComponent", new Object[]{c65k}));
        abstractC88894Cm.A1g(c41681s6.A0E(C65B.class, "InboxAdsSingleLineAdComponent", 71235917));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void A07(C41681s6 c41681s6, C4AQ c4aq, C65K c65k) {
        AdCallToAction adCallToAction;
        C65B c65b = (C65B) c4aq;
        C65E c65e = (C65E) c41681s6.A0I().A00();
        InboxAdsItem inboxAdsItem = c65b.A01;
        C120375lr c120375lr = c65b.A03;
        C65D c65d = c65b.A02;
        C65I c65i = c65e.A00;
        C24750yX.A0G(c120375lr, 2);
        C24750yX.A0F(inboxAdsItem);
        C24750yX.A0F(c65i);
        C24750yX.A0F(c65d);
        C24750yX.A0F(c65k);
        boolean zA0Q = C24750yX.A0Q(0, inboxAdsItem, c65i);
        C18O.A1L(c65d, 2, c65k);
        C120355lp c120355lp = c120375lr.A04;
        FbUserSession fbUserSession = c120375lr.A02;
        C0X0 c0x0 = c120375lr.A01;
        InboxAdsData inboxAdsData = inboxAdsItem.A00;
        C24750yX.A0C(inboxAdsData);
        C157777ab c157777ab = (C157777ab) C273418w.A0D(c120355lp.A07);
        C273418w.A0G(c157777ab.A00);
        C0M4 c0m4 = c157777ab.A01.A00;
        c0m4.get();
        int iA00 = C157777ab.A00(inboxAdsData, c157777ab);
        boolean zA00 = C65G.A00(inboxAdsData);
        int iA08 = C18N.A08(C1CO.A0B(C1BN.A02(), 0), 36592206548959848L);
        int iA082 = C18N.A08(C1CO.A08(), 36592206549025385L);
        if (zA00) {
            iA08 = C18N.A08(C1CO.A08(), 36592206549287530L);
            iA082 = C18N.A08(C1CO.A08(), 36592206549353067L);
        }
        int iA002 = C157777ab.A00(inboxAdsData, c157777ab);
        boolean zA002 = C65H.A00(AbstractC121995on.A00(inboxAdsData));
        boolean zA1X = C18N.A1X(C1CO.A08(), 36310731571725596L);
        boolean zA1X2 = C18N.A1X(C1CO.A08(), 36310731571791133L);
        boolean z = (!((MobileConfigUnsafeContext) C1CO.A09(c0m4)).Ac5(36310731572053278L, false) || iA00 == zA0Q || (iA00 == 4 && zA00)) ? false : true;
        boolean zA1X3 = C18N.A1X(C1CO.A08(), 36310731572839715L);
        double dAkJ = ((MobileConfigUnsafeContext) C1CO.A08()).AkJ(37155156503035995L);
        InboxAdsPostclickRenderState inboxAdsPostclickRenderState = new InboxAdsPostclickRenderState();
        inboxAdsPostclickRenderState.A01 = iA002;
        inboxAdsPostclickRenderState.A02 = iA08;
        inboxAdsPostclickRenderState.A03 = iA082;
        inboxAdsPostclickRenderState.A04 = zA002;
        inboxAdsPostclickRenderState.A05 = zA1X2;
        inboxAdsPostclickRenderState.A06 = zA1X;
        inboxAdsPostclickRenderState.A07 = zA00;
        inboxAdsPostclickRenderState.A08 = z;
        inboxAdsPostclickRenderState.A09 = zA1X3;
        inboxAdsPostclickRenderState.A00 = dAkJ;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ImmutableList immutableListA07 = inboxAdsData.A07();
        C24750yX.A0C(immutableListA07);
        if (!immutableListA07.isEmpty() && (adCallToAction = ((InboxAdsMediaInfo) immutableListA07.get(0)).A04) != null) {
            Uri uri = ((CallToAction) adCallToAction).A01;
            if (NPS.A06(uri) && uri != null && uri.getQueryParameter(AbstractC44809L6o.A00(116)) != null && C18N.A1X(C1CO.A08(), 2342159912640917396L)) {
                C120355lp.A00(inboxAdsData, c65d, c65k, c120355lp, inboxAdsPostclickRenderState, c65i);
                J7Z j7z = (J7Z) C273318u.A05(c120355lp.A01, 99189);
                C65D c65d2 = C65D.A03;
                FbInjector.A00();
                j7z.A00(c0x0, fbUserSession, inboxAdsData, c65d2, c65k, null, 0);
                return;
            }
        }
        JWU jwu = (JWU) C273418w.A0D(c120355lp.A06);
        String str = inboxAdsItem.A00.A0F;
        if (jwu.A00 != 0) {
            AbstractC93744aC.A0O(jwu.A02).flowEndCancel(jwu.A00, CancelReason.SYSTEM_CANCELLED);
            jwu.A00 = 0L;
        }
        jwu.A01 = str;
        C0M4 c0m42 = jwu.A02.A00;
        jwu.A00 = ((UserFlowLogger) c0m42.get()).generateNewFlowId(14159159);
        ((UserFlowLogger) c0m42.get()).flowStartIfNotOngoing(jwu.A00, new UserFlowConfig("preclick_click", zA0Q));
        C120355lp.A00(inboxAdsData, c65d, c65k, c120355lp, inboxAdsPostclickRenderState, c65i);
        if (c0x0.A0a("InboxAdsPostClickFragment") == null && C0A8.A01(c0x0)) {
            c0x0.A1I(c120355lp.A02, false);
            InboxAdsPostClickFragment inboxAdsPostClickFragment = new InboxAdsPostClickFragment();
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putParcelable("data", inboxAdsItem);
            bundleA0G.putParcelable("renderState", inboxAdsPostclickRenderState);
            inboxAdsPostClickFragment.setArguments(bundleA0G);
            inboxAdsPostClickFragment.A0x(c0x0, "InboxAdsPostClickFragment");
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        EnumC34131dQ enumC34131dQ;
        String str;
        String str2;
        String str3;
        String str4;
        switch (c89744Gn.A01) {
            case -1932591986:
                C65B c65b = (C65B) c89744Gn.A00.A01;
                FbUserSession fbUserSession = c65b.A00;
                InboxAdsItem inboxAdsItem = c65b.A01;
                C24750yX.A0G(fbUserSession, 1);
                C465423a c465423a = (C465423a) C1C7.A02(null, fbUserSession, 65893);
                AbstractC93754aD.A1J(inboxAdsItem);
                AnonymousClass033 anonymousClass033 = c465423a.A01;
                C65M c65m = (C65M) anonymousClass033.A06(inboxAdsItem.AxD().A04);
                if (c65m != null) {
                    if (((C65J) C273418w.A0D(c465423a.A06)).A00() && (str4 = c65m.A08) != null) {
                        C465423a.A01(c465423a, str4, "Impression Stop", "first_pixel_impression");
                    }
                    inboxAdsItem.AxD();
                    anonymousClass033.A0B(inboxAdsItem.AxD().A04);
                    ((C36831iR) C273418w.A0D(c465423a.A05)).A07(c65m);
                    C65L.A00.A02(c65m);
                    return null;
                }
                return null;
            case -1823397085:
                C2KK c2kk = (C2KK) obj;
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C41681s6 c41681s6 = c1gf.A00;
                int i = c2kk.A04;
                float f = c2kk.A00;
                C65B c65b2 = (C65B) c4aq;
                FbUserSession fbUserSession2 = c65b2.A00;
                InboxAdsItem inboxAdsItem2 = c65b2.A01;
                C24750yX.A0G(c41681s6, 0);
                C24750yX.A0G(fbUserSession2, 1);
                C465423a c465423a2 = (C465423a) C1C7.A02(null, fbUserSession2, 65893);
                float f2 = i / c41681s6.A0C.getResources().getDisplayMetrics().density;
                if (inboxAdsItem2 == null) {
                    C24750yX.A0F(inboxAdsItem2);
                }
                C24750yX.A0G(inboxAdsItem2, 0);
                C65M c65m2 = (C65M) c465423a2.A01.A06(inboxAdsItem2.AxD().A04);
                if (c65m2 != null) {
                    float fMax = Math.max(c65m2.A00, f2);
                    float fMax2 = Math.max(c65m2.A01, f);
                    inboxAdsItem2.AxD();
                    c65m2.A00 = fMax;
                    c65m2.A01 = fMax2;
                    return null;
                }
                return null;
            case -1351902487:
                C1GF c1gf2 = c89744Gn.A00;
                A07(c1gf2.A00, c1gf2.A01, (C65K) c89744Gn.A03[0]);
                return null;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case 71235917:
                C65B c65b3 = (C65B) c89744Gn.A00.A01;
                InboxAdsItem inboxAdsItem3 = c65b3.A01;
                C120375lr c120375lr = c65b3.A03;
                C24750yX.A0G(c120375lr, 2);
                C24750yX.A0F(inboxAdsItem3);
                C24750yX.A0G(inboxAdsItem3, 0);
                C0M4 c0m4 = c120375lr.A03.A00;
                ((C120385ls) c0m4.get()).A01 = new KBB(inboxAdsItem3, c120375lr);
                final Context context = c120375lr.A00;
                MigColorScheme migColorScheme = (MigColorScheme) C273318u.A05(context, 66203);
                final C120385ls c120385ls = (C120385ls) c0m4.get();
                final FbUserSession fbUserSession3 = c120375lr.A02;
                final InboxAdsData inboxAdsData = inboxAdsItem3.A00;
                final C0X0 c0x0 = c120375lr.A01;
                InterfaceC36322HNx interfaceC36322HNx = new InterfaceC36322HNx() { // from class: X.KE0
                    @Override // p000X.InterfaceC36322HNx
                    public final void CIh(InterfaceC36411HRl interfaceC36411HRl) {
                        C120385ls c120385ls2 = c120385ls;
                        FbUserSession fbUserSession4 = fbUserSession3;
                        InboxAdsData inboxAdsData2 = inboxAdsData;
                        C0X0 c0x02 = c0x0;
                        C120385ls.A01(context, c0x02, fbUserSession4, inboxAdsData2, c120385ls2, EnumC113335Tj.A0k, ((C35513Gtc) interfaceC36411HRl).A00);
                        D5Q d5q = c120385ls2.A02;
                        if (d5q != null) {
                            d5q.A01();
                            c120385ls2.A02 = null;
                        }
                    }
                };
                C32799FcA c32799FcAA00 = AbstractC26520Cet.A00(c0x0);
                C24750yX.A0G(migColorScheme, 0);
                c32799FcAA00.A04 = migColorScheme;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (MenuDialogItem menuDialogItem : C120385ls.A00(context, inboxAdsData).A03) {
                    int i2 = menuDialogItem.A03;
                    String string = i2 != 0 ? context.getString(i2) : (String) menuDialogItem.A06;
                    int i3 = menuDialogItem.A02;
                    String str5 = menuDialogItem.A07;
                    switch (i3) {
                        case 29:
                            enumC34131dQ = EnumC34131dQ.A2J;
                            break;
                        case 30:
                            enumC34131dQ = EnumC34131dQ.A1h;
                            break;
                        case 31:
                            enumC34131dQ = EnumC34131dQ.A4U;
                            break;
                        case 32:
                            enumC34131dQ = EnumC34131dQ.A66;
                            break;
                        default:
                            enumC34131dQ = EnumC34131dQ.A4X;
                            break;
                    }
                    arrayListA0t.add(new C35513Gtc(enumC34131dQ, string, str5, i3));
                }
                ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0t);
                C24750yX.A0G(immutableListCopyOf, 0);
                c32799FcAA00.A05 = immutableListCopyOf;
                c32799FcAA00.A03 = interfaceC36322HNx;
                D5Q d5q = new D5Q(c32799FcAA00);
                c120385ls.A02 = d5q;
                d5q.A03();
                return AnonymousClass001.A0K();
            case 645237912:
                C1GF c1gf3 = c89744Gn.A00;
                C65B c65b4 = (C65B) c1gf3.A01;
                C65E c65e = (C65E) c1gf3.A00.A0I().A00();
                FbUserSession fbUserSession4 = c65b4.A00;
                InboxAdsItem inboxAdsItem4 = c65b4.A01;
                C65I c65i = c65e.A00;
                C24750yX.A0G(fbUserSession4, 1);
                C465423a c465423a3 = (C465423a) C1C7.A02(null, fbUserSession4, 65893);
                C24750yX.A0F(inboxAdsItem4);
                C24750yX.A0F(c65i);
                AbstractC93754aD.A1N(inboxAdsItem4, c65i, 1);
                Integer num = C0RG.A0C;
                AnonymousClass033 anonymousClass0332 = c465423a3.A02;
                if (anonymousClass0332.A06(inboxAdsItem4.AxD().A04) == null) {
                    C65M c65mA00 = C465423a.A00(c465423a3, inboxAdsItem4, c65i, num);
                    if (((C65J) C273418w.A0D(c465423a3.A06)).A00() && (str3 = c65mA00.A08) != null) {
                        C465423a.A01(c465423a3, str3, C18M.A00(136), num.intValue() != 0 ? "full_impression" : "no_impression");
                    }
                    inboxAdsItem4.AxD();
                    anonymousClass0332.A0D(inboxAdsItem4.AxD().A04, c65mA00);
                    ((C36831iR) C273418w.A0D(c465423a3.A05)).A05(c65mA00);
                    C124675tw c124675tw = (C124675tw) C273418w.A0D(c465423a3.A04);
                    String str6 = inboxAdsItem4.A00.A0E;
                    synchronized (c124675tw) {
                        c124675tw.A00 = str6;
                    }
                    return null;
                }
                return null;
            case 989973407:
                C65B c65b5 = (C65B) c89744Gn.A00.A01;
                FbUserSession fbUserSession5 = c65b5.A00;
                InboxAdsItem inboxAdsItem5 = c65b5.A01;
                C24750yX.A0G(fbUserSession5, 1);
                C465423a c465423a4 = (C465423a) C1C7.A02(null, fbUserSession5, 65893);
                AbstractC93754aD.A1J(inboxAdsItem5);
                Integer num2 = C0RG.A0C;
                AnonymousClass033 anonymousClass0333 = c465423a4.A02;
                C65M c65m3 = (C65M) anonymousClass0333.A06(inboxAdsItem5.AxD().A04);
                if (c65m3 != null) {
                    if (((C65J) C273418w.A0D(c465423a4.A06)).A00() && (str2 = c65m3.A08) != null) {
                        C465423a.A01(c465423a4, str2, "Impression Stop", num2.intValue() != 0 ? "full_impression" : "no_impression");
                    }
                    inboxAdsItem5.AxD();
                    anonymousClass0333.A0B(inboxAdsItem5.AxD().A04);
                    ((C36831iR) C273418w.A0D(c465423a4.A05)).A06(c65m3);
                    C65L.A00.A02(c65m3);
                    return null;
                }
                return null;
            case 1803022739:
                C1GF c1gf4 = c89744Gn.A00;
                C65B c65b6 = (C65B) c1gf4.A01;
                C65E c65e2 = (C65E) c1gf4.A00.A0I().A00();
                FbUserSession fbUserSession6 = c65b6.A00;
                InboxAdsItem inboxAdsItem6 = c65b6.A01;
                C65I c65i2 = c65e2.A00;
                C24750yX.A0G(fbUserSession6, 1);
                C465423a c465423a5 = (C465423a) C1C7.A02(null, fbUserSession6, 65893);
                C24750yX.A0F(inboxAdsItem6);
                C24750yX.A0F(c65i2);
                AbstractC93754aD.A1N(inboxAdsItem6, c65i2, 1);
                AnonymousClass033 anonymousClass0334 = c465423a5.A01;
                if (anonymousClass0334.A06(inboxAdsItem6.AxD().A04) == null) {
                    C65M c65mA002 = C465423a.A00(c465423a5, inboxAdsItem6, c65i2, C0RG.A00);
                    if (((C65J) C273418w.A0D(c465423a5.A06)).A00() && (str = c65mA002.A08) != null) {
                        C465423a.A01(c465423a5, str, C18M.A00(136), "first_pixel_impression");
                    }
                    inboxAdsItem6.AxD();
                    anonymousClass0334.A0D(inboxAdsItem6.AxD().A04, c65mA002);
                    ((C36831iR) C273418w.A0D(c465423a5.A05)).A04(c65mA002);
                    return null;
                }
                return null;
            default:
                return null;
        }
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C29V c29v;
        C49312Fh c49312FhA05;
        AnonymousClass273 anonymousClass273A05;
        float f;
        AnonymousClass273 anonymousClass273A01;
        C65E c65e = (C65E) c41681s6.A0I().A00();
        FbUserSession fbUserSession = this.A00;
        InboxAdsItem inboxAdsItem = this.A01;
        MigColorScheme migColorScheme = this.A04;
        C65I c65i = c65e.A00;
        C18Q.A0W(fbUserSession, inboxAdsItem, migColorScheme);
        C4A5 c4a5A0o = AbstractC93734aB.A0o(c65i, 4);
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        C65J c65j = (C65J) C1C7.A02(null, fbUserSession, 68681);
        InboxAdsData inboxAdsData = inboxAdsItem.A00;
        C24750yX.A0C(inboxAdsData);
        AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
        EnumC53342Zk enumC53342Zk = c65i.A04 ? EnumC53342Zk.A03 : EnumC53342Zk.A0G;
        C57392hg c57392hgA05 = C56852gf.A05(c41681s6);
        c57392hgA05.A2P(inboxAdsData.A02());
        c57392hgA05.A01.A06 = enumC53342Zk;
        c57392hgA05.A2R(migColorScheme);
        c57392hgA05.A2Q(AbstractC53282Ze.A0A);
        Context context = c41681s6.A0C;
        Resources resources = context.getResources();
        String str = inboxAdsData.A0I;
        c57392hgA05.A2L(AbstractC93744aC.A0l(resources, str, 2132026177));
        c57392hgA05.A2A("inbox_ad_profile");
        A06(c57392hgA05, c41681s6, C65K.A0K);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.END;
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        c57392hgA05.A1s(anonymousClass277, enumC45451zD.A00());
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A05;
        c57392hgA05.A0v(enumC45451zD2.A00());
        c57392hgA05.A0L();
        anonymousClass273A012.A2O(c57392hgA05);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        AnonymousClass273 anonymousClass273A052 = null;
        AnonymousClass273 anonymousClass273A013 = AbstractC474926y.A01(c41681s6, null);
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        if (C18N.A1X(C1CO.A03(), 72341585865612554L)) {
            c2heA05.A2X();
            c29v = C29V.A09;
        } else {
            c2heA05.A2c();
            c29v = C29V.A0C;
        }
        c2heA05.A2n(c29v);
        c2heA05.A2v(false);
        c2heA05.A2q(str);
        c2heA05.A2p(migColorScheme);
        c2heA05.A2g(1);
        c2heA05.A2A("inbox_ad_title");
        c2heA05.A1a(c41681s6.A0F(C65B.class, "InboxAdsSingleLineAdComponent", new Object[]{C65K.A0Q}));
        c2heA05.A1g(c41681s6.A0E(C65B.class, "InboxAdsSingleLineAdComponent", 71235917));
        anonymousClass273A013.A2O(c2heA05);
        ImmutableList immutableListA08 = inboxAdsData.A08();
        EnumC121795oN enumC121795oN = EnumC121795oN.A08;
        if (immutableListA08.contains(enumC121795oN)) {
            c49312FhA05 = C49302Fg.A05(c41681s6, 0);
            c49312FhA05.A2S(c45761zkA0O.A0A(EnumC34131dQ.A0x, migColorScheme.BMz()));
            c49312FhA05.A0a(24.0f);
            c49312FhA05.A0p(24.0f);
            c49312FhA05.A2A("inbox_ad_preclick_verified_badge");
            c49312FhA05.A0L();
            c49312FhA05.A0w(EnumC45451zD.A09.A00());
        } else {
            c49312FhA05 = null;
        }
        anonymousClass273A013.A2O(c49312FhA05);
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) c4a5A0o;
        if (mobileConfigUnsafeContext.Ac4(72341585865678091L) || !immutableListA08.contains(enumC121795oN)) {
            anonymousClass273A05 = A05(c41681s6, migColorScheme);
            anonymousClass273A05.A0w(6.0f);
            anonymousClass273A05.A0L();
        } else {
            anonymousClass273A05 = null;
        }
        anonymousClass273A013.A2O(anonymousClass273A05);
        C28u c28u = C28u.CENTER;
        anonymousClass273A013.A2R(c28u);
        c26uA01.A2O(anonymousClass273A013);
        C2HE c2heA052 = C2H9.A05(c41681s6, 0);
        c2heA052.A2v(false);
        c2heA052.A2q(c65i.A02 == 0 ? AbstractC121995on.A00(inboxAdsData).A0H : inboxAdsData.A0G);
        c2heA052.A2Z();
        c2heA052.A2n(C29V.A0C);
        c2heA052.A2p(migColorScheme);
        c2heA052.A2g(1);
        c2heA052.A2A("inbox_ad_description");
        c2heA052.A1a(c41681s6.A0F(C65B.class, "InboxAdsSingleLineAdComponent", new Object[]{C65K.A0N}));
        c2heA052.A1g(c41681s6.A0E(C65B.class, "InboxAdsSingleLineAdComponent", 71235917));
        EnumC45451zD enumC45451zD3 = EnumC45451zD.A09;
        AbstractC93744aC.A1E(c2heA052, enumC45451zD3);
        c26uA01.A2O(c2heA052);
        AnonymousClass273 anonymousClass273A014 = AbstractC474926y.A01(c41681s6, null);
        if (!mobileConfigUnsafeContext.Ac4(72341585865678091L) && immutableListA08.contains(enumC121795oN)) {
            anonymousClass273A052 = A05(c41681s6, migColorScheme);
            AbstractC93744aC.A1E(anonymousClass273A052, enumC45451zD3);
            anonymousClass273A052.A1s(anonymousClass277, 6.0f);
            anonymousClass273A052.A0L();
        }
        anonymousClass273A014.A2O(anonymousClass273A052);
        C2IJ c2ijA05 = C2II.A05(c41681s6, 0);
        if (c65i.A00 == 1) {
            AdCallToAction adCallToAction = AbstractC121995on.A00(inboxAdsData).A04;
            C24750yX.A0F(adCallToAction);
            c2ijA05.A2W(adCallToAction.A0I);
        } else {
            c2ijA05.A2T(2132026182);
        }
        if (C18N.A1X(C1CO.A03(), 72341585865481480L)) {
            c2ijA05.A2U(C2I4.A02.A00(context));
            f = 15.0f;
        } else {
            c2ijA05.A2U(C2I4.A04.A00(context));
            f = 14.0f;
        }
        c2ijA05.A2Q(f);
        c2ijA05.A00.A0L = migColorScheme.Ac0();
        c2ijA05.A2R(1);
        c2ijA05.A2A("inbox_ad_cta");
        A06(c2ijA05, c41681s6, C65K.A05);
        AbstractC93744aC.A1E(c2ijA05, enumC45451zD3);
        anonymousClass273A014.A2O(c2ijA05);
        c26uA01.A2O(anonymousClass273A014);
        c26uA01.A0Y(1.0f);
        c26uA01.A0Z(1.0f);
        anonymousClass273A012.A2O(c26uA01);
        anonymousClass273A012.A2Q(c28u);
        InboxAdsImage inboxAdsImageA05 = inboxAdsData.A05();
        if (inboxAdsImageA05 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        Uri uriA00 = inboxAdsImageA05.A00();
        if (uriA00 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        int iA00 = C0CS.A00(context, 12.0f);
        AnonymousClass273 anonymousClass273A015 = AbstractC474926y.A01(c41681s6, null);
        C53E c53eA06 = C53C.A06(c41681s6);
        c53eA06.A2P(uriA00);
        c53eA06.A17(2132026175);
        c53eA06.A0p(56.0f);
        c53eA06.A0a(56.0f);
        C53G c53gA00 = C53T.A00(C53F.A0P);
        C62O c62o = new C62O(GradientDrawable.Orientation.TOP_BOTTOM, null);
        c62o.setColor(migColorScheme.Aw9());
        float f2 = iA00;
        c62o.setCornerRadius(f2);
        c53gA00.A07(c62o);
        ((HTF) c53gA00).A05 = C53U.A00(f2);
        c53gA00.A01(InterfaceC84623wX.A01);
        c53eA06.A2R(new C53F(c53gA00));
        c53eA06.A2T(A05);
        anonymousClass273A015.A2O(c53eA06);
        int i = c65i.A01;
        if (i == 0) {
            anonymousClass273A01 = null;
        } else {
            anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
            if (i == 5) {
                anonymousClass273A01.A2R(c28u);
                anonymousClass273A01.A2V();
                C49312Fh c49312FhA052 = C49302Fg.A05(c41681s6, 0);
                c49312FhA052.A2S(c45761zkA0O.A09(EnumC34131dQ.A5m));
                anonymousClass273A01.A2O(c49312FhA052);
                C64X c64x = new C64X(C0CS.A00(context, 12.0f), -16777216);
                c64x.setAlpha(20);
                anonymousClass273A01.A1Q(c64x);
                anonymousClass273A01.A0R();
                anonymousClass273A01.A1v(AnonymousClass277.ALL, 0.0f);
            } else {
                if (i == 1) {
                    C49312Fh c49312FhA053 = C49302Fg.A05(c41681s6, 0);
                    c49312FhA053.A2R(R.drawable.photo_album_12);
                    anonymousClass273A01.A2O(c49312FhA053);
                }
                anonymousClass273A01.A2R(c28u);
                C2IJ c2ijA052 = C2II.A05(c41681s6, 0);
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append(i == 4 ? '+' : "");
                c2ijA052.A2W(AnonymousClass001.A0e(String.valueOf(inboxAdsData.A07().size()), sbA0k));
                c2ijA052.A2U(C2I4.A02.A00(context));
                c2ijA052.A2Q(11.0f);
                C2II c2ii = c2ijA052.A00;
                c2ii.A0L = -1;
                c2ijA052.A2R(1);
                c2ii.A05 = 4.0f;
                c2ii.A0K = ((AbstractC88894Cm) c2ijA052).A02.A03(C01872._name_removed__res_0x7f180048);
                c2ii.A04 = 0.0f;
                c2ii.A03 = 0.0f;
                anonymousClass273A01.A2O(c2ijA052);
                anonymousClass273A01.A0R();
                anonymousClass273A01.A1v(anonymousClass277, 6.0f);
                anonymousClass273A01.A0s(6.0f);
            }
        }
        anonymousClass273A015.A2O(anonymousClass273A01);
        anonymousClass273A015.A2A("inbox_ad_image");
        A06(anonymousClass273A015, c41681s6, C65K.A0H);
        anonymousClass273A015.A0w(EnumC45451zD.A04.A00());
        anonymousClass273A015.A0v(enumC45451zD2.A00());
        anonymousClass273A015.A0Z(0.0f);
        anonymousClass273A012.A2O(anonymousClass273A015);
        anonymousClass273A012.A2R(c28u);
        AbstractC93744aC.A1D(anonymousClass273A012, enumC45451zD);
        anonymousClass273A012.A1Q(AbstractC50172Iv.A00(migColorScheme.BCk()));
        anonymousClass273A012.A2A("inbox_ad");
        A06(anonymousClass273A012, c41681s6, C65K.A0P);
        anonymousClass273A012.A1l(c41681s6.A0C(C65B.class, "InboxAdsSingleLineAdComponent"));
        anonymousClass273A012.A1k(c41681s6.A0E(C65B.class, "InboxAdsSingleLineAdComponent", -1823397085));
        anonymousClass273A012.A1c(c41681s6.A0E(C65B.class, "InboxAdsSingleLineAdComponent", 645237912));
        anonymousClass273A012.A1j(c41681s6.A0E(C65B.class, "InboxAdsSingleLineAdComponent", 989973407));
        anonymousClass273A012.A1f(c41681s6.A09(C65B.class, "InboxAdsSingleLineAdComponent"));
        AnonymousClass271 anonymousClass271 = anonymousClass273A012.A00;
        if (C273418w.A0D(c65j.A01) != TriState.YES || !((FbSharedPreferences) c65j.A00.A00.get()).Ac7(AbstractC205099oB.A01, false)) {
            return anonymousClass271;
        }
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        c26uA012.A2P(anonymousClass271);
        C29Y c29y = C29X.A02;
        C29X c29x = new C29X(new C29X(new C29X(null, new C61672qw(C0RG.A00, 100.0f, 0)), new C61672qw(C0RG.A01, 100.0f, 0)), new C61692qy(C0RG.A0Y, C2GD.ABSOLUTE, 1));
        C196139Mi c196139Mi = new C196139Mi();
        c196139Mi.A00 = fbUserSession;
        c196139Mi.A01 = c29x;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c26uA012.A2P(c196139Mi);
        return c26uA012.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C65E();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0036  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        int i;
        int i2;
        int i3;
        C65E c65e = (C65E) abstractC64162vT;
        FbUserSession fbUserSession = this.A00;
        InboxAdsItem inboxAdsItem = this.A01;
        C24750yX.A0J(fbUserSession, inboxAdsItem);
        C65F c65f = (C65F) AbstractC272018e.A05(101263);
        InboxAdsData inboxAdsData = inboxAdsItem.A00;
        C24750yX.A0C(inboxAdsData);
        C273418w.A0G(c65f.A00);
        if (C65H.A00(AbstractC121995on.A00(inboxAdsData))) {
            i = C18N.A1X(C1CO.A08(), 36310731570480409L) ? 1 : 0;
        }
        if (AbstractC121995on.A00(inboxAdsData).A06 != null) {
            i2 = 5;
        } else {
            inboxAdsData.A07().size();
            i2 = 0;
        }
        Boolean bool = inboxAdsData.A0A;
        C24750yX.A0C(bool);
        boolean zBooleanValue = bool.booleanValue();
        String str = AbstractC121995on.A00(inboxAdsData).A0H;
        if (str != null) {
            i3 = str.length() == 0 ? 1 : 0;
        }
        C65I c65i = new C65I();
        c65i.A00 = i;
        c65i.A01 = i2;
        c65i.A04 = zBooleanValue;
        c65i.A02 = i3;
        c65i.A03 = 9;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c65e.A00 = c65i;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A04, this.A00, this.A01, this.A03, this.A02};
    }
}
