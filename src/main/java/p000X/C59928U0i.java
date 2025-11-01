package p000X;

import androidx.compose.foundation.AbstractClickableNode$handlePressInteraction$2$1;
import kotlin.jvm.functions.Function3;

/* renamed from: X.U0i, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59928U0i extends C0NU implements Function3 {

    /* renamed from: $t */
    public final int f3466$t;
    public int A00;
    public long A01;
    public Object A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C59928U0i(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(3, interfaceC09350Kg);
        this.f3466$t = i;
        this.A03 = obj;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        int i = this.f3466$t;
        long j = ((C58570TUn) obj2).A00;
        C59928U0i c59928U0i = new C59928U0i(this.A03, (InterfaceC09350Kg) obj3, i != 0 ? 1 : 0);
        c59928U0i.A02 = obj;
        c59928U0i.A01 = j;
        return c59928U0i.invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay = C0AY.A02;
        if (this.A00 != 0) {
            C0AX.A01(obj);
        } else {
            C0AX.A01(obj);
            InterfaceC60173UCd interfaceC60173UCd = (InterfaceC60173UCd) this.A02;
            long j = this.A01;
            S77 s77 = (S77) this.A03;
            if (s77.A09) {
                this.A00 = 1;
                InterfaceC60160UBq interfaceC60160UBq = s77.A02;
                if (interfaceC60160UBq != null && AbstractC42831uN.A00(this, new AbstractClickableNode$handlePressInteraction$2$1(s77, interfaceC60173UCd, interfaceC60160UBq, null, j)) == c0ay) {
                    return c0ay;
                }
            }
        }
        return C0Es.A00;
    }
}
