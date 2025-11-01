package p000X;

/* renamed from: X.Rw8, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public interface InterfaceC56108Rw8 extends InterfaceC55595RlI {
    static C6OJ A00(InterfaceC56108Rw8 interfaceC56108Rw8, int i) {
        C6OJ c6oj = new C6OJ(i);
        interfaceC56108Rw8.readFully(c6oj.A02, 0, i);
        return c6oj;
    }

    static void A01(C6OJ c6oj, InterfaceC56108Rw8 interfaceC56108Rw8, int i) {
        interfaceC56108Rw8.Cgq(c6oj.A02, 0, i);
    }

    static void A02(C6OJ c6oj, InterfaceC56108Rw8 interfaceC56108Rw8, int i, int i2) {
        c6oj.A0V(i);
        interfaceC56108Rw8.Cgq(c6oj.A02, i2, i);
    }

    static boolean A03(C6OJ c6oj, InterfaceC56108Rw8 interfaceC56108Rw8, int i) {
        c6oj.A0V(i);
        interfaceC56108Rw8.Cgq(c6oj.A02, 0, i);
        return false;
    }

    void A81(int i);

    long B55();

    long B6d();

    int Cgo(byte[] bArr, int i, int i2);

    void Cgq(byte[] bArr, int i, int i2);

    boolean Cgr(byte[] bArr, int i, int i2, boolean z);

    boolean Ckv(byte[] bArr, int i, int i2, boolean z);

    void Cs1();

    int DB0(int i);

    void DB5(int i);

    boolean DB6(int i, boolean z);

    long getLength();

    @Override // p000X.InterfaceC55595RlI, p000X.InterfaceC165177nU
    int read(byte[] bArr, int i, int i2);

    void readFully(byte[] bArr, int i, int i2);
}
