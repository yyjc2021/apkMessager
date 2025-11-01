package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.perf.background.BackgroundStartupDetector;

/* renamed from: X.4HI */
/* loaded from: classes3.dex */
public final class C4HI {
    public final C100884nR A01 = (C100884nR) C272118f.A01(BackgroundStartupDetector.ACTIVITY_CREATE_QUEUE_DRAINED);
    public final C273418w A00 = C273518x.A00(131160);

    public final boolean A00(ThreadKey threadKey) {
        if (threadKey == null) {
            return false;
        }
        String strA0z = threadKey.A0z();
        C24750yX.A0C(strA0z);
        C100884nR c100884nR = this.A01;
        String strA00 = AbstractC93724aA.A00(69);
        int iA03 = c100884nR.A03(strA00, strA0z);
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        return (((long) iA03) >= mobileConfigUnsafeContext.AxI(36602450031220992L)) && (C273418w.A00(this.A00) - c100884nR.A04(strA00, strA0z) < mobileConfigUnsafeContext.AxI(36602450031155455L) * 3600000);
    }
}
