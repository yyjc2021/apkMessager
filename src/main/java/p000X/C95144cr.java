package p000X;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.activitycleaner.ActivityStackManager;
import com.facebook.common.activitycleaner.ActivityStackResetter;
import com.facebook.inject.FbInjector;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.lang.ref.WeakReference;
import java.util.Set;
import p000X.AbstractC272018e;
import p000X.AbstractC96434fP;
import p000X.C0M4;
import p000X.C18N;
import p000X.C18P;
import p000X.C1BN;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C28051Cd;
import p000X.C48c;

/* renamed from: X.4cr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C95144cr extends AbstractC23570vN {
    @Override // p000X.InterfaceC09380Kk
    public String getName() {
        return "ActivityStackResetterFixer";
    }

    @Override // p000X.InterfaceC09380Kk
    public void init() {
        final C19Z c19z = (C19Z) AbstractC93734aB.A0T(this);
        if (c19z == null || !c19z.A01()) {
            return;
        }
        C0M4 c0m4 = c19z.A00;
        if (c0m4.get() == null || !c19z.A01()) {
            return;
        }
        C18960nH.A0F("Fixie/ActivityStackResetterFixer", "Enable Activity Stack Resetter");
        Context context = ((C0K2) c19z).A01;
        C24750yX.A0K(context, "null cannot be cast to non-null type android.app.Application");
        Application application = (Application) context;
        final ActivityStackResetter activityStackResetter = (ActivityStackResetter) c0m4.get();
        if (activityStackResetter != null) {
            C24750yX.A0C(context);
            final FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC272018e.A07(context, 65552));
            application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.facebook.fixie.fixes.memory.activitystackresetter.ActivityStackResetterFixer$init$1
                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityCreated(Activity activity, Bundle bundle) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityDestroyed(Activity activity) {
                    ActivityStackResetter.A00(activityStackResetter);
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityPaused(Activity activity) {
                    C24750yX.A0G(activity, 0);
                    C1BN.A0G(AbstractC272018e.A08(FbInjector.A00(), null, 65552));
                    if (C18N.A1X(C1CO.A08(), 36316787463958139L)) {
                        ActivityStackResetter activityStackResetter2 = activityStackResetter;
                        WeakReference weakReference = new WeakReference(activity);
                        Set set = AbstractC96434fP.A00;
                        String name = ActivityStackResetter.class.getName();
                        Set set2 = AbstractC96434fP.A00;
                        if (set.contains(name)) {
                            return;
                        }
                        activityStackResetter2.A00 = weakReference;
                        set2.add(name);
                    }
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityPreCreated(Activity activity, Bundle bundle) {
                    if (bundle != null) {
                        ActivityStackResetter activityStackResetter2 = activityStackResetter;
                        C0M4 c0m42 = activityStackResetter2.A01;
                        c0m42.get();
                        C28051Cd c28051Cd = ActivityStackManager.A06;
                        AbstractC96434fP.A00.add(ActivityStackManager.class.getName());
                        if (bundle.getBoolean("instance_has_been_viewed", false)) {
                            ActivityStackManager activityStackManager = (ActivityStackManager) c0m42.get();
                            if (activityStackManager.A00 == 0) {
                                C0M4 c0m43 = activityStackManager.A03;
                                FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(c0m43);
                                C28051Cd c28051Cd2 = ActivityStackManager.A06;
                                activityStackManager.A00 = fbSharedPreferencesA0Q.AxM(c28051Cd2, 0L);
                                C48c c48cA0V = C18P.A0V(c0m43);
                                c48cA0V.CkB(c28051Cd2, 0L);
                                c48cA0V.commit();
                            }
                            long j = activityStackManager.A00;
                            activityStackManager.A00 = j;
                            if (j == 0 || (C18P.A0E(activityStackResetter2.A03) - j) / 60000 < 15) {
                                return;
                            }
                            bundle.remove("android:support:fragments");
                        }
                    }
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityResumed(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                    C24750yX.A0G(bundle, 1);
                    bundle.putBoolean("instance_has_been_viewed", true);
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityStarted(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityStopped(Activity activity) {
                }
            });
        }
    }
}
