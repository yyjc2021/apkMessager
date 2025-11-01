package p000X;

import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.8wT */
/* loaded from: classes5.dex */
public final class C189598wT {
    public boolean A00;
    public final FbUserSession A01;
    public final C4H8 A02;
    public final Set A03;

    public C189598wT(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = fbUserSession;
        this.A03 = new CopyOnWriteArraySet();
        this.A02 = new C90k(this, 1);
    }

    public static final void A00(C189598wT c189598wT) {
        boolean zBVJ = ((C49W) AbstractC29061Hl.A06(c189598wT.A01, 65713)).BVJ(false);
        if (zBVJ != c189598wT.A00) {
            c189598wT.A00 = zBVJ;
            Iterator it = c189598wT.A03.iterator();
            while (it.hasNext()) {
                ((InterfaceC21964AdN) it.next()).Bsc();
            }
        }
    }

    public final void A01(InterfaceC21964AdN interfaceC21964AdN) {
        C24750yX.A0G(interfaceC21964AdN, 0);
        Set set = this.A03;
        set.add(interfaceC21964AdN);
        if (set.size() == 1) {
            FbUserSession fbUserSession = this.A01;
            InterfaceC89804Gu interfaceC89804Gu = (InterfaceC89804Gu) AbstractC29061Hl.A06(fbUserSession, 65714);
            this.A00 = AbstractC165627oS.A0w(fbUserSession).BVJ(false);
            interfaceC89804Gu.A6Q(this.A02);
        }
    }

    public final void A02(InterfaceC21964AdN interfaceC21964AdN) {
        C24750yX.A0G(interfaceC21964AdN, 0);
        Set set = this.A03;
        set.remove(interfaceC21964AdN);
        if (set.isEmpty()) {
            ((InterfaceC89804Gu) AbstractC29061Hl.A06(this.A01, 65714)).Coy(this.A02);
        }
    }

    @NeverInline
    public final boolean A03() {
        if (this.A03.isEmpty()) {
            this.A00 = ((C49W) AbstractC29061Hl.A06(this.A01, 65713)).BVJ(false);
        }
        return this.A00;
    }
}
