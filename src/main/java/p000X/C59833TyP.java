package p000X;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* renamed from: X.TyP */
/* loaded from: classes11.dex */
public final class C59833TyP implements C0RO, Function2 {

    /* renamed from: $t */
    public final int f3446$t;
    public final int A00;
    public final Object A01;

    public C59833TyP(int i, int i2, Object obj) {
        this.f3446$t = i2;
        this.A01 = obj;
        this.A00 = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f3446$t) {
            case 0:
                ((C57258Sjq) this.A01).A00((InterfaceC10960Sg) obj, AbstractC58458THb.A00(this.A00));
                break;
            case 1:
                UCC ucc = (UCC) this.A01;
                int i = this.A00;
                C42121sv c42121sv = AbstractC58569TUj.A00;
                AbstractC58569TUj.A03((InterfaceC10960Sg) obj, ucc, AbstractC58458THb.A00(i));
                break;
            case 2:
                InterfaceC10960Sg interfaceC10960Sg = (InterfaceC10960Sg) obj;
                int iA01 = AnonymousClass001.A01(obj2);
                if (!AbstractC56225RyY.A1P(interfaceC10960Sg, iA01, AbstractC93754aD.A1U(iA01 & 3, 2))) {
                    interfaceC10960Sg.DB8();
                    break;
                } else {
                    TZF tzf = (TZF) this.A01;
                    TZI tzi = tzf.A01;
                    int i2 = this.A00;
                    Sfz sfzA00 = tzi.A00.A00(i2);
                    ((TZK) sfzA00.A02).A02.invoke(tzf.A00, Integer.valueOf(i2 - sfzA00.A01), interfaceC10960Sg, 0);
                    break;
                }
            case 3:
                AbstractC57366Sm6.A00((InterfaceC10960Sg) obj, (Function3) this.A01, AbstractC58458THb.A00(this.A00));
                break;
            default:
                ((C58426TEu) this.A01).A01((InterfaceC10960Sg) obj, AbstractC58458THb.A00(this.A00));
                break;
        }
        return C0Es.A00;
    }
}
