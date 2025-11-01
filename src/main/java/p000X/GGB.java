package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes7.dex */
public final class GGB {
    public static final void A00(Context context, View view, MigColorScheme migColorScheme) {
        AbstractC93764aE.A13(view, context, migColorScheme);
        C93834aM c93834aMA0g = AbstractC22359AkK.A0g(context);
        CharSequence text = context.getText(2132022853);
        C24750yX.A0C(text);
        c93834aMA0g.A04(view, migColorScheme, text);
        view.announceForAccessibility(context.getText(2132022853));
    }
}
