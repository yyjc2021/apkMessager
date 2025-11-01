package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.List;

/* loaded from: classes9.dex */
public final class MXC {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;

    public final void A00(FbUserSession fbUserSession, OWT owt, String str, String str2, List list) {
        C45411LdU c45411LdU = new C45411LdU();
        EZI ezi = new EZI(39);
        ezi.A0A("thread_id", str);
        ezi.A0A("page_id", str2);
        ezi.A0B("permissions", list);
        c45411LdU.A02(ezi, "input");
        C273418w.A0G(this.A01);
        C1E6.A0D(new C45184LWe(this, owt, 5), C1O9.A02(fbUserSession).A04(new C99824lL(c45411LdU)));
    }
}
