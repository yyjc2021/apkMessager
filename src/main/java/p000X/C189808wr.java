package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rsys.call.gen.CallModel;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.8wr */
/* loaded from: classes5.dex */
public final class C189808wr {
    public int A00;
    public boolean A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C188518uc A05;
    public final Set A06;

    public C189808wr(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A06 = new CopyOnWriteArraySet();
        this.A04 = AbstractC165607oQ.A0T(fbUserSession);
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 68132);
        this.A02 = AbstractC29061Hl.A02(fbUserSession, 66477);
        this.A05 = new C188518uc(this, 11);
    }

    public static final void A00(C189808wr c189808wr, AbstractC186988qx abstractC186988qx) {
        CallModel callModelA01 = AbstractC186988qx.A01(abstractC186988qx);
        int size = callModelA01 != null ? C8R2.A08(callModelA01).size() : 0;
        boolean z = false;
        if (!AbstractC165637oT.A1X(c189808wr.A03)) {
            C8HQ c8hqA0a = AbstractC165637oT.A0a(c189808wr.A02);
            int i = c8hqA0a.A06;
            int i2 = c8hqA0a.A0J;
            if (size >= (i == i2 ? i2 + 1 : 11)) {
                z = true;
            }
        }
        if (z != c189808wr.A01) {
            c189808wr.A01 = z;
            Iterator it = c189808wr.A06.iterator();
            while (it.hasNext()) {
                ((InterfaceC22110Afs) it.next()).CUG();
            }
        }
        if (c189808wr.A00 != size) {
            c189808wr.A00 = size;
            Iterator it2 = c189808wr.A06.iterator();
            while (it2.hasNext()) {
                ((InterfaceC22110Afs) it2.next()).Bnn();
            }
        }
    }

    public void A01(InterfaceC22110Afs interfaceC22110Afs) {
        C24750yX.A0G(interfaceC22110Afs, 0);
        Set set = this.A06;
        if (set.isEmpty()) {
            C0M4 c0m4 = this.A04.A00;
            ((C40561pr) c0m4.get()).A03(this.A05, AbstractC23750vr.A07(EnumC175668Hv.A0H, EnumC175668Hv.A0G));
            A00(this, AbstractC165627oS.A0s(c0m4));
        }
        set.add(interfaceC22110Afs);
    }

    public void A02(InterfaceC22110Afs interfaceC22110Afs) {
        C24750yX.A0G(interfaceC22110Afs, 0);
        Set set = this.A06;
        set.remove(interfaceC22110Afs);
        if (set.isEmpty()) {
            AbstractC165617oR.A0M(this.A04).A02(this.A05);
        }
    }
}
