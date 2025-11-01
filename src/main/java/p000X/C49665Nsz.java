package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Nsz, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49665Nsz implements U8D {
    public final /* synthetic */ C273418w A00;
    public final /* synthetic */ C36624HaZ A01;
    public final /* synthetic */ InterfaceC44543KyP A02;

    @NeverInline
    public C49665Nsz(C273418w c273418w, C36624HaZ c36624HaZ, InterfaceC44543KyP interfaceC44543KyP) {
        this.A02 = interfaceC44543KyP;
        this.A01 = c36624HaZ;
        this.A00 = c273418w;
    }

    @Override // p000X.U8D
    public void CcK(int i, int i2, String str, double d) {
        C36443HSz c36443HSzA0Y = AbstractC44810L6p.A0Y();
        c36443HSzA0Y.A02(Integer.valueOf(i));
        c36443HSzA0Y.A03(Integer.valueOf((int) d));
        C44871L9k c44871L9kA0a = AbstractC44810L6p.A0a(c36443HSzA0Y, Integer.valueOf(i2), 2);
        InterfaceC44543KyP interfaceC44543KyP = this.A02;
        AbstractC44947LDr.A00(new OEU(this.A00, this.A01, c44871L9kA0a, interfaceC44543KyP));
    }
}
