package p000X;

import com.google.common.collect.ImmutableList;

/* loaded from: classes8.dex */
public final class KWW implements Runnable {
    public static final String __redex_internal_original_name = "MediaViewPagerController$removeMessageItem$1";
    public final /* synthetic */ C40995JaQ A00;
    public final /* synthetic */ ImmutableList A01;
    public final /* synthetic */ boolean A02;

    public KWW(C40995JaQ c40995JaQ, ImmutableList immutableList, boolean z) {
        this.A02 = z;
        this.A01 = immutableList;
        this.A00 = c40995JaQ;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (!this.A02) {
            ImmutableList immutableList = this.A01;
            if (!immutableList.isEmpty()) {
                C37629Hu2 c37629Hu2 = this.A00.A09;
                c37629Hu2.A0E = immutableList;
                c37629Hu2.A06();
                return;
            }
        }
        JMM jmm = this.A00.A0A;
        if (jmm != null) {
            jmm.A00.A10();
        }
    }
}
