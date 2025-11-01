package p000X;

import android.app.Activity;
import android.content.res.Resources;
import android.view.View;
import android.view.Window;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes9.dex */
public final class OBP implements Runnable {
    public static final String __redex_internal_original_name = "FrictionlessLoginToastHelper$maybeShowFrictionlessLoginSnackBar$runnable$1";
    public final /* synthetic */ C273418w A00;
    public final /* synthetic */ C47184Mds A01;

    public OBP(C273418w c273418w, C47184Mds c47184Mds) {
        this.A01 = c47184Mds;
        this.A00 = c273418w;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View rootView;
        Activity activityA0D = ((C1GO) C273418w.A0D(this.A00)).A0D();
        if (activityA0D != null) {
            C47184Mds c47184Mds = this.A01;
            C271818c c271818cA00 = C271818c.A00(65574);
            C271918d c271918dA0J = AbstractC22352AkD.A0J(activityA0D, 67082);
            MigColorScheme migColorSchemeA0Y = AbstractC93754aD.A0Y(activityA0D);
            Window window = activityA0D.getWindow();
            if (window == null || (rootView = window.getDecorView().getRootView()) == null) {
                return;
            }
            ((C93834aM) c271918dA0J.get()).A01(new ViewOnClickListenerC48816NbT(activityA0D, c47184Mds, 19), rootView, migColorSchemeA0Y, null, AbstractC93744aC.A0k((Resources) c271818cA00.get(), 2132033217), ((Resources) c271818cA00.get()).getString(2132033216), -1);
        }
    }
}
