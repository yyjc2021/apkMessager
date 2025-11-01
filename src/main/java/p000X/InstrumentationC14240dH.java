package p000X;

import android.app.Activity;
import android.app.Application;
import android.app.Instrumentation;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import com.facebook.base.app.RedirectHackActivity;
import com.facebook.messenger.app.MessengerApplication;

/* renamed from: X.0dH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class InstrumentationC14240dH extends Instrumentation {
    public Instrumentation A00;
    public InterfaceC14130d3 A01;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.app.Instrumentation
    public void callActivityOnCreate(Activity activity, Bundle bundle) {
        C24750yX.A0G(activity, 0);
        if (activity instanceof RedirectHackActivity) {
            ((RedirectHackActivity) activity).A01 = bundle;
            super.callActivityOnCreate(activity, null);
            return;
        }
        if (bundle != null && bundle.getBoolean("com.facebook.bundleHack")) {
            bundle = null;
        }
        if (C07A.A0Y.A01().A0E > 0 && (activity instanceof C0KW)) {
            ((C0KW) activity).BrR();
        }
        super.callActivityOnCreate(activity, bundle);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnDestroy(Activity activity) {
        C24750yX.A0G(activity, 0);
        super.callActivityOnDestroy(activity);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnPostCreate(Activity activity, Bundle bundle) {
        C24750yX.A0G(activity, 0);
        if ((activity instanceof RedirectHackActivity) || (bundle != null && bundle.getBoolean("com.facebook.bundleHack"))) {
            bundle = null;
        }
        super.callActivityOnPostCreate(activity, bundle);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnSaveInstanceState(Activity activity, Bundle bundle) {
        boolean zA0Q = C24750yX.A0Q(0, activity, bundle);
        if (!(activity instanceof RedirectHackActivity)) {
            super.callActivityOnSaveInstanceState(activity, bundle);
            bundle.remove("com.facebook.bundleHack");
            return;
        }
        Bundle bundle2 = ((RedirectHackActivity) activity).A01;
        if (bundle2 == null) {
            bundle.putBoolean("com.facebook.bundleHack", zA0Q);
            return;
        }
        Parcel parcelObtain = Parcel.obtain();
        C24750yX.A0C(parcelObtain);
        try {
            parcelObtain.setDataPosition(0);
            bundle2.writeToParcel(parcelObtain, 0);
            parcelObtain.setDataPosition(0);
            bundle.readFromParcel(parcelObtain);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // android.app.Instrumentation
    public void onCreate(Bundle bundle) {
        Instrumentation instrumentation = this.A00;
        if (instrumentation != null) {
            instrumentation.onCreate(bundle);
        }
    }

    @Override // android.app.Instrumentation
    public void callActivityOnRestoreInstanceState(Activity activity, Bundle bundle) {
        boolean zA0V = C24750yX.A0V(activity, bundle);
        if ((activity instanceof RedirectHackActivity) || bundle.getBoolean("com.facebook.bundleHack") == zA0V) {
            return;
        }
        super.callActivityOnRestoreInstanceState(activity, bundle);
    }

    @Override // android.app.Instrumentation
    public Activity newActivity(ClassLoader classLoader, String str, Intent intent) throws IllegalAccessException, InstantiationException, ClassNotFoundException {
        C24750yX.A0I(classLoader, str);
        if (intent == null) {
            throw AnonymousClass001.A0O();
        }
        MessengerApplication messengerApplication = (MessengerApplication) this.A01;
        if (messengerApplication.A02 == null) {
            messengerApplication.A02 = str;
        }
        if (messengerApplication.A00 == null) {
            messengerApplication.A00 = intent;
        }
        C07B c07b = C07A.A0Y;
        C07A c07aA01 = c07b.A01();
        if (!c07aA01.A0S || C07A.A0a || c07aA01.A0R || AnonymousClass001.A1W("com.facebook.showSplashScreen", intent)) {
            Activity activityNewActivity = super.newActivity(classLoader, str, intent);
            C24750yX.A0C(activityNewActivity);
            return activityNewActivity;
        }
        c07b.A01();
        AbstractC07660Bt.A02 = str;
        return new RedirectHackActivity();
    }

    @Override // android.app.Instrumentation
    public Activity newActivity(Class cls, Context context, IBinder iBinder, Application application, Intent intent, ActivityInfo activityInfo, CharSequence charSequence, Activity activity, String str, Object obj) {
        throw AnonymousClass001.A0J("should be unused by framework");
    }
}
