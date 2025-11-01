package p000X;

import android.os.SystemClock;

/* renamed from: X.OjC, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51050OjC implements InterfaceC55637Rm0 {
    public static final C51050OjC A00 = new C51050OjC();

    @Override // p000X.InterfaceC55637Rm0
    public synchronized long AMT() {
        return SystemClock.elapsedRealtimeNanos();
    }
}
