package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.Map;

/* renamed from: X.6nr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C143846nr {
    public final FbUserSession A00;
    public final Map A01;

    public C143846nr(FbUserSession fbUserSession, Map map) {
        this.A00 = fbUserSession;
        this.A01 = map;
    }

    public int A00(InterfaceC161587hM interfaceC161587hM) {
        if (interfaceC161587hM != null) {
            Map map = this.A01;
            Class<?> cls = interfaceC161587hM.getClass();
            Number numberA0m = C18N.A0m(cls, map);
            if (numberA0m != null) {
                return numberA0m.intValue();
            }
            C18960nH.A0G("DefaultBannerPrioritizer", AnonymousClass001.A0Z(cls, "Missing priority for banner: ", AnonymousClass001.A0k()));
        }
        return Integer.MAX_VALUE;
    }
}
