package p000X;

import com.facebook.litho.widget.LithoScrollView;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ke1, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final /* synthetic */ class C43353Ke1 extends C0L1 implements Function2 {
    public static final C43353Ke1 A00 = new C43353Ke1();

    public C43353Ke1() {
        super(2, LithoScrollView.class, "setScrollStateListener", "setScrollStateListener(Lcom/facebook/litho/widget/ScrollStateListener;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        LithoScrollView lithoScrollView = (LithoScrollView) obj;
        InterfaceC44629Kzn interfaceC44629Kzn = (InterfaceC44629Kzn) obj2;
        C24750yX.A0G(lithoScrollView, 0);
        C40286J8h c40286J8h = lithoScrollView.A03;
        if (interfaceC44629Kzn != null) {
            if (c40286J8h == null) {
                c40286J8h = new C40286J8h();
                c40286J8h.A00 = lithoScrollView;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                lithoScrollView.A03 = c40286J8h;
            }
            c40286J8h.A01 = interfaceC44629Kzn;
        } else if (c40286J8h != null) {
            c40286J8h.A01 = null;
        }
        return C0Es.A00;
    }
}
