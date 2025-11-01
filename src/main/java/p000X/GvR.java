package p000X;

/* loaded from: classes7.dex */
public final class GvR implements InterfaceC36349HPa {
    public final /* synthetic */ C34666GdK A00;

    public GvR(C34666GdK c34666GdK) {
        this.A00 = c34666GdK;
    }

    @Override // p000X.InterfaceC36349HPa
    public void onFailure(Throwable th) {
        this.A00.A06.A02("Business inbox ban action graphql mutation failed.");
    }

    @Override // p000X.InterfaceC36349HPa
    public void onSuccess() {
        this.A00.A06.A01();
    }
}
