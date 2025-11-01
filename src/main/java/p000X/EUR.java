package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes7.dex */
public final class EUR extends OGL {
    public static final String __redex_internal_original_name = "CollectiveAuthOperationListenerImpl$73";
    public final /* synthetic */ N1A A00;
    public final /* synthetic */ C48087MtP A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EUR(N1A n1a, C48087MtP c48087MtP, QuickPerformanceLogger quickPerformanceLogger, Class cls, AtomicInteger atomicInteger) {
        super(quickPerformanceLogger, cls, "BeforeLogout", "SearchCacheDb", "clearSearchCacheItems", "type", atomicInteger, 9699331, true);
        this.A00 = n1a;
        this.A01 = c48087MtP;
    }

    @Override // p000X.OGL
    public void A01() {
        GT2 gt2 = (GT2) this.A00.A0x.get();
        C18O.A12(gt2.A00);
        try {
            GT2.A06(gt2, 0L);
        } catch (Exception e) {
            C18960nH.A0J("SearchCacheDb", "Exception when clearing local search db before logout", e);
        }
    }
}
