package p000X;

import com.facebook.common.time.AwakeTimeSinceBootClock;

/* renamed from: X.LAl, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C44892LAl implements OT2 {
    public static final C44892LAl A00 = new C44892LAl();

    @Override // p000X.OT2
    public long now() {
        return AwakeTimeSinceBootClock.INSTANCE.now();
    }
}
