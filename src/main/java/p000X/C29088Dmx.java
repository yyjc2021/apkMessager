package p000X;

import android.view.View;
import com.facebook.litho.widget.LithoScrollView;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Dmx, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final /* synthetic */ class C29088Dmx extends C0L1 implements Function2 {
    public static final C29088Dmx A00 = new C29088Dmx();

    public C29088Dmx() {
        super(2, LithoScrollView.class, "setFadingEdgeLength", "setFadingEdgeLength(I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        View view = (View) obj;
        view.setFadingEdgeLength(AbstractC22360AkL.A06(obj2, view));
        return C0Es.A00;
    }
}
