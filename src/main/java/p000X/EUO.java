package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes7.dex */
public final class EUO extends OGL {
    public static final String __redex_internal_original_name = "CollectiveAuthOperationListenerImpl$90";
    public final /* synthetic */ N1A A00;

    /* JADX WARN: Illegal instructions before constructor call */
    public EUO(N1A n1a, QuickPerformanceLogger quickPerformanceLogger, Class cls, AtomicInteger atomicInteger) {
        String strA00 = AbstractC44809L6o.A00(90);
        String strA002 = AbstractC44809L6o.A00(132);
        this.A00 = n1a;
        super(quickPerformanceLogger, cls, strA00, "RemoteLogoutStateCleaner", strA002, "type", atomicInteger, 9699339, true);
    }

    @Override // p000X.OGL
    public void A01() {
        C48c c48cA0A = C273418w.A0A(((C33798Fvt) this.A00.A0w.get()).A00);
        c48cA0A.Co4(AbstractC33587Fs5.A00);
        c48cA0A.commit();
    }
}
