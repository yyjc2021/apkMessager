package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.Locale;
import redex.C$StoreFenceHelper;

/* renamed from: X.8c3 */
/* loaded from: classes5.dex */
public final class C179438c3 implements InterfaceC22171Agz {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C1Ae A06;

    public C179438c3(C1Ae c1Ae) {
        this.A06 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        this.A05 = C273318u.A03(interfaceC76673fl, 66990);
        this.A04 = C273518x.A00(16710);
        this.A01 = C273318u.A03(interfaceC76673fl, 83048);
        this.A00 = C273318u.A03(interfaceC76673fl, 67849);
        this.A02 = C273518x.A00(65663);
        this.A03 = C273318u.A03(interfaceC76673fl, 66274);
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A00(FbUserSession fbUserSession, C181488gO c181488gO, boolean z) {
        Message message;
        String str;
        ThreadSummary threadSummary = c181488gO.A05;
        if (threadSummary != null) {
            boolean z2 = c181488gO.A0i;
            boolean zA0a = ThreadKey.A0a(threadSummary.A0i);
            if (z2) {
                boolean z3 = zA0a;
                if (!c181488gO.A0Z && (((message = c181488gO.A03) == null || message.A0Z == null) && c181488gO.A0d && ((c181488gO.A0e || z3) && !C4IA.A03(message)))) {
                    if (z) {
                        Capabilities capabilities = threadSummary.A13;
                        if (capabilities == null || !capabilities.A00(172)) {
                            C273418w.A0G(this.A00);
                            if (C34237GEd.A00(fbUserSession, threadSummary)) {
                                if (!zA0a) {
                                    C9H7 c9h7 = (C9H7) C273418w.A0D(this.A05);
                                    C58342jQ c58342jQ = (C58342jQ) C273418w.A0D(c9h7.A01);
                                    InterstitialTrigger interstitialTrigger = C9H7.A02;
                                    C24750yX.A0G(interstitialTrigger, 2);
                                    C58342jQ.A01(c58342jQ).A00();
                                    try {
                                        C02M.A05("InterstitialManager#canShowInterstitialForTrigger", -1749438330);
                                        try {
                                            boolean zA1W = C18O.A1W(C58342jQ.A06(fbUserSession, c58342jQ, C58342jQ.A04(fbUserSession, c58342jQ, interstitialTrigger, c9h7.getClass(), "9956"), interstitialTrigger), C0RG.A00);
                                            C02M.A00(1882470587);
                                            if (!zA1W) {
                                            }
                                            return true;
                                        } catch (Throwable th) {
                                            C02M.A00(864774485);
                                            throw th;
                                        }
                                    } finally {
                                        C58342jQ.A01(c58342jQ).A01();
                                    }
                                }
                                FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(this.A02);
                                C28051Cd c28051Cd = C1DM.A5F;
                                String str2 = (String) C273418w.A0D(this.A03);
                                C24750yX.A0G(str2, 0);
                                if (fbSharedPreferencesA0B.Atr(C18O.A0K(C1DM.A0f, str2), 0) < 6) {
                                    return true;
                                }
                            }
                        }
                    } else if (message != null && (str = message.A1v) != null) {
                        Locale locale = Locale.US;
                        C24750yX.A0D(locale);
                        String upperCase = str.toUpperCase(locale);
                        C24750yX.A0C(upperCase);
                        if (!upperCase.equals("ROOMS_INVITE")) {
                        }
                    } else if (z3) {
                    }
                }
            }
        }
        return false;
    }

    @Override // p000X.InterfaceC22171Agz
    public C1GB ALE(C0X0 c0x0, FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC187048r6 interfaceC187048r6, InterfaceC141096ir interfaceC141096ir, C181488gO c181488gO) {
        C18Q.A0W(fbUserSession, c181488gO, interfaceC187048r6);
        C27237CrB c27237CrB = new C27237CrB(fbUserSession, this, c181488gO);
        boolean z = c181488gO.A0i;
        C45761zk c45761zkA0D = AbstractC165617oR.A0D(this.A04);
        C24750yX.A0G(c45761zkA0D, 4);
        C9LI c9li = new C9LI();
        c9li.A00 = fbUserSession;
        c9li.A02 = interfaceC187048r6;
        c9li.A04 = z;
        c9li.A01 = c45761zkA0D;
        c9li.A03 = c27237CrB;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9li;
    }

    @Override // p000X.InterfaceC22171Agz
    public void BgH(FbUserSession fbUserSession, C181488gO c181488gO) {
    }

    @Override // p000X.InterfaceC22171Agz
    public boolean D8m(FbUserSession fbUserSession, C181488gO c181488gO) {
        return false;
    }
}
