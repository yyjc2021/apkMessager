package p000X;

/* renamed from: X.GkX, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35097GkX implements InterfaceC36372HPx {
    public final /* synthetic */ InterfaceC36416HRw A00;
    public final /* synthetic */ C34965GiI A01;

    public C35097GkX(InterfaceC36416HRw interfaceC36416HRw, C34965GiI c34965GiI) {
        this.A01 = c34965GiI;
        this.A00 = interfaceC36416HRw;
    }

    @Override // p000X.InterfaceC36372HPx
    public void Bzp(Exception exc) {
        this.A00.onError(exc);
    }

    @Override // p000X.InterfaceC36372HPx
    public void Bzu() {
        this.A00.onSuccess();
    }

    @Override // p000X.InterfaceC36372HPx
    public boolean D8h() {
        return false;
    }
}
