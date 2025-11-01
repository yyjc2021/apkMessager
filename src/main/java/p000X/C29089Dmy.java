package p000X;

import com.facebook.litho.widget.LithoScrollView;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Dmy, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final /* synthetic */ class C29089Dmy extends C0L1 implements Function2 {
    public static final C29089Dmy A00 = new C29089Dmy();

    public C29089Dmy() {
        super(2, LithoScrollView.class, "setFadingEdgeColor", "setFadingEdgeColor(Ljava/lang/Integer;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        LithoScrollView lithoScrollView = (LithoScrollView) obj;
        C24750yX.A0G(lithoScrollView, 0);
        lithoScrollView.A04 = (Integer) obj2;
        return C0Es.A00;
    }
}
