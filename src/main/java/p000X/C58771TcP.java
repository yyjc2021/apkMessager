package p000X;

import java.util.TreeMap;

/* renamed from: X.TcP, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58771TcP implements InterfaceC165547oB, InterfaceC163417kQ {
    public static final TreeMap A07 = new TreeMap();
    public int A00;
    public double[] A01;
    public int[] A02;
    public long[] A03;
    public String[] A04;
    public byte[][] A05;
    public volatile String A06;

    @Override // p000X.InterfaceC165547oB
    public void ABk(int i, byte[] bArr) {
        C24750yX.A0G(bArr, 1);
        this.A02[i] = 5;
        this.A05[i] = bArr;
    }

    @Override // p000X.InterfaceC165547oB
    public void ABm(int i, double d) {
        this.A02[i] = 3;
        this.A01[i] = d;
    }

    @Override // p000X.InterfaceC165547oB
    public void ABr(int i, long j) {
        this.A02[i] = 2;
        this.A03[i] = j;
    }

    @Override // p000X.InterfaceC165547oB
    public void ABs(int i) {
        this.A02[i] = 1;
    }

    @Override // p000X.InterfaceC165547oB
    public void ABw(int i, String str) {
        C24750yX.A0G(str, 1);
        this.A02[i] = 4;
        this.A04[i] = str;
    }

    @Override // p000X.InterfaceC163417kQ
    public void ABz(InterfaceC165547oB interfaceC165547oB) {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC163417kQ
    public String BF5() {
        String str = this.A06;
        if (str != null) {
            return str;
        }
        throw AnonymousClass001.A0O();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
