package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.Gb3, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34531Gb3 implements HMJ {

    /* renamed from: $t */
    public final int f1802$t;
    public final Object A00;

    public C34531Gb3(Object obj, int i) {
        this.f1802$t = i;
        this.A00 = obj;
    }

    @Override // p000X.HMJ
    public final void C14() {
        C2JG c2jg;
        Function1 function1;
        switch (this.f1802$t) {
            case 0:
                AbstractC165617oR.A1Z(((C24173BbW) this.A00).A02, false);
                return;
            case 1:
                C34107G5o c34107G5o = ((C35028GjL) this.A00).A0B;
                c34107G5o.A04 = false;
                C34107G5o.A00(c34107G5o);
                return;
            case 2:
                c2jg = (C2JG) this.A00;
                function1 = HL1.A00;
                break;
            case 3:
                c2jg = (C2JG) this.A00;
                function1 = HL2.A00;
                break;
            default:
                C22798Arq c22798Arq = (C22798Arq) this.A00;
                int i = AbstractC93944aY.A00;
                c22798Arq.A00 = null;
                return;
        }
        c2jg.A05(function1);
    }
}
