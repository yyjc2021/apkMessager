package p000X;

import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.os.Handler;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.facebook.rti.common.time.RealtimeSinceBootClock;
import com.facebook.rti.mqtt.protocol.messages.SubscribeTopic;
import com.facebook.rti.push.service.FbnsServiceDelegate;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Random;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.13P */
/* loaded from: classes.dex */
public class C13P {
    public Handler A00;
    public C10V A01;
    public InterfaceC09660Lx A02;
    public C07870Cq A03;
    public RealtimeSinceBootClock A04;
    public C07900Ct A05;
    public C0DM A06;
    public C071709r A07;
    public C0EH A08;
    public C254911l A09;
    public C255211o A0A;
    public C255311p A0B;
    public C255811u A0C;
    public C0NB A0D;
    public C12M A0E;
    public C12Z A0F;
    public C256512b A0G;
    public C256712d A0H;
    public C256912f A0I;
    public C257812o A0J;
    public C258312t A0K;
    public C258512v A0L;
    public C0D9 A0M;
    public C13J A0N;
    public C13M A0O;
    public C13V A0P;
    public C260113l A0Q;
    public C07910Cu A0R;
    public C0KY A0S;
    public C15N A0T;
    public AtomicInteger A0U;
    public boolean A0V = false;
    public C254711j A0W;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00(C11L c11l, C13Z c13z, List list) throws Exception {
        C071709r c071709r;
        C071709r c071709r2;
        boolean z;
        int iHashCode;
        ExecutorService executorServiceNewSingleThreadExecutor;
        ExecutorService executorServiceNewSingleThreadExecutor2;
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool;
        PendingIntent pendingIntentA02;
        C254311f c254311f;
        PendingIntent pendingIntentA022;
        String strSubstring;
        int i;
        int i2;
        int i3;
        int i4;
        Context context;
        Context context2 = c13z.A0B;
        Context applicationContext = context2.getApplicationContext();
        C0NH c0nh = c13z.A0E;
        C254711j c254711j = new C254711j();
        c254711j.A00 = applicationContext;
        if (c0nh == null) {
            c071709r = C071709r.A02;
        } else {
            c071709r = new C071709r(c0nh);
        }
        c254711j.A01 = c071709r;
        c254711j.A02 = new ConcurrentHashMap();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0W = c254711j;
        String strA00 = AbstractC260013k.A00(c13z.A0c);
        if (c0nh == null) {
            c071709r2 = C071709r.A02;
        } else {
            c071709r2 = new C071709r(c0nh);
        }
        this.A07 = c071709r2;
        this.A06 = C0DM.A00(context2);
        boolean zA02 = C0G4.A02(context2.getPackageName());
        C254011b.A00 = !this.A06.A02;
        C07870Cq c07870Cq = c13z.A0J;
        this.A03 = c07870Cq;
        if (zA02) {
            z = this.A06.A02 ^ true ? false : true;
        }
        C255311p c255311p = new C255311p();
        c255311p.A04 = "";
        c255311p.A01 = 0;
        c255311p.A05 = strA00;
        c255311p.A03 = context2;
        c255311p.A02 = (NotificationManager) C071709r.A02.A02(context2, NotificationManager.class, "notification");
        try {
            int iMyPid = Process.myPid();
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) c255311p.A03.getSystemService("activity")).getRunningAppProcesses()) {
                if (runningAppProcessInfo.pid == iMyPid) {
                    iHashCode = runningAppProcessInfo.processName.hashCode();
                    break;
                }
            }
        } catch (Throwable unused) {
        }
        iHashCode = 42;
        c255311p.A00 = iHashCode;
        c255311p.A06 = AbstractC10760Rg.A0Z("Started on ", new SimpleDateFormat("M/d h:mm:ss a").format(new Date()));
        c255311p.A07 = new LinkedList();
        boolean z2 = z || ((C07920Cv) AbstractC07930Cw.A00(context2, c07870Cq, C0RG.A06)).getBoolean("is_on", false);
        c255311p.A08 = z2;
        if (z2 && (context = c255311p.A03) != null) {
            NotificationChannel notificationChannel = new NotificationChannel("debug_channel", "Debugging Information", 0);
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            if (notificationManager != null) {
                notificationManager.createNotificationChannel(notificationChannel);
            }
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0B = c255311p;
        this.A05 = C07900Ct.A00;
        this.A04 = RealtimeSinceBootClock.INSTANCE;
        C0DM c0dm = this.A06;
        C0KY c0ky = c13z.A0V;
        this.A08 = new C0EH(context2, c0dm, c0ky.AZR(), c13z.A0e, c13z.A0g);
        C254711j c254711j2 = this.A0W;
        Handler handler = c13z.A0C;
        final RealtimeSinceBootClock realtimeSinceBootClock = this.A04;
        final C256912f c256912f = new C256912f();
        c256912f.A05 = new AtomicLong(-1L);
        c256912f.A06 = new AtomicReference(null);
        c256912f.A01 = context2;
        c256912f.A03 = c254711j2;
        c256912f.A02 = handler;
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: X.12e
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context3, Intent intent) {
                int i5;
                int iA01 = C0DX.A01(-1809977588);
                if (intent == null) {
                    i5 = -1816910882;
                } else if ("android.intent.action.SCREEN_ON".equals(intent.getAction()) || AnonymousClass001.A1W("android.intent.action.SCREEN_OFF", intent)) {
                    boolean zA1W = AnonymousClass001.A1W("android.intent.action.SCREEN_ON", intent);
                    Boolean boolValueOf = Boolean.valueOf(zA1W);
                    C256912f c256912f2 = c256912f;
                    IntentFilter intentFilter = C256912f.A07;
                    if (!boolValueOf.equals(c256912f2.A06.getAndSet(boolValueOf))) {
                        c256912f2.A05.set(SystemClock.elapsedRealtime());
                        InterfaceC257012g interfaceC257012g = c256912f2.A04;
                        if (interfaceC257012g != null) {
                            interfaceC257012g.Ble(zA1W);
                        }
                    }
                    i5 = -620312679;
                } else {
                    i5 = 1277524002;
                }
                C0DX.A0D(i5, iA01, intent);
            }
        };
        c256912f.A00 = broadcastReceiver;
        try {
            Context context3 = c256912f.A01;
            IntentFilter intentFilter = C256912f.A07;
            Handler handler2 = c256912f.A02;
            C24750yX.A0I(context3, broadcastReceiver);
            C24750yX.A0G(intentFilter, 2);
            context3.registerReceiver(broadcastReceiver, intentFilter, null, handler2);
        } catch (Exception e) {
            if (!AnonymousClass001.A1X(e)) {
                throw e;
            }
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0I = c256912f;
        C254611i c254611i = C254611i.A00;
        int i5 = c13z.A09;
        if (i5 >= 0) {
            synchronized (C253410u.class) {
                C253410u.A00 = i5;
            }
        }
        if (c13z.A0n && (i4 = c13z.A03) > 0) {
            final String str = "writeInMqttClient";
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, i4, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactory(str) { // from class: X.13O
                public final String A00;
                public final AtomicInteger A01 = new AtomicInteger(1);

                @Override // java.util.concurrent.ThreadFactory
                public Thread newThread(Runnable runnable) {
                    return new Thread(runnable, AbstractC10760Rg.A0V(this.A00, this.A01.getAndIncrement()));
                }

                {
                    this.A00 = AbstractC10760Rg.A0Z(str, "-");
                }
            });
            threadPoolExecutor.allowCoreThreadTimeOut(true);
            executorServiceNewSingleThreadExecutor = threadPoolExecutor;
        } else {
            executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        }
        if (c13z.A0m && (i3 = c13z.A03) > 0) {
            final String str2 = "mqttAddressResolver";
            ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(0, 1, i3, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactory(str2) { // from class: X.13O
                public final String A00;
                public final AtomicInteger A01 = new AtomicInteger(1);

                @Override // java.util.concurrent.ThreadFactory
                public Thread newThread(Runnable runnable) {
                    return new Thread(runnable, AbstractC10760Rg.A0V(this.A00, this.A01.getAndIncrement()));
                }

                {
                    this.A00 = AbstractC10760Rg.A0Z(str2, "-");
                }
            });
            threadPoolExecutor2.allowCoreThreadTimeOut(true);
            executorServiceNewSingleThreadExecutor2 = threadPoolExecutor2;
        } else {
            executorServiceNewSingleThreadExecutor2 = Executors.newSingleThreadExecutor();
        }
        int i6 = c13z.A02;
        if (i6 >= 0 && (i2 = c13z.A03) > 0 && 2 >= i6) {
            final String str3 = "mqttSsl";
            new ThreadPoolExecutor(i6, 2, i2, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactory(str3) { // from class: X.13O
                public final String A00;
                public final AtomicInteger A01 = new AtomicInteger(1);

                @Override // java.util.concurrent.ThreadFactory
                public Thread newThread(Runnable runnable) {
                    return new Thread(runnable, AbstractC10760Rg.A0V(this.A00, this.A01.getAndIncrement()));
                }

                {
                    this.A00 = AbstractC10760Rg.A0Z(str3, "-");
                }
            }).allowCoreThreadTimeOut(true);
        } else {
            Executors.newFixedThreadPool(2);
        }
        int i7 = c13z.A01;
        if (i7 >= 0 && (i = c13z.A03) > 0) {
            final String str4 = "HEInMqttClient";
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(i7, new ThreadFactory(str4) { // from class: X.13O
                public final String A00;
                public final AtomicInteger A01 = new AtomicInteger(1);

                @Override // java.util.concurrent.ThreadFactory
                public Thread newThread(Runnable runnable) {
                    return new Thread(runnable, AbstractC10760Rg.A0V(this.A00, this.A01.getAndIncrement()));
                }

                {
                    this.A00 = AbstractC10760Rg.A0Z(str4, "-");
                }
            });
            scheduledThreadPoolExecutor.setKeepAliveTime(i, TimeUnit.SECONDS);
            scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
            scheduledExecutorServiceNewScheduledThreadPool = scheduledThreadPoolExecutor;
        } else {
            scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(2);
        }
        this.A00 = handler;
        C12R c12r = new C12R();
        c12r.A00 = handler;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0E = c12r;
        C254711j c254711j3 = this.A0W;
        RealtimeSinceBootClock realtimeSinceBootClock2 = this.A04;
        Handler handler3 = this.A00;
        C071709r c071709r3 = this.A07;
        C12Z c12z = new C12Z();
        c12z.A09 = new AtomicLong(-1L);
        c12z.A08 = new PriorityQueue();
        StringBuilder sbA0o = AnonymousClass001.A0o(C12Z.A0A);
        AnonymousClass002.A0D(context2, strA00, sbA0o);
        String string = sbA0o.toString();
        c12z.A07 = string;
        c12z.A03 = context2;
        c12z.A05 = realtimeSinceBootClock2;
        C11L c11lA00 = c254711j3.A00(AlarmManager.class, "alarm");
        if (c11lA00.A04()) {
            c12z.A00 = (AlarmManager) c11lA00.A03();
            c12z.A04 = handler3;
            c12z.A06 = c071709r3;
            Intent intentA08 = AnonymousClass001.A08(string);
            intentA08.setPackage(context2.getPackageName());
            try {
                C072409y c072409y = new C072409y();
                c072409y.A05(intentA08, null);
                c072409y.A0A();
                pendingIntentA02 = c072409y.A02(context2, 0, 134217728);
            } catch (SecurityException e2) {
                C18960nH.A0Q("WakingExecutorService", e2, "Failed to create pending intent");
                pendingIntentA02 = null;
            }
            c12z.A01 = pendingIntentA02;
            C17N c17n = new C17N(c12z, 2);
            c12z.A02 = c17n;
            c12z.A06.A08(c17n, c12z.A03, new IntentFilter(c12z.A07), handler3, false);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A0F = c12z;
            C254711j c254711j4 = this.A0W;
            Context applicationContext2 = context2.getApplicationContext();
            RealtimeSinceBootClock realtimeSinceBootClock3 = this.A04;
            Context applicationContext3 = context2.getApplicationContext();
            C11R c11r = new C11R();
            c11r.A00 = applicationContext3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            boolean z3 = c13z.A0p;
            C256712d c256712d = new C256712d();
            c256712d.A07 = AnonymousClass001.A0x();
            c256712d.A0A = new AtomicLong(0L);
            c256712d.A08 = new AtomicLong(-1L);
            c256712d.A0B = new AtomicLong(-1L);
            c256712d.A09 = new AtomicLong(0L);
            c256712d.A06 = c254711j4;
            c256712d.A03 = c254711j4.A00(ConnectivityManager.class, "connectivity");
            c256712d.A01 = applicationContext2;
            c256712d.A05 = realtimeSinceBootClock3;
            c256712d.A02 = handler;
            c256712d.A04 = c11r;
            c256712d.A0C = z3;
            c256712d.A00 = new C17N(c256712d, 3);
            C256712d.A01(c256712d.A02(), c256712d);
            IntentFilter intentFilter2 = new IntentFilter();
            intentFilter2.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            if (c256712d.A0C) {
                intentFilter2.addAction("android.os.action.DEVICE_IDLE_MODE_CHANGED");
            }
            Context context4 = c256712d.A01;
            BroadcastReceiver broadcastReceiver2 = c256712d.A00;
            Handler handler4 = c256712d.A02;
            C24750yX.A0I(context4, broadcastReceiver2);
            context4.registerReceiver(broadcastReceiver2, intentFilter2, null, handler4);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A0H = c256712d;
            C256512b c256512b = new C256512b();
            c256512b.A00 = context2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A0G = c256512b;
            this.A0S = c0ky;
            Context context5 = c13z.A0B;
            C0NB c0nb = c13z.A0Q;
            this.A0D = c0nb;
            Integer num = c13z.A0c;
            C0NH c0nh2 = c13z.A0E;
            C07870Cq c07870Cq2 = c13z.A0J;
            this.A0R = new C07910Cu(context5, c0nh2, c07870Cq2, this.A05, c0nb, num);
            this.A0M = new C0D9(context5);
            C260113l c260113l = new C260113l(context5, c0nh2, c07870Cq2, this.A0D, num);
            C11T c11tA00 = AbstractC07930Cw.A00(context5, c07870Cq2, C0RG.A08);
            c260113l.A07 = c11tA00.getString("work_last_host", "");
            c260113l.A06 = c11tA00.getString("work_last_analytics_endpoint", "");
            this.A0Q = c260113l;
            this.A0D.A01(this.A0R);
            this.A0D.A01(this.A0M);
            if (c13z.A0y) {
                Integer numValueOf = Integer.valueOf(c13z.A06);
                Integer numValueOf2 = Integer.valueOf(c13z.A05);
                Integer numValueOf3 = Integer.valueOf(c13z.A07);
                Integer numValueOf4 = Integer.valueOf(c13z.A04);
                Integer numValueOf5 = Integer.valueOf(c13z.A08);
                C13W c13w = new C13W();
                c13w.A02 = numValueOf;
                c13w.A01 = numValueOf2;
                c13w.A03 = numValueOf3;
                c13w.A00 = numValueOf4;
                c13w.A04 = numValueOf5;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A0D.A01(c13w);
            }
            this.A0D.A01(new C0DA(c13z.A0A));
            this.A0D.A04();
            this.A0D = this.A0D;
            C10V c10v = c13z.A0F;
            this.A01 = c10v;
            InterfaceC09660Lx interfaceC09660Lx = c13z.A0I;
            this.A02 = interfaceC09660Lx;
            C256712d c256712d2 = this.A0H;
            C256512b c256512b2 = this.A0G;
            InterfaceC12540aG interfaceC12540aG = c13z.A0D;
            C07900Ct c07900Ct = this.A05;
            C255211o c255211o = new C255211o();
            c255211o.A03 = context2;
            c255211o.A0B = strA00;
            c255211o.A09 = c256712d2;
            c255211o.A08 = c256512b2;
            c255211o.A0A = context2.getPackageName();
            c255211o.A05 = c10v;
            c255211o.A04 = interfaceC12540aG;
            c255211o.A02 = SystemClock.elapsedRealtime();
            c255211o.A07 = c07900Ct;
            c255211o.A01 = Process.myPid();
            c255211o.A00 = C255211o.A0C.incrementAndGet();
            c255211o.A06 = interfaceC09660Lx;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A0A = c255211o;
            C254711j c254711j5 = this.A0W;
            C256712d c256712d3 = this.A0H;
            C256912f c256912f2 = this.A0I;
            RealtimeSinceBootClock realtimeSinceBootClock4 = this.A04;
            C07900Ct c07900Ct2 = this.A05;
            C10l c10l = c13z.A0M;
            C07840Cn c07840Cn = c13z.A0H;
            boolean z4 = c07840Cn.A00;
            C07870Cq c07870Cq3 = this.A03;
            C255811u c255811u = new C255811u();
            c255811u.A0D = new ConcurrentHashMap();
            c255811u.A09 = C06V.A00();
            c255811u.A0G = "";
            c255811u.A0I = "";
            c255811u.A0K = "";
            c255811u.A0H = "";
            c255811u.A0J = "";
            c255811u.A00 = context2;
            c255811u.A05 = c254711j5;
            c255811u.A0A = strA00;
            c255811u.A07 = c256712d3;
            c255811u.A08 = c256912f2;
            C256011w c256011w = new C256011w();
            c256011w.A06 = new AtomicLong();
            c256011w.A05 = new AtomicLong();
            c256011w.A02 = new AtomicLong();
            c256011w.A03 = new AtomicLong();
            c256011w.A04 = new AtomicLong();
            c256011w.A00 = context2;
            c256011w.A01 = realtimeSinceBootClock4;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c255811u.A06 = c256011w;
            c255811u.A03 = c07900Ct2;
            c255811u.A02 = realtimeSinceBootClock4;
            c255811u.A04 = c10l;
            c255811u.A0B = AnonymousClass001.A0w();
            c255811u.A0C = AnonymousClass001.A0w();
            c255811u.A0E = z4;
            c255811u.A01 = c07870Cq3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A0C = c255811u;
            C14G c14g = c13z.A0W;
            C256712d c256712d4 = this.A0H;
            C07900Ct c07900Ct3 = this.A05;
            C255211o c255211o2 = this.A0A;
            C0K1 c0k1 = c13z.A0R;
            String strAev = c0k1.Aev();
            c14g.A01 = c07900Ct3;
            c14g.A02 = c255211o2;
            c14g.A03 = c256712d4;
            c14g.A00 = interfaceC12540aG;
            c14g.A04 = strAev;
            RealtimeSinceBootClock realtimeSinceBootClock5 = this.A04;
            boolean zA00 = C10l.A00(c13z.A0L);
            C07870Cq c07870Cq4 = this.A03;
            C254911l c254911l = new C254911l();
            c254911l.A00 = -1L;
            c254911l.A02 = 0L;
            c254911l.A01 = -1L;
            c254911l.A03 = context2;
            c254911l.A06 = c255211o2;
            c254911l.A05 = realtimeSinceBootClock5;
            c254911l.A07 = zA00;
            c254911l.A04 = c07870Cq4;
            C11T c11tA002 = AbstractC07930Cw.A00(context2, c07870Cq4, C0RG.A03);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (c11tA002.getLong("last_log_ms", jElapsedRealtime) >= jElapsedRealtime) {
                C11S c11sAQE = c11tA002.AQE();
                c11sAQE.CkC("last_log_ms", jElapsedRealtime);
                c11sAQE.AGz();
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A09 = c254911l;
            this.A0U = new AtomicInteger(this.A0D.A03().A09);
            C071809s c071809s = ((C07890Cs) AbstractC07800Ch.A00).A02;
            if (c071809s.A00 != null) {
                c071809s.A00();
                C257612m c257612m = new C257612m();
                C11T c11tA003 = AbstractC07930Cw.A00(context2, this.A03, C0RG.A00);
                C261013u c261013u = new C261013u();
                C261113v c261113v = new C261113v();
                c261113v.A02 = executorServiceNewSingleThreadExecutor2;
                c261113v.A00 = c261013u;
                C14Q c14q = new C14Q();
                c14q.A00 = 10;
                c14q.A01 = c11tA003;
                c14q.A02 = "/settings_mqtt_address";
                c14q.A04 = new TreeSet(new C270717q(c14q, 1));
                c14q.A03 = AnonymousClass001.A0t();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c261113v.A01 = c14q;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A0O = new C13M(context2, c254611i, c257612m, this, c13z, c261113v, executorServiceNewSingleThreadExecutor, scheduledExecutorServiceNewScheduledThreadPool, zA02);
                int i8 = this.A0D.A03().A0D;
                int i9 = this.A0D.A03().A0C;
                if (i8 > 0 && i9 > 0) {
                    RealtimeSinceBootClock realtimeSinceBootClock6 = this.A04;
                    C254411g c254411g = new C254411g();
                    c254411g.A03 = realtimeSinceBootClock6;
                    c254411g.A01 = i8;
                    c254411g.A02 = i9;
                    c254411g.A00 = i8;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c254311f = c254411g;
                } else {
                    c254311f = new C254311f();
                }
                RealtimeSinceBootClock realtimeSinceBootClock7 = this.A04;
                if (c10l == null) {
                    c10l = new C10l() { // from class: X.13N
                        @Override // p000X.C10l
                        public /* bridge */ /* synthetic */ Object get() {
                            return Boolean.valueOf(this.A00.A0I.A00());
                        }
                    };
                }
                C12M c12m = this.A0E;
                C12Z c12z2 = this.A0F;
                Handler handler5 = this.A00;
                C0NB c0nb2 = this.A0D;
                InterfaceC09660Lx interfaceC09660Lx2 = this.A02;
                C15N c15n = new C15N();
                c15n.A04 = realtimeSinceBootClock7;
                c15n.A05 = c10l;
                c15n.A0C = c12m;
                c15n.A0E = c12z2;
                c15n.A02 = handler5;
                c15n.A07 = c0nb2;
                c15n.A00 = 0;
                c15n.A06 = c254311f;
                c15n.A03 = interfaceC09660Lx2;
                C07780Cf c07780CfA03 = c0nb2.A03();
                int i10 = c07780CfA03.A03;
                int i11 = c07780CfA03.A04;
                C15P c15p = new C15P();
                c15p.A02 = i10;
                c15p.A03 = i11;
                c15p.A04 = new Random();
                c15p.A01 = -2;
                c15p.A00 = i10;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c15n.A09 = c15p;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A0T = c15n;
                C12M c12m2 = this.A0E;
                C12Z c12z3 = this.A0F;
                C255211o c255211o3 = this.A0A;
                C255811u c255811u2 = this.A0C;
                RealtimeSinceBootClock realtimeSinceBootClock8 = this.A04;
                C13V c13v = new C13V();
                c13v.A05 = AnonymousClass001.A0w();
                c13v.A03 = c12m2;
                c13v.A04 = c12z3;
                c13v.A01 = c255211o3;
                c13v.A02 = c255811u2;
                c13v.A00 = realtimeSinceBootClock8;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A0P = c13v;
                this.A0K = new C258312t(context2, this.A00, this.A04, this.A07, this.A0W, this.A0A, strA00, this.A0U, this.A0D.A03().A0I * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
                C257812o c257812o = new C257812o();
                this.A0J = c257812o;
                Set set = c257812o.A00;
                C256712d c256712d5 = this.A0H;
                C257912p c257912p = new C257912p();
                c257912p.A00 = c256712d5;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                set.add(c257912p);
                C254711j c254711j6 = this.A0W;
                RealtimeSinceBootClock realtimeSinceBootClock9 = this.A04;
                Handler handler6 = this.A00;
                InterfaceC258412u interfaceC258412u = c13z.A0S;
                C071709r c071709r4 = this.A07;
                C258512v c258512v = new C258512v();
                c258512v.A04 = context2;
                StringBuilder sbA0o2 = AnonymousClass001.A0o(C258512v.A0D);
                AnonymousClass002.A0D(context2, strA00, sbA0o2);
                String string2 = sbA0o2.toString();
                c258512v.A09 = string2;
                C11L c11lA002 = c254711j6.A00(AlarmManager.class, "alarm");
                if (c11lA002.A04()) {
                    c258512v.A01 = (AlarmManager) c11lA002.A03();
                    c258512v.A06 = realtimeSinceBootClock9;
                    c258512v.A05 = handler6;
                    c258512v.A08 = interfaceC258412u;
                    c258512v.A07 = c071709r4;
                    c258512v.A00 = interfaceC258412u.B5h();
                    c258512v.A03 = new C17N(c258512v, 7);
                    Intent intentA082 = AnonymousClass001.A08(string2);
                    intentA082.setPackage(context2.getPackageName());
                    try {
                        C072409y c072409y2 = new C072409y();
                        c072409y2.A05(intentA082, null);
                        c072409y2.A0A();
                        pendingIntentA022 = c072409y2.A02(context2, 0, 134217728);
                    } catch (SecurityException unused2) {
                        pendingIntentA022 = null;
                    }
                    c258512v.A02 = pendingIntentA022;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A0L = c258512v;
                    final C13J c13j = c13z.A0U;
                    this.A0N = c13j;
                    C254711j c254711j7 = this.A0W;
                    C13I c13i = c13z.A0T;
                    C14H c14h = c13z.A0X;
                    String packageName = context2.getPackageName();
                    C13M c13m = this.A0O;
                    C15N c15n2 = this.A0T;
                    C13V c13v2 = this.A0P;
                    C258312t c258312t = this.A0K;
                    C258512v c258512v2 = this.A0L;
                    AtomicInteger atomicInteger = this.A0U;
                    AnonymousClass165 anonymousClass165 = c13z.A0b;
                    C255211o c255211o4 = this.A0A;
                    InterfaceC09660Lx interfaceC09660Lx3 = this.A02;
                    C255811u c255811u3 = this.A0C;
                    Handler handler7 = this.A00;
                    RealtimeSinceBootClock realtimeSinceBootClock10 = this.A04;
                    C0NB c0nb3 = this.A0D;
                    C15A c15a = c13z.A0Z;
                    C256712d c256712d6 = this.A0H;
                    C07910Cu c07910Cu = this.A0R;
                    C260113l c260113l2 = this.A0Q;
                    ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    ExecutorC253910z executorC253910z = new ExecutorC253910z();
                    executorC253910z.A01 = executorServiceNewCachedThreadPool;
                    executorC253910z.A00 = new ConcurrentLinkedQueue();
                    executorC253910z.A02 = false;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    boolean z5 = c13z.A0o;
                    boolean z6 = c13z.A0x;
                    boolean z7 = c13z.A0t;
                    boolean z8 = c13z.A0u;
                    boolean z9 = c13z.A0w;
                    boolean z10 = c13z.A0r;
                    C06W c06wA00 = C06V.A00();
                    c13j.A0C = c254711j7;
                    c13j.A05 = context2;
                    c13j.A0N = c13i;
                    c13j.A14 = c14h;
                    c13j.A0e = packageName;
                    c13j.A0O = c13m;
                    c13j.A0W = c15n2;
                    c13j.A0S = c0ky;
                    c13j.A0J = c0k1;
                    c13j.A0P = c13v2;
                    c13j.A0K = c258312t;
                    c13j.A0M = c258512v2;
                    c13j.A0i = atomicInteger;
                    c13j.A0X = anonymousClass165;
                    if (anonymousClass165 != null) {
                        c13j.A0T = new AnonymousClass130() { // from class: X.131
                            @Override // p000X.AnonymousClass130
                            public void C4S(int i12, String str5) {
                                AnonymousClass165 anonymousClass1652 = c13j.A0X;
                                if (anonymousClass1652 != null) {
                                    anonymousClass1652.A01();
                                }
                            }

                            @Override // p000X.AnonymousClass130
                            public void CNA(int i12) {
                                AnonymousClass165 anonymousClass1652 = c13j.A0X;
                                if (anonymousClass1652 != null) {
                                    FbnsServiceDelegate fbnsServiceDelegate = FbnsServiceDelegate.A0E;
                                    C265015k c265015k = anonymousClass1652.A00.A0C;
                                    c265015k.A01 = 0;
                                    int i13 = c265015k.A00 + 1;
                                    c265015k.A00 = i13;
                                    if (i13 % 2 == 0 && C265015k.A00(c265015k, c265015k.A03.get() - 1)) {
                                        AnonymousClass165.A00(anonymousClass1652);
                                    }
                                }
                            }

                            @Override // p000X.AnonymousClass130
                            public void onSuccess(int i12) {
                                AnonymousClass165 anonymousClass1652 = c13j.A0X;
                                if (anonymousClass1652 != null) {
                                    FbnsServiceDelegate fbnsServiceDelegate = FbnsServiceDelegate.A0E;
                                    C265015k c265015k = anonymousClass1652.A00.A0C;
                                    c265015k.A00 = 0;
                                    int i13 = c265015k.A01 + 1;
                                    c265015k.A01 = i13;
                                    if (i13 % 4 == 0 && C265015k.A00(c265015k, c265015k.A03.get() + 1)) {
                                        AnonymousClass165.A00(anonymousClass1652);
                                    }
                                }
                            }
                        };
                        c13j.A0U = new AnonymousClass132() { // from class: X.133
                            @Override // p000X.AnonymousClass132
                            public void C4Y(C14V c14v) {
                                AnonymousClass165 anonymousClass1652 = c13j.A0X;
                                if (anonymousClass1652 != null) {
                                    anonymousClass1652.A01();
                                }
                            }

                            @Override // p000X.AnonymousClass132
                            public void CXd(long j) {
                            }
                        };
                    }
                    c13j.A0D = c255211o4;
                    c13j.A09 = interfaceC09660Lx3;
                    c13j.A0E = c255811u3;
                    c13j.A06 = handler7;
                    c13j.A0A = realtimeSinceBootClock10;
                    c13j.A0F = c0nb3;
                    c13j.A0L = interfaceC258412u;
                    c13j.A0V = c15a;
                    c13j.A0H = c256712d6;
                    c13j.A0B = c254611i;
                    c13j.A0R = c07910Cu;
                    c13j.A0Q = c260113l2;
                    c13j.A0g = executorC253910z;
                    Runnable runnable = c13j.A0c;
                    synchronized (c15n2) {
                        C11M.A02(AnonymousClass001.A1T(c15n2.A0B));
                        c15n2.A0B = runnable;
                    }
                    C15N c15n3 = c13j.A0W;
                    Runnable runnable2 = c13j.A0Z;
                    synchronized (c15n3) {
                        C11M.A02(AnonymousClass001.A1T(c15n3.A0A));
                        c15n3.A0A = runnable2;
                    }
                    C258312t c258312t2 = c13j.A0K;
                    Runnable runnable3 = c13j.A0a;
                    synchronized (c258312t2) {
                        if (c258312t2.A0P == null) {
                            c258312t2.A0P = runnable3;
                            C071709r c071709r5 = c258312t2.A0G;
                            Context context6 = c258312t2.A0D;
                            BroadcastReceiver broadcastReceiver3 = c258312t2.A0B;
                            IntentFilter intentFilter3 = new IntentFilter(c258312t2.A0J);
                            Handler handler8 = c258312t2.A0E;
                            c071709r5.A08(broadcastReceiver3, context6, intentFilter3, handler8, false);
                            c071709r5.A08(c258312t2.A0C, context6, new IntentFilter(c258312t2.A0K), handler8, false);
                            c071709r5.A08(c258312t2.A0A, context6, new IntentFilter(c258312t2.A0I), handler8, false);
                        }
                    }
                    C258512v c258512v3 = c13j.A0M;
                    Runnable runnable4 = c13j.A0b;
                    synchronized (c258512v3) {
                        if (c258512v3.A0C == null) {
                            c258512v3.A0C = runnable4;
                        }
                    }
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        SubscribeTopic subscribeTopic = (SubscribeTopic) it.next();
                        c13j.A0f.put(subscribeTopic.A01, subscribeTopic);
                    }
                    c13j.A0F.A04();
                    c13j.A11 = c13j.A0F.A03();
                    c13j.A08 = c07840Cn;
                    c13j.A07 = c11l;
                    c13j.A0l = z5;
                    c13j.A0s = z6;
                    c13j.A0p = z7;
                    c13j.A0q = z8;
                    c13j.A0r = z9;
                    c13j.A0n = z10;
                    c13j.A0o = z10;
                    if (c13j.A11.A0W) {
                        c13j.A0m = true;
                    }
                    if (c13j.A11.A0Z) {
                        String str5 = c13j.A0d;
                        String str6 = (String) ((Pair) c13j.A0J.Av8()).first;
                        if (TextUtils.isEmpty(str6)) {
                            strSubstring = "????";
                        } else {
                            int length = str6.length();
                            if (length <= 4) {
                                strSubstring = String.valueOf(str6.hashCode());
                            } else {
                                strSubstring = str6.substring(length - 4);
                            }
                        }
                        c13j.A0d = AbstractC10760Rg.A0k(str5, "_", strSubstring);
                    }
                    c13j.A0I = c06wA00;
                    return;
                }
                throw AnonymousClass001.A0L("Cannot acquire Alarm service");
            }
            throw AnonymousClass001.A0T("mSSLSocketFactoryAdapterBuilder not bound in Fbns Config Manager");
        }
        throw AnonymousClass001.A0L("Cannot acquire Alarm service");
    }
}
