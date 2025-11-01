package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.ASc, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21578ASc implements Runnable {
    public static final String __redex_internal_original_name = "ThreadViewMessagesFragment$45";
    public final /* synthetic */ C6SR A00;
    public final /* synthetic */ boolean A01;

    @NeverInline
    public RunnableC21578ASc(C6SR c6sr, boolean z) {
        this.A00 = c6sr;
        this.A01 = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        C6SR.A0w(this.A00, false, this.A01, false);
    }
}
