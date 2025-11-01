package p000X;

import kotlin.jvm.functions.Function2;

/* renamed from: X.OLh, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C50310OLh extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f3044$t;
    public int A00;
    public final float A01;
    public final Object A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C50310OLh(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg, float f, int i) {
        super(2, interfaceC09350Kg);
        this.f3044$t = i;
        this.A03 = obj;
        this.A01 = f;
        this.A02 = obj2;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        int i = this.f3044$t;
        return new C50310OLh(this.A03, this.A02, interfaceC09350Kg, this.A01, AbstractC22358AkJ.A1Z(i) ? 1 : 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C50310OLh) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        if (this.f3044$t == 0) {
            C0AY c0ay = C0AY.A02;
            if (this.A00 != 0) {
                C0AX.A01(obj);
            } else {
                C0AX.A01(obj);
                TLL tll = ((C57166ShY) this.A03).A00;
                Float f = new Float(this.A01);
                U7F u7f = (U7F) this.A02;
                this.A00 = 1;
                if (TLL.A00(tll, u7f, f, ((TYT) tll.A06).A00.invoke(tll.A02.A02), this) == c0ay) {
                    return c0ay;
                }
            }
        } else {
            if (this.A00 != 0) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
            InterfaceC44543KyP interfaceC44543KyP = ((MVV) this.A03).A03;
            if (interfaceC44543KyP != null) {
                AbstractC44810L6p.A1H(new C44871L9k(C24750yX.A07(new Float(this.A01))), interfaceC44543KyP, this.A02);
            }
        }
        return C0Es.A00;
    }
}
