package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class Cw1 {
    public FbUserSession A00;
    public Map A01;

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r6v0 X.Cw1) */
    public static final synchronized CYV A00(EnumC25939CKl enumC25939CKl, Cw1 cw1) {
        CYV cyv;
        synchronized (cw1) {
            Map map = cw1.A01;
            Object obj = map.get(enumC25939CKl);
            Object obj2 = obj;
            if (obj == null) {
                FbUserSession fbUserSession = cw1.A00;
                int i = enumC25939CKl.qplMarker;
                C24750yX.A0G(fbUserSession, 1);
                CYV cyv2 = new CYV();
                cyv2.A01 = fbUserSession;
                cyv2.A00 = i;
                cyv2.A02 = AbstractC165607oQ.A0L();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                map.put(enumC25939CKl, cyv2);
                obj2 = cyv2;
            }
            cyv = (CYV) obj2;
        }
        return cyv;
    }

    public final void A01(Integer num, long j) {
        C24750yX.A0G(num, 1);
        A00(EnumC25939CKl.A03, this).A01(C18O.A0x("entrypoint", num.intValue() != 0 ? "sidechats_button" : "thread_nav_icon"), j);
    }
}
