package p000X;

import android.app.ActivityManager;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BackgroundDetector;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import com.google.android.gms.common.internal.TelemetryData;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.1cM */
/* loaded from: classes2.dex */
public final class C33631cM implements Handler.Callback {
    public static C33631cM A0F;
    public static final Status A0G = new Status(4, "Sign-out occurred while this API call was in progress.");
    public static final Status A0H = new Status(4, "The user must be signed in to make this API call.");
    public static final Object A0I = new Object();
    public OVM A02;
    public TelemetryData A04;
    public final Context A05;
    public final Handler A06;
    public final GoogleApiAvailability A07;
    public final C33711cW A08;
    public volatile boolean A0E;
    public long A00 = 10000;
    public boolean A03 = false;
    public final AtomicInteger A0B = new AtomicInteger(1);
    public final AtomicInteger A0C = new AtomicInteger(0);
    public final Map A09 = new ConcurrentHashMap(5, 0.75f, 1);
    public C78053ju A01 = null;
    public final Set A0A = new C0SN(0);
    public final Set A0D = new C0SN(0);

    public C33631cM(Context context, Looper looper, GoogleApiAvailability googleApiAvailability) {
        this.A0E = true;
        this.A05 = context;
        HandlerC33701cV handlerC33701cV = new HandlerC33701cV(looper, this);
        this.A06 = handlerC33701cV;
        this.A07 = googleApiAvailability;
        this.A08 = new C33711cW(googleApiAvailability);
        PackageManager packageManager = context.getPackageManager();
        Boolean boolValueOf = AbstractC32871au.A03;
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.automotive"));
            AbstractC32871au.A03 = boolValueOf;
        }
        if (boolValueOf.booleanValue()) {
            this.A0E = false;
        }
        handlerC33701cV.sendMessage(handlerC33701cV.obtainMessage(6));
    }

    @NeverInline
    public static Status A00(ConnectionResult connectionResult, C33591cI c33591cI) {
        return new Status(connectionResult.A02, connectionResult, AbstractC10760Rg.A0x("API: ", c33591cI.A00.A02, " is not available on this device. Connection failed with: ", String.valueOf(connectionResult)), 17);
    }

    public static C33631cM A01(Context context) {
        C33631cM c33631cM;
        HandlerThread handlerThread;
        synchronized (A0I) {
            c33631cM = A0F;
            if (c33631cM == null) {
                synchronized (C33661cQ.A07) {
                    handlerThread = C33661cQ.A05;
                    if (handlerThread == null) {
                        HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", 9);
                        AbstractC11190Tg.A00(handlerThread2);
                        C33661cQ.A05 = handlerThread2;
                        handlerThread2.start();
                        handlerThread = C33661cQ.A05;
                    }
                }
                c33631cM = new C33631cM(context.getApplicationContext(), handlerThread.getLooper(), GoogleApiAvailability.A00);
                A0F = c33631cM;
            }
        }
        return c33631cM;
    }

    private final C1d6 A02(AbstractC63332tk abstractC63332tk) {
        Map map = this.A09;
        C33591cI c33591cI = abstractC63332tk.A06;
        C1d6 c1d6 = (C1d6) map.get(c33591cI);
        if (c1d6 == null) {
            c1d6 = new C1d6(abstractC63332tk, this);
            map.put(c33591cI, c1d6);
        }
        if (c1d6.A04.Crm()) {
            this.A0D.add(c33591cI);
        }
        c1d6.A0A();
        return c1d6;
    }

    public static void A03() {
        synchronized (A0I) {
            C33631cM c33631cM = A0F;
            if (c33631cM != null) {
                c33631cM.A0C.incrementAndGet();
                Handler handler = c33631cM.A06;
                handler.sendMessageAtFrontOfQueue(handler.obtainMessage(10));
            }
        }
    }

    private final void A04() {
        TelemetryData telemetryData = this.A04;
        if (telemetryData != null) {
            if (telemetryData.A01 > 0 || A07()) {
                OVM m8e = this.A02;
                if (m8e == null) {
                    m8e = new M8E(this.A05, C44981LFv.A01, M8E.A00, C33561cF.A02);
                    this.A02 = m8e;
                }
                m8e.Bey(telemetryData);
            }
            this.A04 = null;
        }
    }

    public final void A05(ConnectionResult connectionResult, int i) {
        if (A08(connectionResult, i)) {
            return;
        }
        Handler handler = this.A06;
        handler.sendMessage(handler.obtainMessage(5, i, 0, connectionResult));
    }

    public final void A06(C78053ju c78053ju) {
        synchronized (A0I) {
            if (this.A01 != c78053ju) {
                this.A01 = c78053ju;
                this.A0A.clear();
            }
            this.A0A.addAll(c78053ju.A00);
        }
    }

    public final boolean A07() {
        if (this.A03) {
            return false;
        }
        RootTelemetryConfiguration rootTelemetryConfiguration = C2HR.A00().A00;
        if (rootTelemetryConfiguration != null && !rootTelemetryConfiguration.A03) {
            return false;
        }
        int i = this.A08.A01.get(203400000, -1);
        return i == -1 || i == 0;
    }

    public final boolean A08(ConnectionResult connectionResult, int i) {
        boolean zIsInstantApp;
        PendingIntent activity;
        Boolean bool;
        GoogleApiAvailability googleApiAvailability = this.A07;
        Context context = this.A05;
        synchronized (C69483Fx.class) {
            Context applicationContext = context.getApplicationContext();
            Context context2 = C69483Fx.A00;
            if (context2 == null || (bool = C69483Fx.A01) == null || context2 != applicationContext) {
                C69483Fx.A01 = null;
                zIsInstantApp = applicationContext.getPackageManager().isInstantApp();
                C69483Fx.A01 = Boolean.valueOf(zIsInstantApp);
                C69483Fx.A00 = applicationContext;
            } else {
                zIsInstantApp = bool.booleanValue();
            }
        }
        if (!zIsInstantApp) {
            if (connectionResult.A01()) {
                activity = connectionResult.A02;
            } else {
                Intent intentA06 = googleApiAvailability.A06(context, null, connectionResult.A01);
                if (intentA06 != null) {
                    activity = PendingIntent.getActivity(context, 0, intentA06, 201326592);
                }
            }
            if (activity != null) {
                int i2 = connectionResult.A01;
                Intent intentA0E = C18N.A0E(context, GoogleApiActivity.class);
                intentA0E.putExtra("pending_intent", activity);
                intentA0E.putExtra(AbstractC44809L6o.A00(415), i);
                intentA0E.putExtra(AbstractC44809L6o.A00(481), true);
                GoogleApiAvailability.A03(PendingIntent.getActivity(context, 0, intentA0E, AbstractC47534Mjx.A00 | 134217728), context, googleApiAvailability, i2);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:298:0x02d8, code lost:
    
        if (r1.A02 != false) goto L299;
     */
    /* JADX WARN: Removed duplicated region for block: B:215:0x011f  */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean handleMessage(Message message) {
        C1d6 c1d6;
        InterfaceC880048b interfaceC880048b;
        String str;
        int i;
        String str2;
        Status statusA00;
        int i2 = message.what;
        switch (i2) {
            case 1:
                this.A00 = true == AnonymousClass001.A1U(message.obj) ? 10000L : 300000L;
                Handler handler = this.A06;
                handler.removeMessages(12);
                Iterator itA0v = C18O.A0v(this.A09);
                while (itA0v.hasNext()) {
                    handler.sendMessageDelayed(handler.obtainMessage(12, itA0v.next()), this.A00);
                }
                return true;
            case 2:
                throw AnonymousClass001.A0R("zab");
            case 3:
                Iterator itA0u = C18O.A0u(this.A09);
                while (itA0u.hasNext()) {
                    C1d6 c1d62 = (C1d6) itA0u.next();
                    C1ZW.A01(c1d62.A0C.A06);
                    c1d62.A01 = null;
                    c1d62.A0A();
                }
                return true;
            case 4:
            case 8:
            case 13:
                C65792yS c65792yS = (C65792yS) message.obj;
                C1d6 c1d6A02 = (C1d6) this.A09.get(c65792yS.A01.A06);
                if (c1d6A02 == null) {
                    c1d6A02 = A02(c65792yS.A01);
                }
                if (!c1d6A02.A04.Crm() || this.A0C.get() == c65792yS.A00) {
                    c1d6A02.A0E(c65792yS.A02);
                    return true;
                }
                c65792yS.A02.A00(A0G);
                c1d6A02.A0B();
                return true;
            case 5:
                int i3 = message.arg1;
                ConnectionResult connectionResult = (ConnectionResult) message.obj;
                Iterator itA0u2 = C18O.A0u(this.A09);
                while (itA0u2.hasNext()) {
                    C1d6 c1d63 = (C1d6) itA0u2.next();
                    if (c1d63.A03 == i3) {
                        if (connectionResult.A01 == 13) {
                            boolean z = GooglePlayServicesUtil.A00;
                            statusA00 = new Status(17, AbstractC10760Rg.A0x("Error resolution was canceled by the user, original error message: ", "CANCELED", ": ", connectionResult.A03));
                        } else {
                            statusA00 = A00(connectionResult, c1d63.A05);
                        }
                        C1d6.A01(statusA00, c1d63);
                        return true;
                    }
                }
                Log.wtf("GoogleApiManager", AbstractC10760Rg.A0i("Could not find API instance ", " while trying to fail enqueued calls.", i3), new Exception());
                return true;
            case 6:
                Context context = this.A05;
                if (context.getApplicationContext() instanceof Application) {
                    BackgroundDetector.A00((Application) context.getApplicationContext());
                    BackgroundDetector backgroundDetector = BackgroundDetector.A04;
                    C4KH c4kh = new C4KH() { // from class: X.3Um
                        @Override // p000X.C4KH
                        public final void Bqz(boolean z2) {
                            C18N.A1C(this.A00.A06, Boolean.valueOf(z2), 1);
                        }
                    };
                    synchronized (backgroundDetector) {
                        backgroundDetector.A01.add(c4kh);
                    }
                    AtomicBoolean atomicBoolean = backgroundDetector.A03;
                    if (!atomicBoolean.get()) {
                        Boolean boolValueOf = C3AH.A00;
                        if (boolValueOf == null) {
                            boolValueOf = Boolean.valueOf(Process.isIsolated());
                            C3AH.A00 = boolValueOf;
                        }
                        if (!boolValueOf.booleanValue()) {
                            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                            ActivityManager.getMyMemoryState(runningAppProcessInfo);
                            if (!atomicBoolean.getAndSet(true) && runningAppProcessInfo.importance > 100) {
                                backgroundDetector.A02.set(true);
                            }
                            if (!backgroundDetector.A02.get()) {
                            }
                        }
                    } else if (!backgroundDetector.A02.get()) {
                        this.A00 = 300000L;
                        return true;
                    }
                }
                return true;
            case 7:
                A02((AbstractC63332tk) message.obj);
                return true;
            case 9:
                Map map = this.A09;
                if (map.containsKey(message.obj)) {
                    c1d6 = (C1d6) map.get(message.obj);
                    C1ZW.A01(c1d6.A0C.A06);
                    break;
                }
                return true;
            case 10:
                Set set = this.A0D;
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    C1d6 c1d64 = (C1d6) this.A09.remove(it.next());
                    if (c1d64 != null) {
                        c1d64.A0B();
                    }
                }
                set.clear();
                return true;
            case 11:
                Map map2 = this.A09;
                if (map2.containsKey(message.obj)) {
                    C1d6 c1d65 = (C1d6) map2.get(message.obj);
                    C33631cM c33631cM = c1d65.A0C;
                    Handler handler2 = c33631cM.A06;
                    C1ZW.A01(handler2);
                    if (c1d65.A02) {
                        C33591cI c33591cI = c1d65.A05;
                        handler2.removeMessages(11, c33591cI);
                        handler2.removeMessages(9, c33591cI);
                        c1d65.A02 = false;
                        if (c33631cM.A07.A05(c33631cM.A05, 12451000) == 18) {
                            i = 21;
                            str2 = "Connection timed out waiting for Google Play services update to complete.";
                        } else {
                            i = 22;
                            str2 = "API failed to connect while resuming due to an unknown error.";
                        }
                        C1d6.A01(new Status(i, str2), c1d65);
                        interfaceC880048b = c1d65.A04;
                        str = "Timing out connection while resuming.";
                        interfaceC880048b.AOc(str);
                        return true;
                    }
                }
                return true;
            case 12:
                Map map3 = this.A09;
                if (map3.containsKey(message.obj)) {
                    C1d6 c1d66 = (C1d6) map3.get(message.obj);
                    C1ZW.A01(c1d66.A0C.A06);
                    interfaceC880048b = c1d66.A04;
                    if (interfaceC880048b.isConnected() && c1d66.A08.isEmpty()) {
                        C35061fG c35061fG = c1d66.A06;
                        if (!c35061fG.A00.isEmpty() || !c35061fG.A01.isEmpty()) {
                            C1d6.A05(c1d66);
                            return true;
                        }
                        str = "Timing out service connection.";
                        interfaceC880048b.AOc(str);
                        return true;
                    }
                }
                return true;
            case 14:
                throw AnonymousClass001.A0R("zaa");
            case 15:
                C68733Cu c68733Cu = (C68733Cu) message.obj;
                Map map4 = this.A09;
                if (map4.containsKey(c68733Cu.A01)) {
                    c1d6 = (C1d6) map4.get(c68733Cu.A01);
                    if (c1d6.A07.contains(c68733Cu) && !c1d6.A02) {
                        if (c1d6.A04.isConnected()) {
                            C1d6.A03(c1d6);
                            return true;
                        }
                        c1d6.A0A();
                        return true;
                    }
                }
                return true;
            case 16:
                C68733Cu c68733Cu2 = (C68733Cu) message.obj;
                Map map5 = this.A09;
                if (map5.containsKey(c68733Cu2.A01)) {
                    C1d6.A07((C1d6) map5.get(c68733Cu2.A01), c68733Cu2);
                    return true;
                }
                return true;
            case 17:
                A04();
                return true;
            case 18:
                C68573Bc c68573Bc = (C68573Bc) message.obj;
                if (c68573Bc.A02 == 0) {
                    TelemetryData telemetryData = new TelemetryData(Arrays.asList(c68573Bc.A03), c68573Bc.A00);
                    OVM m8e = this.A02;
                    if (m8e == null) {
                        m8e = new M8E(this.A05, C44981LFv.A01, M8E.A00, C33561cF.A02);
                        this.A02 = m8e;
                    }
                    m8e.Bey(telemetryData);
                    return true;
                }
                TelemetryData telemetryData2 = this.A04;
                if (telemetryData2 != null) {
                    List list = telemetryData2.A00;
                    if (telemetryData2.A01 != c68573Bc.A00 || (list != null && list.size() >= c68573Bc.A01)) {
                        this.A06.removeMessages(17);
                        A04();
                    } else {
                        TelemetryData telemetryData3 = this.A04;
                        MethodInvocation methodInvocation = c68573Bc.A03;
                        List listA0t = telemetryData3.A00;
                        if (listA0t == null) {
                            listA0t = AnonymousClass001.A0t();
                            telemetryData3.A00 = listA0t;
                        }
                        listA0t.add(methodInvocation);
                    }
                }
                if (this.A04 == null) {
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    arrayListA0t.add(c68573Bc.A03);
                    this.A04 = new TelemetryData(arrayListA0t, c68573Bc.A00);
                    Handler handler3 = this.A06;
                    handler3.sendMessageDelayed(handler3.obtainMessage(17), c68573Bc.A02);
                    return true;
                }
                return true;
            case 19:
                this.A03 = false;
                return true;
            default:
                Log.w("GoogleApiManager", AbstractC10760Rg.A0V(AbstractC44809L6o.A00(285), i2));
                return false;
        }
    }
}
