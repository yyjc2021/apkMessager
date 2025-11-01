package p000X;

import com.facebook.litho.BaseMountingView;
import com.facebook.litho.widget.LithoScrollView;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Dxp, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29756Dxp extends C0RQ implements Function1 {
    public static final C29756Dxp A00 = new C29756Dxp();

    public C29756Dxp() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        LithoScrollView lithoScrollView = (LithoScrollView) obj;
        C24750yX.A0G(lithoScrollView, 0);
        BaseMountingView baseMountingView = lithoScrollView.A01;
        C24750yX.A0K(baseMountingView, "null cannot be cast to non-null type com.facebook.litho.LithoRenderTreeView");
        return baseMountingView;
    }
}
