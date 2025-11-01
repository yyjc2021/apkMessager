package p000X;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.concurrent.CountDownLatch;

/* renamed from: X.3pw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class ServiceConnectionC81253pw implements ServiceConnection {
    public final CountDownLatch A00 = new CountDownLatch(1);
    public final /* synthetic */ C81243pv A01;

    public ServiceConnectionC81253pw(C81243pv c81243pv) {
        this.A01 = c81243pv;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        C81243pv c81243pv = this.A01;
        C58172j3 c58172j3 = c81243pv.A03;
        c81243pv.A02.now();
        c58172j3.A00(new C58202jA(new Object[0]));
        C81243pv.A01(iBinder, c81243pv);
        this.A00.countDown();
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        C81243pv c81243pv = this.A01;
        C58172j3 c58172j3 = c81243pv.A03;
        c81243pv.A02.now();
        c58172j3.A00(new C58202jA(C18N.A1Z()));
        c81243pv.A00 = null;
    }
}
