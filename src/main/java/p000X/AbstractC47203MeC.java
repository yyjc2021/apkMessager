package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.voltron.p117ui.impl.AppModuleDownloadActivity2;
import kotlin.Deprecated;

/* renamed from: X.MeC */
/* loaded from: classes9.dex */
public abstract class AbstractC47203MeC {
    @Deprecated(message = "")
    public static final Intent A00(Context context, String str) {
        C24750yX.A0G(context, 0);
        Intent className = AbstractC76803hP.A03().setClassName(context, str);
        C24750yX.A0C(className);
        Intent intentPutExtra = C18N.A0E(context, AppModuleDownloadActivity2.class).putExtra(AbstractC76793hO.A00(136), new String[]{"internalprefs"}).putExtra(AbstractC93724aA.A00(197), className);
        C24750yX.A0C(intentPutExtra);
        return intentPutExtra;
    }
}
