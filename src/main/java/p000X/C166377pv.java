package p000X;

import com.facebook.common.time.AwakeTimeSinceBootClock;

/* renamed from: X.7pv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C166377pv implements OT2 {
    public static final C166377pv A00 = new C166377pv();

    @Override // p000X.OT2
    public final long now() {
        return AwakeTimeSinceBootClock.INSTANCE.now();
    }
}
