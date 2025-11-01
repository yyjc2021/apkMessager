package p000X;

import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import com.facebook.perf.background.BackgroundStartupDetector;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0dw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC14640dw {
    public static final void A00(final String str, final boolean z) {
        if (C24750yX.areEqual(Thread.currentThread(), Looper.getMainLooper().getThread())) {
            final Handler handler = AbstractC14400dX.A02;
            handler.post(new Runnable(handler, str, z) { // from class: X.0du
                public static final String __redex_internal_original_name = "SlowAppComponentTracker$MainThreadPing";
                public long A00;
                public int A01;
                public final long A02;
                public final Handler A03;
                public final String A04;
                public final boolean A05;

                {
                    C24750yX.A0G(handler, 2);
                    this.A04 = str;
                    this.A03 = handler;
                    this.A05 = z;
                    this.A02 = SystemClock.elapsedRealtime();
                    AbstractC14400dX.A00++;
                }

                /* JADX WARN: Removed duplicated region for block: B:17:0x0053  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void run() {
                    boolean z2;
                    InterfaceC09540Lg interfaceC09540Lg;
                    if (SystemClock.elapsedRealtime() - this.A00 >= 20 && 10 > this.A01) {
                        String str2 = AbstractC14400dX.A03;
                        if (str2 == null) {
                            str2 = this.A04;
                            AbstractC14400dX.A03 = str2;
                            AbstractC14400dX.A05 = !this.A05;
                        }
                        C24750yX.areEqual(str2, this.A04);
                        this.A01++;
                        this.A00 = SystemClock.elapsedRealtime();
                        this.A03.post(this);
                        return;
                    }
                    AbstractC14400dX.A00--;
                    if (AbstractC14400dX.A04 || this.A05) {
                        z2 = true;
                    } else {
                        z2 = false;
                        if (!BackgroundStartupDetector.Companion.A07()) {
                        }
                    }
                    AbstractC14400dX.A04 = z2;
                    long jElapsedRealtime = SystemClock.elapsedRealtime() - this.A02;
                    String str3 = AbstractC14400dX.A03;
                    String str4 = this.A04;
                    if (C24750yX.areEqual(str3, str4)) {
                        AbstractC14400dX.A01 += jElapsedRealtime;
                    }
                    long j = AbstractC14400dX.A01;
                    if (j >= 20) {
                        long j2 = j - jElapsedRealtime;
                        String str5 = (String) AbstractC12100Xa.A0W(AbstractC18130li.A0N(str4, new String[]{"."}, 0));
                        StringBuilder sb = new StringBuilder();
                        sb.append(j2);
                        sb.append("ms: ");
                        sb.append(str5);
                        sb.append(" instantiating\u2026");
                        C18960nH.A0E("SlowAppComponent", sb.toString());
                        if (!C0DZ.A03) {
                            if (j2 == 0) {
                                C0DZ.A01 = SystemClock.elapsedRealtime();
                            }
                            AbstractC25100zr.A00.markerStartWithCancelPolicy(5509090, false, 0, C0DZ.A01, TimeUnit.MILLISECONDS);
                            C0DZ.A03 = true;
                        }
                        C0DZ.A00++;
                        AbstractC25100zr.A00.markerPoint(5509090, str5, C0DZ.A01 + j2, TimeUnit.MILLISECONDS);
                    }
                    if (AbstractC14400dX.A00 <= 0) {
                        long j3 = AbstractC14400dX.A01;
                        if (j3 >= 20) {
                            String str6 = AbstractC14400dX.A03;
                            if (str6 == null) {
                                str6 = "(null)";
                            }
                            boolean z3 = AbstractC14400dX.A04;
                            boolean z4 = AbstractC14400dX.A05;
                            C24750yX.A0G(str6, 1);
                            String str7 = (String) AbstractC12100Xa.A0W(AbstractC18130li.A0N(str6, new String[]{"."}, 0));
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("Main thread was blocked for ");
                            sb2.append(j3);
                            sb2.append("ms in the ");
                            sb2.append(z3 ? "foreground" : "background");
                            sb2.append(" starting with ");
                            sb2.append(str7);
                            C18960nH.A0E("SlowAppComponent", sb2.toString());
                            C0zv c0zv = AbstractC25100zr.A00;
                            c0zv.markerAnnotate(5509090, "firstComponent", str7);
                            c0zv.markerAnnotate(5509090, "blockingComponents", C0DZ.A00);
                            c0zv.markerAnnotate(5509090, "wasForegroundAtAnyPoint", z3);
                            c0zv.markerAnnotate(5509090, "timeSinceProcessStart", C0DZ.A01 - Process.getStartElapsedRealtime());
                            long j4 = C0DZ.A01 + j3;
                            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                            c0zv.markerPoint(5509090, "mainThreadUnblocked", j4, timeUnit);
                            c0zv.markerEnd(5509090, (short) 2, C0DZ.A01 + j3, timeUnit);
                            if (z4 && (interfaceC09540Lg = C0DZ.A02) != null) {
                                interfaceC09540Lg.BiE(str7, j3);
                            }
                            C0DZ.A03 = false;
                            C0DZ.A00 = 0;
                        }
                        AbstractC14400dX.A01 = 0L;
                        AbstractC14400dX.A03 = null;
                        AbstractC14400dX.A04 = false;
                        AbstractC14400dX.A05 = false;
                    }
                }
            });
        }
    }
}
