package p000X;

import kotlin.jvm.functions.Function2;

/* renamed from: X.Kd7, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43315Kd7 extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f2506$t;
    public int A00;
    public final int A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final String A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43315Kd7(C41597JkD c41597JkD, String str, InterfaceC09350Kg interfaceC09350Kg, EnumC680438g enumC680438g, C40330J9z c40330J9z, int i, int i2) {
        super(2, interfaceC09350Kg);
        this.f2506$t = i2;
        this.A04 = c41597JkD;
        this.A02 = enumC680438g;
        this.A05 = str;
        this.A01 = i;
        this.A03 = c40330J9z;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        int i = this.f2506$t;
        C41597JkD c41597JkD = (C41597JkD) this.A04;
        EnumC680438g enumC680438g = (EnumC680438g) this.A02;
        return new C43315Kd7(c41597JkD, this.A05, interfaceC09350Kg, enumC680438g, (C40330J9z) this.A03, this.A01, AbstractC22358AkJ.A1Z(i) ? 1 : 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C43315Kd7) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0031 A[RETURN] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C42036JuI c42036JuIA00;
        EnumC680438g enumC680438g;
        String str;
        int i;
        C40330J9z c40330J9z;
        int i2;
        int i3 = this.f2506$t;
        C0AY c0ay = C0AY.A02;
        int i4 = this.A00;
        if (i3 != 0) {
            if (i4 == 0) {
                C0AX.A01(obj);
                c42036JuIA00 = C41597JkD.A00((C41597JkD) this.A04);
                enumC680438g = (EnumC680438g) this.A02;
                str = this.A05;
                i = this.A01;
                c40330J9z = (C40330J9z) this.A03;
                this.A00 = 1;
                i2 = 4;
                if (C42036JuI.A08(str, this, new C43358Ke6(c42036JuIA00, i2), enumC680438g, c40330J9z, c42036JuIA00, i) == c0ay) {
                    return c0ay;
                }
            }
            C0AX.A01(obj);
        } else {
            if (i4 == 0) {
                C0AX.A01(obj);
                c42036JuIA00 = C41597JkD.A00((C41597JkD) this.A04);
                enumC680438g = (EnumC680438g) this.A02;
                str = this.A05;
                i = this.A01;
                c40330J9z = (C40330J9z) this.A03;
                this.A00 = 1;
                i2 = 3;
                if (C42036JuI.A08(str, this, new C43358Ke6(c42036JuIA00, i2), enumC680438g, c40330J9z, c42036JuIA00, i) == c0ay) {
                }
            }
            C0AX.A01(obj);
        }
        return C0Es.A00;
    }
}
