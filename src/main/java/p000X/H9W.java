package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.analytics.search.universal.qpllatency.QPLSearchLatencyLoggingJni;
import com.facebook.messaging.analytics.search.universal.qplnullstatelatency.QPLSearchNullStateLatencyLoggingJni;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* loaded from: classes7.dex */
public final class H9W implements Runnable {
    public static final String __redex_internal_original_name = "UnifiedLoggingDwellEndTrigger$1";
    public final /* synthetic */ EFF A00;

    public H9W(EFF eff) {
        this.A00 = eff;
    }

    @Override // java.lang.Runnable
    public void run() {
        EFF eff = this.A00;
        FbUserSession fbUserSession = eff.A01;
        if (fbUserSession != null) {
            ((C100454mZ) C1C7.A04(fbUserSession, 98459)).A00("UnifiedLoggingDwellEndTrigger", "Timeout runnable running", C18N.A1Z());
        }
        C5TY c5ty = eff.A02;
        if (c5ty == null || C5TV.A01(c5ty.A00).A0K == null) {
            return;
        }
        C5TY c5ty2 = eff.A02;
        C4SM c4sm = (eff.A06 || eff.A05) ? C4SM.DWELL : C4SM.ABANDON;
        ImmutableList immutableList = eff.A03;
        List list = eff.A04;
        C5TV c5tv = c5ty2.A00;
        C3IL c3il = (C3IL) c5tv.A0C.get();
        String strValueOf = String.valueOf(c5tv.A0G.A02);
        C24750yX.A0G(strValueOf, 0);
        c3il.A00 = strValueOf;
        C5UK c5ukA01 = C5TV.A01(c5tv);
        FbUserSession fbUserSession2 = c5tv.A09;
        if (c5ukA01.A04 == null) {
            c5ukA01.A04 = fbUserSession2;
        }
        C5UK.A08(c4sm, c5ukA01, c5ukA01.A08, immutableList, list);
        QPLSearchLatencyLoggingJni qPLSearchLatencyLoggingJni = c5tv.A01;
        if (qPLSearchLatencyLoggingJni != null && c4sm == C4SM.ABANDON) {
            qPLSearchLatencyLoggingJni.endCurrentFlow("abandon");
        }
        QPLSearchNullStateLatencyLoggingJni qPLSearchNullStateLatencyLoggingJni = c5tv.A02;
        if (qPLSearchNullStateLatencyLoggingJni == null || c4sm != C4SM.ABANDON) {
            return;
        }
        qPLSearchNullStateLatencyLoggingJni.endCurrentFlow("abandon");
    }
}
