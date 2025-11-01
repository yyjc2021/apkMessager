package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.util.TriState;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.quicklog.EventBuilder;

/* renamed from: X.23p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final /* synthetic */ class RunnableC466823p implements Runnable {
    public static final String __redex_internal_original_name = "RageShakeDetector$$ExternalSyntheticLambda4";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C466523m A01;

    public /* synthetic */ RunnableC466823p(FbUserSession fbUserSession, C466523m c466523m) {
        this.A01 = c466523m;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C466523m c466523m = this.A01;
        if (!((FbUserSessionImpl) ((C19p) c466523m.A0B.get()).A02()).A04) {
            C0M4 c0m4 = c466523m.A0A;
            FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c0m4.get();
            C28051Cd c28051Cd = AbstractC99374ka.A0C;
            long jAxM = fbSharedPreferences.AxM(c28051Cd, 0L);
            if (jAxM == 0 || ((InterfaceC17960lN) c466523m.A09.get()).now() - jAxM >= 86400000) {
                TriState triStateAcA = C18N.A0Q(c0m4).AcA(AbstractC99374ka.A09);
                FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(c0m4);
                C28051Cd c28051Cd2 = AbstractC99374ka.A0A;
                TriState triStateAcA2 = fbSharedPreferencesA0Q.AcA(c28051Cd2);
                C0M4 c0m42 = c466523m.A0D;
                EventBuilder eventBuilderMarkEventBuilder = C18N.A0V(c0m42).markEventBuilder(30550534, "");
                int iOrdinal = triStateAcA.ordinal();
                String str = iOrdinal != 1 ? iOrdinal != 0 ? "default" : "override_enabled" : "override_disabled";
                eventBuilderMarkEventBuilder.annotate("status", str).annotate("isRageShakeAvailable", C18P.A1Q(100717)).report();
                C48c c48cA0V = C18P.A0V(c0m4);
                c48cA0V.CkB(c28051Cd, C18P.A0D(c466523m.A09));
                c48cA0V.commit();
                if (triStateAcA.isSet()) {
                    C18N.A1I(C18P.A0V(c0m4), c28051Cd2, triStateAcA.asBoolean());
                    if (triStateAcA.compareTo(triStateAcA2) != 0) {
                        EventBuilder eventBuilderAnnotate = C18N.A0V(c0m42).markEventBuilder(30549118, "").annotate("new_status", str);
                        int iOrdinal2 = triStateAcA2.ordinal();
                        eventBuilderAnnotate.annotate("old_status", iOrdinal2 != 1 ? iOrdinal2 != 0 ? "default" : "override_enabled" : "override_disabled").report();
                    }
                }
            }
        }
    }
}
