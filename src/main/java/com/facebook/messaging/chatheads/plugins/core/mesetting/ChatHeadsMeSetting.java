package com.facebook.messaging.chatheads.plugins.core.mesetting;

import org.json.JSONException;
import org.json.JSONObject;
import p000X.AnonymousClass001;
import p000X.C272118f;
import p000X.ECI;
import p000X.TTn;

/* loaded from: classes7.dex */
public abstract class ChatHeadsMeSetting {
    public static final void A00(boolean z, boolean z2, boolean z3) throws JSONException {
        C272118f.A01(131976);
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        ECI.A1U("ch_current_enabled_value", jSONObjectA15, z);
        ECI.A1U("ch_new_enabled_value", jSONObjectA15, z2);
        ECI.A1U("overlay_permission_granted", jSONObjectA15, z3);
        TTn.A02("settings_toggle", "user_interaction", jSONObjectA15);
    }
}
