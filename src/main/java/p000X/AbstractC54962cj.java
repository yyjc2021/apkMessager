package p000X;

import com.facebook.common.time.AwakeTimeSinceBootClock;

/* renamed from: X.2cj */
/* loaded from: classes2.dex */
public abstract class AbstractC54962cj {
    public static final C07e A00;

    static {
        AwakeTimeSinceBootClock awakeTimeSinceBootClock = AwakeTimeSinceBootClock.INSTANCE;
        C62332s3 c62332s3 = new C62332s3(1);
        if (awakeTimeSinceBootClock == null) {
            throw AnonymousClass001.A0L("Must add a clock to the object pool builder");
        }
        A00 = new C07e(c62332s3, awakeTimeSinceBootClock, C51802Rf.class, 16, 1024, 16);
    }
}
