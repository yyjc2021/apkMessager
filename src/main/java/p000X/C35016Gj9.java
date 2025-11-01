package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.UriMatcher;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.bloks.messenger.launcher.MSGBloksBottomSheetBehavior;
import com.facebook.messaging.business.common.calltoaction.CallToActionContextParams;
import com.facebook.messaging.business.common.calltoaction.model.AdCallToAction;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.quickpromotion.chatentity.plugins.cta.linkhandling.ChatEntityLinkHandlingWhitelistImplementation;
import com.facebook.systrace.Systrace;
import com.facebook.xapp.messaging.browser.model.MessengerWebViewParams;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gj9 */
/* loaded from: classes7.dex */
public final class C35016Gj9 implements InterfaceC36336HOl {
    public UriMatcher A00;
    public C1Ae A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public Map A05;
    public Set A06;

    @Override // p000X.InterfaceC36336HOl
    public C3jX AdM() {
        return C3jX.A0D;
    }

    /* JADX WARN: Removed duplicated region for block: B:195:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x01bd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:325:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x03a4  */
    @Override // p000X.InterfaceC36336HOl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean BQ4(Context context, FbUserSession fbUserSession, CallToActionContextParams callToActionContextParams, CallToAction callToAction) throws NumberFormatException {
        C1YE c1ye;
        boolean z;
        long j;
        ThreadKey threadKey;
        String str;
        C46077Lpe c46077LpeA01;
        boolean zA00;
        long j2;
        ThreadKey threadKey2;
        String authority;
        String str2;
        MessengerWebViewParams messengerWebViewParams;
        int iMatch;
        CallToActionContextParams callToActionContextParams2 = callToActionContextParams;
        C24750yX.A0G(context, 0);
        AbstractC93764aE.A0j(1, fbUserSession, callToAction, callToActionContextParams2);
        Uri uri = callToAction.A01;
        if (uri == null && (uri = callToAction.A00) == null) {
            return false;
        }
        boolean zA1X = C18N.A1X(C1CO.A08(), 36319046614924177L);
        if (C24750yX.areEqual(uri.getScheme(), "fb-messenger-secure") && C24750yX.areEqual(uri.getHost(), AbstractC93724aA.A00(43))) {
            ThreadKey threadKey3 = callToActionContextParams2.A06;
            Intent intentA0C = AbstractC93734aB.A0C();
            intentA0C.setData(uri);
            intentA0C.putExtra(AbstractC76793hO.A00(181), threadKey3);
            AbstractC10200Or.A09(context, intentA0C);
            return true;
        }
        C33646FtA c33646FtA = (C33646FtA) C1Y5.A00("com_facebook_messaging_business_common_calltoaction_plugins_interfaces_linkhandlingwhitelist_LinkHandlingWhitelistInterfaceSpec", "All", new Object[]{context, fbUserSession, uri, callToActionContextParams2.A05});
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C4A5 c4a5A03 = C1CO.A03();
        if (!NPS.A06(uri)) {
            if (C24750yX.A0W(C33651cP.A1C, 1, C24750yX.A03(uri))) {
                if (C24750yX.A0W(C33651cP.A0R, 1, C24750yX.A03(uri))) {
                    if (!C24750yX.A0W("instagram://", 1, C24750yX.A04(C24750yX.A03(uri))) && (uri.getAuthority() == null || !C24750yX.areEqual(uri.getAuthority(), "storiestab"))) {
                        GJ9 gj9 = c33646FtA.A00;
                        AtomicInteger atomicIntegerA15 = C18N.A15();
                        c1ye = gj9.A05;
                        c1ye.A05("messaging.business.common.calltoaction.linkhandlingwhitelist.LinkHandlingWhitelistInterfaceSpec", "isWhitelisted");
                        try {
                            if (GJ9.A00(gj9)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.business.common.calltoaction.linkhandlingwhitelist.messengerkidslinkhandlingwhitelist.MessengerKidsLinkHandlingWhitelist", "isWhitelisted");
                                zA00 = true;
                                j2 = c1ye.A00;
                                if (Systrace.A0F(j2)) {
                                    C0CT.A00(j2, 820237276);
                                }
                                if (!zA00) {
                                    authority = uri.getAuthority();
                                    if (authority != null || !AbstractC12100Xa.A15(AbstractC141906kR.A00, authority) || !C18N.A1X(c4a5A03, 72339614475487497L)) {
                                        GJL gjl = new GJL(callToActionContextParams2);
                                        str2 = callToAction.A0F;
                                        if (str2 != null) {
                                            gjl.A0C = str2;
                                        }
                                        messengerWebViewParams = callToAction.A0A;
                                        if (messengerWebViewParams != null) {
                                            gjl.A0A = messengerWebViewParams;
                                            callToActionContextParams2 = new CallToActionContextParams(gjl);
                                        }
                                        iMatch = this.A00.match(uri);
                                        AbstractC32952Ffu abstractC32952Ffu = (AbstractC32952Ffu) AbstractC93744aC.A0h(this.A05, iMatch);
                                        if (iMatch == -1 && abstractC32952Ffu != null && abstractC32952Ffu.A03((Context) C273418w.A0D(this.A02), uri, fbUserSession, callToActionContextParams2, callToAction)) {
                                            return true;
                                        }
                                        return ((GSD) C273418w.A0D(this.A03)).A05((Context) C273418w.A0D(this.A02), C24750yX.A03(uri));
                                    }
                                }
                            } else {
                                if (!GJ9.A01(gj9)) {
                                    authority = uri.getAuthority();
                                    if (authority != null) {
                                    }
                                    GJL gjl2 = new GJL(callToActionContextParams2);
                                    str2 = callToAction.A0F;
                                    if (str2 != null) {
                                    }
                                    messengerWebViewParams = callToAction.A0A;
                                    if (messengerWebViewParams != null) {
                                    }
                                    iMatch = this.A00.match(uri);
                                    AbstractC32952Ffu abstractC32952Ffu2 = (AbstractC32952Ffu) AbstractC93744aC.A0h(this.A05, iMatch);
                                    if (iMatch == -1) {
                                    }
                                    return ((GSD) C273418w.A0D(this.A03)).A05((Context) C273418w.A0D(this.A02), C24750yX.A03(uri));
                                }
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.quickpromotion.chatentity.cta.linkhandling.ChatEntityLinkHandlingWhitelistImplementation", "isWhitelisted");
                                try {
                                    try {
                                        ChatEntityLinkHandlingWhitelistImplementation chatEntityLinkHandlingWhitelistImplementation = gj9.A06;
                                        C272118f.A01(68133);
                                        Message message = chatEntityLinkHandlingWhitelistImplementation.A03;
                                        zA00 = C51682Qq.A00((message == null || (threadKey2 = message.A0V) == null) ? null : C18O.A0g(threadKey2));
                                        j2 = c1ye.A00;
                                        if (Systrace.A0F(j2)) {
                                            C0CT.A00(j2, 820237276);
                                        }
                                        if (!zA00) {
                                        }
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                }
                            }
                        } finally {
                        }
                    }
                }
            }
        }
        C4A5 c4a5A032 = C1CO.A03();
        GJ9 gj92 = c33646FtA.A00;
        AtomicInteger atomicIntegerA152 = C18N.A15();
        c1ye = gj92.A05;
        c1ye.A05("messaging.business.common.calltoaction.linkhandlingwhitelist.LinkHandlingWhitelistInterfaceSpec", "maybeHandleUri");
        try {
            if (GJ9.A00(gj92)) {
                atomicIntegerA152.getAndIncrement();
                c1ye.A04("messaging.business.common.calltoaction.linkhandlingwhitelist.messengerkidslinkhandlingwhitelist.MessengerKidsLinkHandlingWhitelist", "maybeHandleUri");
                z = false;
                j = c1ye.A00;
                if (Systrace.A0F(j)) {
                    C0CT.A00(j, 820237276);
                }
                if (z) {
                    return true;
                }
            } else if (GJ9.A01(gj92)) {
                atomicIntegerA152.getAndIncrement();
                c1ye.A04("messaging.quickpromotion.chatentity.cta.linkhandling.ChatEntityLinkHandlingWhitelistImplementation", "maybeHandleUri");
                try {
                    try {
                        ChatEntityLinkHandlingWhitelistImplementation chatEntityLinkHandlingWhitelistImplementation2 = gj92.A06;
                        C272118f.A01(68133);
                        C273418w c273418wA00 = C27791Ba.A00(chatEntityLinkHandlingWhitelistImplementation2.A00, 131688);
                        Message message2 = chatEntityLinkHandlingWhitelistImplementation2.A03;
                        if (C51682Qq.A00((message2 == null || (threadKey = message2.A0V) == null) ? null : C18O.A0g(threadKey))) {
                            ((C32936FfS) C273418w.A0D(c273418wA00)).A00(chatEntityLinkHandlingWhitelistImplementation2.A01, chatEntityLinkHandlingWhitelistImplementation2.A02);
                            z = true;
                        } else {
                            z = false;
                        }
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                        if (z) {
                        }
                    } catch (Exception e2) {
                        throw e2;
                    }
                } finally {
                }
            }
            if (NPS.A06(uri) && uri.getQueryParameter(AbstractC44809L6o.A00(116)) != null && (callToAction instanceof AdCallToAction) && (str = ((AdCallToAction) callToAction).A00) != null && (c46077LpeA01 = NP6.A01(uri)) != null) {
                String str3 = c46077LpeA01.A00;
                String str4 = c46077LpeA01.A01;
                if (!NP6.A05(context, uri, str3, str4, c46077LpeA01.A04, str)) {
                    G56 g56 = (G56) AbstractC272018e.A07(context, 98445);
                    C0X0 c0x0 = callToActionContextParams2.A01;
                    if (c0x0 != null) {
                        C35688Gym c35688Gym = new C35688Gym(fbUserSession, g56, c46077LpeA01, str);
                        String str5 = c46077LpeA01.A01;
                        String str6 = c46077LpeA01.A00;
                        NNP nnpA00 = ((C48230Mwg) AbstractC272018e.A05(101228)).A00(null, new C23951BSo(str5, str6, str, 8, 6));
                        TN5 tn5A00 = AbstractC58504TJx.A00(str5);
                        C0M4 c0m4 = g56.A01.A00;
                        ((C34169GAk) c0m4.get()).A00 = false;
                        String str7 = c46077LpeA01.A02;
                        String str8 = c46077LpeA01.A03;
                        String str9 = c46077LpeA01.A04;
                        C35689Gyn c35689Gyn = new C35689Gyn();
                        c35689Gyn.A00 = fbUserSession;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        tn5A00.A02(context, c35688Gym, (InterfaceC60123U9b) C273418w.A0D(g56.A04), c35689Gyn, nnpA00, str7, str6, str5, str, str8, str9);
                        C44827L7j c44827L7jA06 = AbstractC76803hP.A06();
                        HXU.A00(context);
                        N3I n3iA0D = AbstractC165607oQ.A0D("com.bloks.www.bloks_unified_application_direct_install");
                        n3iA0D.A02("app_id", str6);
                        n3iA0D.A02("dso_id", str5);
                        n3iA0D.A02(AbstractC44809L6o.A00(12), str);
                        n3iA0D.A02("auto_open_enabled", String.valueOf(((C34169GAk) c0m4.get()).A00()));
                        c44827L7jA06.A0A(context, c0x0, new MSGBloksBottomSheetBehavior(true, true, true), null, n3iA0D.A00(), 20, 100);
                        NP6.A03(context, null, str3, str4, str);
                        ((C55872ea) C272118f.A01(16816)).A0C();
                        return true;
                    }
                }
            }
            if (zA1X) {
                if (C24750yX.A0W(C33651cP.A1C, 1, C24750yX.A03(uri))) {
                    if (!C24750yX.A0W(C33651cP.A0R, 1, C24750yX.A03(uri)) && !C0Nt.A04(context.getPackageManager(), "com.facebook.katana")) {
                        return false;
                    }
                }
            }
            if (C24750yX.A0W("instagram://", 1, C24750yX.A04(C24750yX.A03(uri))) && C18N.A1X(c4a5A032, 72339610180520200L) && !C0Nt.A04(context.getPackageManager(), "com.instagram.android")) {
                return false;
            }
            atomicIntegerA152.getAndIncrement();
            c1ye = gj92.A05;
            c1ye.A05("messaging.business.common.calltoaction.linkhandlingwhitelist.LinkHandlingWhitelistInterfaceSpec", "maybeLogLinkClick");
            try {
                if (GJ9.A00(gj92)) {
                    atomicIntegerA152.getAndIncrement();
                    c1ye.A04("messaging.business.common.calltoaction.linkhandlingwhitelist.messengerkidslinkhandlingwhitelist.MessengerKidsLinkHandlingWhitelist", "maybeLogLinkClick");
                }
                if (GJ9.A01(gj92)) {
                    atomicIntegerA152.getAndIncrement();
                    c1ye.A04("messaging.quickpromotion.chatentity.cta.linkhandling.ChatEntityLinkHandlingWhitelistImplementation", "maybeLogLinkClick");
                    try {
                        try {
                            ChatEntityLinkHandlingWhitelistImplementation chatEntityLinkHandlingWhitelistImplementation3 = gj92.A06;
                            Message message3 = chatEntityLinkHandlingWhitelistImplementation3.A03;
                            if (message3 != null) {
                                ((C6XU) AbstractC29061Hl.A06(chatEntityLinkHandlingWhitelistImplementation3.A02, 68134)).A02(message3.A0V, message3.A1f);
                            }
                            C18P.A18(c1ye);
                        } finally {
                        }
                    } catch (Exception e3) {
                        throw e3;
                    }
                }
                c1ye.A00();
                ECH.A0K(this.A04).A0J((Context) C273418w.A0D(this.A02), uri, fbUserSession, callToActionContextParams2.A05, callToActionContextParams2.A06, EnumC93794aH.A1V, null);
                return true;
            } finally {
            }
        } finally {
        }
    }
}
