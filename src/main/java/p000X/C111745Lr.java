package p000X;

import java.io.Closeable;

/* renamed from: X.5Lr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C111745Lr extends C113445Tu implements Closeable, InterfaceC44419KwN, InterfaceC161397h3 {
    public C0Js A00;
    public InterfaceC163527kb A01;
    public C54Z A02;
    public boolean A03;

    @Override // p000X.InterfaceC44419KwN
    public void CeN(boolean z) {
        Integer num;
        C54Z c54z = this.A02;
        long jNow = this.A00.now();
        if (z) {
            num = C0RG.A01;
            c54z.A09 = num;
            c54z.A05 = jNow;
        } else {
            num = C0RG.A0C;
            c54z.A09 = num;
            c54z.A04 = jNow;
        }
        this.A01.Bmp(c54z, num);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.A02.A01();
    }

    @Override // p000X.InterfaceC44419KwN
    public void onDraw() {
    }
}
