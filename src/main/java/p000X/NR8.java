package p000X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Binder;
import android.os.IBinder;
import android.os.Process;
import android.util.Log;
import java.util.Queue;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes9.dex */
public final class NR8 implements ServiceConnection {
    public Context A00;
    public Intent A01;
    public Queue A02;
    public ScheduledExecutorService A03;
    public boolean A04;
    public LHa A05;

    /* JADX WARN: Code restructure failed: missing block: B:19:0x004c, code lost:
    
        if (r6.A04 != false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004e, code lost:
    
        r6.A04 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005e, code lost:
    
        if (p000X.C35021fC.A00().A03(r6.A00, r6.A01, r6, 65) != false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0060, code lost:
    
        android.util.Log.e("EnhancedIntentService", "binding to the service failed");
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0066, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0067, code lost:
    
        android.util.Log.e("EnhancedIntentService", "Exception while binding the service", r1);
     */
    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r6v0 X.NR8) */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final synchronized void A00(NR8 nr8) {
        synchronized (nr8) {
            while (true) {
                Queue queue = nr8.A02;
                if (queue.isEmpty()) {
                    break;
                }
                LHa lHa = nr8.A05;
                if (lHa == null || !lHa.isBinderAlive()) {
                    break;
                }
                C46940MXe c46940MXe = (C46940MXe) queue.poll();
                LHa lHa2 = nr8.A05;
                if (Binder.getCallingUid() != Process.myUid()) {
                    throw new SecurityException("Binding only allowed within app");
                }
                AbstractServiceC44856L8s abstractServiceC44856L8s = lHa2.A00;
                if (abstractServiceC44856L8s.A04(c46940MXe.A01)) {
                    c46940MXe.A00();
                } else {
                    abstractServiceC44856L8s.A03.execute(new RunnableC50099OCl(c46940MXe, lHa2));
                }
            }
        }
        nr8.A04 = false;
        while (true) {
            Queue queue2 = nr8.A02;
            if (queue2.isEmpty()) {
                break;
            } else {
                ((C46940MXe) queue2.poll()).A00();
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        C18P.A1L("EnhancedIntentService", componentName);
        this.A04 = false;
        if (!(iBinder instanceof LHa)) {
            String strValueOf = String.valueOf(iBinder);
            Log.e("EnhancedIntentService", C18P.A0n("Invalid service connection: ", strValueOf, AnonymousClass001.A0l(C18O.A04(strValueOf) + 28)));
            while (true) {
                Queue queue = this.A02;
                if (queue.isEmpty()) {
                    break;
                } else {
                    ((C46940MXe) queue.poll()).A00();
                }
            }
        } else {
            this.A05 = (LHa) iBinder;
            A00(this);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        C18P.A1L("EnhancedIntentService", componentName);
        A00(this);
    }
}
