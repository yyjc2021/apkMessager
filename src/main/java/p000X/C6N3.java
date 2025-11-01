package p000X;

import android.os.Looper;

/* renamed from: X.6N3 */
/* loaded from: classes4.dex */
public interface C6N3 {
    public static final C6N3 A00;

    @Deprecated
    public static final C6N3 A01;

    static {
        C6N3 c6n3 = new C6N3() { // from class: X.6N4
            @Override // p000X.C6N3
            public InterfaceC55972RtY A3t(C132756Mc c132756Mc, C6N2 c6n2) {
                if (c132756Mc.A0T == null) {
                    return null;
                }
                return new C54263QzI(new C155117Mh(new C52304PkI()));
            }

            @Override // p000X.C6N3
            public int Ah6(C132756Mc c132756Mc) {
                return c132756Mc.A0T != null ? 1 : 0;
            }

            @Override // p000X.C6N3
            public /* synthetic */ C6P7 CiA(C132756Mc c132756Mc, C6N2 c6n2) {
                return C6P7.A00;
            }

            @Override // p000X.C6N3
            public /* synthetic */ void CiR() {
            }

            @Override // p000X.C6N3
            public void D32(Looper looper, C6M5 c6m5) {
            }

            @Override // p000X.C6N3
            public /* synthetic */ void release() {
            }
        };
        A00 = c6n3;
        A01 = c6n3;
    }

    InterfaceC55972RtY A3t(C132756Mc c132756Mc, C6N2 c6n2);

    int Ah6(C132756Mc c132756Mc);

    C6P7 CiA(C132756Mc c132756Mc, C6N2 c6n2);

    void CiR();

    void D32(Looper looper, C6M5 c6m5);

    void release();
}
