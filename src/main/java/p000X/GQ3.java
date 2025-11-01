package p000X;

import android.view.ContextThemeWrapper;
import android.view.View;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$style.C01942;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GQ3 {
    public static final C33331bj A00;

    static {
        C33291be c33291be = new C33291be();
        c33291be.A01 = Integer.valueOf(C01942._name_removed__res_0x7f1f0244);
        c33291be.A00 = Integer.valueOf(C01942._name_removed__res_0x7f1f0243);
        A00 = c33291be.A00();
    }

    public static final EOX A00(View view, MigColorScheme migColorScheme, int i) {
        C24750yX.A0G(migColorScheme, 1);
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(view.getContext(), AnonymousClass001.A01(migColorScheme.CsK(A00)));
        EOX eox = new EOX(contextThemeWrapper, view, i);
        eox.A00 = contextThemeWrapper;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return eox;
    }

    @NeverInline
    public final EOX A01(View view, MigColorScheme migColorScheme) {
        C24750yX.A0I(view, migColorScheme);
        EOX eoxA00 = A00(view, migColorScheme, 5);
        C24750yX.A0K(eoxA00, "null cannot be cast to non-null type androidx.appcompat.widget.PopupMenu");
        return eoxA00;
    }
}
