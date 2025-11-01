package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.G1n */
/* loaded from: classes7.dex */
public final class C34043G1n {
    public Context A00;
    public C0M4 A01;
    public InterfaceC76673fl A02;

    public static SettableFuture A00(C34043G1n c34043G1n, FbUserSession fbUserSession, boolean z) {
        if (((FbUserSessionImpl) fbUserSession).A04) {
            fbUserSession = C18O.A0C().A02();
        }
        EZI ezi = new EZI(14);
        ezi.A07("is_active", true);
        ezi.A07("persist", true);
        ezi.A07("opt_in", Boolean.valueOf(z));
        ezi.A07("is_caa", false);
        ezi.A0A("device_id", ((C30851Pw) c34043G1n.A01.get()).A03());
        ezi.A07("is_profile_switch", false);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A01(ezi, "input");
        C33698Fu1 c33698Fu1 = (C33698Fu1) AbstractC272018e.A05(99514);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("persist: ");
        sbA0k.append(true);
        sbA0k.append(" isActive: ");
        sbA0k.append(true);
        sbA0k.append(" isOptIn: ");
        sbA0k.append(z);
        sbA0k.append(" isProfileSwitch: ");
        sbA0k.append(false);
        sbA0k.append(" isCaa: ");
        sbA0k.append(false);
        String string = sbA0k.toString();
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c33698Fu1.A00), C18M.A00(2151));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("debug_event", "DBL switch with params");
            c62112rgA0A.A7f(C18M.A00(1207), string);
            c62112rgA0A.A7f("event_session_id", null);
            c62112rgA0A.Beo();
        }
        C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C30656EZr.class, "DBLPersistSessionMutation", null, "input", "fbandroid", -257734052, 192, 2215369805L, 2215369805L, false, true));
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        AbstractC93734aB.A1N(c99824lLA02, 610162809939506L);
        return c1obA02.A06(c99824lLA02);
    }
}
