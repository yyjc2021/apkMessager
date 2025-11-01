package p000X;

import android.view.View;
import com.facebook.litho.widget.LithoScrollView;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Dmu, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final /* synthetic */ class C29085Dmu extends C0L1 implements Function2 {
    public static final C29085Dmu A00 = new C29085Dmu();

    public C29085Dmu() {
        super(2, LithoScrollView.class, "setNestedScrollingEnabled", "setNestedScrollingEnabled(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        View view = (View) obj;
        view.setNestedScrollingEnabled(AbstractC22360AkL.A1a(obj2, view));
        return C0Es.A00;
    }
}
