package p000X;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.ContentProviderClient;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.1fO */
/* loaded from: classes2.dex */
public final class ServiceConnectionC35141fO implements ServiceConnection, InterfaceC75453d5 {
    public ComponentName A01;
    public IBinder A02;
    public boolean A03;
    public final C35131fN A04;
    public final /* synthetic */ C33661cQ A06;
    public final Map A05 = new HashMap();
    public int A00 = 2;

    public ServiceConnectionC35141fO(C35131fN c35131fN, C33661cQ c33661cQ) {
        this.A06 = c33661cQ;
        this.A04 = c35131fN;
    }

    public static /* bridge */ /* synthetic */ ConnectionResult A00(ServiceConnectionC35141fO serviceConnectionC35141fO, String str) throws C79263mI, RemoteException {
        Intent component;
        ConnectionResult connectionResult;
        ContentProviderClient contentProviderClientA00;
        try {
            C35131fN c35131fN = serviceConnectionC35141fO.A04;
            C33661cQ c33661cQ = serviceConnectionC35141fO.A06;
            Context context = c33661cQ.A00;
            String str2 = c35131fN.A01;
            if (str2 != null) {
                Bundle bundleCall = null;
                if (c35131fN.A03) {
                    Bundle bundle = new Bundle();
                    bundle.putString("serviceActionBundleKey", str2);
                    try {
                        contentProviderClientA00 = C09J.A00(context.getContentResolver(), C35131fN.A04, 555124133);
                    } catch (RemoteException | IllegalArgumentException e) {
                        Log.w("ConnectionStatusConfig", "Dynamic intent resolution failed: ".concat(e.toString()));
                    }
                    if (contentProviderClientA00 == null) {
                        throw new RemoteException("Failed to acquire ContentProviderClient");
                    }
                    try {
                        bundleCall = contentProviderClientA00.call("serviceIntentCall", null, bundle);
                        contentProviderClientA00.release();
                        if (bundleCall != null) {
                            component = (Intent) bundleCall.getParcelable("serviceResponseIntentKey");
                            if (component == null) {
                                PendingIntent pendingIntent = (PendingIntent) bundleCall.getParcelable("serviceMissingResolutionIntentKey");
                                if (pendingIntent != null) {
                                    Log.w("ConnectionStatusConfig", AbstractC10760Rg.A0k("Dynamic lookup for intent failed for action ", str2, " but has possible resolution"));
                                    throw new C79263mI(new ConnectionResult(25, pendingIntent));
                                }
                            }
                        }
                        Log.w("ConnectionStatusConfig", "Dynamic lookup for intent failed for action: ".concat(String.valueOf(str2)));
                        component = AnonymousClass001.A08(str2).setPackage(c35131fN.A02);
                    } catch (Throwable th) {
                        contentProviderClientA00.release();
                        throw th;
                    }
                } else {
                    component = AnonymousClass001.A08(str2).setPackage(c35131fN.A02);
                }
            } else {
                component = new Intent().setComponent(c35131fN.A00);
            }
            serviceConnectionC35141fO.A00 = 3;
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            if (Build.VERSION.SDK_INT >= 31) {
                StrictMode.setVmPolicy(C1k5.A00(new StrictMode.VmPolicy.Builder(vmPolicy)).build());
            }
            try {
                C35021fC c35021fC = c33661cQ.A01;
                boolean zA01 = C35021fC.A01(context, component, serviceConnectionC35141fO, c35021fC, str, 4225);
                serviceConnectionC35141fO.A03 = zA01;
                if (zA01) {
                    c33661cQ.A04.sendMessageDelayed(c33661cQ.A04.obtainMessage(1, c35131fN), 300000L);
                    connectionResult = ConnectionResult.A04;
                } else {
                    serviceConnectionC35141fO.A00 = 2;
                    try {
                        c35021fC.A02(context, serviceConnectionC35141fO);
                    } catch (IllegalArgumentException unused) {
                    }
                    connectionResult = new ConnectionResult(16);
                }
                return connectionResult;
            } finally {
                StrictMode.setVmPolicy(vmPolicy);
            }
        } catch (C79263mI e2) {
            return e2.zza;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        C33661cQ c33661cQ = this.A06;
        synchronized (c33661cQ.A02) {
            c33661cQ.A04.removeMessages(1, this.A04);
            this.A02 = iBinder;
            this.A01 = componentName;
            Iterator it = this.A05.values().iterator();
            while (it.hasNext()) {
                ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
            }
            this.A00 = 1;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        C33661cQ c33661cQ = this.A06;
        synchronized (c33661cQ.A02) {
            c33661cQ.A04.removeMessages(1, this.A04);
            this.A02 = null;
            this.A01 = componentName;
            Iterator itA0u = C18O.A0u(this.A05);
            while (itA0u.hasNext()) {
                ((ServiceConnection) itA0u.next()).onServiceDisconnected(componentName);
            }
            this.A00 = 2;
        }
    }
}
