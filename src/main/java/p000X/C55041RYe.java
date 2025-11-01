package p000X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.RYe */
/* loaded from: classes10.dex */
public final class C55041RYe implements C0RO, Function0 {

    /* renamed from: $t */
    public final int f3230$t;
    public final Object A00;
    public final String A01;

    public C55041RYe(String str, Object obj, int i) {
        this.f3230$t = i;
        this.A01 = str;
        this.A00 = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        AbstractC52807Ptj abstractC52807Ptj;
        Function1 c36153HGr;
        int i = this.f3230$t;
        String str = this.A01;
        Object obj = this.A00;
        if (i != 0) {
            abstractC52807Ptj = C161057gV.A00;
            c36153HGr = new C55046RYj(obj, 28);
        } else {
            abstractC52807Ptj = C51135Okj.A00;
            c36153HGr = new C36153HGr(obj, 10);
        }
        return AbstractC51136Okk.A01(str, c36153HGr, abstractC52807Ptj);
    }
}
