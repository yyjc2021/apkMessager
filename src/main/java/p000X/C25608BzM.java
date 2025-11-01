package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.BzM, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25608BzM extends AbstractC874845h {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EBN A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public User A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A04;

    public C25608BzM() {
        super("ProfileUnitsSections");
    }

    @Override // p000X.AbstractC90174Ip
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        C45131yY c45131yYA0W;
        int iOrdinal;
        C51502Pv c51502PvA00;
        if (c89744Gn.A01 != 1935729872) {
            return null;
        }
        JTJ jtj = (JTJ) obj;
        C1GF c1gf = c89744Gn.A00;
        C4AQ c4aq = c1gf.A01;
        C44101wk c44101wk = (C44101wk) c1gf.A00;
        EnumC46569MFw enumC46569MFw = jtj.A01;
        C58462jc c58462jc = (C58462jc) jtj.A03;
        C25608BzM c25608BzM = (C25608BzM) c4aq;
        FbUserSession fbUserSession = c25608BzM.A00;
        String str = c25608BzM.A04;
        EBN ebn = c25608BzM.A01;
        MigColorScheme migColorScheme = c25608BzM.A02;
        User user = c25608BzM.A03;
        if (enumC46569MFw == null || (iOrdinal = enumC46569MFw.ordinal()) == 0 || iOrdinal == 3) {
            c45131yYA0W = AbstractC22352AkD.A0W();
        } else {
            if (iOrdinal == 1) {
                c45131yYA0W = AbstractC22352AkD.A0W();
                c51502PvA00 = C2Pu.A00(c44101wk);
                AnonymousClass273 anonymousClass273A0S = AbstractC22353AkE.A0S(c44101wk);
                anonymousClass273A0S.A2V();
                anonymousClass273A0S.A1Q(AbstractC50172Iv.A05(AbstractC165627oS.A04(c44101wk.A0C), migColorScheme.AeB()));
                anonymousClass273A0S.A11(16.0f);
                BZP bzpA05 = C25452Bwq.A05(c44101wk);
                bzpA05.A2Q(fbUserSession);
                bzpA05.A2R(migColorScheme);
                anonymousClass273A0S.A2P(bzpA05.A2N());
                c51502PvA00.A04(anonymousClass273A0S);
            } else {
                if (iOrdinal != 2) {
                    throw AnonymousClass002.A05(enumC46569MFw, "Received invalid state: ", AnonymousClass001.A0k());
                }
                if (c58462jc != null) {
                    c45131yYA0W = AbstractC22352AkD.A0W();
                    c51502PvA00 = C2Pu.A00(c44101wk);
                    C25416BwG c25416BwG = new C25416BwG();
                    C24018BXr c24018BXr = new C24018BXr(c25416BwG, c44101wk, 0, 0);
                    String[] strArr = {"colorScheme", "contextualProfileActionsListener", "fbUserSession", "profileId", "queryModel", "user"};
                    c24018BXr.A03 = strArr;
                    BitSet bitSetA1D = AbstractC93734aB.A1D(6);
                    c24018BXr.A02 = bitSetA1D;
                    c24018BXr.A01 = c25416BwG;
                    c24018BXr.A00 = c44101wk;
                    bitSetA1D.clear();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c25416BwG.A00 = fbUserSession;
                    bitSetA1D.set(2);
                    c25416BwG.A05 = str;
                    bitSetA1D.set(3);
                    c25416BwG.A01 = c58462jc;
                    bitSetA1D.set(4);
                    c25416BwG.A03 = migColorScheme;
                    bitSetA1D.set(0);
                    c25416BwG.A04 = user;
                    bitSetA1D.set(5);
                    c25416BwG.A02 = ebn;
                    AbstractC93744aC.A1G(c24018BXr, bitSetA1D, strArr, 1, 6);
                    c51502PvA00.A05(c24018BXr.A01);
                }
                c45131yYA0W = AbstractC22352AkD.A0W();
            }
            c45131yYA0W.A00(c51502PvA00);
        }
        return c45131yYA0W.A00;
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        FbUserSession fbUserSession = this.A00;
        String str = this.A04;
        C5R1 c5r1 = (C5R1) C272118f.A01(66644);
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        C38742IXf c38742IXf = new C38742IXf();
        c38742IXf.A03 = fbUserSession;
        c38742IXf.A01 = 86400L;
        c38742IXf.A05 = new C25642Bzu(fbUserSession, c5r1, str);
        c38742IXf.A04 = AbstractC90174Ip.A06(c44101wk, C25608BzM.class, "ProfileUnitsSections");
        c45131yYA0W.A01(c38742IXf);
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
                C25608BzM c25608BzM = (C25608BzM) abstractC874845h;
                MigColorScheme migColorScheme = this.A02;
                MigColorScheme migColorScheme2 = c25608BzM.A02;
                if (migColorScheme == null) {
                    if (migColorScheme2 != null) {
                        return false;
                    }
                }
                EBN ebn = this.A01;
                EBN ebn2 = c25608BzM.A01;
                if (ebn != null) {
                    if (!ebn.equals(ebn2)) {
                        return false;
                    }
                } else if (ebn2 != null) {
                    return false;
                }
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = c25608BzM.A00;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                String str = this.A04;
                String str2 = c25608BzM.A04;
                if (str != null) {
                    if (!str.equals(str2)) {
                        return false;
                    }
                } else if (str2 != null) {
                    return false;
                }
                User user = this.A03;
                User user2 = c25608BzM.A03;
                if (user != null) {
                    if (!user.equals(user2)) {
                        return false;
                    }
                } else if (user2 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }
}
