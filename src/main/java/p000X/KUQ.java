package p000X;

import com.google.common.base.Preconditions;

/* loaded from: classes8.dex */
public final class KUQ implements Runnable {
    public static final String __redex_internal_original_name = "MessengerAccountSearchFragment$5$1";
    public final /* synthetic */ C65592y4 A00;
    public final /* synthetic */ KJX A01;

    public KUQ(C65592y4 c65592y4, KJX kjx) {
        this.A01 = kjx;
        this.A00 = c65592y4;
    }

    @Override // java.lang.Runnable
    public void run() {
        LTR ltr = (LTR) this.A01.A00;
        C65592y4 c65592y4 = this.A00;
        Preconditions.checkNotNull(c65592y4);
        LTR.A02(ltr, c65592y4.A03);
    }
}
