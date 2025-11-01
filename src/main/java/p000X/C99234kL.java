package p000X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Looper;
import com.facebook.inject.FbInjector;
import com.google.common.base.Preconditions;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.4kL */
/* loaded from: classes4.dex */
public final class C99234kL {
    public static final IntentFilter A05 = new IntentFilter("android.intent.action.BATTERY_CHANGED");
    public Intent A00;
    public final AnonymousClass403 A02;
    public final Context A04;
    public final Object A03 = new Object();
    public boolean A01 = false;

    public C99234kL() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        if (contextA00 == null) {
            Preconditions.checkNotNull(contextA00);
            throw C0RU.createAndThrow();
        }
        this.A04 = contextA00;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.BATTERY_LOW");
        intentFilter.addAction("android.intent.action.BATTERY_OKAY");
        intentFilter.addAction("android.intent.action.ACTION_POWER_CONNECTED");
        intentFilter.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
        this.A02 = new AnonymousClass403(contextA00, intentFilter, new InterfaceC161967hy() { // from class: X.4kO
            @Override // p000X.InterfaceC161967hy
            public void COB(Intent intent, Collection collection) {
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    ((InterfaceC163487kX) it.next()).CLU(intent);
                }
            }
        });
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r5v0 X.4kL) */
    public static synchronized Intent A00(final C99234kL c99234kL) {
        Intent intent;
        synchronized (c99234kL) {
            if (c99234kL.A01) {
                intent = c99234kL.A00;
            } else {
                intent = null;
                try {
                    try {
                        Intent intentA00 = C03Z.A00(new BroadcastReceiver() { // from class: X.4zs
                            @Override // android.content.BroadcastReceiver
                            public void onReceive(Context context, Intent intent2) {
                                List listEmptyList;
                                int iA01 = C0DX.A01(926313603);
                                C99234kL c99234kL2 = this.A00;
                                IntentFilter intentFilter = C99234kL.A05;
                                synchronized (c99234kL2) {
                                    c99234kL2.A00 = intent2;
                                }
                                AnonymousClass403 anonymousClass403 = c99234kL2.A02;
                                synchronized (anonymousClass403) {
                                    Looper looperMyLooper = Looper.myLooper();
                                    listEmptyList = looperMyLooper == null ? Collections.emptyList() : anonymousClass403.A01(looperMyLooper);
                                }
                                Iterator it = listEmptyList.iterator();
                                while (it.hasNext()) {
                                    ((InterfaceC163487kX) it.next()).BrH();
                                }
                                C0DX.A0D(1381924752, iA01, intent2);
                            }
                        }, c99234kL.A04, A05);
                        c99234kL.A00 = intentA00;
                        c99234kL.A01 = true;
                        return intentA00;
                    } catch (IllegalArgumentException e) {
                        AbstractC19000nL.A04("SystemBatteryStateManager", "Failed to register battery changed listener", e);
                    }
                } catch (SecurityException e2) {
                    String message = e2.getMessage();
                    if (message == null || !message.contains("Unable to find app for caller")) {
                        throw AnonymousClass001.A0U(e2);
                    }
                }
            }
            return intent;
        }
    }

    public float A01() {
        Intent intentA00 = A00(this);
        if (intentA00 == null) {
            return -1.0f;
        }
        int intExtra = intentA00.getIntExtra("level", -1);
        int intExtra2 = intentA00.getIntExtra("scale", -1);
        if (intExtra < 0 || intExtra2 < 0) {
            return -1.0f;
        }
        return intExtra / intExtra2;
    }

    public Integer A02() {
        Intent intentA00 = A00(this);
        if (intentA00 != null) {
            int intExtra = intentA00.getIntExtra("status", 1);
            if (intExtra == 2) {
                int intExtra2 = intentA00.getIntExtra("plugged", -1);
                if (intExtra2 == 1) {
                    return C0RG.A0Y;
                }
                if (intExtra2 == 2) {
                    return C0RG.A0N;
                }
                if (intExtra2 == 4) {
                    return C0RG.A0j;
                }
            } else {
                if (intExtra == 3) {
                    return C0RG.A01;
                }
                if (intExtra == 4) {
                    return C0RG.A0C;
                }
                if (intExtra == 5) {
                    return C0RG.A0u;
                }
            }
        }
        return C0RG.A00;
    }

    public void A03(InterfaceC163487kX interfaceC163487kX) {
        synchronized (this.A03) {
            this.A02.A02(null, interfaceC163487kX);
        }
    }

    public boolean A04(int i) {
        int intExtra;
        Intent intentA00 = A00(this);
        if (intentA00 == null || (intExtra = intentA00.getIntExtra("status", 1)) == 1 || intExtra == 2 || intExtra == 5) {
            return false;
        }
        int intExtra2 = intentA00.getIntExtra("level", -1);
        int intExtra3 = intentA00.getIntExtra("scale", -1);
        return intExtra2 >= 0 && intExtra3 >= 0 && (((float) intExtra2) / ((float) intExtra3)) * 100.0f < ((float) i);
    }
}
