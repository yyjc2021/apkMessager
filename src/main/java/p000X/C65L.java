package p000X;

import com.facebook.common.time.AwakeTimeSinceBootClock;

/* renamed from: X.65L, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C65L {
    public static final C07e A00;

    static {
        AwakeTimeSinceBootClock awakeTimeSinceBootClock = AwakeTimeSinceBootClock.INSTANCE;
        C0NI c0ni = new C0NI() { // from class: X.65N
            @Override // p000X.C0LH
            public /* bridge */ /* synthetic */ Object AJB() {
                return new C65M();
            }

            @Override // p000X.C0LH
            public /* bridge */ /* synthetic */ void COl(Object obj) {
                C65M c65m = (C65M) obj;
                if (c65m == null) {
                    throw AnonymousClass001.A0O();
                }
                c65m.A08 = null;
                c65m.A04 = -1;
                c65m.A05 = 0L;
                c65m.A06 = C0RG.A00;
                c65m.A02 = -1;
                c65m.A07 = null;
                c65m.A09 = false;
                c65m.A00 = 0.0f;
                c65m.A01 = 0.0f;
                c65m.A03 = 0;
            }
        };
        if (awakeTimeSinceBootClock == null) {
            throw AnonymousClass001.A0L("Must add a clock to the object pool builder");
        }
        A00 = new C07e(c0ni, awakeTimeSinceBootClock, C65M.class, 16, 1024, 16);
    }
}
