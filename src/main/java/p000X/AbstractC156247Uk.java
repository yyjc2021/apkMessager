package p000X;

import android.view.View;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.Deprecated;
import redex.C$StoreFenceHelper;

/* renamed from: X.7Uk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC156247Uk {
    @Deprecated(message = "This method is deprecated because clickListener should not be used for radio buttons inside MDS List Item Components. Instead the click listener for the MDS List Item itself should be used.")
    public static final C5BP A00(View.OnClickListener onClickListener, MigColorScheme migColorScheme, String str, boolean z) {
        C24750yX.A0G(migColorScheme, 1);
        C5BP c5bp = new C5BP(z);
        c5bp.A03 = z;
        c5bp.A01 = migColorScheme;
        c5bp.A02 = str;
        c5bp.A00 = onClickListener;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c5bp;
    }
}
