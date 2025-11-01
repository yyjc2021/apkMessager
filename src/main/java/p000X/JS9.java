package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class JS9 {
    public FbUserSession A00;
    public J2S A01;
    public Map A02;

    public static final JWJ A00(JS9 js9, Class cls) {
        Map map = js9.A02;
        JWJ jwj = (JWJ) map.get(cls);
        if (jwj != null) {
            return jwj;
        }
        int i = js9.A01.A00;
        JWJ jwj2 = new JWJ();
        jwj2.A00 = i;
        jwj2.A01 = new C1P1(i);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        map.put(cls, jwj2);
        return jwj2;
    }
}
