package p000X;

import android.app.Activity;
import android.content.Context;
import android.view.Window;
import com.facebook.p116ui.legacynavbar.LegacyNavigationBar;

/* loaded from: classes8.dex */
public final class KTA implements Runnable {
    public static final String __redex_internal_original_name = "LegacyNavigationBar$2";
    public final /* synthetic */ LegacyNavigationBar A00;

    public KTA(LegacyNavigationBar legacyNavigationBar) {
        this.A00 = legacyNavigationBar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Window window;
        LegacyNavigationBar legacyNavigationBar = this.A00;
        if (legacyNavigationBar.A0J()) {
            Context contextA0B = AbstractC93734aB.A0B(legacyNavigationBar);
            if (!(contextA0B instanceof Activity) || (window = ((Activity) contextA0B).getWindow()) == null) {
                return;
            }
            window.clearFlags(67108864);
            C43411vV.A03(window, JCU.A00(contextA0B, C41611rx.A00));
            C43411vV.A02(window, AbstractC22353AkE.A03(contextA0B, EnumC41571rt.A0x));
        }
    }
}
