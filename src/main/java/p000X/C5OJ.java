package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.5OJ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5OJ extends AnonymousClass794 {
    public Capabilities A00;
    public List A01;
    public List A02;
    public final FbUserSession A03;
    public final C273418w A04;
    public final HOW A05;
    public final HOW A06;
    public final InterfaceC163977lN A07;
    public final C130326Bf A08;
    public final InterfaceC36410HRk A09;

    public C5OJ(FbUserSession fbUserSession, InterfaceC36410HRk interfaceC36410HRk, InterfaceC163977lN interfaceC163977lN, C130326Bf c130326Bf) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(c130326Bf, 2);
        C24750yX.A0G(interfaceC163977lN, 3);
        this.A03 = fbUserSession;
        this.A08 = c130326Bf;
        this.A07 = interfaceC163977lN;
        this.A09 = interfaceC36410HRk;
        this.A00 = Capabilities.A02;
        C17700kr c17700kr = C17700kr.A00;
        this.A01 = c17700kr;
        this.A02 = c17700kr;
        this.A04 = C273318u.A00(68595);
        this.A06 = new C187278rV(this, 7);
        this.A05 = new C187278rV(this, 6);
    }

    public static final void A00(C5OJ c5oj, List list) {
        if (C24750yX.areEqual(list, c5oj.A02)) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = ((AbstractC187088rA) ((InterfaceC164647mX) it.next())).A0A;
            if (str != null) {
                arrayList.add(str);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            c5oj.A09.A8U(((String) it2.next()).hashCode(), "is_pending_store", "true");
        }
        c5oj.A02 = list;
        C130356Bk c130356Bk = new C130356Bk();
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Iterable) list);
        C24750yX.A0C(immutableListCopyOf);
        c130356Bk.A0A = immutableListCopyOf;
        c130356Bk.A04 = c5oj.A00;
        C130356Bk.A00(c130356Bk, "capabilities");
        c5oj.A09(new C130386Bn(c130356Bk));
    }
}
