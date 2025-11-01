package p000X;

import java.util.concurrent.Callable;

/* renamed from: X.Hdn */
/* loaded from: classes8.dex */
public final class C36819Hdn extends C36703Hbq {
    public final long A00;
    public volatile C36667HbG A01;

    public C36819Hdn(C36667HbG c36667HbG, Callable callable, long j) {
        super("RenderResultFuture", callable);
        this.A01 = c36667HbG;
        this.A00 = j;
    }

    public final C36667HbG A02() {
        return A01() ? (C36667HbG) A00() : this.A01;
    }
}
