package p000X;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.Set;

/* renamed from: X.0aI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractJobServiceC12560aI extends JobService implements InterfaceC058803j {
    public static final Set A01 = AnonymousClass001.A0x();
    public C0XN A00;

    private final synchronized C0XN A01() throws Throwable {
        C0XN c0xn;
        C0RJ.A00();
        synchronized (this) {
            try {
                c0xn = this.A00;
                if (c0xn == null) {
                    AbstractC14480df.A01("AsyncJobService.getDelegateInstance()");
                    try {
                        try {
                            Object objNewInstance = Class.forName("com.facebook.analytics2.logger.legacy.uploader.LollipopUploadServiceDelegate").getDeclaredConstructor(AbstractJobServiceC12560aI.class).newInstance(this);
                            C24750yX.A0K(objNewInstance, "null cannot be cast to non-null type com.facebook.startup.services.AsyncJobServiceDelegate");
                            c0xn = (C0XN) objNewInstance;
                            AbstractC14480df.A00();
                            this.A00 = c0xn;
                        } catch (Exception e) {
                            if (e instanceof InvocationTargetException) {
                                Throwable cause = ((InvocationTargetException) e).getCause();
                                if (cause == null) {
                                    cause = e;
                                }
                                if (cause instanceof RuntimeException) {
                                    throw cause;
                                }
                                throw AnonymousClass001.A0U(cause);
                            }
                            if ((e instanceof ClassNotFoundException) || (e instanceof InstantiationException) || (e instanceof NoSuchMethodException) || (e instanceof IllegalAccessException)) {
                                throw new IllegalArgumentException(e);
                            }
                            throw AnonymousClass001.A0U(e);
                        }
                    } catch (Throwable th) {
                        AbstractC14480df.A00();
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c0xn;
        C0OO.A00(c0xn);
        synchronized (c0xn) {
            try {
                if (!c0xn.A00) {
                    c0xn.A00 = true;
                    super.onCreate();
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return c0xn;
    }

    @Override // p000X.InterfaceC058803j
    public Object B80(Object obj) {
        C24750yX.A0G(obj, 0);
        return A01().A01.A00(obj);
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) throws Throwable {
        C24750yX.A0G(context, 0);
        AbstractC14480df.A01("AsyncJobService.attachBaseContext()");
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

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        C24750yX.A0G(jobParameters, 0);
        AbstractC14480df.A01("AsyncJobService.onStartJob()");
        boolean zA04 = A01().A04(jobParameters);
        AbstractC14480df.A00();
        return zA04;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        C24750yX.A0G(jobParameters, 0);
        AbstractC14480df.A01("AsyncJobService.onStopJob()");
        A01().A03(jobParameters);
        AbstractC14480df.A00();
        return true;
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
        AbstractC14480df.A00();
    }

    @Override // android.app.Service
    public void onStart(Intent intent, int i) {
        super.onStart(intent, i);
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
        boolean zOnUnbind = super.onUnbind(intent);
        AbstractC14480df.A00();
        return zOnUnbind;
    }

    public AbstractJobServiceC12560aI() {
        C24750yX.A0C(AnonymousClass001.A0Y(this));
    }

    public static AbstractJobServiceC12560aI A00(AbstractJobServiceC12560aI abstractJobServiceC12560aI, String str) {
        AbstractC14480df.A01(str);
        return abstractJobServiceC12560aI.A01().A02;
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
        super.dump(fileDescriptor, printWriter, strArr);
        AbstractC14480df.A00();
    }

    @Override // android.app.Service
    public void onCreate() {
        int iA00 = AbstractC07770Ce.A00(this, 1480644006);
        int iA04 = C0DX.A04(-682206136);
        AbstractC14480df.A01("AsyncJobService.onCreate()");
        A01().A02();
        AbstractC14480df.A00();
        C0DX.A0A(560067652, iA04);
        AbstractC07770Ce.A02(-1426617165, iA00);
    }

    @Override // android.app.Service
    public void onDestroy() {
        int iA04 = C0DX.A04(1239182287);
        AbstractC14480df.A01("AsyncJobService.onDestroy()");
        A01().A01();
        AbstractC14480df.A00();
        C0DX.A0A(-1839215291, iA04);
        AbstractC058102y.A00(this);
    }

    @Override // android.app.Service
    public void onRebind(Intent intent) {
        int iA04 = C0DX.A04(1571256607);
        super.onRebind(intent);
        AbstractC14480df.A00();
        C0DX.A0A(1803412913, iA04);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        int iA01 = AbstractC07770Ce.A01(this, -685649291);
        int iA04 = C0DX.A04(368094462);
        AbstractC14480df.A01("AsyncJobService.onStartCommand()");
        int iA00 = A01().A00(intent, i2);
        AbstractC14480df.A00();
        C0DX.A0A(497383843, iA04);
        AbstractC07770Ce.A03(-17483348, iA01);
        return iA00;
    }

    public final void A02() {
        super.onDestroy();
    }
}
