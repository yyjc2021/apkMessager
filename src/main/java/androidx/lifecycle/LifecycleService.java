package androidx.lifecycle;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import kotlin.Deprecated;
import p000X.AbstractC058102y;
import p000X.AbstractC07770Ce;
import p000X.C0DX;

/* loaded from: classes.dex */
public abstract class LifecycleService extends Service implements LifecycleOwner {
    public final ServiceLifecycleDispatcher dispatcher = new ServiceLifecycleDispatcher(this);

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return this.dispatcher.getLifecycle();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        this.dispatcher.onServicePreSuperOnBind();
        return null;
    }

    @Override // android.app.Service
    @Deprecated(message = "Deprecated in Java")
    public void onStart(Intent intent, int i) {
        this.dispatcher.onServicePreSuperOnStart();
        super.onStart(intent, i);
    }

    @Override // android.app.Service
    public void onCreate() {
        int iA00 = AbstractC07770Ce.A00(this, 786295562);
        int iA04 = C0DX.A04(619807071);
        this.dispatcher.onServicePreSuperOnCreate();
        super.onCreate();
        C0DX.A0A(883873377, iA04);
        AbstractC07770Ce.A02(1996044759, iA00);
    }

    @Override // android.app.Service
    public void onDestroy() {
        int iA04 = C0DX.A04(1661363161);
        this.dispatcher.onServicePreSuperOnDestroy();
        super.onDestroy();
        C0DX.A0A(-1692196149, iA04);
        AbstractC058102y.A00(this);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        int iA01 = AbstractC07770Ce.A01(this, -1616539017);
        int iA04 = C0DX.A04(-35702725);
        int iOnStartCommand = super.onStartCommand(intent, i, i2);
        C0DX.A0A(2113204911, iA04);
        AbstractC07770Ce.A03(-66011791, iA01);
        return iOnStartCommand;
    }
}
