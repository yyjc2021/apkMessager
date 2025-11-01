package p000X;

import android.content.Context;
import android.view.ContextThemeWrapper;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.Deprecated;

@Deprecated(message = "Use [MigBottomSheetMenuFragment] instead")
/* renamed from: X.GLy */
/* loaded from: classes7.dex */
public final class C34395GLy {
    public static final DialogC37892Hzi A00(Context context, FFv fFv) {
        C24750yX.A0G(context, 0);
        DialogC37892Hzi dialogC37892Hzi = new DialogC37892Hzi(context, AbstractC93754aD.A0Y(context).AcM());
        DialogC37892Hzi.A00(context, dialogC37892Hzi, fFv);
        return dialogC37892Hzi;
    }

    public static final FFv A01(Context context) {
        C24750yX.A0G(context, 0);
        MigColorScheme migColorSchemeA0Y = AbstractC93754aD.A0Y(context);
        C24750yX.A0G(migColorSchemeA0Y, 2);
        return new FFv(new ContextThemeWrapper(context, migColorSchemeA0Y.Ajy()));
    }
}
