package p000X;

/* loaded from: classes10.dex */
public final class RDZ implements InterfaceC55831RqW {
    public InterfaceC55831RqW[] A00;

    @Override // p000X.InterfaceC55831RqW
    public final InterfaceC55563RkW DNi(Class cls) {
        int i = 0;
        do {
            InterfaceC55831RqW interfaceC55831RqW = this.A00[i];
            if (interfaceC55831RqW.DNx(cls)) {
                return interfaceC55831RqW.DNi(cls);
            }
            i++;
        } while (i < 2);
        throw AnonymousClass001.A0q("No factory is available for message type: ".concat(String.valueOf(cls.getName())));
    }

    @Override // p000X.InterfaceC55831RqW
    public final boolean DNx(Class cls) {
        int i = 0;
        while (!this.A00[i].DNx(cls)) {
            i++;
            if (i >= 2) {
                return false;
            }
        }
        return true;
    }
}
