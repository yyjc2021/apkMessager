package p000X;

import com.facebook.common.dextricks.Constants;
import java.util.function.Supplier;

/* loaded from: classes10.dex */
public final class RYW implements Supplier {

    /* renamed from: $t */
    public final int f3228$t;

    public RYW(int i) {
        this.f3228$t = i;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f3228$t) {
            case 0:
                ThreadLocal threadLocal = QD3.A00;
                return new byte[Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED];
            case 1:
                ThreadLocal threadLocal2 = QD3.A00;
                return new char[Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED];
            default:
                return null;
        }
    }
}
