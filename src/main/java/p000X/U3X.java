package p000X;

import kotlin.jvm.functions.Function2;

/* loaded from: classes11.dex */
public final class U3X extends C0RQ implements Function2 {

    /* renamed from: $t */
    public final int f3472$t;
    public final int A00;
    public final Object A01;
    public final boolean A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U3X(Object obj, int i, int i2, boolean z) {
        super(2);
        this.f3472$t = i2;
        this.A01 = obj;
        this.A02 = z;
        this.A00 = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        int i = this.f3472$t;
        InterfaceC10960Sg interfaceC10960SgA0R = AbstractC56224RyX.A0R(obj, obj2);
        if (i != 0) {
            TNp.A02(interfaceC10960SgA0R, (Function2) this.A01, AbstractC58458THb.A00(this.A00), this.A02);
        } else {
            AbstractC58475THy.A01(interfaceC10960SgA0R, (InterfaceC60065U6a) this.A01, AbstractC58458THb.A00(this.A00), this.A02);
        }
        return C0Es.A00;
    }
}
