package p000X;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import com.facebook.rti.common.time.RealtimeSinceBootClock;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.12t */
/* loaded from: classes.dex */
public final class C258312t {
    public long A00;
    public long A01;
    public boolean A03;
    public final int A04;
    public final long A05;
    public final AlarmManager A06;
    public final PendingIntent A07;
    public final PendingIntent A08;
    public final PendingIntent A09;
    public final BroadcastReceiver A0A;
    public final BroadcastReceiver A0B;
    public final BroadcastReceiver A0C;
    public final Context A0D;
    public final Handler A0E;
    public final RealtimeSinceBootClock A0F;
    public final C071709r A0G;
    public final C255211o A0H;
    public final String A0I;
    public final String A0J;
    public final String A0K;
    public final String A0L;
    public final boolean A0M;
    public final AtomicInteger A0O;
    public volatile Runnable A0P;
    public static final String A0Q = AbstractC10760Rg.A0Z("KeepaliveManager", ".ACTION_INEXACT_ALARM.");
    public static final List A0R = Collections.unmodifiableList(new C16430iG(0));
    public static final String A0T = AbstractC10760Rg.A0Z("KeepaliveManager", ".ACTION_EXACT_ALARM.");
    public static final String A0S = AbstractC10760Rg.A0Z("KeepaliveManager", ".ACTION_BACKUP_ALARM.");
    public long A02 = -1;
    public final AnonymousClass119 A0N = new C18570mT(this, 0);

    private PendingIntent A00(Context context, Intent intent) {
        try {
            C072409y c072409y = new C072409y();
            c072409y.A0D(intent, context.getClassLoader());
            c072409y.A0A();
            c072409y.A08 = this.A0N;
            return c072409y.A02(context, 0, 134217728);
        } catch (SecurityException unused) {
            return null;
        }
    }

    public synchronized void A03() {
        PendingIntent pendingIntent;
        if (this.A03) {
            this.A03 = false;
            PendingIntent pendingIntent2 = this.A09;
            if (pendingIntent2 != null) {
                this.A0G.A04(this.A06, pendingIntent2);
            }
            if (!this.A0M && (pendingIntent = this.A07) != null) {
                this.A0G.A04(this.A06, pendingIntent);
            }
            PendingIntent pendingIntent3 = this.A08;
            if (pendingIntent3 != null) {
                this.A0G.A04(this.A06, pendingIntent3);
            }
        }
        this.A00 = this.A05;
        this.A02 = -1L;
    }

    public synchronized void A04() {
        A03();
        if (this.A0P != null) {
            C071709r c071709r = this.A0G;
            Context context = this.A0D;
            c071709r.A07(this.A0B, context);
            c071709r.A07(this.A0C, context);
            c071709r.A07(this.A0A, context);
        }
    }

    public synchronized void A05() {
        long j;
        PendingIntent pendingIntent;
        long j2;
        PendingIntent pendingIntent2;
        long j3 = this.A0O.get() * 1000;
        long j4 = this.A05;
        if (j3 >= j4) {
            Iterator it = A0R.iterator();
            while (true) {
                if (!it.hasNext()) {
                    j3 = j4;
                    break;
                }
                long jLongValue = ((Long) it.next()).longValue();
                if (j3 >= jLongValue) {
                    j3 = jLongValue;
                    break;
                }
            }
        }
        this.A00 = j3;
        this.A01 = SystemClock.elapsedRealtime() + j3;
        if (this.A03) {
            PendingIntent pendingIntent3 = this.A08;
            if (pendingIntent3 != null) {
                this.A0G.A04(this.A06, pendingIntent3);
            }
            if (!this.A0M && (pendingIntent2 = this.A07) != null) {
                this.A0G.A04(this.A06, pendingIntent2);
            }
        } else {
            this.A03 = true;
        }
        try {
            j = this.A00;
        } catch (Throwable th) {
            C18960nH.A0L("KeepaliveManager", "keepalive/alarm_failed; intervalSec=%s", th, Long.valueOf(this.A00 / 1000));
            try {
                A03();
            } catch (Throwable unused) {
            }
        }
        if (j < j4) {
            pendingIntent = this.A08;
            j2 = this.A01;
        } else {
            if (this.A02 != j) {
                this.A02 = j;
                PendingIntent pendingIntent4 = this.A09;
                if (pendingIntent4 != null) {
                    this.A0G.A04(this.A06, pendingIntent4);
                }
                A02(pendingIntent4, this, this.A01);
            }
            if (!this.A0M) {
                pendingIntent = this.A07;
                j2 = this.A01 + 20000;
            }
        }
        A01(pendingIntent, this, j2);
    }

    public static void A01(PendingIntent pendingIntent, C258312t c258312t, long j) throws Throwable {
        String str;
        String str2;
        if (pendingIntent != null) {
            try {
                Context context = c258312t.A0D;
                AlarmManager alarmManager = c258312t.A06;
                if (!C0NY.A00(alarmManager, context)) {
                    A02(pendingIntent, c258312t, j);
                } else if (c258312t.A0M) {
                    alarmManager.setExactAndAllowWhileIdle(2, j, pendingIntent);
                } else {
                    alarmManager.setExact(2, j, pendingIntent);
                }
            } catch (NullPointerException e) {
                e = e;
                str = "KeepaliveManager";
                str2 = "set alarm NullPointerException";
                C18960nH.A0Q(str, e, str2);
            } catch (SecurityException e2) {
                e = e2;
                str = "KeepaliveManager";
                str2 = "Failed to set alarm";
                C18960nH.A0Q(str, e, str2);
            } catch (RuntimeException e3) {
                e = e3;
                if (!AnonymousClass001.A1X(e)) {
                    throw e;
                }
                str = "KeepaliveManager";
                str2 = "set alarm DeadObjectException";
                C18960nH.A0Q(str, e, str2);
            }
        }
    }

    public static void A02(PendingIntent pendingIntent, C258312t c258312t, long j) throws Throwable {
        String str;
        String str2;
        if (pendingIntent != null) {
            try {
                if (c258312t.A04 < 23 || !c258312t.A0M) {
                    c258312t.A06.set(2, j, pendingIntent);
                } else {
                    c258312t.A0G.A03(c258312t.A06, 2, j, pendingIntent);
                }
            } catch (NullPointerException e) {
                e = e;
                str = "KeepaliveManager";
                str2 = "set alarm NullPointerException";
                C18960nH.A0Q(str, e, str2);
            } catch (SecurityException e2) {
                e = e2;
                str = "KeepaliveManager";
                str2 = "Failed to set alarm";
                C18960nH.A0Q(str, e, str2);
            } catch (RuntimeException e3) {
                e = e3;
                if (!AnonymousClass001.A1X(e)) {
                    throw e;
                }
                str = "KeepaliveManager";
                str2 = "set alarm DeadObjectException";
                C18960nH.A0Q(str, e, str2);
            }
        }
    }

    public C258312t(Context context, Handler handler, RealtimeSinceBootClock realtimeSinceBootClock, C071709r c071709r, C254711j c254711j, C255211o c255211o, String str, AtomicInteger atomicInteger, long j) {
        this.A0D = context;
        this.A0L = str;
        this.A0M = C0G4.A02(context.getPackageName());
        this.A0O = atomicInteger;
        this.A05 = j;
        C11L c11lA00 = c254711j.A00(AlarmManager.class, "alarm");
        if (c11lA00.A04()) {
            this.A06 = (AlarmManager) c11lA00.A03();
            this.A0F = realtimeSinceBootClock;
            this.A04 = Build.VERSION.SDK_INT;
            this.A0E = handler;
            this.A0G = c071709r;
            this.A0H = c255211o;
            this.A0B = new C17N(this, 4);
            StringBuilder sbA0o = AnonymousClass001.A0o(A0T);
            AnonymousClass002.A0D(context, this.A0L, sbA0o);
            String string = sbA0o.toString();
            this.A0J = string;
            this.A08 = A00(context, AnonymousClass001.A08(string));
            this.A0C = new C17N(this, 5);
            StringBuilder sbA0o2 = AnonymousClass001.A0o(A0Q);
            AnonymousClass002.A0D(context, this.A0L, sbA0o2);
            String string2 = sbA0o2.toString();
            this.A0K = string2;
            this.A09 = A00(context, AnonymousClass001.A08(string2));
            this.A0A = new C17N(this, 6);
            StringBuilder sbA0o3 = AnonymousClass001.A0o(A0S);
            AnonymousClass002.A0D(context, this.A0L, sbA0o3);
            String string3 = sbA0o3.toString();
            this.A0I = string3;
            this.A07 = A00(context, AnonymousClass001.A08(string3));
            return;
        }
        throw AnonymousClass001.A0L("Cannot acquire Alarm service");
    }
}
