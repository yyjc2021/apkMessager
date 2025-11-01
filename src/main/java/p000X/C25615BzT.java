package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.BzT */
/* loaded from: classes6.dex */
public final class C25615BzT extends AbstractC874845h {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C22648ApA A01;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE, varArg = "items")
    public List A02;

    public C25615BzT() {
        super("FriendsTabActiveNowListItemSection");
        this.A02 = Collections.emptyList();
    }

    @Override // p000X.AbstractC90174Ip
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        boolean zBak;
        int i = c89744Gn.A01;
        if (i == -680621655) {
            C82803sj c82803sj = (C82803sj) obj;
            InterfaceC163557ke interfaceC163557ke = (InterfaceC163557ke) c82803sj.A01;
            InterfaceC163557ke interfaceC163557ke2 = (InterfaceC163557ke) c82803sj.A00;
            C24750yX.A0G(interfaceC163557ke, 1);
            zBak = interfaceC163557ke.Bak(interfaceC163557ke2);
        } else {
            if (i == 239257522) {
                C41681s6 c41681s6 = c89744Gn.A00.A00;
                InterfaceC163557ke interfaceC163557ke3 = (InterfaceC163557ke) ((C2QO) obj).A01;
                AbstractC93754aD.A1K(c41681s6, interfaceC163557ke3);
                return AbstractC22354AkF.A0d(AbstractC22359AkK.A0R(c41681s6, interfaceC163557ke3), AbstractC22352AkD.A0X());
            }
            if (i != 1171108835) {
                return null;
            }
            C2QD c2qd = (C2QD) obj;
            InterfaceC163557ke interfaceC163557ke4 = (InterfaceC163557ke) c2qd.A01;
            InterfaceC163557ke interfaceC163557ke5 = (InterfaceC163557ke) c2qd.A00;
            C18P.A1I(interfaceC163557ke4, interfaceC163557ke5);
            zBak = AnonymousClass001.A1O((interfaceC163557ke4.getId() > interfaceC163557ke5.getId() ? 1 : (interfaceC163557ke4.getId() == interfaceC163557ke5.getId() ? 0 : -1)));
        }
        return Boolean.valueOf(zBak);
    }

    @Override // p000X.AbstractC90174Ip
    public void A0d(C44101wk c44101wk) {
        C22648ApA c22648ApA = this.A01;
        if (c22648ApA != null) {
            c22648ApA.A00();
        }
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        List list = this.A02;
        C24750yX.A0H(c44101wk, 0, list);
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        C51502Pv c51502PvA00 = C2Pu.A00(c44101wk);
        C51542Pz c51542PzA05 = C51532Py.A05(c44101wk);
        c51542PzA05.A2R(0);
        c51542PzA05.A2Q(0);
        c51542PzA05.A00.A02 = 1;
        c51502PvA00.A04(c51542PzA05);
        c45131yYA0W.A00(c51502PvA00);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC22363AkO.A1L(c45131yYA0W, c44101wk, AbstractC22353AkE.A0U(c44101wk, (ImmutableList) it.next()), C25615BzT.class, "FriendsTabActiveNowListItemSection");
        }
        C45141yZ c45141yZ = c45131yYA0W.A00;
        C24750yX.A0C(c45141yZ);
        return c45141yZ;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x001c, code lost:
    
        if (r1.equals(r0) == false) goto L42;
     */
    @Override // p000X.AbstractC874845h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C25615BzT c25615BzT = (C25615BzT) abstractC874845h;
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = c25615BzT.A00;
                if (fbUserSession == null) {
                    if (fbUserSession2 != null) {
                        return false;
                    }
                }
                C22648ApA c22648ApA = this.A01;
                C22648ApA c22648ApA2 = c25615BzT.A01;
                if (c22648ApA != null) {
                    if (!c22648ApA.equals(c22648ApA2)) {
                        return false;
                    }
                } else if (c22648ApA2 != null) {
                    return false;
                }
                List list = this.A02;
                List list2 = c25615BzT.A02;
                if (list != null) {
                    if (!list.equals(list2)) {
                        return false;
                    }
                } else if (list2 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }
}
