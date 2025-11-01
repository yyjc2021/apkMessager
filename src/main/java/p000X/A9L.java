package p000X;

/* loaded from: classes5.dex */
public abstract class A9L implements InterfaceC22158Agm {
    @Override // p000X.InterfaceC22158Agm
    public void C9y() {
        if (this instanceof C193649Bw) {
            A6J a6j = ((C193649Bw) this).A00;
            a6j.A0X.countDown();
            a6j.A0Y.set(false);
            InterfaceC22158Agm interfaceC22158Agm = a6j.A0A;
            if (interfaceC22158Agm != null) {
                interfaceC22158Agm.C9y();
            }
        }
    }
}
