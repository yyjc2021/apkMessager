package p000X;

import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ke0, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final /* synthetic */ class C43352Ke0 extends C0L1 implements Function2 {
    public static final C43352Ke0 A00 = new C43352Ke0();

    public C43352Ke0() {
        super(2, C37313HnJ.class, "setScrollStateListener", "setScrollStateListener(Lcom/facebook/litho/widget/ScrollStateListener;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        C37313HnJ c37313HnJ = (C37313HnJ) obj;
        InterfaceC44629Kzn interfaceC44629Kzn = (InterfaceC44629Kzn) obj2;
        C24750yX.A0G(c37313HnJ, 0);
        if (interfaceC44629Kzn != null) {
            C40286J8h c40286J8h = c37313HnJ.A02;
            if (c40286J8h == null) {
                c40286J8h = new C40286J8h();
                c40286J8h.A00 = c37313HnJ;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c37313HnJ.A02 = c40286J8h;
            }
            c40286J8h.A01 = interfaceC44629Kzn;
        }
        return C0Es.A00;
    }
}
