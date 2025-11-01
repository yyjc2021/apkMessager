package p000X;

import androidx.work.impl.WorkerWrapper;
import java.util.Set;

/* loaded from: classes9.dex */
public final class L8X implements Runnable {
    public static final String __redex_internal_original_name = "StopWorkRunnable";
    public final int A00;
    public final C102684qn A01;
    public final C5KQ A02;
    public final boolean A03;

    public L8X(C102684qn c102684qn, C5KQ c5kq, int i, boolean z) {
        C24750yX.A0G(c102684qn, 1);
        this.A01 = c102684qn;
        this.A02 = c5kq;
        this.A03 = z;
        this.A00 = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x004c  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        boolean z = this.A03;
        C102684qn c102684qn = this.A01;
        C5KQ c5kq = this.A02;
        int i = this.A00;
        String str = c5kq.A00.A01;
        synchronized (c102684qn.A09) {
            if (z) {
                WorkerWrapper workerWrapperA00 = C102684qn.A00(c102684qn, str);
                if (workerWrapperA00 != null) {
                    workerWrapperA00.A08.ADv(new AnonymousClass460(i));
                    C101804pE.A01();
                } else {
                    C101804pE.A01();
                }
            } else if (c102684qn.A05.get(str) != null) {
                C101804pE.A01();
            } else {
                Set set = (Set) c102684qn.A06.get(str);
                if (set != null && set.contains(c5kq)) {
                    WorkerWrapper workerWrapperA002 = C102684qn.A00(c102684qn, str);
                    if (workerWrapperA002 != null) {
                        workerWrapperA002.A08.ADv(new AnonymousClass460(i));
                        C101804pE.A01();
                    }
                }
            }
        }
        C101804pE.A01();
        C101804pE.A00(__redex_internal_original_name);
    }
}
