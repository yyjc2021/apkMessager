package p000X;

import android.app.Service;
import android.app.job.JobParameters;
import android.app.job.JobServiceEngine;
import android.app.job.JobWorkItem;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.util.Log;
import java.util.HashMap;

@Deprecated
/* renamed from: X.0T3, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0T3 extends Service {
    public static final Object A02 = AnonymousClass001.A0S();
    public static final HashMap A03 = AnonymousClass001.A0w();
    public C0JG A00;
    public C0T5 A01;

    public abstract void A05(Intent intent);

    public static void A00(Context context, Intent intent, Class cls, int i) {
        ComponentName componentName = new ComponentName(context, (Class<?>) cls);
        if (intent == null) {
            throw AnonymousClass001.A0L("work must not be null");
        }
        synchronized (A02) {
            HashMap map = A03;
            C10110Oh c10110Oh = (C10110Oh) map.get(componentName);
            if (c10110Oh == null) {
                c10110Oh = new C10110Oh(componentName, context, i);
                map.put(componentName, c10110Oh);
            }
            c10110Oh.A00(i);
            c10110Oh.A03.enqueue(c10110Oh.A02, new JobWorkItem(intent));
        }
    }

    public C0T2 A04() {
        final C0GN c0gn;
        C0T5 c0t5 = this.A01;
        if (c0t5 == null) {
            throw AnonymousClass001.A0R("monitor-enter");
        }
        try {
            c0gn = (C0GN) c0t5;
        } catch (SecurityException e) {
            String message = e.getMessage();
            if (message == null || !message.contains("Caller no longer running")) {
                throw e;
            }
            Log.e("JobIntentService", "Captured a \"Caller no longer running\"", e);
        }
        synchronized (c0gn.A02) {
            JobParameters jobParameters = c0gn.A00;
            if (jobParameters == null) {
                return null;
            }
            final JobWorkItem jobWorkItemDequeueWork = jobParameters.dequeueWork();
            if (jobWorkItemDequeueWork != null) {
                jobWorkItemDequeueWork.getIntent().setExtrasClassLoader(c0gn.A01.getClassLoader());
                return new C0T2(jobWorkItemDequeueWork, c0gn) { // from class: X.0JH
                    public final JobWorkItem A00;
                    public final /* synthetic */ C0GN A01;

                    {
                        this.A01 = c0gn;
                        this.A00 = jobWorkItemDequeueWork;
                    }

                    @Override // p000X.C0T2
                    public void AH6() {
                        C0GN c0gn2 = this.A01;
                        synchronized (c0gn2.A02) {
                            JobParameters jobParameters2 = c0gn2.A00;
                            if (jobParameters2 != null) {
                                jobParameters2.completeWork(this.A00);
                            }
                        }
                    }

                    @Override // p000X.C0T2
                    public Intent getIntent() {
                        return this.A00.getIntent();
                    }
                };
            }
            return null;
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        Object obj = this.A01;
        if (obj != null) {
            return ((JobServiceEngine) obj).getBinder();
        }
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        int iA00 = AbstractC07770Ce.A00(this, -1748091824);
        int iA04 = C0DX.A04(-53271393);
        super.onCreate();
        this.A01 = new C0GN(this);
        C0DX.A0A(-115488877, iA04);
        AbstractC07770Ce.A02(1987413319, iA00);
    }

    @Override // android.app.Service
    public void onDestroy() {
        int iA04 = C0DX.A04(773526438);
        super.onDestroy();
        C0DX.A0A(1602302229, iA04);
        AbstractC058102y.A00(this);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        int iA01 = AbstractC07770Ce.A01(this, 1529133293);
        C0DX.A0A(-1744990353, C0DX.A04(1622148265));
        AbstractC07770Ce.A03(493196311, iA01);
        return 2;
    }
}
