package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.9w2 */
/* loaded from: classes5.dex */
public final class C9w2 {
    public final C51192Og A00 = new C51192Og();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [X.2Ri] */
    public final synchronized InterfaceC51822Ri A00(FbUserSession fbUserSession, InterfaceC183898l1 interfaceC183898l1) {
        ABG abg;
        C51192Og c51192Og = this.A00;
        if (c51192Og.containsKey(interfaceC183898l1)) {
            Object obj = c51192Og.get(interfaceC183898l1);
            if (obj == null) {
                throw AnonymousClass001.A0O();
            }
            abg = (InterfaceC51822Ri) obj;
        } else {
            ABG abg2 = new ABG();
            abg2.A00 = fbUserSession;
            abg2.A01 = interfaceC183898l1;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c51192Og.put(interfaceC183898l1, abg2);
            abg = abg2;
        }
        return abg;
    }
}
