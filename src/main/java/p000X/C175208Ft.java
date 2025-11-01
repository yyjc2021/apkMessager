package p000X;

import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.rtc.incall.activity.InCallActivity;
import java.util.Collections;
import java.util.List;

/* renamed from: X.8Ft, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C175208Ft {
    public final /* synthetic */ InCallActivity A00;

    public C175208Ft(InCallActivity inCallActivity) {
        this.A00 = inCallActivity;
    }

    public final void A00(String str) {
        InCallActivity inCallActivity = this.A00;
        B6B b6b = inCallActivity.A07;
        Object value = b6b != null ? ((C8G2) b6b).A11.getValue() : null;
        if (str == null || C24750yX.areEqual(value, str)) {
            return;
        }
        C8MG c8mg = (C8MG) AbstractC272018e.A05(66461);
        FbUserSession fbUserSession = inCallActivity.A01;
        if (fbUserSession == null) {
            inCallActivity.BMU();
        }
        C8ML c8ml = new C8ML(inCallActivity, c8mg, C8MK.A03, str);
        c8ml.A03 = "active_local_call_id_change";
        if (fbUserSession == null) {
            inCallActivity.BMU();
        }
        Intent intentA00 = c8ml.A00();
        C78343kV.A03.A05("InCallActivity", AbstractC10760Rg.A0Z("Active localCallId changed. Firing new Intent for ", str), new Object[0]);
        List listSingletonList = Collections.singletonList("active_local_call_id_change");
        C24750yX.A0C(listSingletonList);
        if (value == null) {
            value = "";
        }
        AbstractC78323kT.A01("local_call_id_ui_binding", str, null, listSingletonList, C03S.A01(new C03R("previous_ui_local_call_id", value)), true);
        ((C06I) C272118f.A01(3)).A06().A0B(inCallActivity, intentA00);
    }
}
