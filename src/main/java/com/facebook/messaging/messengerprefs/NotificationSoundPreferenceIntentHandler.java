package com.facebook.messaging.messengerprefs;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import com.facebook.common.callercontext.CallerContextable;
import java.util.List;
import p000X.AbstractC103204s7;
import p000X.AbstractC22357AkI;
import p000X.C18N;
import p000X.C200989gB;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C28051Cd;
import p000X.C8o0;
import p000X.ECI;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class NotificationSoundPreferenceIntentHandler implements CallerContextable {
    public final C273418w A00 = C273318u.A00(66518);

    public Intent A00(Context context, Intent intent) {
        if (intent.getData() != null) {
            Uri data = intent.getData();
            C24750yX.A0F(data);
            List<String> pathSegments = data.getPathSegments();
            if (!pathSegments.isEmpty() && C24750yX.areEqual(pathSegments.get(0), "ringtone")) {
                Resources resourcesA0F = C18N.A0F(context);
                C8o0 c8o0 = (C8o0) C273418w.A0D(this.A00);
                C24750yX.A0G(c8o0, 2);
                C200989gB c200989gB = new C200989gB();
                c200989gB.A00 = resourcesA0F;
                c200989gB.A01 = c8o0;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C28051Cd c28051Cd = AbstractC103204s7.A0F;
                String strA00 = c200989gB.A00();
                boolean zA1a = AbstractC22357AkI.A1a(c28051Cd);
                Intent intentA0A = ECI.A0A(context, null, RingtonePreferenceActivity.class);
                intentA0A.putExtra("ringtone_preference_type_extra", zA1a ? 1 : 0);
                intentA0A.putExtra("ringtone_prefkey_extra", c28051Cd.toString());
                intentA0A.putExtra("ringtone_setting_title_extra", (String) null);
                intentA0A.putExtra("messenger_tone_uri", strA00);
                return intentA0A;
            }
        }
        return C18N.A0E(context, OrcaNotificationPreferenceActivity.class);
    }
}
