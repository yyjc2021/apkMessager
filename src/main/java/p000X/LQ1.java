package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes9.dex */
public final class LQ1 extends OGL {
    public static final String __redex_internal_original_name = "CollectiveAuthOperationListenerImpl$83";
    public final /* synthetic */ N1A A00;
    public final /* synthetic */ boolean A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LQ1(N1A n1a, QuickPerformanceLogger quickPerformanceLogger, Class cls, AtomicInteger atomicInteger, boolean z) {
        super(quickPerformanceLogger, cls, "AfterLogout", "FbMobileConfigAfterLogoutCallback", "afterLogout", "type", atomicInteger, 9699337, true);
        this.A00 = n1a;
        this.A01 = z;
    }
}
