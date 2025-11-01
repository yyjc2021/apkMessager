package p000X;

import android.view.View;
import com.facebook.litho.widget.LithoScrollView;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Dmt, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final /* synthetic */ class C29084Dmt extends C0L1 implements Function2 {
    public static final C29084Dmt A00 = new C29084Dmt();

    public C29084Dmt() {
        super(2, LithoScrollView.class, "setOverScrollMode", "setOverScrollMode(I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        View view = (View) obj;
        view.setOverScrollMode(AbstractC22360AkL.A06(obj2, view));
        return C0Es.A00;
    }
}
