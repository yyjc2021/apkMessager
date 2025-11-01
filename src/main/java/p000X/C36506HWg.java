package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.HWg, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36506HWg implements InterfaceC22081AfH, EA1 {
    public final EnumC131656Hr A00;
    public final Integer A01;
    public final Integer A02;
    public final String A03;
    public final String A04;

    @NeverInline
    public C36506HWg(EnumC131656Hr enumC131656Hr, Integer num, Integer num2, String str, String str2) {
        this.A04 = str;
        this.A00 = enumC131656Hr;
        this.A01 = num;
        this.A02 = num2;
        this.A03 = str2;
    }

    @Override // p000X.EA1
    public InterfaceC55946Rsz Anf() {
        return new C36514HWr(this.A00, this.A01, this.A02, this.A04, this.A03);
    }

    @Override // p000X.EA1
    public InterfaceC55946Rsz Cja() {
        return new C36514HWr(this.A00, this.A01, this.A02, this.A04, this.A03);
    }

    @Override // p000X.InterfaceC22081AfH
    public InterfaceC55946Rsz Cjg() {
        return new C36514HWr(this.A00, this.A01, this.A02, this.A04, this.A03);
    }
}
