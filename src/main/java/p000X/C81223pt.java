package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mqtt.service.MqttServiceV2;
import com.facebook.mqtt.service.ipc.IMqttXplatService;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* renamed from: X.3pt */
/* loaded from: classes3.dex */
public final class C81223pt implements HOL {
    public final Context A00;
    public final C0M4 A01;
    public final C0M4 A02;
    public final C0M4 A03;
    public final C0M4 A04;
    public final C0M4 A05;
    public final C0M4 A06;
    public final C0M4 A07;

    public C81223pt(Context context) {
        this.A05 = new C271818c(32864);
        this.A06 = new C271818c(68404);
        this.A03 = new C271818c(65750);
        this.A02 = new C271818c(16836);
        this.A01 = new C271818c(67309);
        this.A04 = new C271818c(16644);
        this.A00 = context;
        this.A07 = new C271918d(context, 66107);
    }

    @Override // p000X.HOL
    public C81243pv CfH() {
        boolean zAwait;
        long jLongValue = ((Number) this.A07.get()).longValue();
        Context context = this.A00;
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        C273618z c273618z = (C273618z) this.A01.get();
        C1Z9 c1z9 = (C1Z9) this.A04.get();
        if (!c273618z.A04()) {
            c273618z.A02();
        }
        c1z9.init();
        try {
            C36331ha c36331ha = (C36331ha) C272118f.A01(16668);
            if (!c36331ha.A01.get()) {
                c36331ha.A01();
            }
            C58092iu c58092iu = (C58092iu) C272118f.A01(16835);
            C40011on c40011on = (C40011on) this.A06.get();
            C81243pv c81243pv = new C81243pv(context, fbUserSessionA06, (C0Js) this.A03.get(), c58092iu, (C58172j3) this.A02.get(), c40011on, (C81233pu) this.A05.get());
            synchronized (c81243pv) {
                IMqttXplatService iMqttXplatService = c81243pv.A00;
                try {
                    if (iMqttXplatService != null) {
                        try {
                            if (iMqttXplatService.isConnectedOrConnecting()) {
                            }
                        } catch (RuntimeException e) {
                            C81243pv.A02(e);
                        }
                        return c81243pv;
                    }
                    C40011on c40011on2 = c81243pv.A04;
                    Context context2 = c81243pv.A01;
                    Intent intent = new Intent(context2, (Class<?>) MqttServiceV2.class);
                    ServiceConnectionC81253pw serviceConnectionC81253pw = c81243pv.A06;
                    C1tI c1tIA02 = c40011on2.A02(context2, intent, serviceConnectionC81253pw);
                    if (c1tIA02.A01) {
                        IBinder iBinder = c1tIA02.A00;
                        if (iBinder != null) {
                            C81243pv.A01(iBinder, c81243pv);
                        } else {
                            try {
                                C02M.A05("MqttXplatPushServiceClientImpl.waitForFirstConnection", 287594079);
                                CountDownLatch countDownLatch = serviceConnectionC81253pw.A00;
                                boolean z = false;
                                try {
                                    long nanos = TimeUnit.MILLISECONDS.toNanos(jLongValue);
                                    long jNanoTime = System.nanoTime() + nanos;
                                    while (true) {
                                        try {
                                            zAwait = countDownLatch.await(nanos, TimeUnit.NANOSECONDS);
                                            break;
                                        } catch (InterruptedException unused) {
                                            z = true;
                                            nanos = jNanoTime - System.nanoTime();
                                        }
                                    }
                                    C02M.A00(958304825);
                                    if (!zAwait) {
                                    }
                                } finally {
                                    if (z) {
                                        AnonymousClass001.A16();
                                    }
                                }
                            } catch (Throwable th) {
                                C02M.A00(265224977);
                                throw th;
                            }
                        }
                        return c81243pv;
                    }
                } catch (RuntimeException e2) {
                    C81243pv.A02(e2);
                }
                C18960nH.A03(C81223pt.class, "Failed to bind to XplatService");
                return c81243pv;
            }
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    public C81223pt() {
    }
}
