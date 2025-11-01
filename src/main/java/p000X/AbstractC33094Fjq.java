package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.graph.plugins.usercontrols.hidecontact.privacycontrols.HideContactPrivacyControlSettingsRow;
import redex.C$StoreFenceHelper;

/* renamed from: X.Fjq, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33094Fjq {
    public static HideContactPrivacyControlSettingsRow A00(Context context, LifecycleOwner lifecycleOwner, FbUserSession fbUserSession) {
        C18Q.A0W(context, lifecycleOwner, fbUserSession);
        HideContactPrivacyControlSettingsRow hideContactPrivacyControlSettingsRow = new HideContactPrivacyControlSettingsRow();
        hideContactPrivacyControlSettingsRow.A00 = context;
        hideContactPrivacyControlSettingsRow.A01 = lifecycleOwner;
        hideContactPrivacyControlSettingsRow.A02 = fbUserSession;
        hideContactPrivacyControlSettingsRow.A03 = C273318u.A00(99787);
        hideContactPrivacyControlSettingsRow.A04 = C27791Ba.A00(context, 83309);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return hideContactPrivacyControlSettingsRow;
    }
}
