package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.inject.FbInjector;
import com.google.common.base.Objects;
import java.util.concurrent.Executor;

/* renamed from: X.5Ze, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5Ze implements InterfaceC09450Kv {
    public final /* synthetic */ FbNetworkManager A00;

    public C5Ze(FbNetworkManager fbNetworkManager) {
        this.A00 = fbNetworkManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00(final Intent intent, C0NL c0nl) {
        boolean z;
        NetworkInfo networkInfo = (NetworkInfo) intent.getParcelableExtra("networkInfo");
        int intExtra = intent.getIntExtra("inetCondition", -1);
        final FbNetworkManager fbNetworkManager = this.A00;
        if (fbNetworkManager.A0W == null) {
            z = true;
        } else {
            C114415Zj c114415Zj = fbNetworkManager.A0W;
            if (c114415Zj == null) {
                C24750yX.A0F(c114415Zj);
            }
            z = false;
            if (intExtra != c114415Zj.A00) {
            }
        }
        final boolean zIsInitialStickyBroadcast = c0nl.isInitialStickyBroadcast();
        long jNow = 0;
        if (intExtra == 0) {
            fbNetworkManager.A0U = jNow;
        } else if (fbNetworkManager.A0U == 0) {
            jNow = ((C0Js) fbNetworkManager.A0C.A00.get()).now();
            fbNetworkManager.A0U = jNow;
        }
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        if (contextA00 == null) {
            C24750yX.A0F(contextA00);
        }
        C24750yX.A0G(contextA00, 1);
        C114415Zj c114415Zj2 = new C114415Zj((ConnectivityManager) C28231Dh.A01(contextA00, 131195), networkInfo, intExtra);
        C114415Zj c114415Zj3 = fbNetworkManager.A0W;
        if (c114415Zj3 == null || !Objects.equal(c114415Zj2.A01, c114415Zj3.A01) || c114415Zj2.A00 != c114415Zj3.A00 || c114415Zj2.A02 != c114415Zj3.A02) {
            fbNetworkManager.A0W = c114415Zj2;
            fbNetworkManager.A09.A04(c114415Zj2);
        }
        if (z) {
            Intent intentPutExtra = new Intent("com.facebook.common.hardware.ACTION_INET_CONDITION_CHANGED").putExtra("INET_CONDITION", intExtra);
            C24750yX.A0C(intentPutExtra);
            ((C49Y) fbNetworkManager.A0I.A00.get()).Cur(intentPutExtra);
        }
        ((Executor) fbNetworkManager.A0E.A00.get()).execute(new Runnable() { // from class: X.5Zl
            public static final String __redex_internal_original_name = "FbNetworkManager$NetworkChangedActionReceiver$onReceiveImpl$1";

            @Override // java.lang.Runnable
            public final void run() {
                FbNetworkManager fbNetworkManager2 = fbNetworkManager;
                FbNetworkManager.A01(fbNetworkManager2, false);
                if (zIsInitialStickyBroadcast || !"android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                    return;
                }
                FbNetworkManager.A04(fbNetworkManager2);
            }
        });
    }

    @Override // p000X.InterfaceC09450Kv
    public void CO9(Context context, final Intent intent, final C0NL c0nl) {
        Executor executorA0E;
        Runnable odg;
        int iA00 = C0D8.A00(-631160512);
        C24750yX.A0G(intent, 1);
        C24750yX.A0G(c0nl, 2);
        intent.getAction();
        FbNetworkManager fbNetworkManager = this.A00;
        if (((C1CI) fbNetworkManager.A0L.A00.get()).A0A()) {
            if (fbNetworkManager.A0Y) {
                executorA0E = C273418w.A0E(fbNetworkManager.A0G);
                odg = new ODG(intent, this, c0nl);
            } else {
                executorA0E = (Executor) fbNetworkManager.A0B.A00.get();
                odg = new Runnable() { // from class: X.5Zi
                    public static final String __redex_internal_original_name = "FbNetworkManager$NetworkChangedActionReceiver$onReceive$2";

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.A00(intent, c0nl);
                    }
                };
            }
            executorA0E.execute(odg);
        } else {
            A00(intent, c0nl);
        }
        C0D8.A01(1286214030, iA00);
    }
}
