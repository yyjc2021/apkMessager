package p000X;

import android.view.Window;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes6.dex */
public abstract class D26 {
    public static final C33331bj A00;

    static {
        C33291be c33291beA0Z = AbstractC22352AkD.A0Z();
        AbstractC22353AkE.A1O(c33291beA0Z, 16);
        A00 = AbstractC22359AkK.A0S(c33291beA0Z, 0);
    }

    public static final void A00(Window window, MigColorScheme migColorScheme) {
        AbstractC43371vR.A00(window, AbstractC22359AkK.A02(A00, migColorScheme));
        window.setNavigationBarColor(migColorScheme.AlQ(AbstractC26655ChP.A00));
    }
}
