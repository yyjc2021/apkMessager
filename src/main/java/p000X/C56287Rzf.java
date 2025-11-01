package p000X;

import java.util.Queue;

/* renamed from: X.Rzf */
/* loaded from: classes11.dex */
public final class C56287Rzf implements UAb {
    public final /* synthetic */ C56280RzY A00;

    public C56287Rzf(C56280RzY c56280RzY) {
        this.A00 = c56280RzY;
    }

    @Override // p000X.UAb
    public void BwM() {
        this.A00.A00 = true;
    }

    @Override // p000X.UAb
    public /* bridge */ /* synthetic */ void CHa(Object obj) {
        boolean zA1U = AnonymousClass001.A1U(obj);
        Queue queue = this.A00.A05;
        if (!zA1U) {
            queue.poll();
        } else {
            queue.clear();
            queue.size();
        }
    }

    @Override // p000X.UAb
    public void CXY(InterfaceC60122U8z interfaceC60122U8z) {
    }

    @Override // p000X.UAb
    public void onError(Throwable th) {
    }
}
