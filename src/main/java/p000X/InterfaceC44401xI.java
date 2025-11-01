package p000X;

/* renamed from: X.1xI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public interface InterfaceC44401xI {
    public static final C44411xJ A00 = C44411xJ.A00;
    public static final InterfaceC44401xI A02 = new InterfaceC44401xI() { // from class: X.1xK
        @Override // p000X.InterfaceC44401xI
        public void DFt(C46L c46l, int i) {
            for (int i2 = 0; i2 < i && c46l.Cj3(i2); i2++) {
            }
        }
    };
    public static final InterfaceC44401xI A01 = new InterfaceC44401xI() { // from class: X.1xL
        @Override // p000X.InterfaceC44401xI
        public void DFt(C46L c46l, int i) {
            int i2 = i - 1;
            if (0 <= i2) {
                while (c46l.Cj3(i2) && i2 != 0) {
                    i2--;
                }
            }
        }
    };

    void DFt(C46L c46l, int i);
}
