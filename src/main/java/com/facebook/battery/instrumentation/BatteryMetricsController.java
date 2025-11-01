package com.facebook.battery.instrumentation;

import android.content.Context;
import com.facebook.acra.util.AcraRadioListener;
import com.facebook.acra.util.AcraRadioMonitorBridge;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.proxygen.ProxygenRadioMeter;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.EnumSet;
import java.util.concurrent.atomic.AtomicBoolean;
import p000X.A4T;
import p000X.AbstractC09080Ik;
import p000X.AbstractC09940Nm;
import p000X.AbstractC15360f8;
import p000X.AbstractC19000nL;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.C02P;
import p000X.C09040If;
import p000X.C09090Il;
import p000X.C09100Iv;
import p000X.C0CC;
import p000X.C0CD;
import p000X.C0CE;
import p000X.C0DP;
import p000X.C0DQ;
import p000X.C0HQ;
import p000X.C0HR;
import p000X.C0Ij;
import p000X.C0Io;
import p000X.C0Iq;
import p000X.C0Is;
import p000X.C0Iw;
import p000X.C0Ix;
import p000X.C0Iz;
import p000X.C0J2;
import p000X.C0J4;
import p000X.C0J5;
import p000X.C0J6;
import p000X.C0J7;
import p000X.C0J8;
import p000X.C0J9;
import p000X.C0JA;
import p000X.C0JB;
import p000X.C0JC;
import p000X.C0JD;
import p000X.C0JF;
import p000X.C0Kd;
import p000X.C0M4;
import p000X.C0SJ;
import p000X.C10070Od;
import p000X.C14650dx;
import p000X.C15100eg;
import p000X.C15110eh;
import p000X.C15120ei;
import p000X.C15130ej;
import p000X.C15140el;
import p000X.C15150en;
import p000X.C15170ep;
import p000X.C15190er;
import p000X.C15210et;
import p000X.C15230ev;
import p000X.C15250ex;
import p000X.C15260ey;
import p000X.C15270ez;
import p000X.C15290f1;
import p000X.C15310f3;
import p000X.C15330f5;
import p000X.C15350f7;
import p000X.C18N;
import p000X.C1CO;
import p000X.C271818c;
import p000X.C272118f;
import p000X.C42C;
import p000X.C8MR;
import p000X.C8MS;
import p000X.C95074ch;
import p000X.EnumC95124co;
import p000X.InterfaceC14680e0;
import p000X.InterfaceC14850eH;
import p000X.InterfaceC14920eO;
import p000X.InterfaceC90164Io;

/* loaded from: classes4.dex */
public final class BatteryMetricsController {
    public final C0M4 A00 = C271818c.A00(49554);
    public final Context A02 = FbInjector.A00();
    public final C95074ch A03 = (C95074ch) C272118f.A01(49553);
    public final C0M4 A01 = AbstractC93744aC.A0G();
    public final C0M4 A04 = C271818c.A00(98310);
    public final AtomicBoolean A05 = AbstractC93744aC.A10();

    public BatteryMetricsController() {
        AbstractC09940Nm.A00.set(new InterfaceC14680e0() { // from class: X.4cj
            @Override // p000X.InterfaceC14680e0
            public void DMm(String str, String str2, Throwable th) {
                C0NH c0nh = (C0NH) this.A00.A01.get();
                if (th != null) {
                    c0nh.softReport(str, str2, th);
                } else {
                    c0nh.DBI(str, str2);
                }
            }
        });
    }

    /* JADX WARN: Can't wrap try/catch for region: R(32:392|(1:394)|395|(3:397|d8|406)|407|(2:411|10b)|426|(2:430|141)|445|(2:447|16a)|462|(1:466)|467|1ab|532|533|534|616|535|642|(0)|(0)|553|(0)|(0)(0)|560|(0)(0)|(0)|579|(0)|583|584) */
    /* JADX WARN: Code restructure failed: missing block: B:575:0x0476, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:576:0x0477, code lost:
    
        p000X.C18N.A0I(r21.A01).softReport("XProcessConfig", "Unable to persist config", r3);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:501:0x034d A[Catch: all -> 0x0387, TRY_LEAVE, TryCatch #22 {, blocks: (B:494:0x031d, B:498:0x0333, B:500:0x0341, B:501:0x034d), top: B:636:0x031d }] */
    /* JADX WARN: Removed duplicated region for block: B:537:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:552:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:555:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:557:0x042e  */
    /* JADX WARN: Removed duplicated region for block: B:558:0x0430  */
    /* JADX WARN: Removed duplicated region for block: B:562:0x043c A[Catch: all -> 0x0461, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0461, blocks: (B:538:0x03ea, B:562:0x043c), top: B:610:0x03ea }] */
    /* JADX WARN: Removed duplicated region for block: B:569:0x0463 A[Catch: IOException -> 0x0476, TryCatch #3 {IOException -> 0x0476, blocks: (B:535:0x03c1, B:544:0x040f, B:546:0x0414, B:568:0x0462, B:550:0x041c, B:560:0x0433, B:564:0x0458, B:566:0x045d, B:569:0x0463, B:571:0x0469, B:573:0x046f, B:574:0x0475), top: B:616:0x03c1 }] */
    /* JADX WARN: Removed duplicated region for block: B:578:0x0486  */
    /* JADX WARN: Removed duplicated region for block: B:581:0x049e  */
    /* JADX WARN: Removed duplicated region for block: B:623:0x03aa A[EXC_TOP_SPLITTER, PHI: r13
      0x03aa: PHI (r13v6 java.io.DataInputStream) = (r13v4 java.io.DataInputStream), (r13v8 java.io.DataInputStream) binds: [B:527:0x03a8, B:491:0x0303] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v146 */
    /* JADX WARN: Type inference failed for: r0v147 */
    /* JADX WARN: Type inference failed for: r0v83, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v84, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v95, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r13v0, types: [X.0ds, X.0dx, java.io.Closeable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(final BatteryMetricsController batteryMetricsController) {
        ?? A03;
        DataInputStream dataInputStream;
        boolean zContains;
        boolean z;
        long j;
        ?? Exists;
        boolean z2;
        C8MS c8ms;
        if (!batteryMetricsController.A05.compareAndSet(false, true)) {
            return;
        }
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        EnumSet enumSetNoneOf = EnumSet.noneOf(EnumC95124co.class);
        boolean zA00 = C95074ch.A00();
        if (zA00) {
            enumSetNoneOf.add(EnumC95124co.PowerMetrics);
        }
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
        if (mobileConfigUnsafeContext.Ac4(36310808868619744L) || zA00) {
            enumSetNoneOf.add(EnumC95124co.HealthStats);
        }
        if (mobileConfigUnsafeContext.Ac4(36310808868488671L) || zA00) {
            enumSetNoneOf.add(EnumC95124co.XProcess);
        }
        if (enumSetNoneOf.contains(EnumC95124co.HealthStats)) {
            ((BatteryMetricsReporter) batteryMetricsController.A00.get()).A04();
        }
        if (!enumSetNoneOf.contains(EnumC95124co.PowerMetrics)) {
            synchronized (C42C.class) {
                C09090Il c09090Il = AbstractC09080Ik.A00;
                synchronized (c09090Il) {
                    c09090Il.A02 = false;
                    c09090Il.A03.clear();
                    c09090Il.A04.clear();
                }
            }
            synchronized (C42C.class) {
                C0HR c0hr = C0HQ.A00;
                synchronized (c0hr) {
                    c0hr.A04 = false;
                    c0hr.A05.clear();
                    c0hr.A06.clear();
                }
            }
            synchronized (C42C.class) {
                C0CD c0cd = C0CC.A00;
                synchronized (c0cd) {
                    c0cd.A03 = false;
                    c0cd.A00.clear();
                }
            }
            return;
        }
        C0M4 c0m4 = batteryMetricsController.A04;
        if (c0m4.get() != null) {
            C0J7 c0j7 = C0J6.A00;
            final ProxygenRadioMeter proxygenRadioMeter = (ProxygenRadioMeter) c0m4.get();
            c0j7.A00 = new InterfaceC14850eH(proxygenRadioMeter) { // from class: X.3Ns
                public final ProxygenRadioMeter A00;

                {
                    C24750yX.A0G(proxygenRadioMeter, 1);
                    this.A00 = proxygenRadioMeter;
                }

                @Override // p000X.InterfaceC14850eH
                public boolean BEW(C0J5 c0j5) {
                    ProxygenRadioMeter.Metrics snapshot = this.A00.getSnapshot();
                    c0j5.mqttFullPowerTimeS = (int) (snapshot.mqttActiveRadioTimeMs / 1000);
                    c0j5.mqttLowPowerTimeS = (int) (snapshot.mqttTailRadioTimeMs / 1000);
                    c0j5.mqttTxBytes = snapshot.mqttUpBytes;
                    c0j5.mqttRxBytes = snapshot.mqttDownBytes;
                    c0j5.mqttRequestCount = snapshot.mqttRequestCount;
                    c0j5.mqttWakeupCount = snapshot.mqttWakeupCount;
                    c0j5.ligerFullPowerTimeS = (int) (snapshot.httpActiveRadioTimeMs / 1000);
                    c0j5.ligerLowPowerTimeS = (int) (snapshot.httpTailRadioTimeMs / 1000);
                    c0j5.ligerTxBytes = snapshot.httpUpBytes;
                    c0j5.ligerRxBytes = snapshot.httpDownBytes;
                    c0j5.ligerRequestCount = snapshot.httpRequestCount;
                    c0j5.ligerWakeupCount = snapshot.httpWakeupCount;
                    c0j5.proxygenActiveRadioTimeS = (int) (snapshot.totalActiveRadioTimeMs / 1000);
                    c0j5.proxygenTailRadioTimeS = (int) (snapshot.totalTailRadioTimeMs / 1000);
                    return true;
                }
            };
        }
        C0M4 c0m42 = batteryMetricsController.A03.A00;
        if (C18N.A1X(C18N.A0N(c0m42), 36310808869799395L)) {
            final C0J9 c0j9A00 = C0J9.A00();
            synchronized (c0j9A00) {
                if (!c0j9A00.A01) {
                    c0j9A00.A01 = true;
                    c0j9A00.A00 = new C0DP(10);
                }
            }
            AcraRadioMonitorBridge.mListener = new AcraRadioListener() { // from class: X.3NU
                @Override // com.facebook.acra.util.AcraRadioListener
                public void onRadioActive(long j2, long j3, int i) {
                    C0J9 c0j9 = c0j9A00;
                    C0DP c0dp = c0j9.A00;
                    if (c0dp == null) {
                        throw AnonymousClass001.A0O();
                    }
                    c0dp.A00(j2, j3);
                    c0j9.A02.getAndAdd(i);
                }
            };
        }
        if (C18N.A1X(C18N.A0N(c0m42), 36310808870585829L) || C95074ch.A01()) {
            synchronized (C42C.class) {
                C0JB c0jb = (C0JB) ((C0Kd) C42C.A00().A00.get(C0JA.class));
                if (c0jb != null) {
                    synchronized (c0jb) {
                        c0jb.A01 = true;
                    }
                }
            }
        }
        if (C18N.A1X(C18N.A0N(c0m42), 36310808870651366L) || C95074ch.A01()) {
            synchronized (C42C.class) {
                C0Iw c0Iw = (C0Iw) ((C0Kd) C42C.A00().A00.get(C09100Iv.class));
                if (c0Iw != null) {
                    synchronized (c0Iw) {
                        c0Iw.A00 = true;
                    }
                }
            }
        }
        if (C02P.A0Q == AbstractC93734aB.A11()) {
            synchronized (C42C.class) {
                C0JD c0jd = (C0JD) ((C0Kd) C42C.A00().A00.get(C0JC.class));
                if (c0jd != null) {
                    synchronized (c0jd) {
                        c0jd.A00 = true;
                    }
                }
            }
        }
        if (C18N.A1X(C18N.A0N(c0m42), 36310808871634409L) || C95074ch.A01()) {
            C42C.A01();
        }
        C0M4 c0m43 = batteryMetricsController.A00;
        BatteryMetricsReporter batteryMetricsReporter = (BatteryMetricsReporter) c0m43.get();
        try {
            synchronized (batteryMetricsReporter) {
                C0M4 c0m44 = batteryMetricsReporter.A0E;
                A4T a4t = (A4T) c0m44.get();
                synchronized (a4t) {
                    try {
                        C0JF c0jfA00 = C42C.A00();
                        A03 = C42C.A00().A03();
                        C0JF c0jfA002 = C42C.A00();
                        C14650dx c14650dxA03 = C42C.A00().A03();
                        C0SJ c0sj = c14650dxA03.mMetricsMap;
                        int size = c0sj.size();
                        int i = 0;
                        for (int i2 = 0; i2 < size; i2++) {
                            c14650dxA03.A0F((Class) c0sj.A04(i2), true);
                        }
                        Class[] clsArr = {C0J2.class, C0Iz.class, C0Iq.class, C0Is.class};
                        do {
                            Class cls = clsArr[i];
                            C0Kd c0Kd = (C0Kd) c0jfA002.A00.get(cls);
                            if (c0Kd != null) {
                                c0Kd.A04(c14650dxA03.A0B(cls));
                            }
                            i++;
                        } while (i < 4);
                        a4t.A00 = new C10070Od(A03, c14650dxA03, C42C.A00().A03(), c0jfA00);
                        C15130ej c15130ej = new C15130ej();
                        c15130ej.A04(new C15100eg(), C09040If.class);
                        c15130ej.A04(new C15110eh(), C0Ij.class);
                        c15130ej.A04(new C15150en(), C0Io.class);
                        c15130ej.A04(new C15140el(), C0Iq.class);
                        c15130ej.A04(new C15170ep(), C0Is.class);
                        c15130ej.A04(new C15190er(), C09100Iv.class);
                        c15130ej.A04(new C15230ev(), C0Ix.class);
                        c15130ej.A04(new C15260ey(), C0Iz.class);
                        c15130ej.A04(new C15330f5(), C0J2.class);
                        c15130ej.A04(new C15350f7(), C0J4.class);
                        c15130ej.A04(new C15290f1(), C0J5.class);
                        c15130ej.A04(new C15270ez(), C0J8.class);
                        c15130ej.A04(new C15310f3(), C0CE.class);
                        c15130ej.A04(new C15250ex(), C0JA.class);
                        c15130ej.A04(new C15120ei(), C0DQ.class);
                        c15130ej.A04(new C15210et(), C0JC.class);
                        a4t.A01 = c15130ej;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                c0m44.get();
                batteryMetricsReporter.A01 = C42C.A00().A03();
                batteryMetricsReporter.A04 = BatteryMetricsReporter.A00(batteryMetricsReporter);
                synchronized (batteryMetricsReporter) {
                    try {
                        A4T a4t2 = (A4T) c0m44.get();
                        synchronized (a4t2) {
                            try {
                                File fileA00 = A4T.A00(a4t2);
                                try {
                                } catch (FileNotFoundException e) {
                                    e = e;
                                    dataInputStream = null;
                                } catch (IOException e2) {
                                    e = e2;
                                    dataInputStream = null;
                                } catch (Throwable th2) {
                                    th = th2;
                                    A4T.A01(a4t2);
                                    throw th;
                                }
                                if (fileA00.length() != 0) {
                                    dataInputStream = new DataInputStream(new BufferedInputStream(new FileInputStream(fileA00), 512));
                                    try {
                                        C14650dx c14650dxA032 = C42C.A00().A03();
                                        if (a4t2.A01.A02(c14650dxA032, dataInputStream)) {
                                            boolean z3 = dataInputStream.readBoolean();
                                            dataInputStream.readBoolean();
                                            long j2 = dataInputStream.readLong();
                                            long j3 = dataInputStream.readLong();
                                            synchronized (((C8MR) a4t2.A02.get())) {
                                                long j4 = dataInputStream.readShort();
                                                long j5 = dataInputStream.readShort();
                                                if (j4 == 4017 && j5 == 1) {
                                                    boolean z4 = dataInputStream.readBoolean();
                                                    boolean z5 = dataInputStream.readBoolean();
                                                    String line = dataInputStream.readLine();
                                                    if (z4) {
                                                        c8ms = new C8MS();
                                                        c8ms.A01 = true;
                                                        c8ms.A00 = line;
                                                        c8ms.A02 = z5;
                                                    }
                                                } else {
                                                    c8ms = new C8MS();
                                                }
                                            }
                                            String str = z3 ? "background" : "foreground";
                                            try {
                                                dataInputStream.close();
                                            } catch (IOException unused) {
                                            }
                                            A4T.A01(a4t2);
                                            InterfaceC14920eO interfaceC14920eOA00 = batteryMetricsReporter.A04.A00(c14650dxA032, str);
                                            if (interfaceC14920eOA00 != null) {
                                                interfaceC14920eOA00.A53("session_instance_id", j2);
                                                interfaceC14920eOA00.A53("session_seq_no", j3);
                                                c8ms.A00(interfaceC14920eOA00);
                                                interfaceC14920eOA00.A55(Property.SYMBOL_Z_ORDER_SOURCE, "disk");
                                                interfaceC14920eOA00.Bf7();
                                            }
                                        }
                                    } catch (FileNotFoundException e3) {
                                        e = e3;
                                        AbstractC19000nL.A04("BatteryMetricsStore", "File not found when reading metrics", e);
                                        if (dataInputStream != null) {
                                            dataInputStream.close();
                                        }
                                        A4T.A01(a4t2);
                                        batteryMetricsReporter.A07 = true;
                                        BatteryMetricsReporter.A02(batteryMetricsReporter);
                                        batteryMetricsReporter.run();
                                        zContains = enumSetNoneOf.contains(EnumC95124co.XProcess);
                                        Context context = batteryMetricsController.A02;
                                        boolean z6 = false;
                                        z = true;
                                        long j6 = AbstractC15360f8.A00;
                                        j = 15000;
                                        File fileA0F = AnonymousClass001.A0F(context.getFilesDir(), AnonymousClass000.A00(207));
                                        fileA0F.mkdir();
                                        File fileA0F2 = AnonymousClass001.A0F(fileA0F, "xprocessconfig");
                                        Exists = fileA0F2.exists();
                                        z2 = false;
                                        if (Exists != 0) {
                                        }
                                        if (zContains != z2) {
                                        }
                                        if (15000 != j) {
                                        }
                                        if (true == z) {
                                        }
                                        fileA0F.mkdir();
                                        File fileA0F3 = AnonymousClass001.A0F(fileA0F, "xprocessconfig");
                                        if (z2) {
                                        }
                                        if (zContains) {
                                        }
                                        if (C18N.A1X(C18N.A0N(c0m42), 36310808868685281L)) {
                                        }
                                        ((BatteryMetricsReporter) c0m43.get()).A03();
                                        return;
                                    } catch (IOException e4) {
                                        e = e4;
                                        AbstractC09940Nm.A00("BatteryMetricsStore", "Unable to read metrics", e);
                                        if (dataInputStream != null) {
                                        }
                                        A4T.A01(a4t2);
                                        batteryMetricsReporter.A07 = true;
                                        BatteryMetricsReporter.A02(batteryMetricsReporter);
                                        batteryMetricsReporter.run();
                                        zContains = enumSetNoneOf.contains(EnumC95124co.XProcess);
                                        Context context2 = batteryMetricsController.A02;
                                        boolean z62 = false;
                                        z = true;
                                        long j62 = AbstractC15360f8.A00;
                                        j = 15000;
                                        File fileA0F4 = AnonymousClass001.A0F(context2.getFilesDir(), AnonymousClass000.A00(207));
                                        fileA0F4.mkdir();
                                        File fileA0F22 = AnonymousClass001.A0F(fileA0F4, "xprocessconfig");
                                        Exists = fileA0F22.exists();
                                        z2 = false;
                                        if (Exists != 0) {
                                        }
                                        if (zContains != z2) {
                                        }
                                        if (15000 != j) {
                                        }
                                        if (true == z) {
                                        }
                                        fileA0F4.mkdir();
                                        File fileA0F32 = AnonymousClass001.A0F(fileA0F4, "xprocessconfig");
                                        if (z2) {
                                        }
                                        if (zContains) {
                                        }
                                        if (C18N.A1X(C18N.A0N(c0m42), 36310808868685281L)) {
                                        }
                                        ((BatteryMetricsReporter) c0m43.get()).A03();
                                        return;
                                    }
                                    try {
                                        dataInputStream.close();
                                    } catch (IOException unused2) {
                                    }
                                    A4T.A01(a4t2);
                                } else {
                                    A4T.A01(a4t2);
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                if (A03 != 0) {
                                    try {
                                        A03.close();
                                    } catch (IOException unused3) {
                                    }
                                }
                            }
                        }
                    } finally {
                    }
                }
                zContains = enumSetNoneOf.contains(EnumC95124co.XProcess);
                Context context22 = batteryMetricsController.A02;
                boolean z622 = false;
                z = true;
                long j622 = AbstractC15360f8.A00;
                j = 15000;
                File fileA0F42 = AnonymousClass001.A0F(context22.getFilesDir(), AnonymousClass000.A00(207));
                fileA0F42.mkdir();
                File fileA0F222 = AnonymousClass001.A0F(fileA0F42, "xprocessconfig");
                Exists = fileA0F222.exists();
                z2 = false;
                if (Exists != 0) {
                    z2 = true;
                    DataInputStream dataInputStream2 = null;
                    try {
                        try {
                            try {
                                DataInputStream dataInputStream3 = new DataInputStream(new FileInputStream(fileA0F222));
                                try {
                                    short s = dataInputStream3.readShort();
                                    short s2 = dataInputStream3.readShort();
                                    if (251 == s && 3 == s2) {
                                        j622 = dataInputStream3.readLong();
                                        j = dataInputStream3.readLong();
                                        z = dataInputStream3.readBoolean();
                                    }
                                    dataInputStream3.close();
                                } catch (IOException unused4) {
                                    dataInputStream2 = dataInputStream3;
                                    z622 = true;
                                    if (dataInputStream2 != null) {
                                        dataInputStream2.close();
                                    }
                                    if (zContains != z2) {
                                    }
                                    if (15000 != j) {
                                    }
                                    if (true == z) {
                                    }
                                    fileA0F42.mkdir();
                                    File fileA0F322 = AnonymousClass001.A0F(fileA0F42, "xprocessconfig");
                                    if (z2) {
                                    }
                                    if (zContains) {
                                    }
                                    if (C18N.A1X(C18N.A0N(c0m42), 36310808868685281L)) {
                                    }
                                    ((BatteryMetricsReporter) c0m43.get()).A03();
                                    return;
                                } catch (Throwable th4) {
                                    dataInputStream3.close();
                                    Exists = th4;
                                    throw Exists;
                                }
                            } catch (IOException unused5) {
                            }
                        } catch (Throwable th5) {
                            throw th5;
                        }
                    } catch (IOException unused6) {
                    }
                }
                if (zContains != z2) {
                    z2 = zContains;
                    z622 = true;
                }
                if (15000 != j) {
                    j = 15000;
                    z622 = true;
                }
                if (true == z) {
                    if (z622) {
                    }
                    if (zContains) {
                        ((BatteryMetricsReporter) c0m43.get()).A05();
                    }
                    if (!C18N.A1X(C18N.A0N(c0m42), 36310808868685281L) || C95074ch.A00()) {
                        ((BatteryMetricsReporter) c0m43.get()).A03();
                        return;
                    }
                    return;
                }
                z = true;
                fileA0F42.mkdir();
                File fileA0F3222 = AnonymousClass001.A0F(fileA0F42, "xprocessconfig");
                if (z2) {
                    DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(fileA0F3222));
                    try {
                        dataOutputStream.writeShort(251);
                        dataOutputStream.writeShort(3);
                        dataOutputStream.writeLong(j622);
                        dataOutputStream.writeLong(j);
                        dataOutputStream.writeBoolean(z);
                        try {
                            dataOutputStream.close();
                        } catch (IOException unused7) {
                        }
                    } catch (Throwable th6) {
                        dataOutputStream.close();
                        Exists = th6;
                        throw Exists;
                    }
                } else if (fileA0F3222.exists() && !fileA0F3222.delete()) {
                    throw AnonymousClass001.A0H("Unable to delete existing configuration");
                }
                if (zContains) {
                }
                if (C18N.A1X(C18N.A0N(c0m42), 36310808868685281L)) {
                }
                ((BatteryMetricsReporter) c0m43.get()).A03();
                return;
            }
            if (Exists != 0) {
            }
            if (zContains != z2) {
            }
            if (15000 != j) {
            }
            if (true == z) {
            }
            fileA0F42.mkdir();
            File fileA0F32222 = AnonymousClass001.A0F(fileA0F42, "xprocessconfig");
            if (z2) {
            }
            if (zContains) {
            }
            if (C18N.A1X(C18N.A0N(c0m42), 36310808868685281L)) {
            }
            ((BatteryMetricsReporter) c0m43.get()).A03();
            return;
        } catch (IOException unused8) {
            throw Exists;
        }
        batteryMetricsReporter.A07 = true;
        BatteryMetricsReporter.A02(batteryMetricsReporter);
        batteryMetricsReporter.run();
        zContains = enumSetNoneOf.contains(EnumC95124co.XProcess);
        Context context222 = batteryMetricsController.A02;
        boolean z6222 = false;
        z = true;
        long j6222 = AbstractC15360f8.A00;
        j = 15000;
        File fileA0F422 = AnonymousClass001.A0F(context222.getFilesDir(), AnonymousClass000.A00(207));
        fileA0F422.mkdir();
        File fileA0F2222 = AnonymousClass001.A0F(fileA0F422, "xprocessconfig");
        Exists = fileA0F2222.exists();
        z2 = false;
    }
}
