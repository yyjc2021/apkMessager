package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import com.facebook.profilo.ipc.IProfiloMultiProcessTraceService;
import com.facebook.profilo.multiprocess.ProfiloIPCParcelable;
import com.facebook.profilo.multiprocess.ProfiloMultiProcessTraceListenerImpl;

/* renamed from: X.06k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C065006k extends C0z4 {
    public IProfiloMultiProcessTraceService A00;

    @Override // p000X.C0z4
    public ProfiloIPCParcelable A00() {
        return null;
    }

    @Override // p000X.C0z4
    public String A01() {
        return "com.facebook.profilo.NON_MAIN_PROCESS_STARTED_V5";
    }

    @Override // p000X.C0z4
    public String A02() {
        return "com.facebook.profilo.MAIN_PROCESS_STARTED_V5";
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        int i;
        IBinder iBinder;
        String str;
        String str2;
        int iA01 = C0DX.A01(1071571908);
        String action = intent.getAction();
        AnonymousClass066.A00(action);
        if (!action.equals("com.facebook.profilo.NON_MAIN_PROCESS_STARTED_V5")) {
            i = -752075508;
        } else if (intent.getIntExtra("pid", -1) == -1) {
            i = 1008543834;
        } else {
            ProfiloIPCParcelable profiloIPCParcelable = (ProfiloIPCParcelable) intent.getParcelableExtra("parcel");
            if (profiloIPCParcelable == null || (iBinder = profiloIPCParcelable.A00) == null) {
                i = 1124539031;
            } else {
                try {
                    ProfiloMultiProcessTraceListenerImpl.A00(iBinder).COA(this.A00);
                } catch (RemoteException e) {
                    e = e;
                    str = "ProfiloMainBroadcastReceiver";
                    str2 = "Failed to call method onReceive on listener.  Listener's process is dead";
                    Log.e(str, str2, e);
                    i = -1756626895;
                    C0DX.A0D(i, iA01, intent);
                } catch (Exception e2) {
                    e = e2;
                    str = "ProfiloMainBroadcastReceiver";
                    str2 = "Failed to retrieve listener from parcel";
                    Log.e(str, str2, e);
                    i = -1756626895;
                    C0DX.A0D(i, iA01, intent);
                }
                i = -1756626895;
            }
        }
        C0DX.A0D(i, iA01, intent);
    }
}
