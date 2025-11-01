package com.facebook.messenger.neue.availability;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.messaging.settings.surface.MessengerSettingActivity;
import com.facebook.quicklog.reliability.UserFlowLoggerImpl;
import p000X.AbstractC08940Hq;
import p000X.AbstractC22361AkM;
import p000X.AbstractC29061Hl;
import p000X.AbstractC93744aC;
import p000X.C0M4;
import p000X.C0RU;
import p000X.C182888j7;
import p000X.C182958jG;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C25708C6f;
import p000X.C26112CSg;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C31951Xi;

/* loaded from: classes6.dex */
public final class MessengerAvailabilityPreferenceActivity extends MessengerSettingActivity {
    public C0M4 A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public final C273418w A04 = C273518x.A00(83206);

    @Override // com.facebook.messaging.settings.surface.MessengerSettingActivity, com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        String str;
        super.A31(bundle);
        FbUserSession fbUserSessionA0B = AbstractC22361AkM.A0B(this);
        this.A03 = C273318u.A00(82416);
        this.A01 = C273318u.A00(68415);
        this.A02 = C273318u.A00(67896);
        this.A00 = AbstractC29061Hl.A02(fbUserSessionA0B, 82414);
        String stringExtra = getIntent().getStringExtra(UserFlowLoggerImpl.SOURCE_ANNOTATION);
        if (bundle == null) {
            C0M4 c0m4 = this.A03;
            if (c0m4 == null) {
                str = "messengerAvailabilityFunnelLogger";
            } else {
                c0m4.get();
                C0M4 c0m42 = this.A00;
                if (c0m42 == null) {
                    str = "activeStatusSettingFunnelLogger";
                } else {
                    C26112CSg c26112CSg = (C26112CSg) c0m42.get();
                    if (stringExtra == null) {
                        stringExtra = XplatRemoteAsset.UNKNOWN;
                    }
                    boolean zA07 = ((C31951Xi) C273418w.A0D(this.A04)).A07();
                    C0M4 c0m43 = this.A02;
                    if (c0m43 == null) {
                        str = "coPresenceUserPrefs";
                    } else {
                        boolean zA01 = ((C182958jG) c0m43.get()).A01(fbUserSessionA0B);
                        C0M4 c0m44 = this.A01;
                        if (c0m44 == null) {
                            str = "coPresencePreferences";
                        } else {
                            boolean zA00 = ((C182888j7) c0m44.get()).A00(fbUserSessionA0B);
                            c26112CSg.A00 = AbstractC93744aC.A0O(c26112CSg.A01).generateNewFlowId(91372485);
                            C18O.A1I(AbstractC93744aC.A0O(c26112CSg.A01), stringExtra, c26112CSg.A00, false);
                            AbstractC93744aC.A0O(c26112CSg.A01).markPointWithEditor(c26112CSg.A00, "enter_setting").addPointData("is_presence_enabled", zA07).addPointData("is_copresence_toggle_enabled", true).addPointData("copresence_user_pref", zA01).addPointData("is_copresence_allowed", zA00).markerEditingCompleted();
                        }
                    }
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
        A3F();
        A3G(new C25708C6f());
        setTitle(2132030734);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    public void finish() {
        String str;
        AbstractC08940Hq.A01(this);
        FbUserSession fbUserSessionA0B = AbstractC22361AkM.A0B(this);
        C0M4 c0m4 = this.A00;
        if (c0m4 == null) {
            str = "activeStatusSettingFunnelLogger";
        } else {
            C26112CSg c26112CSg = (C26112CSg) c0m4.get();
            boolean zA07 = ((C31951Xi) C273418w.A0D(this.A04)).A07();
            C0M4 c0m42 = this.A02;
            if (c0m42 == null) {
                str = "coPresenceUserPrefs";
            } else {
                boolean zA01 = ((C182958jG) c0m42.get()).A01(fbUserSessionA0B);
                C0M4 c0m43 = this.A01;
                if (c0m43 != null) {
                    AbstractC93744aC.A0O(c26112CSg.A01).markPointWithEditor(c26112CSg.A00, "leave_setting").addPointData("is_presence_enabled", zA07).addPointData("copresence_user_pref", zA01).addPointData("is_copresence_allowed", ((C182888j7) c0m43.get()).A00(fbUserSessionA0B)).markerEditingCompleted();
                    AbstractC93744aC.A0O(c26112CSg.A01).flowEndSuccess(c26112CSg.A00);
                    c26112CSg.A00 = 0L;
                    super.finish();
                    return;
                }
                str = "coPresencePreferences";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
