package p000X;

/* renamed from: X.Ooy, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51266Ooy implements InterfaceC55837Rqc {
    public InterfaceC55837Rqc[] A00;

    @Override // p000X.InterfaceC55837Rqc
    public boolean Bba(Class clazz) {
        for (InterfaceC55837Rqc interfaceC55837Rqc : this.A00) {
            if (interfaceC55837Rqc.Bba(clazz)) {
                return true;
            }
        }
        return false;
    }

    @Override // p000X.InterfaceC55837Rqc
    public C51267Ooz BkB(Class clazz) {
        for (InterfaceC55837Rqc interfaceC55837Rqc : this.A00) {
            if (interfaceC55837Rqc.Bba(clazz)) {
                return interfaceC55837Rqc.BkB(clazz);
            }
        }
        throw AbstractC44814L6t.A0s("No factory is available for message type: ", clazz.getName());
    }
}
