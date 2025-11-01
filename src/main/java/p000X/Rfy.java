package p000X;

import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class Rfy extends C0RQ implements Function1 {
    public static final Rfy A00 = new Rfy();

    public Rfy() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C52654Pr2 c52654Pr2 = (C52654Pr2) obj;
        C24750yX.A0G(c52654Pr2, 0);
        C51860P6t c51860P6t = new C51860P6t();
        c51860P6t.A01 = c52654Pr2;
        c51860P6t.A02 = new QOM();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c51860P6t;
    }
}
