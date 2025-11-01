package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.HashMap;

/* loaded from: classes7.dex */
public final class G23 {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;

    public static final HashMap A00(FbUserSession fbUserSession, G23 g23) {
        HashMap mapA0w = AnonymousClass001.A0w();
        InterfaceC76673fl interfaceC76673fl = g23.A00.A00.A00;
        if (!((C40531pn) ((C49W) C1C7.A03(interfaceC76673fl, fbUserSession, 65713))).A0N) {
            mapA0w.put("thread_id", ((C32908Fea) C1C7.A03(interfaceC76673fl, fbUserSession, 100202)).A00());
        }
        C273418w.A0G(g23.A02);
        mapA0w.put("is_halo", AnonymousClass001.A0K());
        return mapA0w;
    }
}
