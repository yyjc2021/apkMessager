package p000X;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.activitycleaner.ActivityStackManager;
import java.util.Map;
import p000X.AbstractC93764aE;
import p000X.C05A;
import p000X.C45152LTs;
import p000X.C48048Msi;
import p000X.LEM;
import p000X.LEO;

/* loaded from: classes9.dex */
public final class N6E {
    public static void A00(Context context, FbUserSession fbUserSession, Map map) {
        if (TextUtils.isEmpty((CharSequence) map.get("survey_id"))) {
            return;
        }
        final C48048Msi c48048Msi = new C48048Msi(fbUserSession, (LEM) C272118f.A01(131715), new LEO("com.bloks.www.novi.care.start_survey_action", map, false));
        try {
            final Class<?> clsLoadClass = context.getClassLoader().loadClass(AbstractC76793hO.A00(61));
            if (clsLoadClass != null) {
                Activity activityA00 = ((ActivityStackManager) C272118f.A01(16698)).A00();
                AbstractC22354AkF.A10(context, C18N.A0E(context, clsLoadClass).addFlags(67239936), AbstractC44812L6r.A0p());
                if (activityA00 == null || !clsLoadClass.isInstance(activityA00)) {
                    final Application application = (Application) context.getApplicationContext();
                    application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.facebook.payments.p2p.messenger.care.actions.CareActionUtils$2
                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public void onActivityCreated(Activity activity, Bundle bundle) {
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public void onActivityDestroyed(Activity activity) {
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public void onActivityPaused(Activity activity) {
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public void onActivityResumed(Activity activity) {
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public void onActivityStarted(Activity activity) {
                            if (clsLoadClass.isInstance(activity)) {
                                application.unregisterActivityLifecycleCallbacks(this);
                                C48048Msi c48048Msi2 = c48048Msi;
                                LEM lem = c48048Msi2.A01;
                                FbUserSession fbUserSession2 = c48048Msi2.A00;
                                LEO leo = c48048Msi2.A02;
                                C45152LTs c45152LTs = new C45152LTs(1);
                                AbstractC93764aE.A13(fbUserSession2, activity, leo);
                                LEM.A00(activity, fbUserSession2, c45152LTs, lem, leo, C05A.A0E());
                            }
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public void onActivityStopped(Activity activity) {
                        }
                    });
                    return;
                }
                LEM lem = c48048Msi.A01;
                FbUserSession fbUserSession2 = c48048Msi.A00;
                LEO leo = c48048Msi.A02;
                C45152LTs c45152LTs = new C45152LTs(1);
                AbstractC93764aE.A13(fbUserSession2, activityA00, leo);
                LEM.A00(activityA00, fbUserSession2, c45152LTs, lem, leo, C05A.A0E());
            }
        } catch (ClassNotFoundException e) {
            C18960nH.A05(N6E.class, "Can't find the the activity class for CAST", e);
        }
    }
}
