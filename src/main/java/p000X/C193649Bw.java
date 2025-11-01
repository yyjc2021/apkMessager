package p000X;

/* renamed from: X.9Bw */
/* loaded from: classes5.dex */
public final class C193649Bw extends A9L {
    public final /* synthetic */ A6J A00;

    public C193649Bw(A6J a6j) {
        this.A00 = a6j;
    }

    @Override // p000X.InterfaceC22158Agm
    public void onError(Throwable th) {
        A6J a6j = this.A00;
        a6j.A0X.countDown();
        a6j.A0Y.set(false);
        InterfaceC22158Agm interfaceC22158Agm = a6j.A0A;
        if (interfaceC22158Agm != null) {
            interfaceC22158Agm.onError(th);
        }
    }

    @Override // p000X.InterfaceC22158Agm
    public void onSuccess() {
        A6J a6j = this.A00;
        a6j.A0X.countDown();
        InterfaceC22263Aij interfaceC22263Aij = a6j.A07;
        if (interfaceC22263Aij == null) {
            a6j.A0Y.set(false);
            InterfaceC22158Agm interfaceC22158Agm = a6j.A0A;
            if (interfaceC22158Agm != null) {
                interfaceC22158Agm.onError(AnonymousClass001.A0P("Camera already destroyed"));
                return;
            }
            return;
        }
        A0G.A00 = Boolean.valueOf(C18O.A1W(interfaceC22263Aij.AdU(), C0RG.A01));
        a6j.A0Y.set(false);
        InterfaceC22158Agm interfaceC22158Agm2 = a6j.A0A;
        if (interfaceC22158Agm2 != null) {
            interfaceC22158Agm2.onSuccess();
        }
    }
}
