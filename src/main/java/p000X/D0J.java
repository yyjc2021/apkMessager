package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import java.util.Map;

/* loaded from: classes6.dex */
public final class D0J {
    public static final void A00(FbUserSession fbUserSession, String str, String str2, String str3, String str4, Map map) {
        long jA0A = AbstractC93754aD.A0A(AbstractC18180ln.A0g(((FbUserSessionImpl) fbUserSession).A02));
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "nme_benefits");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("event_type", str2);
            c62112rgA0A.A7f("benefit_type", "BRANDED_THREADS");
            c62112rgA0A.A7f("subject_type", "subscriber");
            c62112rgA0A.A7f("object_type", str3);
            c62112rgA0A.A7f("surface", str);
            c62112rgA0A.A6Z("extra", map);
            c62112rgA0A.A7f("entrypoint", str4);
            c62112rgA0A.A6X("subscriber_id", Long.valueOf(jA0A));
            c62112rgA0A.Beo();
        }
    }
}
