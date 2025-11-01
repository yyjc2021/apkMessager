package p000X;

import java.io.IOException;

/* renamed from: X.NdC, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48911NdC implements InterfaceC165227nZ {
    public InterfaceC165227nZ A00;

    @Override // p000X.InterfaceC165547oB
    public void ABk(int i, byte[] bArr) {
        C24750yX.A0G(bArr, 1);
        this.A00.ABk(i, bArr);
    }

    @Override // p000X.InterfaceC165547oB
    public void ABm(int i, double d) {
        this.A00.ABm(i, d);
    }

    @Override // p000X.InterfaceC165547oB
    public void ABr(int i, long j) {
        this.A00.ABr(i, j);
    }

    @Override // p000X.InterfaceC165547oB
    public void ABs(int i) {
        this.A00.ABs(i);
    }

    @Override // p000X.InterfaceC165547oB
    public void ABw(int i, String str) {
        C24750yX.A0G(str, 1);
        this.A00.ABw(i, str);
    }

    @Override // p000X.InterfaceC165227nZ
    public void ASU() throws Exception {
        try {
            new C50368OOe(this, 31).invoke();
        } catch (Exception e) {
            throw e;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.A00.close();
    }
}
