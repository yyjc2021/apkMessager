package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.messages.Message;
import com.facebook.user.model.UserKey;
import java.util.List;

/* renamed from: X.8g0 */
/* loaded from: classes5.dex */
public final class C181258g0 {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C181268g1 A03;
    public final UserKey A04;
    public final Context A05;
    public final FbUserSession A06;

    public C181258g0(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A06 = fbUserSession;
        Context contextA00 = FbInjector.A00();
        C24750yX.A0C(contextA00);
        this.A05 = contextA00;
        this.A00 = C273518x.A00(66540);
        this.A04 = new UserKey(EnumC27841Bf.FACEBOOK, ((FbUserSessionImpl) fbUserSession).A02);
        this.A02 = C27791Ba.A00(contextA00, 68048);
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 66539);
        this.A03 = (C181268g1) C1C7.A02(null, fbUserSession, 66809);
    }

    public static final Message A00(C181258g0 c181258g0, C181248fy c181248fy) {
        List list = c181248fy.A0A;
        int size = list.size() - 1;
        if (size >= 0) {
            while (true) {
                int i = size - 1;
                Message message = (Message) list.get(size);
                if (!((C181278g2) c181258g0.A01.A00.get()).A00(message)) {
                    return message;
                }
                if (i < 0) {
                    break;
                }
                size = i;
            }
        }
        return null;
    }
}
