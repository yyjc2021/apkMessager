package p000X;

import java.util.concurrent.Executor;

/* renamed from: X.8A0 */
/* loaded from: classes5.dex */
public final class C8A0 extends AbstractC21115A8x {
    public AbstractC21115A8x A00;
    public Executor A01;

    @Override // p000X.HRT
    public void onError(Throwable th) {
        this.A01.execute(new RunnableC21552ARc(this, th));
    }
}
