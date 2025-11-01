package p000X;

import kotlin.jvm.functions.Function2;

/* renamed from: X.5KT */
/* loaded from: classes4.dex */
public final /* synthetic */ class C5KT implements InterfaceC161667hU {
    public final /* synthetic */ Integer A00;
    public final /* synthetic */ InterfaceC09530Lf A01;
    public final /* synthetic */ Function2 A02;

    public /* synthetic */ C5KT(Integer num, InterfaceC09530Lf interfaceC09530Lf, Function2 function2) {
        this.A01 = interfaceC09530Lf;
        this.A00 = num;
        this.A02 = function2;
    }

    @Override // p000X.InterfaceC161667hU
    public final Object AAT(C102984rc c102984rc) {
        InterfaceC09530Lf interfaceC09530Lf = this.A01;
        Integer num = this.A00;
        Function2 function2 = this.A02;
        C24750yX.A0G(c102984rc, 3);
        final InterfaceC880948m interfaceC880948m = (InterfaceC880948m) interfaceC09530Lf.get(InterfaceC880948m.A00);
        Runnable runnable = new Runnable() { // from class: X.5KU
            public static final String __redex_internal_original_name = "ListenableFutureKt$$ExternalSyntheticLambda4";

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC880948m interfaceC880948m2 = interfaceC880948m;
                if (interfaceC880948m2 != null) {
                    interfaceC880948m2.ADv(null);
                }
            }
        };
        C5KV c5kv = C5KV.A01;
        C0I5 c0i5 = c102984rc.A01;
        if (c0i5 != null) {
            c0i5.addListener(runnable, c5kv);
        }
        return AbstractC42681u7.A02(num, null, new C22389Akp(c102984rc, function2, null, 19), AbstractC42831uN.A02(interfaceC09530Lf), 1);
    }
}
