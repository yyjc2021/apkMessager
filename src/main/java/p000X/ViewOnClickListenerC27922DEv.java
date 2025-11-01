package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingCommunityType;
import com.facebook.messaging.integrity.frx.proactivewarning.model.ProactiveWarningInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.quicksnap.creation.composer.MsgrQuicksnapComposerFragment;
import com.facebook.messaging.wellbeing.supportinclusion.plugins.proactivewarning.threadviewbanner.ProactiveWarningThreadViewBanner;
import com.facebook.resources.p103ui.FbFrameLayout;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function0;

/* renamed from: X.DEv */
/* loaded from: classes6.dex */
public final class ViewOnClickListenerC27922DEv implements View.OnClickListener {

    /* renamed from: $t */
    public final int f1181$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public ViewOnClickListenerC27922DEv(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f1181$t = i;
        this.A01 = obj2;
        this.A00 = obj;
        this.A03 = obj3;
        this.A02 = obj4;
    }

    /* JADX WARN: Removed duplicated region for block: B:230:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x039c A[PHI: r9
      0x039c: PHI (r9v4 java.lang.Long) = (r9v3 java.lang.Long), (r9v8 java.lang.Long) binds: [B:232:0x0399, B:221:0x033e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:237:0x03a0 A[PHI: r8 r9
      0x03a0: PHI (r8v5 boolean) = (r8v4 boolean), (r8v7 boolean), (r8v7 boolean) binds: [B:235:0x039d, B:224:0x0346, B:226:0x034d] A[DONT_GENERATE, DONT_INLINE]
      0x03a0: PHI (r9v5 java.lang.Long) = (r9v4 java.lang.Long), (r9v7 java.lang.Long), (r9v7 java.lang.Long) binds: [B:235:0x039d, B:224:0x0346, B:226:0x034d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:242:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x05b1  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        int iA05;
        int i;
        String string;
        C62112rg c62112rgA01;
        Long l;
        boolean zA15;
        String string2;
        Name name;
        ThreadKey threadKey;
        ThreadKey threadKey2;
        int i2;
        View.OnClickListener onClickListenerA01;
        Intent intentPutExtra;
        Intent intentPutExtra2;
        int i3;
        String strA00;
        switch (this.f1181$t) {
            case 0:
                int iA052 = C0DX.A05(597539044);
                C273418w.A0G((C273418w) this.A00);
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                try {
                    Uri uriA04 = C0C4.A04(C18O.A0l(C1CO.A0A(fbUserSession), C18M.A00(1391), 36884002327430649L));
                    if (uriA04 != null) {
                        ((C187228rQ) AbstractC165617oR.A0o(this.A02)).A04(AbstractC480329m.A00((InterfaceC881248q) this.A03), uriA04, fbUserSession, EnumC93794aH.A0b);
                    }
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                C0DX.A0B(-95645904, iA052);
                return;
            case 1:
                iA05 = C0DX.A05(1977328346);
                ((GRh) C273418w.A0D(((C22750Ar1) this.A03).A04)).A04((FbUserSession) this.A01, C0RG.A0C, (Integer) this.A02, false);
                C26797Cji c26797Cji = (C26797Cji) AbstractC272018e.A05(82443);
                CommunityMessagingCommunityType communityMessagingCommunityType = (CommunityMessagingCommunityType) this.A00;
                LinkedHashMap linkedHashMapA07 = C05A.A07(AbstractC93754aD.A1b("left_nav", "2"));
                linkedHashMapA07.put("section", communityMessagingCommunityType.ordinal() != 1 ? "facebook_groups" : "messenger_standalone_communities");
                AbstractC22357AkI.A0S(c26797Cji.A00).A03(new CommunityMessagingLoggerModel(null, null, null, null, null, null, "ia_inbox", "messenger", "manage_communities_open", null, null, linkedHashMapA07));
                InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
                C24750yX.A0G(interfaceC875145mA00, 0);
                if (interfaceC875145mA00.Baj()) {
                    Bundle bundleA0G = C18N.A0G();
                    bundleA0G.putBoolean("ARG_SHOW_HIDDEN_COMMUNITY_WARNING", false);
                    bundleA0G.putInt("ARG_COMMUNITY_TYPE_ENTRY_POINT", communityMessagingCommunityType.value);
                    C23373B5u c23373B5u = new C23373B5u();
                    c23373B5u.setArguments(bundleA0G);
                    interfaceC875145mA00.DA5(c23373B5u, C23373B5u.__redex_internal_original_name);
                }
                i = -391174338;
                break;
            case 2:
                iA05 = C0DX.A05(-1546086200);
                User user = (User) this.A02;
                if (user != null) {
                    C27763D2y c27763D2y = (C27763D2y) this.A03;
                    FbUserSession fbUserSession2 = (FbUserSession) this.A01;
                    Context context = (Context) this.A00;
                    C28051Cd c28051Cd = C27763D2y.A02;
                    C273418w.A0J(c27763D2y.A00, C28534DcO.A00(context, 34), ((C112695Px) C273318u.A05(context, 82912)).A04(fbUserSession2, user, false));
                }
                i = 1727095832;
                break;
            case 3:
                iA05 = C0DX.A05(-748583556);
                GTB gtb = (GTB) AbstractC165617oR.A0o(this.A03);
                FbUserSession fbUserSession3 = (FbUserSession) this.A01;
                Context context2 = (Context) this.A00;
                AbstractC22360AkL.A1B((C273418w) this.A02, fbUserSession3);
                gtb.A0D(context2, C0C4.A04(C18O.A0k(C1CO.A08(), 36885475494659705L)), fbUserSession3, EnumC93794aH.A0Y);
                i = 844655188;
                break;
            case 4:
                iA05 = C0DX.A05(1366429847);
                Context context3 = (Context) this.A00;
                C5Rw.A01(C2BG.A00, CallerContext.A0B("ThreadSettingsCreateGroupAdvancedCryptoRow"), (C5Rw) C273318u.A05(context3, 99300), (ThreadKey) this.A02, false, true).A03(new DLx(4, context3, this.A03, this.A01));
                i = 1752099917;
                break;
            case 5:
                iA05 = C0DX.A05(413091937);
                DAO dao = (DAO) AbstractC165617oR.A0o(this.A01);
                ThreadSummary threadSummary = (ThreadSummary) this.A03;
                ThreadKey threadKey3 = null;
                if (threadSummary == null || (l = threadSummary.A1Y) == null) {
                    string = null;
                    if (threadSummary != null) {
                    }
                    c62112rgA01 = DAO.A01(dao);
                    if (c62112rgA01.isSampled()) {
                        c62112rgA01.A0I("view_name");
                        c62112rgA01.A0F("action_type");
                        DAO.A03(AbstractC22361AkM.A0A(c62112rgA01, threadKey3, "THREAD_DETAILS_MESSAGE_PERMISSION"), c62112rgA01, threadKey3, string);
                        AbstractC22360AkL.A16(c62112rgA01, threadKey3 != null ? AbstractC165627oS.A1V(threadKey3.A15() ? 1 : 0) : false);
                    }
                    ((InterfaceC30127E9n) this.A02).Cfy(1027);
                    i = 767713897;
                    break;
                } else {
                    string = l.toString();
                }
                threadKey3 = threadSummary.A0i;
                c62112rgA01 = DAO.A01(dao);
                if (c62112rgA01.isSampled()) {
                }
                ((InterfaceC30127E9n) this.A02).Cfy(1027);
                i = 767713897;
                break;
            case 6:
                iA05 = C0DX.A05(969197673);
                InterfaceC875145m interfaceC875145mA002 = AbstractC44921yC.A00(view);
                if (interfaceC875145mA002.Baj()) {
                    ThreadSummary threadSummary2 = (ThreadSummary) this.A03;
                    User user2 = (User) this.A02;
                    Context context4 = (Context) this.A00;
                    Long lA0k = null;
                    if (threadSummary2 != null && (threadKey2 = threadSummary2.A0i) != null) {
                        lA0k = AbstractC22356AkH.A0k(threadKey2);
                    } else if (threadSummary2 == null) {
                        zA15 = false;
                        if (threadSummary2 != null) {
                            threadKey = threadSummary2.A0i;
                            if (threadKey == null && threadKey.A1C()) {
                                string2 = context4.getString(2132020012);
                            } else if (user2 != null || ((string2 = (name = user2.A0a).firstName) == null && (string2 = name.displayName) == null)) {
                                string2 = "";
                            }
                            C24750yX.A0F(string2);
                            boolean zA1X = C18N.A1X(C1CO.A08(), 36321013708964919L);
                            Bundle bundleA0C = AbstractC22356AkH.A0C(string2, 2);
                            if (lA0k != null) {
                                throw AnonymousClass001.A0O();
                            }
                            bundleA0C.putLong("thread_key", lA0k.longValue());
                            bundleA0C.putBoolean("is_advanced_crypto", zA15);
                            bundleA0C.putString("first_name", string2);
                            bundleA0C.putBoolean("disappearing_message_exception_enabled", zA1X);
                            C25725C6x c25725C6x = new C25725C6x();
                            c25725C6x.setArguments(bundleA0C);
                            interfaceC875145mA002.DA6(c25725C6x, C0RG.A0u, "read_receipt_fragment_content_tag");
                        }
                    }
                    ThreadKey threadKey4 = threadSummary2.A0i;
                    if (threadKey4 != null) {
                        zA15 = threadKey4.A15();
                    }
                    threadKey = threadSummary2.A0i;
                    if (threadKey == null) {
                        if (user2 != null) {
                            string2 = "";
                            C24750yX.A0F(string2);
                            boolean zA1X2 = C18N.A1X(C1CO.A08(), 36321013708964919L);
                            Bundle bundleA0C2 = AbstractC22356AkH.A0C(string2, 2);
                            if (lA0k != null) {
                            }
                        }
                    }
                }
                i = 35509507;
                break;
            case 7:
                iA05 = C0DX.A05(413210296);
                C24689Bjq c24689Bjq = (C24689Bjq) this.A03;
                boolean z = c24689Bjq.A06;
                EBD ebd = (EBD) this.A00;
                EnumC25968CLo enumC25968CLo = (EnumC25968CLo) this.A01;
                if (z) {
                    C41681s6 c41681s6A0R = AbstractC22353AkE.A0R(this.A02);
                    ThreadKey threadKey5 = c24689Bjq.A01;
                    C24750yX.A0F(view);
                    C28181DPf c28181DPf = (C28181DPf) ebd;
                    int iA04 = AbstractC93754aD.A04(c41681s6A0R, threadKey5, 1);
                    C24750yX.A0G(view, 3);
                    C122035or c122035or = (C122035or) C272118f.A01(98402);
                    C06I c06i = (C06I) C272118f.A01(3);
                    Intent intentA05 = c122035or.A05(threadKey5, EnumC28021Bz.A2T);
                    intentA05.putExtra(C18M.A00(114), threadKey5.A0z());
                    int iOrdinal = enumC25968CLo.ordinal();
                    String strA002 = AbstractC76793hO.A00(15);
                    String strA003 = AbstractC76793hO.A00(92);
                    if (iOrdinal != 0) {
                        if (iOrdinal == 1) {
                            C118315hS.A07(172);
                            intentPutExtra2 = intentA05.putExtra(strA003, true);
                            i3 = 82;
                        } else if (iOrdinal == iA04) {
                            C118315hS.A07(173);
                            intentPutExtra2 = intentA05.putExtra(strA003, true);
                            i3 = 443;
                        } else if (iOrdinal == 3) {
                            C118315hS.A07(174);
                            intentPutExtra2 = intentA05.putExtra(strA003, true);
                            strA00 = "create_poll";
                            intentPutExtra = intentPutExtra2.putExtra(strA00, true);
                        } else {
                            if (iOrdinal != 4) {
                                throw C18N.A16();
                            }
                            C118315hS.A07(175);
                            C2MQ c2mq = new C2MQ();
                            c2mq.A0i = threadKey5;
                            c2mq.A0c = EnumC28011By.A0M;
                            String strValueOf = String.valueOf(new ThreadSummary(c2mq).Aqk().A06.A00);
                            if (strValueOf == null) {
                                throw AnonymousClass001.A0O();
                            }
                            GSl.A02(C41681s6.A00(c41681s6A0R), view, c28181DPf.A00, FLX.A05, threadKey5, "thread_view", strValueOf);
                        }
                        strA00 = AbstractC76793hO.A00(i3);
                        intentPutExtra = intentPutExtra2.putExtra(strA00, true);
                    } else {
                        C118315hS.A07(171);
                        intentPutExtra = intentA05.putExtra(AbstractC76793hO.A00(164), true).putExtra(strA003, true);
                    }
                    intentPutExtra.putExtra(strA002, false);
                    c06i.A06().A0B(c41681s6A0R.A0C, intentA05);
                } else {
                    InterfaceC30126E9m interfaceC30126E9m = c24689Bjq.A04;
                    ThreadKey threadKey6 = c24689Bjq.A01;
                    C41681s6 c41681s6A0R2 = AbstractC22353AkE.A0R(this.A02);
                    C24750yX.A0F(view);
                    int iA042 = AbstractC93754aD.A04(interfaceC30126E9m, threadKey6, 1);
                    C24750yX.A0G(c41681s6A0R2, 3);
                    C24750yX.A0G(view, 4);
                    int iOrdinal2 = enumC25968CLo.ordinal();
                    if (iOrdinal2 == 0) {
                        C118315hS.A07(171);
                        i2 = 83;
                    } else if (iOrdinal2 == 1) {
                        C118315hS.A07(172);
                        i2 = 84;
                    } else if (iOrdinal2 == iA042) {
                        C118315hS.A07(173);
                        i2 = 82;
                    } else if (iOrdinal2 == 3) {
                        C118315hS.A07(174);
                        i2 = 81;
                    } else {
                        if (iOrdinal2 != 4) {
                            throw C18N.A16();
                        }
                        C118315hS.A07(175);
                        onClickListenerA01 = new ViewOnClickListenerC27922DEv(8, c41681s6A0R2, threadKey6, ebd, view);
                        onClickListenerA01.onClick(view);
                    }
                    onClickListenerA01 = DFH.A01(interfaceC30126E9m, i2);
                    onClickListenerA01.onClick(view);
                }
                i = -1156287886;
                break;
            case 8:
                iA05 = C0DX.A05(843057373);
                C2MQ c2mq2 = new C2MQ();
                ThreadKey threadKey7 = (ThreadKey) this.A01;
                c2mq2.A02(threadKey7);
                c2mq2.A0c = EnumC28011By.A0M;
                String strValueOf2 = String.valueOf(new ThreadSummary(c2mq2).Aqk().A06.A00);
                if (strValueOf2 == null) {
                    IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
                    C0DX.A0B(-1931577047, iA05);
                    throw illegalStateExceptionA0O;
                }
                C272118f.A01(147936);
                FbUserSession fbUserSession4 = ((C28181DPf) this.A03).A00;
                Context contextA03 = AbstractC22354AkF.A03(this.A00);
                View view2 = (View) this.A02;
                FLX flx = FLX.A05;
                C24750yX.A0G(fbUserSession4, 0);
                ((EBI) AbstractC272018e.A05(81953)).DAS(contextA03, fbUserSession4, AbstractC44921yC.A00(view2), flx, threadKey7, "thread_view", strValueOf2);
                i = -2092579901;
                break;
            case 9:
                iA05 = C0DX.A05(409431330);
                ((InterfaceC880948m) this.A01).ADv(null);
                MsgrQuicksnapComposerFragment msgrQuicksnapComposerFragment = (MsgrQuicksnapComposerFragment) this.A03;
                ViewGroup viewGroup = (ViewGroup) this.A00;
                FbFrameLayout fbFrameLayout = (FbFrameLayout) this.A02;
                C24750yX.A0F(fbFrameLayout);
                MsgrQuicksnapComposerFragment.A09(viewGroup, msgrQuicksnapComposerFragment, fbFrameLayout);
                i = -1906434013;
                break;
            case 10:
                iA05 = C0DX.A05(-218988530);
                C24640Bj3 c24640Bj3 = (C24640Bj3) this.A03;
                C49D c49d = (C49D) this.A02;
                C24750yX.A0F(view);
                C2JG c2jg = (C2JG) this.A01;
                GQ3 gq3A0f = AbstractC22359AkK.A0f();
                c2jg.A05(E1X.A00);
                EOX eoxA01 = gq3A0f.A01(view, c24640Bj3.A05);
                for (EnumC25947CKt enumC25947CKt : EnumC25947CKt.values()) {
                    K2O k2o = eoxA01.A04;
                    int iOrdinal3 = enumC25947CKt.ordinal();
                    k2o.add(0, iOrdinal3, iOrdinal3, AbstractC480029j.A08(c49d, enumC25947CKt.labelId));
                }
                eoxA01.A01 = new C27942DFp(c24640Bj3, c2jg, 2);
                ((JY9) eoxA01).A00 = new C34531Gb3(c2jg, 2);
                eoxA01.A01();
                i = -1268128913;
                break;
            case 11:
                iA05 = C0DX.A05(95186003);
                C24429Bfe c24429Bfe = (C24429Bfe) this.A03;
                C479229a c479229a = (C479229a) this.A02;
                C24750yX.A0F(view);
                C2JG c2jg2 = (C2JG) this.A01;
                GQ3 gq3A0f2 = AbstractC22359AkK.A0f();
                c2jg2.A05(C29910E1d.A00);
                EOX eoxA012 = gq3A0f2.A01(view, c24429Bfe.A03);
                for (CLZ clz : CLZ.values()) {
                    eoxA012.A04.add(0, clz.f1144id, 0, AbstractC480029j.A08(c479229a, clz.labelId));
                }
                eoxA012.A01 = new C27942DFp(c24429Bfe, c2jg2, 3);
                ((JY9) eoxA012).A00 = new C34531Gb3(c2jg2, 3);
                eoxA012.A01();
                i = 532067645;
                break;
            case 12:
                iA05 = C0DX.A05(601465156);
                ProactiveWarningThreadViewBanner proactiveWarningThreadViewBanner = (ProactiveWarningThreadViewBanner) this.A03;
                CZC czc = (CZC) C273418w.A0D(proactiveWarningThreadViewBanner.A0B);
                FbUserSession fbUserSession5 = proactiveWarningThreadViewBanner.A06;
                ThreadSummary threadSummary3 = (ThreadSummary) this.A02;
                ProactiveWarningInfo proactiveWarningInfo = (ProactiveWarningInfo) this.A01;
                C141496jf c141496jf = proactiveWarningThreadViewBanner.A03;
                Fragment fragmentApi = proactiveWarningThreadViewBanner.A0G.Api();
                C0X0 childFragmentManager = fragmentApi != null ? fragmentApi.getChildFragmentManager() : null;
                C82h c82h = proactiveWarningThreadViewBanner.A00;
                czc.A00(childFragmentManager, fbUserSession5, c82h != null ? c82h.A00 : null, proactiveWarningInfo, threadSummary3, c141496jf, (Function0) this.A00);
                i = -242460760;
                break;
            default:
                iA05 = C0DX.A05(-1156752937);
                ProactiveWarningThreadViewBanner proactiveWarningThreadViewBanner2 = (ProactiveWarningThreadViewBanner) this.A03;
                CZC czc2 = (CZC) C273418w.A0D(proactiveWarningThreadViewBanner2.A0B);
                FbUserSession fbUserSession6 = proactiveWarningThreadViewBanner2.A06;
                ThreadSummary threadSummary4 = (ThreadSummary) this.A02;
                ProactiveWarningInfo proactiveWarningInfo2 = (ProactiveWarningInfo) this.A01;
                C141496jf c141496jf2 = proactiveWarningThreadViewBanner2.A03;
                Function0 function0 = (Function0) this.A00;
                czc2.A02(fbUserSession6, threadSummary4);
                if (function0 != null) {
                    function0.invoke();
                }
                ((D9C) C273418w.A0D(czc2.A02)).A03(fbUserSession6, threadSummary4, EnumC113315Th.A0H, proactiveWarningInfo2.A02);
                if (c141496jf2 != null) {
                    c141496jf2.A05(C0RG.A00);
                }
                i = 1616337601;
                break;
        }
        C0DX.A0B(i, iA05);
    }
}
