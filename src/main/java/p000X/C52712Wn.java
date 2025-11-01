package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.2Wn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C52712Wn {
    public Map A00;
    public final FbUserSession A01;
    public final C273418w A02;

    public C52712Wn(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = fbUserSession;
        this.A02 = AbstractC29061Hl.A02(fbUserSession, 67854);
        this.A00 = new LinkedHashMap();
    }

    public final boolean A00(int i, long j) {
        Capabilities capabilities = (Capabilities) this.A00.get(Long.valueOf(j));
        if (capabilities != null) {
            return capabilities.A00(i);
        }
        return false;
    }
}
