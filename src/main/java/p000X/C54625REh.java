package p000X;

/* renamed from: X.REh, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54625REh implements InterfaceC55835Rqa {
    public InterfaceC55835Rqa[] A00;

    @Override // p000X.InterfaceC55835Rqa
    public boolean Bba(Class clazz) {
        for (InterfaceC55835Rqa interfaceC55835Rqa : this.A00) {
            if (interfaceC55835Rqa.Bba(clazz)) {
                return true;
            }
        }
        return false;
    }

    @Override // p000X.InterfaceC55835Rqa
    public C52613PqK Bk9(Class clazz) {
        for (InterfaceC55835Rqa interfaceC55835Rqa : this.A00) {
            if (interfaceC55835Rqa.Bba(clazz)) {
                return interfaceC55835Rqa.Bk9(clazz);
            }
        }
        throw AbstractC44814L6t.A0s("No factory is available for message type: ", clazz.getName());
    }
}
