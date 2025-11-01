package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.familycenter.dailytimelimit.blockingscreen.DailyTimeLimitBlockingScreenActivity;
import com.facebook.messaging.settings.surface.MessengerSettingActivity;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.io.Serializable;
import java.util.Calendar;

/* renamed from: X.259 */
/* loaded from: classes2.dex */
public final class AnonymousClass259 implements C4C7 {
    public final FbSharedPreferences A00 = (FbSharedPreferences) C272118f.A01(65663);

    @Override // p000X.C4C7
    public Integer Abn() {
        return C0RG.A03;
    }

    @Override // p000X.C4C7
    public Intent Au5(Activity activity, FbUserSession fbUserSession) {
        return C18N.A0E(activity, DailyTimeLimitBlockingScreenActivity.class);
    }

    @Override // p000X.C4C7
    public boolean BVg(Context context, FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        C25A c25a = (C25A) C1C7.A01(null, null, fbUserSession, 67934);
        C271918d c271918d = new C271918d(147788);
        FbSharedPreferences fbSharedPreferences = this.A00;
        if (fbSharedPreferences.AxM(c25a.A02(), 0L) == 0) {
            return false;
        }
        if (C18N.A05(fbSharedPreferences, C28061Ce.A01.A03(C4L3.A01, ((FbUserSessionImpl) fbUserSession).A02)) != Calendar.getInstance().get(7)) {
            return false;
        }
        c271918d.get();
        return C18N.A1X(C1CO.A08(), 36323229912027156L);
    }

    @Override // p000X.C4C7
    public boolean D7m() {
        return true;
    }

    @Override // p000X.C4C7
    public boolean D80(Activity activity, FbUserSession fbUserSession) {
        Intent intent;
        Intent intent2;
        Uri data;
        Class<?> cls;
        if (!(activity instanceof InterfaceC33671cR) && ((activity == null || !InterfaceC75383cx.class.isAssignableFrom(activity.getClass())) && !(activity instanceof MessengerSettingActivity))) {
            if (!AbstractC12100Xa.A15(C3FB.A00, (activity == null || (cls = activity.getClass()) == null) ? null : cls.getSimpleName())) {
                if (C24750yX.areEqual((activity == null || (intent2 = activity.getIntent()) == null || (data = intent2.getData()) == null) ? null : data.toString(), AbstractC93724aA.A00(38))) {
                    Intent intent3 = activity.getIntent();
                    if (intent3 != null) {
                        intent3.setData(null);
                        return false;
                    }
                } else {
                    Serializable serializableExtra = (activity == null || (intent = activity.getIntent()) == null) ? null : intent.getSerializableExtra("extra_thread_view_source");
                    if ((serializableExtra instanceof EnumC28021Bz ? serializableExtra : null) != EnumC28021Bz.A12) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
