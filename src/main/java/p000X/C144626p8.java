package p000X;

/* renamed from: X.6p8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C144626p8 implements InterfaceC22191AhK {
    public static final C144626p8 A00 = new C144626p8();

    @Override // p000X.InterfaceC22191AhK
    public void ChO(AnonymousClass806 anonymousClass806, InterfaceC164647mX interfaceC164647mX) {
        EnumC1720081a enumC1720081a;
        C24750yX.A0G(anonymousClass806, 1);
        C24750yX.A0G(interfaceC164647mX, 2);
        if (interfaceC164647mX instanceof C113935Wc) {
            enumC1720081a = EnumC1720081a.A05;
        } else if (interfaceC164647mX instanceof C6EA) {
            enumC1720081a = EnumC1720081a.A06;
        } else if (!(interfaceC164647mX instanceof C6EX)) {
            return;
        } else {
            enumC1720081a = EnumC1720081a.A0B;
        }
        anonymousClass806.A0B(enumC1720081a);
    }

    @Override // p000X.InterfaceC22191AhK
    public void ChU(AnonymousClass806 anonymousClass806) {
        C24750yX.A0G(anonymousClass806, 1);
        anonymousClass806.A0B(EnumC1720081a.A07);
    }

    @Override // p000X.InterfaceC22191AhK
    public void ChV(AnonymousClass806 anonymousClass806) {
        C24750yX.A0G(anonymousClass806, 0);
        anonymousClass806.A0B(EnumC1720081a.A08);
    }
}
