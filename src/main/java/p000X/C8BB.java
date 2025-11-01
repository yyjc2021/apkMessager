package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.send.trigger.NavigationTrigger;

/* renamed from: X.8BB */
/* loaded from: classes5.dex */
public final class C8BB {
    public static final void A00(FbUserSession fbUserSession, NavigationTrigger navigationTrigger, long j, boolean z, boolean z2) {
        String strA0C;
        C24750yX.A0G(fbUserSession, 0);
        C62112rg c62112rgA00 = C1NF.A00((C1NF) AbstractC93754aD.A0K(), C1OD.A02, "rtc_call_intention");
        if (c62112rgA00.isSampled()) {
            String str = null;
            if (navigationTrigger != null) {
                strA0C = navigationTrigger.A0C();
                str = navigationTrigger.A07;
            } else {
                strA0C = null;
            }
            c62112rgA00.A5N("is_group", Boolean.valueOf(z));
            c62112rgA00.A5N("is_video", Boolean.valueOf(z2));
            c62112rgA00.A7f("target_thread_id", String.valueOf(j));
            c62112rgA00.A7f("client_tag", str);
            c62112rgA00.A7f("trigger", strA0C);
            c62112rgA00.Beo();
        }
    }
}
