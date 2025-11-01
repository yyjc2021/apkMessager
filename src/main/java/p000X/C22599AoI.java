package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.google.common.collect.ImmutableList;

/* renamed from: X.AoI, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22599AoI extends AbstractC874845h {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A01;

    public C22599AoI() {
        super("ListItemDataDiffSection");
    }

    @Override // p000X.AbstractC90174Ip
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        boolean zBak;
        int i = c89744Gn.A01;
        if (i == -680621655) {
            C82803sj c82803sj = (C82803sj) obj;
            zBak = ((InterfaceC163557ke) c82803sj.A01).Bak((InterfaceC163557ke) c82803sj.A00);
        } else {
            if (i == 239257522) {
                C41681s6 c41681s6 = c89744Gn.A00.A00;
                InterfaceC163557ke interfaceC163557ke = (InterfaceC163557ke) ((C2QO) obj).A01;
                C2Q5 c2q5 = new C2Q5();
                C58H c58hA05 = C58G.A05(c41681s6);
                c58hA05.A2P(interfaceC163557ke);
                c2q5.A00 = c58hA05.A2N();
                return new C2Q6(c2q5);
            }
            if (i != 1171108835) {
                return null;
            }
            C2QD c2qd = (C2QD) obj;
            InterfaceC163557ke interfaceC163557ke2 = (InterfaceC163557ke) c2qd.A01;
            InterfaceC163557ke interfaceC163557ke3 = (InterfaceC163557ke) c2qd.A00;
            long id = interfaceC163557ke2.getId();
            long id2 = interfaceC163557ke3.getId();
            zBak = false;
            if (id == id2) {
                zBak = true;
            }
        }
        return Boolean.valueOf(zBak);
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        ImmutableList immutableList = this.A01;
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        AbstractC22363AkO.A1L(c45131yYA0W, c44101wk, AbstractC22353AkE.A0U(c44101wk, immutableList), C22599AoI.class, "ListItemDataDiffSection");
        return c45131yYA0W.A00;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
    
        if (r1.equals(r0) == false) goto L12;
     */
    @Override // p000X.AbstractC874845h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C22599AoI c22599AoI = (C22599AoI) abstractC874845h;
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = c22599AoI.A00;
                if (fbUserSession == null) {
                    if (fbUserSession2 != null) {
                        return false;
                    }
                }
                ImmutableList immutableList = this.A01;
                ImmutableList immutableList2 = c22599AoI.A01;
                if (immutableList != null) {
                    if (!immutableList.equals(immutableList2)) {
                        return false;
                    }
                } else if (immutableList2 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }
}
