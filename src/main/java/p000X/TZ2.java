package p000X;

import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TZ2 implements UBp {
    public TZ0 A00;

    @NeverInline
    public TZ2(TZ0 tz0) {
        this.A00 = tz0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
