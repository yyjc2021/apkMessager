package p000X;

/* renamed from: X.89l */
/* loaded from: classes5.dex */
public final class C1737689l extends AbstractC21115A8x {
    public final /* synthetic */ AbstractC21115A8x A00;
    public final /* synthetic */ C89X A01;

    public C1737689l(AbstractC21115A8x abstractC21115A8x, C89X c89x) {
        this.A00 = abstractC21115A8x;
        this.A01 = c89x;
    }

    @Override // p000X.HRT
    public void onError(Throwable th) {
        C24750yX.A0G(th, 0);
        this.A00.onError(th);
    }
}
