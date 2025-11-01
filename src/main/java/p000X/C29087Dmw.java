package p000X;

import android.view.View;
import com.facebook.litho.widget.LithoScrollView;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Dmw, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final /* synthetic */ class C29087Dmw extends C0L1 implements Function2 {
    public static final C29087Dmw A00 = new C29087Dmw();

    public C29087Dmw() {
        super(2, LithoScrollView.class, "setScrollbarFadingEnabled", "setScrollbarFadingEnabled(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        View view = (View) obj;
        view.setScrollbarFadingEnabled(AbstractC22360AkL.A1a(obj2, view));
        return C0Es.A00;
    }
}
