package p000X;

import android.content.Context;
import android.view.ContextThemeWrapper;
import androidx.core.widget.NestedScrollView;
import com.facebook.litho.widget.LithoScrollView;
import com.facebook.orca.R$style.C01942;
import redex.C$StoreFenceHelper;

/* renamed from: X.DUt, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28325DUt implements InterfaceC90334Jk {
    public static final C28325DUt A00 = new C28325DUt();

    @Override // p000X.InterfaceC90334Jk
    public /* bridge */ /* synthetic */ Object A8C(Context context) {
        C24750yX.A0G(context, 0);
        float f = NestedScrollView.A0T;
        C65182xJ c65182xJ = new C65182xJ(context, null);
        LithoScrollView lithoScrollView = new LithoScrollView(new ContextThemeWrapper(context, C01942._name_removed__res_0x7f1f01fe), null, 0);
        lithoScrollView.A01 = c65182xJ;
        lithoScrollView.addView(c65182xJ);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return lithoScrollView;
    }
}
