package p000X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.util.Log;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.1fC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C35021fC {
    public static final Object A01 = new Object();
    public static volatile C35021fC A02;
    public final ConcurrentHashMap A00 = new ConcurrentHashMap();

    public static C35021fC A00() {
        if (A02 == null) {
            synchronized (A01) {
                if (A02 == null) {
                    A02 = new C35021fC();
                }
            }
        }
        C35021fC c35021fC = A02;
        if (c35021fC != null) {
            return c35021fC;
        }
        C1ZW.A02(c35021fC);
        throw C0RU.createAndThrow();
    }

    public static final boolean A01(Context context, Intent intent, ServiceConnection serviceConnection, C35021fC c35021fC, String str, int i) {
        ComponentName component = intent.getComponent();
        if (component != null) {
            try {
                if ((C32851as.A00(context).A00.getPackageManager().getApplicationInfo(component.getPackageName(), 0).flags & 2097152) != 0) {
                    Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (serviceConnection instanceof InterfaceC75453d5) {
            return context.bindService(intent, serviceConnection, i);
        }
        ConcurrentHashMap concurrentHashMap = c35021fC.A00;
        Object objPutIfAbsent = concurrentHashMap.putIfAbsent(serviceConnection, serviceConnection);
        if (objPutIfAbsent != null && serviceConnection != objPutIfAbsent) {
            Log.w("ConnectionTracker", String.format("Duplicate binding with the same ServiceConnection: %s, %s, %s.", serviceConnection, str, intent.getAction()));
        }
        try {
            boolean zBindService = context.bindService(intent, serviceConnection, i);
            if (zBindService) {
                return zBindService;
            }
            return false;
        } finally {
            concurrentHashMap.remove(serviceConnection, serviceConnection);
        }
    }

    public void A02(Context context, ServiceConnection serviceConnection) {
        if (!(serviceConnection instanceof InterfaceC75453d5)) {
            ConcurrentHashMap concurrentHashMap = this.A00;
            if (concurrentHashMap.containsKey(serviceConnection)) {
                try {
                    try {
                        context.unbindService((ServiceConnection) concurrentHashMap.get(serviceConnection));
                    } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused) {
                    }
                    return;
                } finally {
                    concurrentHashMap.remove(serviceConnection);
                }
            }
        }
        try {
            context.unbindService(serviceConnection);
        } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused2) {
        }
    }

    public boolean A03(Context context, Intent intent, ServiceConnection serviceConnection, int i) {
        return A01(context, intent, serviceConnection, this, context.getClass().getName(), i);
    }
}
