package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.inject.FbInjector;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.24K */
/* loaded from: classes2.dex */
public final class C24K {
    public ListenableFuture A00;
    public final Context A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;

    public C24K() {
        this.A01 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A05 = C273518x.A00(131194);
        this.A02 = C273518x.A00(147528);
        this.A06 = C273518x.A00(131141);
        this.A03 = C273518x.A00(68411);
        this.A08 = C273318u.A00(131143);
        this.A04 = C273518x.A00(66011);
        this.A07 = C273518x.A00(65777);
    }

    public static final ListenableFuture A00(Intent intent, C24K c24k) {
        ListenableFuture listenableFutureDDo;
        Context context = c24k.A01;
        C24750yX.A0B(context);
        if (((Boolean) AbstractC272018e.A08(context, null, 98399)).booleanValue() && ((L77) c24k.A07.A00.get()).A0B()) {
            intent.putExtra("com.facebook.orca.chatheads.EXTRA_LOGGED_IN_USER_ID", ((FbUserSessionImpl) ((C19p) c24k.A04.A00.get()).A02()).A00);
            if (c24k.A06.A00.get() == C02P.A0Q) {
                C1cU c1cU = (C1cU) c24k.A03.A00.get();
                if (C1cU.A02(c1cU, C1cU.A00(c1cU).now())) {
                    listenableFutureDDo = ((InterfaceC88614Az) c24k.A02.A00.get()).DDo(C0RG.A0C, C0RG.A01, new Runnable() { // from class: X.2e1
                        public static final String __redex_internal_original_name = "ChatHeadsBroadcaster$broadcastChatHeadIntent$1";
                        public final /* synthetic */ Intent A00;
                        public final /* synthetic */ C24K A01;

                        public C2e1(Intent intent2, C24K c24k2) {
                            c24k = c24k2;
                            intent = intent2;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            C24K.A01(intent, c24k);
                        }
                    }, "ChatHeadsInitializer initAfterUiIdle");
                }
            }
            A01(intent2, c24k2);
            listenableFutureDDo = C1FJ.A01;
        } else {
            listenableFutureDDo = C1FJ.A01;
        }
        C24750yX.A0C(listenableFutureDDo);
        return listenableFutureDDo;
    }

    public static final void A01(Intent intent, C24K c24k) {
        if (!((PackageManager) c24k.A05.A00.get()).queryBroadcastReceivers(intent, 0).isEmpty()) {
            c24k.A01.sendOrderedBroadcast(intent, String.format("com.facebook.permission.%s.FB_APP_COMMUNICATION", ((C02R) c24k.A08.A00.get()).name().toLowerCase()));
        }
    }

    public static final void A02(C24K c24k, String str, boolean z) {
        ListenableFuture listenableFuture = c24k.A00;
        if (listenableFuture != null) {
            listenableFuture.cancel(false);
            c24k.A00 = null;
        }
        Intent intent = new Intent(z ? "com.facebook.orca.chatheads.ACTION_SHOW_CHATHEADS" : "com.facebook.orca.chatheads.ACTION_HIDE_CHATHEADS");
        if (str != null) {
            intent.putExtra("com.facebook.orca.chatheads.EXTRA_REASON", str);
        }
        ListenableFuture listenableFutureA00 = A00(intent, c24k);
        if (listenableFutureA00.isDone()) {
            return;
        }
        c24k.A00 = listenableFutureA00;
        C1E6.A0E(new C62922t0(c24k, 1), listenableFutureA00, C1E5.A01);
    }

    public final void A03() {
        Intent intentA08 = AnonymousClass001.A08("com.facebook.orca.chatheads.FGS_WHILE_IN_USE_PERMISSIONS");
        C1BN.A09();
        A00(intentA08, this);
    }
}
