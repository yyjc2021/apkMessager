package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.LinkedHashSet;
import java.util.concurrent.Executor;

/* renamed from: X.7pw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C166387pw implements InterfaceC30531Og {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C186318pn A03;
    public final ThreadKey A04;
    public final InterfaceC90084Ig A05;

    public C166387pw(Context context, FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC90084Ig interfaceC90084Ig) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        C24750yX.A0G(threadKey, 3);
        C24750yX.A0G(interfaceC90084Ig, 4);
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A04 = threadKey;
        this.A05 = interfaceC90084Ig;
        this.A02 = C273518x.A00(68136);
        this.A03 = new C186318pn(new InterstitialTrigger(24, (String) null));
    }

    public static final void A00(final C166387pw c166387pw, ThreadSummary threadSummary) {
        final C0X0 c0x0BjJ = c166387pw.A05.BjJ();
        if (c0x0BjJ != null) {
            final InterstitialTriggerContext interstitialTriggerContextA00 = AbstractC140736iB.A00(c166387pw.A00, c166387pw.A01, threadSummary);
            final InterstitialTrigger interstitialTrigger = new InterstitialTrigger(24, (String) null);
            final C273418w c273418wA00 = C273518x.A00(68137);
            ((Executor) C272118f.A01(16436)).execute(new Runnable() { // from class: X.7zn
                public static final String __redex_internal_original_name = "StaxThreadViewQPTriggerHandler$maybeShowInterstitial$1";

                @Override // java.lang.Runnable
                public final void run() {
                    C119645kW c119645kW = (C119645kW) c273418wA00.A00.get();
                    C166387pw c166387pw2 = c166387pw;
                    FbUserSession fbUserSession = c166387pw2.A01;
                    c119645kW.A02(c166387pw2.A00, c0x0BjJ, fbUserSession, new InterfaceC21941Ad0() { // from class: X.7zo
                        @Override // p000X.InterfaceC21941Ad0
                        public final boolean D8j() {
                            return true;
                        }
                    }, new InterstitialTrigger(interstitialTrigger, interstitialTriggerContextA00));
                }
            });
        }
    }

    public static final void A01(C166387pw c166387pw, ThreadSummary threadSummary) {
        FbUserSession fbUserSession = c166387pw.A01;
        AbstractC140736iB.A00(c166387pw.A00, fbUserSession, threadSummary);
        AbstractC171637zj.A01(fbUserSession, c166387pw.A04, null, 24);
        c166387pw.A02.A00.get();
        if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343930917693706L)) {
            C207669tN c207669tN = (C207669tN) AbstractC29061Hl.A06(fbUserSession, 69129);
            C186318pn c186318pn = c166387pw.A03;
            synchronized (c207669tN.A00) {
                LinkedHashSet linkedHashSet = c207669tN.A01;
                linkedHashSet.remove(c186318pn);
                linkedHashSet.add(c186318pn);
                c207669tN.A03.D60(c186318pn);
            }
        }
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0G(str, 1);
        if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnCreateView")) {
            AbstractC140736iB.A01(this.A00, new C8s4(this, 1), this.A04);
        } else {
            if (!str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadClosed")) {
                throw C18P.A0c(str);
            }
            FbUserSession fbUserSession = this.A01;
            AbstractC171637zj.A00(fbUserSession, this.A04, 24);
            this.A02.A00.get();
            if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343930917693706L)) {
                C207669tN c207669tN = (C207669tN) AbstractC29061Hl.A06(fbUserSession, 69129);
                C186318pn c186318pn = this.A03;
                synchronized (c207669tN.A00) {
                    LinkedHashSet linkedHashSet = c207669tN.A01;
                    linkedHashSet.remove(c186318pn);
                    c207669tN.A03.D60(AbstractC12100Xa.A0Q(linkedHashSet));
                }
            }
        }
    }
}
