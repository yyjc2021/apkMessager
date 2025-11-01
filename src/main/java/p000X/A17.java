package p000X;

import android.util.SparseArray;

/* loaded from: classes5.dex */
public final class A17 {
    public InterfaceC22160Ago A00;
    public boolean A01;
    public int A02;
    public int A03;
    public final SparseArray A04 = new SparseArray();
    public final SparseArray A05 = new SparseArray();

    public A17(InterfaceC22160Ago interfaceC22160Ago) {
        this.A00 = interfaceC22160Ago;
        this.A03 = interfaceC22160Ago.Ah3();
        this.A02 = this.A00.Ah1();
    }

    public static void A00(A17 a17) {
        InterfaceC22160Ago interfaceC22160Ago = a17.A00;
        int iAh3 = interfaceC22160Ago.Ah3();
        int iAh1 = interfaceC22160Ago.Ah1();
        if (a17.A03 == iAh3 && a17.A02 == iAh1) {
            return;
        }
        a17.A03 = iAh3;
        a17.A02 = iAh1;
        a17.A04.clear();
        a17.A05.clear();
    }
}
