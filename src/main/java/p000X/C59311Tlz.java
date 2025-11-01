package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.ExecutorService;

/* renamed from: X.Tlz, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59311Tlz implements U8Y {
    public final ExecutorService A00 = (ExecutorService) C272118f.A01(16421);

    @NeverInline
    public C59311Tlz() {
    }

    @Override // p000X.U8Y
    public void Ct3(InterfaceC78003jp interfaceC78003jp, Runnable runnable) {
        this.A00.execute(runnable);
    }
}
