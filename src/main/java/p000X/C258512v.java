package p000X;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.SystemClock;
import com.facebook.rti.common.time.RealtimeSinceBootClock;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;

/* renamed from: X.12v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C258512v {
    public static final String A0D = AbstractC10760Rg.A0Z(C258512v.class.getCanonicalName(), ".ACTION_ALARM.");
    public int A00;
    public AlarmManager A01;
    public PendingIntent A02;
    public BroadcastReceiver A03;
    public Context A04;
    public Handler A05;
    public RealtimeSinceBootClock A06;
    public C071709r A07;
    public InterfaceC258412u A08;
    public String A09;
    public boolean A0A;
    public boolean A0B;
    public volatile Runnable A0C;

    public synchronized void A00() {
        PendingIntent pendingIntent;
        if (this.A0A && (pendingIntent = this.A02) != null) {
            this.A0A = false;
            this.A07.A04(this.A01, pendingIntent);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0024 A[Catch: all -> 0x0061, TryCatch #0 {, blocks: (B:7:0x0020, B:9:0x0024, B:11:0x0036, B:14:0x004c, B:18:0x0060, B:12:0x0040, B:4:0x0002, B:6:0x0006), top: B:22:0x0002, inners: #1, #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void A01() {
        if (!this.A0B) {
            this.A0B = this.A07.A08(this.A03, this.A04, new IntentFilter(this.A09), this.A05, false);
            if (!this.A0A) {
                long jApR = (this.A08.ApR() + this.A00) * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                PendingIntent pendingIntent = this.A02;
                if (pendingIntent != null) {
                    this.A0A = true;
                    try {
                        this.A07.A06(this.A04, this.A01, 2, SystemClock.elapsedRealtime() + jApR, pendingIntent);
                    } catch (Throwable th) {
                        this.A0A = false;
                        C18960nH.A0L("PingUnreceivedAlarm", "alarm_failed; intervalSec=%s", th, Long.valueOf(jApR / 1000));
                    }
                }
            }
        } else if (!this.A0A) {
        }
    }
}
