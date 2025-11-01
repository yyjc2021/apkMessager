package p000X;

/* loaded from: classes5.dex */
public final class AWD implements InterfaceC55781RpH {
    public final /* synthetic */ Runnable A00;

    public AWD(Runnable runnable) {
        this.A00 = runnable;
    }

    @Override // p000X.InterfaceC55781RpH
    public void C09() {
        Runnable runnable = this.A00;
        if (runnable != null) {
            runnable.run();
        }
    }
}
