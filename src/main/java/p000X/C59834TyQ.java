package p000X;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.TyQ */
/* loaded from: classes11.dex */
public final class C59834TyQ implements C0RO, Function2 {

    /* renamed from: $t */
    public final int f3447$t;
    public final int A00;
    public final Object A01;
    public final Object A02;

    public C59834TyQ(int i, int i2, Object obj, Object obj2) {
        this.f3447$t = i2;
        this.A01 = obj;
        this.A00 = i;
        this.A02 = obj2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f3447$t) {
            case 0:
                AbstractC57348Slo.A00((InterfaceC10960Sg) obj, (UCC) this.A01, (Function1) this.A02, AbstractC58458THb.A00(this.A00));
                break;
            case 1:
                InterfaceC10960Sg interfaceC10960Sg = (InterfaceC10960Sg) obj;
                int iA01 = AnonymousClass001.A01(obj2);
                if (!AbstractC56225RyY.A1P(interfaceC10960Sg, iA01, AbstractC93754aD.A1U(iA01 & 3, 2))) {
                    interfaceC10960Sg.DB8();
                    break;
                } else {
                    ((UA5) this.A01).A3T(interfaceC10960Sg, this.A02, this.A00, 0);
                    break;
                }
            case 2:
                TIg.A00((InterfaceC10960Sg) obj, (C59557TsM) this.A01, (List) this.A02, AbstractC58458THb.A00(this.A00));
                break;
            case 3:
                AbstractC58457THa.A00((InterfaceC10960Sg) obj, (TDS) this.A01, (Function2) this.A02, AbstractC58458THb.A00(this.A00));
                break;
            case 4:
                InterfaceC10960Sg interfaceC10960Sg2 = (InterfaceC10960Sg) obj;
                AbstractC58457THa.A01(interfaceC10960Sg2, (Function2) this.A02, (TDS[]) this.A01, AbstractC58458THb.A00(this.A00));
                break;
            default:
                C59874Tz5.A01((InterfaceC10960Sg) obj, (C59874Tz5) this.A01, this.A02, AbstractC58458THb.A01(this.A00) | 1);
                break;
        }
        return C0Es.A00;
    }
}
