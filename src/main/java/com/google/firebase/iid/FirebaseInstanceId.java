package com.google.firebase.iid;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.Pair;
import com.google.firebase.iid.FirebaseInstanceId;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.AbstractC76793hO;
import p000X.AnonymousClass001;
import p000X.AnonymousClass410;
import p000X.AnonymousClass416;
import p000X.C18O;
import p000X.C18P;
import p000X.C32301Zf;
import p000X.C32641aP;
import p000X.C34161dT;
import p000X.C34181dW;
import p000X.C34191dY;
import p000X.C36911ia;
import p000X.C36951ie;
import p000X.C36961if;
import p000X.C37471jZ;
import p000X.C37721k4;
import p000X.C3mH;
import p000X.C41N;
import p000X.C44840L7y;
import p000X.C64112vN;
import p000X.C64342vn;
import p000X.InterfaceC876746h;
import p000X.OVS;
import p000X.RunnableC64132vQ;
import p000X.ThreadFactoryC34171dU;

/* loaded from: classes2.dex */
public class FirebaseInstanceId {
    public static C34181dW A08;
    public static ScheduledExecutorService A09;
    public static final long A0A = TimeUnit.HOURS.toSeconds(8);
    public C36911ia A00;
    public boolean A01;
    public final C32301Zf A02;
    public final C36961if A03;
    public final C34161dT A04;
    public final C37471jZ A05;
    public final C36951ie A06;
    public final Executor A07;

    public FirebaseInstanceId(C32301Zf c32301Zf, InterfaceC876746h interfaceC876746h, C32641aP c32641aP) {
        String strA00;
        C32301Zf.A01(c32301Zf);
        Context context = c32301Zf.A00;
        C34161dT c34161dT = new C34161dT(context);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        ThreadFactory threadFactory = ThreadFactoryC34171dU.A00;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 30L, timeUnit, linkedBlockingQueue, threadFactory);
        ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(0, 1, 30L, timeUnit, new LinkedBlockingQueue(), threadFactory);
        this.A01 = false;
        if (C34161dT.A01(c32301Zf) == null) {
            throw AnonymousClass001.A0P("FirebaseInstanceId failed to initialize, FirebaseApp is missing project ID");
        }
        synchronized (FirebaseInstanceId.class) {
            if (A08 == null) {
                C32301Zf.A01(c32301Zf);
                A08 = new C34181dW(context);
            }
        }
        this.A02 = c32301Zf;
        this.A04 = c34161dT;
        C36911ia c36911ia = this.A00;
        if (c36911ia == null) {
            C32301Zf.A01(c32301Zf);
            c36911ia = (C36911ia) c32301Zf.A02.A02(C36911ia.class);
            c36911ia = (c36911ia == null || c36911ia.A01.A03() == 0) ? new C36911ia(c32301Zf, c34161dT, c32641aP, threadPoolExecutor) : c36911ia;
            this.A00 = c36911ia;
        }
        this.A00 = c36911ia;
        this.A07 = threadPoolExecutor2;
        this.A06 = new C36951ie(A08);
        C36961if c36961if = new C36961if(interfaceC876746h, this);
        this.A03 = c36961if;
        this.A05 = new C37471jZ(threadPoolExecutor);
        if (c36961if.A00()) {
            if (!A08(A00(C34161dT.A01(this.A02), "*"))) {
                C36951ie c36951ie = this.A06;
                synchronized (c36951ie) {
                    strA00 = C36951ie.A00(c36951ie);
                }
                if (strA00 == null) {
                    return;
                }
            }
            A03(this);
        }
    }

    public static C37721k4 A00(String str, String str2) {
        C37721k4 c37721k4;
        C37721k4 c37721k42;
        C34181dW c34181dW = A08;
        synchronized (c34181dW) {
            c37721k4 = null;
            String string = c34181dW.A01.getString(C34181dW.A01(str, str2), null);
            if (!TextUtils.isEmpty(string)) {
                if (string.startsWith("{")) {
                    try {
                        JSONObject jSONObject = new JSONObject(string);
                        c37721k42 = new C37721k4(jSONObject.getString("token"), jSONObject.getString("appVersion"), jSONObject.getLong("timestamp"));
                    } catch (JSONException e) {
                        String strValueOf = String.valueOf(e);
                        Log.w("FirebaseInstanceId", C18P.A0n("Failed to parse token: ", strValueOf, AnonymousClass001.A0l(C18O.A04(strValueOf) + 23)));
                    }
                } else {
                    c37721k42 = new C37721k4(string, null, 0L);
                }
                c37721k4 = c37721k42;
            }
        }
        return c37721k4;
    }

    public static final Object A01(AnonymousClass416 anonymousClass416, FirebaseInstanceId firebaseInstanceId) throws Throwable {
        try {
            return C41N.A01(anonymousClass416, TimeUnit.MILLISECONDS, LocationComponentOptions.STALE_STATE_DELAY_MS);
        } catch (InterruptedException | TimeoutException unused) {
            throw AnonymousClass001.A0H(AbstractC76793hO.A00(336));
        } catch (ExecutionException e) {
            Throwable cause = e.getCause();
            if (!(cause instanceof IOException)) {
                if (cause instanceof RuntimeException) {
                    throw cause;
                }
                throw new IOException(e);
            }
            if (!"INSTANCE_ID_RESET".equals(cause.getMessage())) {
                throw cause;
            }
            firebaseInstanceId.A06();
            throw cause;
        }
    }

    public static String A02() {
        C64112vN c64112vNA07;
        File fileA04;
        C34181dW c34181dW = A08;
        synchronized (c34181dW) {
            Map map = c34181dW.A03;
            c64112vNA07 = (C64112vN) map.get("");
            if (c64112vNA07 == null) {
                try {
                    C34191dY c34191dY = c34181dW.A02;
                    Context context = c34181dW.A00;
                    C3mH e = null;
                    try {
                        fileA04 = C34191dY.A04(context);
                    } catch (C3mH e2) {
                        e = e2;
                    }
                    if (fileA04.exists()) {
                        try {
                            c64112vNA07 = C34191dY.A02(fileA04);
                        } catch (C3mH | IOException e3) {
                            C18P.A1L("FirebaseInstanceId", e3);
                            try {
                                c64112vNA07 = C34191dY.A02(fileA04);
                            } catch (IOException e4) {
                                String strValueOf = String.valueOf(e4);
                                Log.w("FirebaseInstanceId", C18P.A0n("IID file exists, but failed to read from it: ", strValueOf, AnonymousClass001.A0l(C18O.A04(strValueOf) + 45)));
                                throw new C3mH(e4);
                            }
                        }
                        C34191dY.A06(context, c64112vNA07);
                    } else {
                        try {
                            c64112vNA07 = C34191dY.A01(context.getSharedPreferences("com.google.android.gms.appid", 0));
                            if (c64112vNA07 != null) {
                                C34191dY.A00(context, c64112vNA07, false);
                            } else {
                                if (e != null) {
                                    throw e;
                                }
                                c64112vNA07 = c34191dY.A07(context);
                            }
                        } catch (C3mH e5) {
                            throw e5;
                        }
                    }
                } catch (C3mH unused) {
                    Log.w("FirebaseInstanceId", "Stored data is corrupt, generating new identity");
                    getInstance(C32301Zf.A00()).A06();
                    c64112vNA07 = c34181dW.A02.A07(c34181dW.A00);
                }
                map.put("", c64112vNA07);
            }
        }
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA1").digest(c64112vNA07.A01.getPublic().getEncoded());
            bArrDigest[0] = (byte) ((bArrDigest[0] & 15) + 112);
            return Base64.encodeToString(bArrDigest, 0, 8, 11);
        } catch (NoSuchAlgorithmException unused2) {
            Log.w("FirebaseInstanceId", "Unexpected error, device missing required algorithms");
            return null;
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r2v0 com.google.firebase.iid.FirebaseInstanceId) */
    @NeverInline
    public static final synchronized void A03(FirebaseInstanceId firebaseInstanceId) {
        synchronized (firebaseInstanceId) {
            if (!firebaseInstanceId.A01) {
                firebaseInstanceId.A07(0L);
            }
        }
    }

    public static void A04(Runnable runnable, long j) {
        synchronized (FirebaseInstanceId.class) {
            ScheduledExecutorService scheduledThreadPoolExecutor = A09;
            if (scheduledThreadPoolExecutor == null) {
                scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new AnonymousClass410("FirebaseInstanceId"));
                A09 = scheduledThreadPoolExecutor;
            }
            scheduledThreadPoolExecutor.schedule(runnable, j, TimeUnit.SECONDS);
        }
    }

    @NeverInline
    public static FirebaseInstanceId getInstance(C32301Zf c32301Zf) {
        C32301Zf.A01(c32301Zf);
        return (FirebaseInstanceId) c32301Zf.A02.A02(FirebaseInstanceId.class);
    }

    public String A05(final String str, final String str2) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            throw AnonymousClass001.A0H("MAIN_THREAD");
        }
        if (str2.isEmpty() || str2.equalsIgnoreCase("fcm") || str2.equalsIgnoreCase("gcm")) {
            str2 = "*";
        }
        AnonymousClass416 anonymousClass416 = new AnonymousClass416();
        anonymousClass416.A0D(null);
        Executor executor = this.A07;
        OVS ovs = new OVS(this, str, str2) { // from class: X.2vM
            public final FirebaseInstanceId A00;
            public final String A01;
            public final String A02;

            {
                this.A00 = this;
                this.A01 = str;
                this.A02 = str2;
            }

            @Override // p000X.OVS
            public final Object DEt(AnonymousClass416 anonymousClass4162) {
                AnonymousClass416 anonymousClass4163;
                FirebaseInstanceId firebaseInstanceId = this.A00;
                String str3 = this.A01;
                String str4 = this.A02;
                String strA02 = FirebaseInstanceId.A02();
                C37721k4 c37721k4A00 = FirebaseInstanceId.A00(str3, str4);
                if (!firebaseInstanceId.A08(c37721k4A00)) {
                    C64342vn c64342vn = new C64342vn(c37721k4A00.A01);
                    AnonymousClass416 anonymousClass4164 = new AnonymousClass416();
                    anonymousClass4164.A0D(c64342vn);
                    return anonymousClass4164;
                }
                final C37471jZ c37471jZ = firebaseInstanceId.A05;
                synchronized (c37471jZ) {
                    final Pair pair = new Pair(str3, str4);
                    Map map = c37471jZ.A00;
                    anonymousClass4163 = (AnonymousClass416) map.get(pair);
                    if (anonymousClass4163 != null) {
                        C18P.A1L("FirebaseInstanceId", pair);
                    } else {
                        C18P.A1L("FirebaseInstanceId", pair);
                        C36911ia c36911ia = firebaseInstanceId.A00;
                        AnonymousClass416 anonymousClass416A02 = C36911ia.A00(C18N.A0G(), c36911ia, strA02, str3, str4).A02(new C4NJ(c36911ia), c36911ia.A04);
                        Executor executor2 = firebaseInstanceId.A07;
                        L81 l81 = new L81(firebaseInstanceId, str3, str4);
                        AnonymousClass416 anonymousClass4165 = new AnonymousClass416();
                        anonymousClass416A02.A03.A00(new L82(l81, anonymousClass4165, executor2));
                        AnonymousClass416.A01(anonymousClass416A02);
                        Executor executor3 = c37471jZ.A01;
                        OVS ovs2 = new OVS(pair, c37471jZ) { // from class: X.2vS
                            public final Pair A00;
                            public final C37471jZ A01;

                            {
                                this.A01 = c37471jZ;
                                this.A00 = pair;
                            }

                            @Override // p000X.OVS
                            public final Object DEt(AnonymousClass416 anonymousClass4166) {
                                C37471jZ c37471jZ2 = this.A01;
                                Pair pair2 = this.A00;
                                synchronized (c37471jZ2) {
                                    c37471jZ2.A00.remove(pair2);
                                }
                                return anonymousClass4166;
                            }
                        };
                        anonymousClass4163 = new AnonymousClass416();
                        anonymousClass4165.A03.A00(new C44840L7y(ovs2, anonymousClass4163, executor3));
                        AnonymousClass416.A01(anonymousClass4165);
                        map.put(pair, anonymousClass4163);
                    }
                }
                return anonymousClass4163;
            }
        };
        AnonymousClass416 anonymousClass4162 = new AnonymousClass416();
        anonymousClass416.A03.A00(new C44840L7y(ovs, anonymousClass4162, executor));
        AnonymousClass416.A01(anonymousClass416);
        return ((C64342vn) A01(anonymousClass4162, this)).A00;
    }

    public final synchronized void A06() {
        A08.A02();
        if (this.A03.A00()) {
            A03(this);
        }
    }

    public final synchronized void A07(long j) {
        A04(new RunnableC64132vQ(this, this.A06, Math.min(Math.max(30L, j << 1), A0A)), j);
        this.A01 = true;
    }

    public final boolean A08(C37721k4 c37721k4) {
        if (c37721k4 != null) {
            return System.currentTimeMillis() > c37721k4.A00 + C37721k4.A03 || !this.A04.A05().equals(c37721k4.A02);
        }
        return true;
    }
}
