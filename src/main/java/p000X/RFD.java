package p000X;

/* loaded from: classes10.dex */
public final class RFD implements InterfaceC55836Rqb {
    public InterfaceC55836Rqb[] A00;

    @Override // p000X.InterfaceC55836Rqb
    public boolean Bba(Class clazz) {
        for (InterfaceC55836Rqb interfaceC55836Rqb : this.A00) {
            if (interfaceC55836Rqb.Bba(clazz)) {
                return true;
            }
        }
        return false;
    }

    @Override // p000X.InterfaceC55836Rqb
    public C52614PqL BkA(Class clazz) {
        for (InterfaceC55836Rqb interfaceC55836Rqb : this.A00) {
            if (interfaceC55836Rqb.Bba(clazz)) {
                return interfaceC55836Rqb.BkA(clazz);
            }
        }
        throw AbstractC44814L6t.A0s("No factory is available for message type: ", clazz.getName());
    }
}
