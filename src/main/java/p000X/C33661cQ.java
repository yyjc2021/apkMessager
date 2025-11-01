package p000X;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.proxygen.LigerSamplePolicy;
import com.google.android.gms.common.ConnectionResult;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.1cQ */
/* loaded from: classes2.dex */
public final class C33661cQ {
    public static HandlerThread A05;
    public static C33661cQ A06;
    public static final Object A07 = new Object();
    public final Context A00;
    public final C35021fC A01;
    public final HashMap A02;
    public final C35001fA A03;
    public volatile Handler A04;

    public C33661cQ(Context context, Looper looper) {
        this.A02 = new HashMap();
        C35001fA c35001fA = new Handler.Callback() { // from class: X.1fA
            public /* synthetic */ C35001fA() {
            }

            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                int i = message.what;
                if (i == 0) {
                    HashMap map = this.A00.A02;
                    synchronized (map) {
                        C35131fN c35131fN = (C35131fN) message.obj;
                        ServiceConnectionC35141fO serviceConnectionC35141fO = (ServiceConnectionC35141fO) map.get(c35131fN);
                        if (serviceConnectionC35141fO != null && serviceConnectionC35141fO.A05.isEmpty()) {
                            if (serviceConnectionC35141fO.A03) {
                                C35131fN c35131fN2 = serviceConnectionC35141fO.A04;
                                C33661cQ c33661cQ = serviceConnectionC35141fO.A06;
                                c33661cQ.A04.removeMessages(1, c35131fN2);
                                c33661cQ.A01.A02(c33661cQ.A00, serviceConnectionC35141fO);
                                serviceConnectionC35141fO.A03 = false;
                                serviceConnectionC35141fO.A00 = 2;
                            }
                            map.remove(c35131fN);
                        }
                    }
                    return true;
                }
                if (i != 1) {
                    return false;
                }
                HashMap map2 = this.A00.A02;
                synchronized (map2) {
                    C35131fN c35131fN3 = (C35131fN) message.obj;
                    ServiceConnectionC35141fO serviceConnectionC35141fO2 = (ServiceConnectionC35141fO) map2.get(c35131fN3);
                    if (serviceConnectionC35141fO2 != null && serviceConnectionC35141fO2.A00 == 3) {
                        Log.e("GmsClientSupervisor", AbstractC10760Rg.A0Z("Timeout waiting for ServiceConnection callback ", String.valueOf(c35131fN3)), new Exception());
                        ComponentName componentName = serviceConnectionC35141fO2.A01;
                        if (componentName == null && (componentName = c35131fN3.A00) == null) {
                            String str = c35131fN3.A02;
                            C1ZW.A02(str);
                            componentName = new ComponentName(str, XplatRemoteAsset.UNKNOWN);
                        }
                        serviceConnectionC35141fO2.onServiceDisconnected(componentName);
                    }
                }
                return true;
            }
        };
        this.A03 = c35001fA;
        this.A00 = context.getApplicationContext();
        this.A04 = new HandlerC35011fB(looper, c35001fA);
        this.A01 = C35021fC.A00();
    }

    public static C33661cQ A00(Context context) {
        synchronized (A07) {
            if (A06 == null) {
                A06 = new C33661cQ(context.getApplicationContext(), context.getMainLooper());
            }
        }
        return A06;
    }

    public final ConnectionResult A01(ServiceConnection serviceConnection, C35131fN c35131fN, String str) {
        ConnectionResult connectionResultA00;
        HashMap map = this.A02;
        synchronized (map) {
            ServiceConnectionC35141fO serviceConnectionC35141fO = (ServiceConnectionC35141fO) map.get(c35131fN);
            connectionResultA00 = null;
            if (serviceConnectionC35141fO == null) {
                serviceConnectionC35141fO = new ServiceConnectionC35141fO(c35131fN, this);
                serviceConnectionC35141fO.A05.put(serviceConnection, serviceConnection);
                connectionResultA00 = ServiceConnectionC35141fO.A00(serviceConnectionC35141fO, str);
                map.put(c35131fN, serviceConnectionC35141fO);
            } else {
                this.A04.removeMessages(0, c35131fN);
                Map map2 = serviceConnectionC35141fO.A05;
                if (map2.containsKey(serviceConnection)) {
                    throw C18O.A0W("Trying to bind a GmsServiceConnection that was already connected before.  config=", c35131fN.toString());
                }
                map2.put(serviceConnection, serviceConnection);
                int i = serviceConnectionC35141fO.A00;
                if (i == 1) {
                    serviceConnection.onServiceConnected(serviceConnectionC35141fO.A01, serviceConnectionC35141fO.A02);
                } else if (i == 2) {
                    connectionResultA00 = ServiceConnectionC35141fO.A00(serviceConnectionC35141fO, str);
                }
            }
            if (serviceConnectionC35141fO.A03) {
                connectionResultA00 = ConnectionResult.A04;
            } else if (connectionResultA00 == null) {
                connectionResultA00 = new ConnectionResult(-1);
            }
        }
        return connectionResultA00;
    }

    public void A02(ComponentName componentName, ServiceConnection serviceConnection) {
        A03(serviceConnection, new C35131fN(componentName));
    }

    public final void A03(ServiceConnection serviceConnection, C35131fN c35131fN) {
        HashMap map = this.A02;
        synchronized (map) {
            ServiceConnectionC35141fO serviceConnectionC35141fO = (ServiceConnectionC35141fO) map.get(c35131fN);
            if (serviceConnectionC35141fO == null) {
                throw C18O.A0W("Nonexistent connection status for service config: ", c35131fN.toString());
            }
            Map map2 = serviceConnectionC35141fO.A05;
            if (!map2.containsKey(serviceConnection)) {
                throw C18O.A0W("Trying to unbind a GmsServiceConnection  that was not bound before.  config=", c35131fN.toString());
            }
            map2.remove(serviceConnection);
            if (map2.isEmpty()) {
                this.A04.sendMessageDelayed(this.A04.obtainMessage(0, c35131fN), LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
            }
        }
    }

    public C33661cQ() {
    }
}
