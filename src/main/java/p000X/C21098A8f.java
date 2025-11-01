package p000X;

import android.os.PowerManager;

/* renamed from: X.A8f, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21098A8f implements C6MP {
    public PowerManager.WakeLock A00;
    public PowerManager A01;
    public boolean A02;
    public boolean A03;

    @Override // p000X.C6MP
    public void D4u(boolean z) {
        this.A03 = z;
        PowerManager.WakeLock wakeLock = this.A00;
        if (wakeLock != null) {
            if (this.A02 && z) {
                C0HT.A00(wakeLock);
            } else {
                C0HT.A01(wakeLock);
            }
        }
    }

    @Override // p000X.C6MP
    public void setEnabled(boolean z) {
        if (z && this.A00 == null) {
            PowerManager powerManager = this.A01;
            if (powerManager == null) {
                AbstractC116545dq.A04("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
                return;
            }
            PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, "ExoPlayer:WakeLockManager");
            C0HQ.A02(wakeLockNewWakeLock, "ExoPlayer:WakeLockManager");
            this.A00 = wakeLockNewWakeLock;
            C0HT.A02(wakeLockNewWakeLock);
        }
        this.A02 = z;
        PowerManager.WakeLock wakeLock = this.A00;
        if (wakeLock != null) {
            if (z && this.A03) {
                C0HT.A00(wakeLock);
            } else {
                C0HT.A01(wakeLock);
            }
        }
    }
}
