package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.nativepagereply.plugins.faq.disclosure.BusinessInboxFAQQuickPromotionBanner;
import com.facebook.messaging.presence.plugins.msyswritepath.msyspresenceupdate.MsysPresenceUpdateImplementation;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.presence.DefaultPresenceManager;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.2tP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C63152tP implements C4GU, InterfaceC75403cz {

    /* renamed from: $t */
    public final int f221$t;
    public final Object A00;

    public C63152tP(Object obj, int i) {
        this.f221$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C4GU
    public void onSharedPreferenceChanged(FbSharedPreferences fbSharedPreferences, C28051Cd c28051Cd) {
        Runnable runnable;
        switch (this.f221$t) {
            case 0:
                C32051Xu c32051Xu = (C32051Xu) this.A00;
                synchronized (c32051Xu) {
                    if (c32051Xu.A01 != null) {
                        c32051Xu.A01 = null;
                        c32051Xu.A03.Cus("com.facebook.config.server.ACTION_SERVER_CONFIG_CHANGED");
                    }
                }
                return;
            case 1:
                boolean zA0U = C24750yX.A0U(fbSharedPreferences, c28051Cd);
                if (fbSharedPreferences.Ac7(c28051Cd, zA0U)) {
                    ((BusinessInboxFAQQuickPromotionBanner) this.A00).A04.CrY("biim_faq_quick_promotion_banner", null, zA0U);
                    return;
                }
                return;
            case 2:
                final C33891cx c33891cx = (C33891cx) this.A00;
                runnable = new Runnable() { // from class: X.3Wh
                    public static final String __redex_internal_original_name = "M4TabNavigationFragment$availabilityPrefListener$1$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C33891cx c33891cx2 = c33891cx;
                        if (c33891cx2.A0B != null) {
                            C33891cx.A0G(c33891cx2);
                        }
                    }
                };
                break;
            case 3:
                C470825f.A00((C470825f) this.A00);
                return;
            case 4:
                C1OJ c1oj = (C1OJ) this.A00;
                List listA00 = ((C70103Jh) C273418w.A0D(c1oj.A04)).A00();
                Set set = c1oj.A06;
                set.clear();
                set.addAll(listA00);
                return;
            default:
                final DefaultPresenceManager defaultPresenceManager = (DefaultPresenceManager) this.A00;
                runnable = new Runnable() { // from class: X.3X8
                    public static final String __redex_internal_original_name = "DefaultPresenceManager$prefListener$1$1";

                    /* JADX WARN: Removed duplicated region for block: B:53:0x01e5  */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void run() {
                        int i;
                        DefaultPresenceManager defaultPresenceManager2 = defaultPresenceManager;
                        boolean zA07 = DefaultPresenceManager.A05(defaultPresenceManager2).A07();
                        FbUserSession fbUserSessionA07 = C1BN.A07(defaultPresenceManager2);
                        defaultPresenceManager2.A03 = Boolean.valueOf(zA07);
                        Integer numA07 = DefaultPresenceManager.A07(defaultPresenceManager2);
                        Integer num = C0RG.A0Y;
                        if (numA07 == num) {
                            DefaultPresenceManager.A02(defaultPresenceManager2).A02("DefaultPresenceManager", "[presence] DGW Presence enabled", new Object[0]);
                            if (zA07) {
                                DefaultPresenceManager.A0B(fbUserSessionA07, defaultPresenceManager2);
                            } else {
                                DefaultPresenceManager.A0O(defaultPresenceManager2, false);
                                DefaultPresenceManager.A0G(defaultPresenceManager2);
                                DefaultPresenceManager.A0N(defaultPresenceManager2, true);
                            }
                        } else {
                            if (DefaultPresenceManager.A04(defaultPresenceManager2).A04(fbUserSessionA07)) {
                                C3B8 c3b8 = ((C46847MSr) AbstractC29061Hl.A06(C1BN.A06(DefaultPresenceManager.A00(defaultPresenceManager2)), 131333)).A00;
                                MYL myl = c3b8.A01;
                                PrivacyContext privacyContextNewPrivacyContextNative = PrivacyContextCoding.newPrivacyContextNative(null, "FBLegacyBroker", Long.toString(681066249448173L));
                                C24750yX.A0C(privacyContextNewPrivacyContextNative);
                                C2OJ c2oj = myl.A0B;
                                C08310Eq c08310EqA00 = C08310Eq.A00();
                                String strValueOf = String.valueOf(zA07 ? c08310EqA00.A02(false) : c08310EqA00.A01());
                                C49635Nrv c49635Nrv = new C49635Nrv(3, myl, zA07);
                                InterfaceExecutorC879147r interfaceExecutorC879147rARm = c2oj.mMailboxApiHandleMetaProvider.ARm(0);
                                MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c49635Nrv);
                                if (!interfaceExecutorC879147rARm.CtE(new C59006Tgd(mailboxFutureImplA06, privacyContextNewPrivacyContextNative, c2oj, strValueOf, zA07))) {
                                    mailboxFutureImplA06.cancel(false);
                                }
                                ((C58162j1) C273418w.A0D(c3b8.A00.A00)).A06(C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A05(65552)), zA07);
                            } else if (!C18N.A1X(defaultPresenceManager2.A0f.A02, 72341195023456888L)) {
                                C1Y7 c1y7 = defaultPresenceManager2.A0m.A00.A00;
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = c1y7.A02;
                                c1ye.A05("presence.presenceupdate.PresenceUpdateInterfaceSpec", "updatePresenceSetting");
                                try {
                                    if (C1Y7.A00(c1y7)) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.presence.msyswritepath.msyspresenceupdate.MsysPresenceUpdateImplementation", "updatePresenceSetting");
                                        try {
                                            try {
                                                MsysPresenceUpdateImplementation msysPresenceUpdateImplementation = c1y7.A00;
                                                FbUserSession fbUserSession = msysPresenceUpdateImplementation.A01;
                                                C2OJ c2oj2 = (C2OJ) AbstractC29061Hl.A06(fbUserSession, 65695);
                                                PrivacyContext privacyContextNewPrivacyContextNative2 = PrivacyContextCoding.newPrivacyContextNative(null, "FBLegacyBroker", Long.toString(681066249448173L));
                                                C24750yX.A0C(privacyContextNewPrivacyContextNative2);
                                                String strA0i = C18P.A0i();
                                                C49635Nrv c49635Nrv2 = new C49635Nrv(2, msysPresenceUpdateImplementation, zA07);
                                                InterfaceExecutorC879147r interfaceExecutorC879147rARm2 = c2oj2.mMailboxApiHandleMetaProvider.ARm(0);
                                                MailboxFutureImpl mailboxFutureImplA062 = AbstractC62092re.A06(interfaceExecutorC879147rARm2, c49635Nrv2);
                                                if (!interfaceExecutorC879147rARm2.CtE(new C59006Tgd(mailboxFutureImplA062, privacyContextNewPrivacyContextNative2, c2oj2, strA0i, zA07))) {
                                                    mailboxFutureImplA062.cancel(false);
                                                }
                                                if (zA07) {
                                                    num = C0RG.A0N;
                                                }
                                                ((C58162j1) C273418w.A0D(msysPresenceUpdateImplementation.A02)).A01(fbUserSession, num, strA0i, true);
                                            } finally {
                                                C18P.A18(c1ye);
                                            }
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    }
                                } finally {
                                    c1ye.A00();
                                }
                            }
                            if (!DefaultPresenceManager.A04(defaultPresenceManager2).A02()) {
                                C273418w.A0G(defaultPresenceManager2.A0Y);
                                C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A05(65552));
                                if (C18N.A1X(C1CO.A08(), 36315262749058664L) || C18N.A1X(defaultPresenceManager2.A0f.A02, 72341195023522425L)) {
                                    if (zA07) {
                                        DefaultPresenceManager.A0S(fbUserSessionA07, defaultPresenceManager2);
                                    }
                                }
                            } else if (zA07) {
                                DefaultPresenceManager.A0J(defaultPresenceManager2);
                                defaultPresenceManager2.A0X();
                            } else {
                                C02M.A05("DefaultPresenceManager.stopUnifiedPresenceSync", -77930305);
                                try {
                                    FbUserSession fbUserSessionA06 = C1BN.A06(DefaultPresenceManager.A00(defaultPresenceManager2));
                                    if (defaultPresenceManager2.A06) {
                                        C3B8 c3b82 = ((C46847MSr) AbstractC29061Hl.A06(fbUserSessionA06, 131333)).A00;
                                        MYL myl2 = c3b82.A01;
                                        AtomicBoolean atomicBoolean = myl2.A0D;
                                        synchronized (atomicBoolean) {
                                            C46803MQr c46803MQr = myl2.A07;
                                            LCT lct = myl2.A08;
                                            C24750yX.A0G(lct, 0);
                                            AbstractC45281yp.A01(lct, (C4GJ) C273418w.A0D(c46803MQr.A00));
                                            atomicBoolean.set(false);
                                        }
                                        c3b82.A01.A0A = null;
                                        defaultPresenceManager2.A06 = false;
                                        i = 856817365;
                                    } else {
                                        i = 17632488;
                                    }
                                    C02M.A00(i);
                                } catch (Throwable th) {
                                    C02M.A00(-613081974);
                                    throw th;
                                }
                            }
                        }
                        DefaultPresenceManager.A0N(defaultPresenceManager2, true);
                        defaultPresenceManager2.A0L.A02(new RunnableC96974gT(defaultPresenceManager2));
                    }
                };
                break;
        }
        AbstractC70243Kc.A00(runnable);
    }
}
