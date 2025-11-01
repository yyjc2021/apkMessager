package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.Map;

/* renamed from: X.3s0 */
/* loaded from: classes3.dex */
public final class C82403s0 implements InterfaceC76163eb {
    @Override // p000X.InterfaceC76163eb
    public Integer AoW() {
        return C0RG.A0D;
    }

    @Override // p000X.InterfaceC76163eb
    public double AoX(FbUserSession fbUserSession, String str, String... strArr) {
        C207879tj c207879tj = (C207879tj) C1C7.A04(fbUserSession, 65656);
        int i = 1 - C0RG.A0Y.intValue() != 0 ? 3 : 0;
        synchronized (c207879tj) {
            Map map = c207879tj.A02;
            Integer numValueOf = Integer.valueOf(i);
            Map mapA0w = (!map.containsKey(numValueOf) || map.get(numValueOf) == null) ? AnonymousClass001.A0w() : (Map) map.get(numValueOf);
            if (!mapA0w.containsKey(str)) {
                return 0.0d;
            }
            Float f = (Float) mapA0w.get(str);
            if (f != null) {
                return f.floatValue();
            }
            return 0.0d;
        }
    }
}
