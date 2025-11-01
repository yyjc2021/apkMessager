package p000X;

/* renamed from: X.NcR, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48870NcR implements C0TX {
    public final /* synthetic */ C49872O1y A00;

    public C48870NcR(C49872O1y c49872O1y) {
        this.A00 = c49872O1y;
    }

    @Override // p000X.C0TX
    public void onCancel() {
        this.A00.A00.cancel(true);
    }
}
