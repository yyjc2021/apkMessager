package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.NcA, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48853NcA implements C0NP {
    public final /* synthetic */ C36624HaZ A00;
    public final /* synthetic */ InterfaceC44543KyP A01;
    public final /* synthetic */ C03G A02;

    @NeverInline
    public C48853NcA(C36624HaZ c36624HaZ, InterfaceC44543KyP interfaceC44543KyP, C03G c03g) {
        this.A00 = c36624HaZ;
        this.A01 = interfaceC44543KyP;
        this.A02 = c03g;
    }

    @Override // p000X.C0NP
    public /* bridge */ /* synthetic */ void Bnz(Object obj) {
        AbstractC44812L6r.A1R(this.A00, AbstractC44810L6p.A0Y(), this.A01, AbstractC93754aD.A0s(obj));
        AbstractC10740Re abstractC10740Re = (AbstractC10740Re) this.A02.element;
        if (abstractC10740Re != null) {
            abstractC10740Re.A00();
        }
    }
}
