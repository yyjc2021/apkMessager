package p000X;

import android.content.Context;
import android.content.IntentFilter;
import android.os.SystemClock;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;

/* renamed from: X.0fC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C15400fC {
    public static final C15400fC A04 = new C15400fC();
    public Context A00;
    public C10070Od A01;
    public C15380fA A02;
    public final Thread A03 = new Thread() { // from class: X.0fB
        public static final String __redex_internal_original_name = "XProcessLogWriter$1";

        {
            super("BatteryMetricsLogger");
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:48:0x0142  */
        /* JADX WARN: Type inference failed for: r3v1, types: [int] */
        /* JADX WARN: Type inference failed for: r3v10 */
        /* JADX WARN: Type inference failed for: r3v11 */
        /* JADX WARN: Type inference failed for: r3v13 */
        /* JADX WARN: Type inference failed for: r3v14 */
        /* JADX WARN: Type inference failed for: r3v15 */
        /* JADX WARN: Type inference failed for: r3v3 */
        /* JADX WARN: Type inference failed for: r3v4 */
        /* JADX WARN: Type inference failed for: r3v5, types: [java.io.RandomAccessFile] */
        /* JADX WARN: Type inference failed for: r3v6 */
        /* JADX WARN: Type inference failed for: r3v7 */
        /* JADX WARN: Type inference failed for: r3v8, types: [java.io.RandomAccessFile] */
        /* JADX WARN: Type inference failed for: r3v9 */
        /* JADX WARN: Type inference failed for: r6v0, types: [X.0SJ] */
        /* JADX WARN: Type inference failed for: r6v1 */
        /* JADX WARN: Type inference failed for: r6v11 */
        /* JADX WARN: Type inference failed for: r6v12 */
        /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r6v5 */
        /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r7v1 */
        /* JADX WARN: Type inference failed for: r7v2, types: [java.io.File] */
        /* JADX WARN: Type inference failed for: r7v3, types: [java.io.File] */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() throws IOException {
            Context context;
            C15400fC c15400fC = this.A00;
            C15400fC c15400fC2 = C15400fC.A04;
            Context context2 = c15400fC.A00;
            if (context2 == null) {
                return;
            }
            boolean z = true;
            long j = AbstractC15360f8.A00;
            long j2 = 15000;
            ?? A0F = "batterymetrics";
            File fileA0F = AnonymousClass001.A0F(context2.getFilesDir(), "batterymetrics");
            fileA0F.mkdir();
            File fileA0F2 = AnonymousClass001.A0F(fileA0F, "xprocessconfig");
            if (!fileA0F2.exists()) {
                return;
            }
            try {
                try {
                    DataInputStream dataInputStream = new DataInputStream(new FileInputStream(fileA0F2));
                    try {
                        short s = dataInputStream.readShort();
                        short s2 = dataInputStream.readShort();
                        if (251 == s && 3 == s2) {
                            j = dataInputStream.readLong();
                            j2 = dataInputStream.readLong();
                            z = dataInputStream.readBoolean();
                        }
                        dataInputStream.close();
                    } catch (IOException unused) {
                        dataInputStream.close();
                    } catch (Throwable th) {
                        try {
                            dataInputStream.close();
                            throw th;
                        } catch (IOException unused2) {
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            } catch (IOException unused3) {
            }
            synchronized (c15400fC) {
                C0SJ c0sj = new C0SJ(0);
                c0sj.put(C0Io.class, new C0Ip());
                c0sj.put(C0J2.class, new C0J3());
                c0sj.put(C0J5.class, C0J6.A00);
                C0JF c0jf = new C0JF(c0sj);
                C14650dx c14650dx = new C14650dx();
                c14650dx.A0E(new C0Io(), C0Io.class);
                c14650dx.A0E(new C0J2(), C0J2.class);
                c14650dx.A0E(new C0J5(), C0J5.class);
                ?? r6 = c14650dx.mMetricsMap;
                ?? size = r6.size();
                for (int i = 0; i < size; i++) {
                    c14650dx.A0F((Class) r6.A04(i), true);
                }
                ((C0Kd) c0jf.A00.get(C0J2.class)).A04(c14650dx.A0B(C0J2.class));
                c15400fC.A01 = new C10070Od(c0jf.A03(), c14650dx, c0jf.A03(), c0jf);
                Context context3 = c15400fC.A00;
                if (context3 != null) {
                    try {
                        A0F = AnonymousClass001.A0F(context3.getFilesDir(), "batterymetrics");
                        r6 = XplatRemoteAsset.UNKNOWN;
                        size = 0;
                        size = 0;
                        size = 0;
                        try {
                            try {
                                RandomAccessFile randomAccessFile = new RandomAccessFile("/proc/self/cmdline", "r");
                                try {
                                    String line = randomAccessFile.readLine();
                                    String strTrim = r6;
                                    if (line != null) {
                                        strTrim = line.trim();
                                    }
                                    randomAccessFile.close();
                                    r6 = strTrim;
                                } catch (IOException unused4) {
                                    size = randomAccessFile;
                                    AbstractC09940Nm.A00("XProcessLog", "Unable to read process name", null);
                                    if (size != 0) {
                                        size.close();
                                        size = size;
                                        r6 = r6;
                                    }
                                    c15400fC.A02 = new C15380fA(AbstractC10760Rg.A01("metrics_", r6.replace(":", "_"), A0F));
                                    if (z) {
                                        C03Z.A02(new C17N(c15400fC, 0), context, new IntentFilter("ACTION_BATTERY_WRITE_XPROCESS_LOG"), false);
                                    }
                                    if (j2 > 0) {
                                    }
                                    while (true) {
                                        c15400fC.A00();
                                        SystemClock.sleep(j);
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    size = randomAccessFile;
                                    try {
                                        size.close();
                                        throw th;
                                    } catch (IOException unused5) {
                                        throw th;
                                    }
                                }
                            } catch (IOException unused6) {
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            if (size == 0) {
                                throw th;
                            }
                        }
                    } catch (IOException unused7) {
                    }
                    c15400fC.A02 = new C15380fA(AbstractC10760Rg.A01("metrics_", r6.replace(":", "_"), A0F));
                }
                if (z && (context = c15400fC.A00) != null) {
                    C03Z.A02(new C17N(c15400fC, 0), context, new IntentFilter("ACTION_BATTERY_WRITE_XPROCESS_LOG"), false);
                }
            }
            if (j2 > 0) {
                SystemClock.sleep(j2);
            }
            while (true) {
                c15400fC.A00();
                SystemClock.sleep(j);
            }
        }
    };

    public synchronized void A00() {
        C14650dx c14650dx;
        C15380fA c15380fA;
        C15380fA c15380fA2;
        C10070Od c10070Od = this.A01;
        if (c10070Od != null && (c14650dx = (C14650dx) c10070Od.A01()) != null && (c15380fA = this.A02) != null) {
            try {
                try {
                    c15380fA.A02();
                    try {
                        C14650dx c14650dxA00 = this.A02.A00();
                        if (c14650dxA00 != null) {
                            c14650dx.A0D(c14650dxA00, c14650dx);
                        }
                    } catch (IOException e) {
                        AbstractC09940Nm.A00("BatteryMetricsLogger", AbstractC10760Rg.A0Z("Unable to read existing logs for ", this.A02.A01()), e);
                    }
                    this.A02.A04(c14650dx);
                    c15380fA2 = this.A02;
                } catch (IOException e2) {
                    AbstractC09940Nm.A00("BatteryMetricsLogger", AbstractC10760Rg.A0Z("Unable to update log file for ", this.A02.A01()), e2);
                    c15380fA2 = this.A02;
                }
                c15380fA2.A03();
            } catch (Throwable th) {
                this.A02.A03();
                throw th;
            }
        }
    }
}
