package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.accountswitch.model.MessengerAccountInfo;

/* loaded from: classes7.dex */
public final class GIP {
    public final InterfaceC12750aj A02 = new C30262EFp(0);
    public final C273418w A01 = C273518x.A00(68228);
    public final C273418w A00 = C273518x.A00(98432);

    public static final MessengerAccountInfo A00(FbUserSession fbUserSession, GIP gip, String str) {
        if (((C469524r) C273418w.A0D(gip.A01)).A03(fbUserSession)) {
            return ((InterfaceC36412HRm) C273418w.A0D(gip.A00)).AX5(str);
        }
        return null;
    }
}
