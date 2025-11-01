package p000X;

import com.facebook.litho.widget.LithoScrollView;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Ke2, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final /* synthetic */ class C43354Ke2 extends C0L1 implements Function2 {
    public static final C43354Ke2 A00 = new C43354Ke2();

    public C43354Ke2() {
        super(2, LithoScrollView.class, "setScrollPosition", "setScrollPosition(Lcom/facebook/litho/widget/LithoScrollView$ScrollPosition;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        ViewTreeObserverOnPreDrawListenerC11420Ug viewTreeObserverOnPreDrawListenerC11420UgA00;
        LithoScrollView lithoScrollView = (LithoScrollView) obj;
        IFG ifg = (IFG) obj2;
        C24750yX.A0G(lithoScrollView, 0);
        if (ifg != null) {
            viewTreeObserverOnPreDrawListenerC11420UgA00 = ViewTreeObserverOnPreDrawListenerC11420Ug.A00(lithoScrollView, new KUO(ifg, lithoScrollView));
        } else {
            lithoScrollView.setScrollY(0);
            lithoScrollView.getViewTreeObserver().removeOnPreDrawListener(lithoScrollView.A00);
            viewTreeObserverOnPreDrawListenerC11420UgA00 = null;
        }
        lithoScrollView.A00 = viewTreeObserverOnPreDrawListenerC11420UgA00;
        return C0Es.A00;
    }
}
