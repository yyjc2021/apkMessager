package p000X;

/* renamed from: X.2qz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C61702qz extends C0NU implements C08Q {

    /* renamed from: $t */
    public final int f101$t;
    public boolean A00;
    public boolean A01;
    public boolean A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C61702qz(int i, InterfaceC09350Kg interfaceC09350Kg) {
        super(4, interfaceC09350Kg);
        this.f101$t = i;
    }

    @Override // p000X.C08Q
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i = this.f101$t;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
        C61702qz c61702qz = new C61702qz(i != 0 ? 1 : 0, (InterfaceC09350Kg) obj4);
        c61702qz.A00 = zBooleanValue;
        c61702qz.A01 = zBooleanValue2;
        c61702qz.A02 = zBooleanValue3;
        return c61702qz.invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002d  */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        boolean z;
        if (this.f101$t != 0) {
            if (obj instanceof C0AK) {
                C0AX.A01(obj);
            }
            z = (!this.A00 || this.A01 || this.A02) ? false : true;
        } else {
            C0AX.A01(obj);
            boolean z2 = this.A00;
            boolean z3 = this.A01;
            boolean z4 = this.A02;
            if (z2 || z3 || z4) {
            }
        }
        return Boolean.valueOf(z);
    }
}
