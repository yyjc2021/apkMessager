package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.familycenter.scheduledbreaks.blockingscreen.ScheduledBreaksBlockingScreenActivity;
import com.facebook.messaging.settings.surface.MessengerSettingActivity;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.io.Serializable;

/* renamed from: X.25B */
/* loaded from: classes2.dex */
public final class C25B implements C4C7 {
    public final C273418w A00 = C273518x.A00(65663);

    @Override // p000X.C4C7
    public Integer Abn() {
        return C0RG.A1O;
    }

    @Override // p000X.C4C7
    public Intent Au5(Activity activity, FbUserSession fbUserSession) {
        return C18N.A0E(activity, ScheduledBreaksBlockingScreenActivity.class).setFlags(603979776);
    }

    @Override // p000X.C4C7
    public boolean BVg(Context context, FbUserSession fbUserSession) {
        Class<?> cls;
        Class<?> cls2;
        Class<?> cls3;
        C24750yX.A0G(fbUserSession, 1);
        String simpleName = null;
        if (C24750yX.areEqual((context == null || (cls3 = context.getClass()) == null) ? null : cls3.getSimpleName(), "MessengerMePreferenceActivity") || (context instanceof InterfaceC33671cR)) {
            return false;
        }
        if (C24750yX.areEqual((context == null || (cls2 = context.getClass()) == null) ? null : cls2.getSimpleName(), "MobileConfigPreferenceActivity")) {
            return false;
        }
        if (context != null && (cls = context.getClass()) != null) {
            simpleName = cls.getSimpleName();
        }
        if (C24750yX.areEqual(simpleName, "SecureIntentHandlerActivity")) {
            return false;
        }
        return ((C25C) C1C7.A01(null, null, fbUserSession, 67935)).A06();
    }

    @Override // p000X.C4C7
    public boolean D7m() {
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0075, code lost:
    
        if (r4.equals("MobileConfigPreferenceActivity") == false) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x007e, code lost:
    
        if (r4.equals("MessengerMePreferenceActivity") == false) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0087, code lost:
    
        if (r4.equals("BlockPeopleActivityV2") == false) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0090, code lost:
    
        if (r4.equals("SecureSameTaskIntentHandlerActivity") == false) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0099, code lost:
    
        if (r4.equals("MessengerInternalPreferenceActivity") == false) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x00a2, code lost:
    
        if (r4.equals("BlockPeoplePickerActivityV2") == false) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x00ab, code lost:
    
        if (r4.equals("PaymentsPreferenceActivity") == false) goto L94;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x006e A[ADDED_TO_REGION, REMOVE, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0069  */
    @Override // p000X.C4C7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean D80(Activity activity, FbUserSession fbUserSession) {
        Serializable serializableExtra;
        String simpleName;
        Class<?> cls;
        if (!(activity instanceof InterfaceC33671cR) && ((activity == null || !InterfaceC75383cx.class.isAssignableFrom(activity.getClass())) && !(activity instanceof MessengerSettingActivity))) {
            if (C24750yX.areEqual((activity == null || (cls = activity.getClass()) == null) ? null : cls.getSimpleName(), "MainActivity")) {
                C0M4 c0m4 = this.A00.A00;
                FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m4);
                C28051Cd c28051Cd = C27763D2y.A02;
                if (fbSharedPreferencesA0R.Ac7(c28051Cd, false)) {
                    C18P.A14(c0m4, c28051Cd, false);
                    return false;
                }
            }
            if (activity == null) {
                serializableExtra = null;
                if ((serializableExtra instanceof EnumC28021Bz ? serializableExtra : null) == EnumC28021Bz.A12) {
                    return true;
                }
            } else {
                Class<?> cls2 = activity.getClass();
                if (cls2 != null && (simpleName = cls2.getSimpleName()) != null) {
                    switch (simpleName.hashCode()) {
                        case -2050246962:
                            break;
                        case -1496762650:
                            if (simpleName.equals("SecureIntentHandlerActivity")) {
                            }
                            break;
                        case -537611179:
                            break;
                        case 129858663:
                            break;
                        case 294808475:
                            break;
                        case 729748474:
                            break;
                        case 759020181:
                            break;
                        case 1197662007:
                            break;
                    }
                }
                Intent intent = activity.getIntent();
                if (intent != null) {
                    serializableExtra = intent.getSerializableExtra("extra_thread_view_source");
                }
                if ((serializableExtra instanceof EnumC28021Bz ? serializableExtra : null) == EnumC28021Bz.A12) {
                }
            }
        }
        return false;
    }
}
