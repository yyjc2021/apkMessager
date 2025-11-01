package p000X;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;

/* renamed from: X.9z9 */
/* loaded from: classes5.dex */
public abstract class AbstractC210069z9 {
    public static final Drawable A00(MigColorScheme migColorScheme) {
        C24750yX.A0G(migColorScheme, 0);
        return AbstractC50172Iv.A03(0.0f, AbstractC53852aZ.A00(migColorScheme, migColorScheme.Ab7()), migColorScheme.BCk());
    }

    public static final void A01(View view, C84583wT c84583wT, MigColorScheme migColorScheme, ThreadThemeInfo threadThemeInfo) {
        int iAb7;
        C24750yX.A0G(c84583wT, 1);
        if (threadThemeInfo == null || (iAb7 = threadThemeInfo.A0O) == 0) {
            iAb7 = migColorScheme.Ab7();
        }
        view.setBackground(AbstractC50172Iv.A03(0.0f, iAb7, migColorScheme.BCk()));
        view.setElevation(view.getResources().getDimensionPixelSize(2132344832));
        view.setOutlineProvider(C2OD.A00());
    }
}
