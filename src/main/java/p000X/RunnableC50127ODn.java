package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.ODn, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50127ODn implements Runnable {
    public static final String __redex_internal_original_name = "SendRequestArmadilloImplementation$evaluate$1$onCompletion$1";
    public final /* synthetic */ C4GJ A00;
    public final /* synthetic */ LBO A01;
    public final /* synthetic */ boolean A02;

    @NeverInline
    public RunnableC50127ODn(C4GJ c4gj, LBO lbo, boolean z) {
        this.A02 = z;
        this.A01 = lbo;
        this.A00 = c4gj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.A02) {
            return;
        }
        N91.A00(this.A00, this.A01);
    }
}
