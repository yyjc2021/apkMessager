package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.messaging.quickpromotion.interstitial.C0172x9a52eb6f;
import com.facebook.messaging.quickpromotion.interstitial.p059ui.MessengerQPInterstitialActivity;
import com.facebook.messaging.quickpromotion.model.MessengerQuickPromotionViewModel;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.5kW */
/* loaded from: classes4.dex */
public final class C119645kW {
    public final C273418w A03 = C273518x.A00(131670);
    public final C273418w A01 = C273518x.A00(16433);
    public final C273418w A05 = C273518x.A00(16398);
    public final C273418w A00 = C273518x.A00(16424);
    public final C273418w A02 = C273518x.A00(67028);
    public final C273418w A04 = C273518x.A00(68587);

    public static final void A00(Context context, InterstitialTrigger interstitialTrigger, C86253zw c86253zw) {
        Intent intentA0E = C18N.A0E(context, MessengerQPInterstitialActivity.class);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        intentA0E.putExtra(AbstractC22351AkC.A00(700), new MessengerQuickPromotionViewModel(interstitialTrigger.A01, c86253zw));
        intentA0E.putExtra("qp_trigger", interstitialTrigger);
        intentA0E.putExtra("qp_surface_id", c86253zw.mResultSet.getInteger(0, 1));
        intentA0E.putExtra("qp_template", c86253zw.mResultSet.getInteger(0, 3));
        intentA0E.addFlags(268435456);
        Activity activityA00 = AbstractC460220k.A00(context);
        if (activityA00 == null || !AbstractC10200Or.A06(activityA00, intentA0E, 0)) {
            C18960nH.A0E("MessengerQuickPromotionManager", "Failed to launch Msys Interstitial");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A01(FbUserSession fbUserSession, InterfaceC21941Ad0 interfaceC21941Ad0, InterstitialTrigger interstitialTrigger, C119645kW c119645kW, WeakReference weakReference) {
        final C186778qb c186778qb = new C186778qb(1, interfaceC21941Ad0, c119645kW, interstitialTrigger, fbUserSession, weakReference);
        if (((C1CI) c119645kW.A00.A00.get()).A0A()) {
            ((AnonymousClass469) C273418w.A0D(c119645kW.A01)).submit(new Runnable() { // from class: X.APj
                public static final String __redex_internal_original_name = "MessengerQuickPromotionInterstitialManager$sam$java_lang_Runnable$0";

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    c186778qb.invoke();
                }
            });
        } else {
            c186778qb.invoke();
        }
        Context context = (Context) weakReference.get();
        if (context != null) {
            Activity activityA00 = AbstractC460220k.A00(context);
            if (activityA00 instanceof LifecycleOwner) {
                C43081up c43081upA00 = AbstractC43061un.A00((LifecycleOwner) activityA00, AbstractC43031uk.A01());
                AbstractC42681u7.A02(null, null, new C0172x9a52eb6f(activityA00, context, fbUserSession, interstitialTrigger, C273518x.A00(82886), null, c43081upA00), c43081upA00, 3);
            }
        }
    }

    public final void A02(Context context, final C0X0 c0x0, final FbUserSession fbUserSession, final InterfaceC21941Ad0 interfaceC21941Ad0, final InterstitialTrigger interstitialTrigger) {
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(context, 1);
        C24750yX.A0G(interstitialTrigger, 3);
        final WeakReference weakReference = new WeakReference(context);
        Runnable runnable = new Runnable() { // from class: X.5kY
            public static final String __redex_internal_original_name = "MessengerQuickPromotionInterstitialManager$maybeStartInterstitial$runnable$1";

            @Override // java.lang.Runnable
            public final void run() {
                final FbUserSession fbUserSession2 = fbUserSession;
                if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36316087381731867L)) {
                    C119645kW c119645kW = this;
                    WeakReference weakReference2 = weakReference;
                    C119645kW.A01(fbUserSession2, interfaceC21941Ad0, interstitialTrigger, c119645kW, weakReference2);
                    return;
                }
                final C119645kW c119645kW2 = this;
                final WeakReference weakReference3 = weakReference;
                final C0X0 c0x02 = c0x0;
                final InterstitialTrigger interstitialTrigger2 = interstitialTrigger;
                final InterfaceC21941Ad0 interfaceC21941Ad02 = interfaceC21941Ad0;
                C1E6.A0E(new C4LW() { // from class: X.5qd
                    @Override // p000X.C4LW
                    public void onFailure(Throwable th) {
                        C24750yX.A0G(th, 0);
                        C18960nH.A0N("MessengerQuickPromotionManager", th.getMessage(), C18M.A00(733));
                    }

                    @Override // p000X.C4LW
                    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
                        C86253zw c86253zw = (C86253zw) obj;
                        if (c86253zw == null) {
                            C119645kW c119645kW3 = c119645kW2;
                            FbUserSession fbUserSession3 = fbUserSession2;
                            WeakReference weakReference4 = weakReference3;
                            C119645kW.A01(fbUserSession3, interfaceC21941Ad02, interstitialTrigger2, c119645kW3, weakReference4);
                            return;
                        }
                        if (c86253zw.mResultSet.getInteger(0, 3) != 16) {
                            Context context2 = (Context) weakReference3.get();
                            if (context2 != null) {
                                C119645kW.A00(context2, interstitialTrigger2, c86253zw);
                                return;
                            }
                            return;
                        }
                        C119645kW c119645kW4 = c119645kW2;
                        FbUserSession fbUserSession4 = fbUserSession2;
                        C273418w.A0E(c119645kW4.A05).execute(new RunnableC28862Dhz(c0x02, fbUserSession4, interstitialTrigger2, c86253zw));
                    }
                }, ((C23Q) AbstractC29061Hl.A06(fbUserSession2, 115545)).A02(interstitialTrigger2, 11152), (Executor) c119645kW2.A01.A00.get());
            }
        };
        C0M4 c0m4 = this.A04.A00;
        c0m4.get();
        if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36325446115940846L)) {
            runnable.run();
            return;
        }
        C271918d c271918d = new C271918d(67032);
        c0m4.get();
        c0m4.get();
        String strA00 = C464522p.A00(AbstractC55512dx.A00((int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36606921092702219L)));
        C1I7 c1i7 = (C1I7) c271918d.get();
        c1i7.A01 = runnable;
        c1i7.A03("InterstitialQpFetch");
        c1i7.A02(strA00);
        ((C1IT) this.A02.A00.get()).A03(c1i7.A01(), "ReplaceExisting");
    }
}
