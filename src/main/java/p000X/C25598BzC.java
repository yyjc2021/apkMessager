package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* renamed from: X.BzC, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25598BzC extends AbstractC874845h {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public List A01;

    public C25598BzC() {
        super("CoplayIneligiblePlayersSection");
    }

    @Override // p000X.AbstractC90174Ip
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        String str;
        if (c89744Gn.A01 != -1172416699) {
            return null;
        }
        C1GF c1gf = c89744Gn.A00;
        C4AQ c4aq = c1gf.A01;
        C41681s6 c41681s6 = c1gf.A00;
        CSk cSk = (CSk) ((C2QO) obj).A01;
        FbUserSession fbUserSession = ((C25598BzC) c4aq).A00;
        C18O.A1K(c41681s6, 0, fbUserSession);
        MigColorScheme migColorSchemeA0d = AbstractC22360AkL.A0d(c41681s6, 66204);
        if (cSk == null || (str = cSk.A00) == null || str.length() == 0) {
            return null;
        }
        String str2 = cSk.A01;
        if (str2 == null) {
            str2 = "";
        }
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A0P();
        anonymousClass273A01.A11(14.0f);
        ImmutableList immutableListA0y = AbstractC93734aB.A0y(C18N.A0a(str));
        C53292Zf c53292Zf = AbstractC53282Ze.A06;
        C24750yX.A0D(c53292Zf);
        C29Y c29y = C29X.A02;
        C29X c29xA0O = AbstractC22362AkN.A0O(null, 12.0d, 0);
        ImmutableList immutableListM410of = ImmutableList.m410of();
        EnumC53342Zk enumC53342Zk = EnumC53342Zk.A0G;
        EnumC53302Zg enumC53302Zg = EnumC53302Zg.CIRCULAR;
        anonymousClass273A01.A2P(new C33Q(fbUserSession, null, c29xA0O, c53292Zf, enumC53302Zg, enumC53302Zg, enumC53342Zk, enumC53342Zk, migColorSchemeA0d, immutableListA0y, immutableListM410of, 0, false, false));
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        c2heA05.A0G();
        c2heA05.A2p(migColorSchemeA0d);
        c2heA05.A2q(str2);
        c2heA05.A2T();
        c2heA05.A2d();
        AbstractC22355AkG.A1O(anonymousClass273A01, c2heA05);
        return AbstractC22354AkF.A0d(anonymousClass273A01.A00, AbstractC22352AkD.A0X());
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        List list = this.A01;
        C24750yX.A0G(c44101wk, 0);
        if (list == null) {
            return null;
        }
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        C2Q1 c2q1A0U = AbstractC22353AkE.A0U(c44101wk, list);
        c2q1A0U.A05(AbstractC90174Ip.A0E(c44101wk, C25598BzC.class, "CoplayIneligiblePlayersSection", -1172416699));
        c45131yYA0W.A01(c2q1A0U.A01());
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
                C25598BzC c25598BzC = (C25598BzC) abstractC874845h;
                List list = this.A01;
                List list2 = c25598BzC.A01;
                if (list == null) {
                    if (list2 != null) {
                        return false;
                    }
                }
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = c25598BzC.A00;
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
