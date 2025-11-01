package p000X;

import android.graphics.Typeface;
import android.view.View;
import android.widget.TextView;
import com.facebook.p116ui.legacynavbar.LegacyNavigationBar;

/* renamed from: X.Mfr, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47304Mfr {
    public static void A00(View.OnClickListener onClickListener, View view) {
        if (view instanceof LegacyNavigationBar) {
            LegacyNavigationBar legacyNavigationBar = (LegacyNavigationBar) view;
            legacyNavigationBar.D5Y(2132022471);
            legacyNavigationBar.A0G();
            Typeface typeface = Typeface.DEFAULT_BOLD;
            TextView textView = legacyNavigationBar.A0G;
            textView.setTypeface(typeface);
            legacyNavigationBar.A0G();
            textView.setTypeface(typeface);
            AbstractC44814L6t.A0z(view.getContext(), textView);
            legacyNavigationBar.CwY(onClickListener);
        }
    }
}
