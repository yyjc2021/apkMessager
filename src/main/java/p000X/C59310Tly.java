package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.ExecutorService;

/* renamed from: X.Tly, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59310Tly implements U8Y {
    public final ExecutorService A00 = (ExecutorService) AbstractC272018e.A05(16430);

    @NeverInline
    public C59310Tly() {
    }

    @Override // p000X.U8Y
    public void Ct3(InterfaceC78003jp interfaceC78003jp, Runnable runnable) {
        this.A00.execute(runnable);
    }
}
