package p000X;

import android.os.SystemClock;

/* renamed from: X.79r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1521079r implements C0Js {
    public static final C1521079r A00 = new C1521079r();

    @Override // p000X.C0Js
    public long now() {
        return SystemClock.elapsedRealtime();
    }

    @Override // p000X.C0Js
    public long nowNanos() {
        return SystemClock.elapsedRealtimeNanos();
    }
}
