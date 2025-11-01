package p000X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Deprecated;

/* renamed from: X.4gh */
/* loaded from: classes4.dex */
public final class C97114gh extends BroadcastReceiver {
    public static final Handler A01 = ((C1BC) C271818c.A00(16458).get()).A00(EnumC275419y.A05, "BackgroundReceiverDispatcher");
    public final Map A00 = new HashMap();

    public final void A00(BroadcastReceiver broadcastReceiver) {
        C24750yX.A0G(broadcastReceiver, 0);
        Map map = this.A00;
        synchronized (map) {
            map.remove(broadcastReceiver);
        }
    }

    @NeverInline
    @Deprecated(message = "Do Not Use this directly, This class is just for A/B testing.")
    public final void A01(BroadcastReceiver broadcastReceiver, Handler handler) {
        C24750yX.A0G(broadcastReceiver, 0);
        Handler handler2 = handler == null ? new Handler(Looper.getMainLooper()) : A01;
        Map map = this.A00;
        synchronized (map) {
            map.put(broadcastReceiver, handler2);
        }
    }

    @NeverInline
    public final void A02(Context context, IntentFilter intentFilter, String str) {
        C24750yX.A0G(context, 0);
        C03Z.A01(this, context, intentFilter, A01, str, true);
    }

    public final boolean A03() {
        boolean zIsEmpty;
        Map map = this.A00;
        synchronized (map) {
            zIsEmpty = map.isEmpty();
        }
        return zIsEmpty;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(final Context context, final Intent intent) {
        int iA01 = C0DX.A01(-1422043342);
        C24750yX.A0I(context, intent);
        if (C07950Cz.A03().A04(context, intent, this)) {
            Map map = this.A00;
            synchronized (map) {
                try {
                    Iterator itA0v = C18O.A0v(map);
                    while (itA0v.hasNext()) {
                        final BroadcastReceiver broadcastReceiver = (BroadcastReceiver) itA0v.next();
                        Handler handler = (Handler) map.get(broadcastReceiver);
                        if (handler != null) {
                            handler.post(new Runnable() { // from class: X.5ik
                                public static final String __redex_internal_original_name = "BackgroundReceiverDispatcher$onReceive$1$1";

                                @Override // java.lang.Runnable
                                public final void run() {
                                    broadcastReceiver.onReceive(context, intent);
                                }
                            });
                        }
                    }
                } catch (Throwable th) {
                    C0DX.A0D(-375266628, iA01, intent);
                    throw th;
                }
            }
        }
        C0DX.A0D(-233822161, iA01, intent);
    }
}
