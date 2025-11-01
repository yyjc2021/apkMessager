package p000X;

import android.view.View;
import com.facebook.litho.widget.LithoScrollView;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Dmv, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final /* synthetic */ class C29086Dmv extends C0L1 implements Function2 {
    public static final C29086Dmv A00 = new C29086Dmv();

    public C29086Dmv() {
        super(2, LithoScrollView.class, "setVerticalFadingEdgeEnabled", "setVerticalFadingEdgeEnabled(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        View view = (View) obj;
        view.setVerticalFadingEdgeEnabled(AbstractC22360AkL.A1a(obj2, view));
        return C0Es.A00;
    }
}
