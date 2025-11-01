package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.BzE, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25600BzE extends AbstractC874845h {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C9A9 A01;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public List A02;

    public C25600BzE() {
        super("ComposerMenuListSection");
    }

    @Override // p000X.AbstractC90174Ip
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        Object obj2;
        Object obj3;
        int i = c89744Gn.A01;
        if (i == 851046848) {
            C82803sj c82803sj = (C82803sj) obj;
            obj2 = c82803sj.A01;
            obj3 = c82803sj.A00;
        } else {
            if (i != 947264300) {
                if (i != 1463818325) {
                    return null;
                }
                C4AQ c4aq = c89744Gn.A00.A01;
                C27318CsY c27318CsY = (C27318CsY) ((C2QO) obj).A01;
                C9A9 c9a9 = ((C25600BzE) c4aq).A01;
                C18O.A1M(c9a9, 2, c27318CsY);
                C2Q5 c2q5A0X = AbstractC22352AkD.A0X();
                C24160BbJ c24160BbJ = new C24160BbJ();
                c24160BbJ.A01 = c27318CsY;
                c24160BbJ.A00 = c9a9;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return AbstractC22354AkF.A0d(c24160BbJ, c2q5A0X);
            }
            C2QD c2qd = (C2QD) obj;
            obj2 = c2qd.A01;
            obj3 = c2qd.A00;
        }
        C18P.A1I(obj2, obj3);
        return Boolean.valueOf(obj2.equals(obj3));
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        List list = this.A02;
        AbstractC93754aD.A1K(c44101wk, list);
        return AbstractC22363AkO.A0R(AbstractC22352AkD.A0W(), c44101wk, AbstractC22353AkE.A0U(c44101wk, list), C25600BzE.class, "ComposerMenuListSection");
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
                C25600BzE c25600BzE = (C25600BzE) abstractC874845h;
                C9A9 c9a9 = this.A01;
                C9A9 c9a92 = c25600BzE.A01;
                if (c9a9 == null) {
                    if (c9a92 != null) {
                        return false;
                    }
                }
                List list = this.A02;
                List list2 = c25600BzE.A02;
                if (list != null) {
                    if (!list.equals(list2)) {
                        return false;
                    }
                } else if (list2 != null) {
                    return false;
                }
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = c25600BzE.A00;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }
}
