package p000X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.2ya, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C65862ya extends BroadcastReceiver {
    public static AtomicReference A01 = new AtomicReference();
    public Context A00;

    @NeverInline
    public static void A00(Context context) {
        AtomicReference atomicReference = A01;
        if (atomicReference.get() == null) {
            C65862ya c65862ya = new C65862ya();
            c65862ya.A00 = context;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            if (C1GT.A00(atomicReference, null, c65862ya)) {
                context.registerReceiver(c65862ya, new IntentFilter("android.intent.action.USER_UNLOCKED"));
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        int iA01 = C0DX.A01(-1811081252);
        synchronized (C32301Zf.A09) {
            try {
                Iterator itA0u = C18O.A0u(C32301Zf.A0A);
                while (itA0u.hasNext()) {
                    C32301Zf.A02((C32301Zf) itA0u.next());
                }
            } catch (Throwable th) {
                C0DX.A0D(1512885565, iA01, intent);
                throw th;
            }
        }
        this.A00.unregisterReceiver(this);
        C0DX.A0D(1567831290, iA01, intent);
    }
}
