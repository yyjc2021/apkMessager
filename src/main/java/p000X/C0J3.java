package p000X;

import android.os.SystemClock;

/* renamed from: X.0J3, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0J3 extends C0Kd {
    @Override // p000X.C0Kd
    public /* bridge */ /* synthetic */ AbstractC14600ds A03() {
        return new C0J2();
    }

    @Override // p000X.C0Kd
    public /* bridge */ /* synthetic */ boolean A04(AbstractC14600ds abstractC14600ds) {
        C0J2 c0j2 = (C0J2) abstractC14600ds;
        AbstractC14690e1.A00(c0j2);
        c0j2.realtimeMs = SystemClock.elapsedRealtime();
        c0j2.uptimeMs = SystemClock.uptimeMillis();
        return true;
    }
}
