package p000X;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.IBinder;
import dalvik.annotation.optimization.NeverInline;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.Set;

/* renamed from: X.0xv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractServiceC24500xv extends Service implements InterfaceC058803j {
    public static final Set A01 = AnonymousClass001.A0x();
    public AbstractC09830Mx A00;

    private final synchronized AbstractC09830Mx A01() {
        AbstractC09830Mx abstractC09830Mx;
        C0RJ.A00();
        try {
            abstractC09830Mx = this.A00;
            if (abstractC09830Mx == null) {
                AbstractC14480df.A01("AsyncService.getDelegateInstance()");
                try {
                    try {
                        try {
                            try {
                                try {
                                    Object objNewInstance = Class.forName(A02()).getDeclaredConstructor(AbstractServiceC24500xv.class).newInstance(this);
                                    if (objNewInstance == null) {
                                        C24750yX.A0K(objNewInstance, "null cannot be cast to non-null type com.facebook.startup.services.AsyncServiceDelegate");
                                        throw C0RU.createAndThrow();
                                    }
                                    abstractC09830Mx = (AbstractC09830Mx) objNewInstance;
                                    AbstractC14480df.A00();
                                    this.A00 = abstractC09830Mx;
                                    if (abstractC09830Mx == null) {
                                        C24750yX.A08();
                                        throw C0RU.createAndThrow();
                                    }
                                } catch (IllegalAccessException e) {
                                    throw new IllegalArgumentException(e);
                                } catch (InstantiationException e2) {
                                    throw new IllegalArgumentException(e2);
                                }
                            } catch (NoSuchMethodException e3) {
                                throw new IllegalArgumentException(e3);
                            }
                        } catch (InvocationTargetException e4) {
                            Throwable cause = e4.getCause();
                            if (cause == null) {
                                cause = e4;
                            }
                            if (cause instanceof RuntimeException) {
                                throw ((RuntimeException) cause);
                            }
                            throw AnonymousClass001.A0U(cause);
                        }
                    } catch (ClassNotFoundException e5) {
                        throw new IllegalArgumentException(e5);
                    }
                } catch (Throwable th) {
                    AbstractC14480df.A00();
                    throw th;
                }
            }
            abstractC09830Mx.A0F();
        } catch (Throwable th2) {
            throw th2;
        }
        return abstractC09830Mx;
    }

    public abstract String A02();

    @Override // p000X.InterfaceC058803j
    public Object B80(Object obj) {
        C24750yX.A0G(obj, 0);
        return A01().B80(obj);
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        C24750yX.A0G(context, 0);
        AbstractC14480df.A01("AsyncService.attachBaseContext()");
        super.attachBaseContext(context);
        A01();
        AbstractC14480df.A00();
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        C24750yX.A0G(configuration, 0);
        super.onConfigurationChanged(configuration);
        AbstractC14480df.A00();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        IBinder iBinderA0I = A00(this, "AsyncService.onBind()").A0I(intent);
        AbstractC14480df.A00();
        return iBinderA0I;
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
        AbstractC14480df.A00();
    }

    @Override // android.app.Service
    public void onStart(Intent intent, int i) {
        A00(this, "AsyncService.onStart()").A0G(intent, i);
        AbstractC14480df.A00();
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent intent) {
        super.onTaskRemoved(intent);
        AbstractC14480df.A00();
    }

    @Override // android.app.Service, android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        super.onTrimMemory(i);
        AbstractC14480df.A00();
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        boolean zA0L = A00(this, "AsyncService.onUnbind()").A0L(intent);
        AbstractC14480df.A00();
        return zA0L;
    }

    public AbstractServiceC24500xv() {
        C24750yX.A0C(AnonymousClass001.A0Y(this));
    }

    @NeverInline
    public static AbstractC09830Mx A00(AbstractServiceC24500xv abstractServiceC24500xv, String str) {
        AbstractC14480df.A01(str);
        return abstractServiceC24500xv.A01();
    }

    public final void A08(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(fileDescriptor, printWriter, strArr);
    }

    public final boolean A09(Intent intent) {
        return super.onUnbind(intent);
    }

    @Override // p000X.InterfaceC058803j
    public void D3i(Object obj, Object obj2) {
        C24750yX.A0I(obj, obj2);
        A01().D3i(obj, obj2);
    }

    @Override // android.app.Service
    public void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        C24750yX.A0I(fileDescriptor, printWriter);
        C24750yX.A0G(strArr, 2);
        A00(this, "AsyncService.dump()").A0H(fileDescriptor, printWriter, strArr);
        AbstractC14480df.A00();
    }

    @Override // android.app.Service
    public void onCreate() {
        int iA00 = AbstractC07770Ce.A00(this, 340973479);
        int iA04 = C0DX.A04(647427856);
        A00(this, "AsyncService.onCreate()").A0J();
        AbstractC14480df.A00();
        C0DX.A0A(2021376269, iA04);
        AbstractC07770Ce.A02(1674187040, iA00);
    }

    @Override // android.app.Service
    public void onDestroy() {
        int iA04 = C0DX.A04(1471674110);
        A00(this, "AsyncService.onDestroy()").A0E();
        AbstractC14480df.A00();
        C0DX.A0A(-1029305955, iA04);
        AbstractC058102y.A00(this);
    }

    @Override // android.app.Service
    public void onRebind(Intent intent) {
        int iA04 = C0DX.A04(151367287);
        A00(this, "AsyncService.onRebind()").A0K(intent);
        AbstractC14480df.A00();
        C0DX.A0A(-246986482, iA04);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        int iA01 = AbstractC07770Ce.A01(this, 957196320);
        int iA04 = C0DX.A04(-453467911);
        int iA0D = A00(this, "AsyncService.onStartCommand()").A0D(intent, i, i2);
        AbstractC14480df.A00();
        C0DX.A0A(-502040724, iA04);
        AbstractC07770Ce.A03(-1671954985, iA01);
        return iA0D;
    }

    public final void A03() {
        super.onCreate();
    }

    public final void A04() {
        super.onDestroy();
    }

    public final void A05() {
        super.stopSelf();
    }

    public final void A06(Intent intent) {
        super.onRebind(intent);
    }

    public final void A07(Intent intent, int i) {
        super.onStart(intent, i);
    }
}
