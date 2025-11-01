package p000X;

/* loaded from: classes5.dex */
public final class AEG implements InterfaceC22001Ady {
    public final /* synthetic */ C5Qk A00;

    public AEG(C5Qk c5Qk) {
        this.A00 = c5Qk;
    }

    @Override // p000X.InterfaceC22001Ady
    public void cancel() {
        C5Qk c5Qk = this.A00;
        c5Qk.A00.cancel();
        c5Qk.A01.cancel();
    }
}
