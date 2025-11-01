package p000X;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.TyS, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59836TyS implements C0RO, Function2 {

    /* renamed from: $t */
    public final int f3449$t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public C59836TyS(int i, int i2, Object obj, Object obj2, Object obj3) {
        this.f3449$t = i2;
        this.A01 = obj;
        this.A02 = obj2;
        this.A03 = obj3;
        this.A00 = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f3449$t;
        Object obj3 = this.A01;
        switch (i) {
            case 0:
                ((C58630Ta3) obj3).A3W((InterfaceC10960Sg) obj, this.A02, (Function2) this.A03, AbstractC58458THb.A00(this.A00));
                break;
            case 1:
                InterfaceC10960Sg interfaceC10960Sg = (InterfaceC10960Sg) obj;
                C58426TEu.A00((C58426TEu) obj3, interfaceC10960Sg, (Function1) this.A03, (Object[]) this.A02, AbstractC58458THb.A00(this.A00));
                break;
            case 2:
                C59874Tz5.A02((InterfaceC10960Sg) obj, (C59874Tz5) obj3, this.A02, this.A03, AbstractC58458THb.A01(this.A00) | 1);
                break;
            default:
                ((C58626TZz) obj3).A3W((InterfaceC10960Sg) obj, this.A02, (Function2) this.A03, AbstractC58458THb.A00(this.A00));
                break;
        }
        return C0Es.A00;
    }
}
