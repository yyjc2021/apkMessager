package p000X;

import java.util.Map;

/* renamed from: X.5M3, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5M3 implements C4LF {
    public final int A00;
    public final int A01;
    public final int A02;
    public final InterfaceC75343ct A03;
    public final Map A04;

    public C5M3(InterfaceC75343ct interfaceC75343ct, Map map, int i, int i2, int i3) {
        this.A02 = i;
        this.A00 = i2;
        this.A01 = i3;
        this.A03 = interfaceC75343ct;
        this.A04 = map;
    }

    @Override // p000X.InterfaceC90584Kp
    public Map Anh() {
        return this.A04;
    }

    @Override // p000X.C4LF
    public InterfaceC75343ct B8L() {
        return this.A03;
    }

    @Override // p000X.C4LF
    public int getHeight() {
        return this.A00;
    }

    @Override // p000X.C4LF
    public int getSizeInBytes() {
        return this.A01;
    }

    @Override // p000X.C4LF
    public int getWidth() {
        return this.A02;
    }
}
