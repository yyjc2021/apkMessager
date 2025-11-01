package p000X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.SystemClock;

/* renamed from: X.0It, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0It extends C0Kd {
    public long A00;
    public long A01;
    public long A02;
    public boolean A03;
    public final Context A04;

    @Override // p000X.C0Kd
    public /* bridge */ /* synthetic */ AbstractC14600ds A03() {
        return new C0Is();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0035  */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r3v2, types: [android.content.Intent] */
    @Override // p000X.C0Kd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ boolean A04(AbstractC14600ds abstractC14600ds) {
        float f;
        long j;
        C0Is c0Is = (C0Is) abstractC14600ds;
        AbstractC14690e1.A00(c0Is);
        ?? RegisterReceiver = 0;
        try {
            RegisterReceiver = this.A04.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        } catch (Exception unused) {
            AbstractC09940Nm.A00("DeviceBatteryMetricsCollector", "Exception registering receiver for ACTION_BATTERY_CHANGED", RegisterReceiver);
        }
        if (RegisterReceiver != 0) {
            int intExtra = RegisterReceiver.getIntExtra("level", -1);
            int intExtra2 = RegisterReceiver.getIntExtra("scale", -1);
            f = (intExtra < 0 || intExtra2 <= 0) ? -1.0f : (intExtra / intExtra2) * 100.0f;
        }
        c0Is.batteryLevelPct = f;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        synchronized (this) {
            if (this.A03) {
                c0Is.chargingRealtimeMs = this.A01 + (jElapsedRealtime - this.A02);
                j = this.A00;
            } else {
                c0Is.chargingRealtimeMs = this.A01;
                j = this.A00 + (jElapsedRealtime - this.A02);
            }
            c0Is.batteryRealtimeMs = j;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v2, types: [android.content.Intent] */
    public C0It(Context context) {
        int intExtra;
        this.A04 = context;
        ?? RegisterReceiver = 0;
        try {
            RegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        } catch (Exception unused) {
            AbstractC09940Nm.A00("DeviceBatteryMetricsCollector", "Exception registering receiver for ACTION_BATTERY_CHANGED", RegisterReceiver);
        }
        boolean z = RegisterReceiver != 0 && ((intExtra = RegisterReceiver.getIntExtra("status", -1)) == 2 || intExtra == 5);
        this.A03 = z;
        this.A02 = SystemClock.elapsedRealtime();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.ACTION_POWER_CONNECTED");
        intentFilter.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
        context.registerReceiver(new BroadcastReceiver() { // from class: X.0Iu
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                int iA01 = C0DX.A01(621189799);
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                C0It c0It = this.A00;
                synchronized (c0It) {
                    try {
                        String action = intent.getAction();
                        int iHashCode = action.hashCode();
                        if (iHashCode != -1886648615) {
                            if (iHashCode == 1019184907 && action.equals("android.intent.action.ACTION_POWER_CONNECTED")) {
                                if (c0It.A03) {
                                    c0It.A01 += jElapsedRealtime - c0It.A02;
                                    c0It.A05("CONNECTED", jElapsedRealtime);
                                } else {
                                    c0It.A00 += jElapsedRealtime - c0It.A02;
                                }
                                c0It.A03 = true;
                            }
                        } else if (action.equals("android.intent.action.ACTION_POWER_DISCONNECTED")) {
                            if (c0It.A03) {
                                c0It.A01 += jElapsedRealtime - c0It.A02;
                            } else {
                                c0It.A00 += jElapsedRealtime - c0It.A02;
                                c0It.A05("DISCONNECTED", jElapsedRealtime);
                            }
                            c0It.A03 = false;
                        }
                        c0It.A02 = jElapsedRealtime;
                    } catch (Throwable th) {
                        C0DX.A0D(-1037311408, iA01, intent);
                        throw th;
                    }
                }
                C0DX.A0D(-1142889552, iA01, intent);
            }
        }, intentFilter);
    }

    public void A05(String str, long j) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Consecutive ");
        sbA0k.append(str);
        sbA0k.append("broadcasts: (");
        sbA0k.append(this.A02);
        AnonymousClass001.A1G(sbA0k);
        sbA0k.append(j);
        AbstractC09940Nm.A00("DeviceBatteryMetricsCollector", AnonymousClass001.A0e(")", sbA0k), null);
    }
}
