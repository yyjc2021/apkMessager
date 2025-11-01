package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.communitymessaging.categorycreation.CreateOrRenameCategoryDialogFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableMap;
import java.util.BitSet;

/* renamed from: X.BzP, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25611BzP extends AbstractC874845h {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C0X0 A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public CallerContext A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public BTS A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C26788CjZ A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A05;

    public C25611BzP() {
        super("ManageAndOrganizeSection");
    }

    @Override // p000X.AbstractC90174Ip
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        String str;
        int i = c89744Gn.A01;
        if (i == 1463818325) {
            return new C2Q6(AbstractC22352AkD.A0X());
        }
        if (i != 2036748691) {
            return null;
        }
        C26788CjZ c26788CjZ = ((C25611BzP) c89744Gn.A00.A01).A04;
        C24750yX.A0G(c26788CjZ, 1);
        Cu7 cu7 = CreateOrRenameCategoryDialogFragment.A07;
        B4M b4m = c26788CjZ.A00;
        C0X0 c0x0A0C = AbstractC22355AkG.A0C(b4m);
        ThreadKey threadKey = b4m.A02;
        if (threadKey == null) {
            str = "threadKey";
        } else {
            String str2 = b4m.A04;
            if (str2 != null) {
                cu7.A00(c0x0A0C, threadKey, null, str2, null);
                return null;
            }
            str = "groupId";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        FbUserSession fbUserSession = this.A01;
        MigColorScheme migColorScheme = this.A05;
        C26788CjZ c26788CjZ = this.A04;
        C0X0 c0x0 = this.A00;
        CallerContext callerContext = this.A02;
        BTS bts = this.A03;
        boolean zA0Q = C24750yX.A0Q(0, c44101wk, fbUserSession);
        AbstractC22363AkO.A1V(migColorScheme, c26788CjZ, c0x0, callerContext, bts);
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        C51502Pv c51502PvA00 = C2Pu.A00(c44101wk);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c44101wk, null);
        BZN bznA05 = C25422BwM.A05(c44101wk);
        bznA05.A2P(fbUserSession);
        bznA05.A2R(c44101wk.A0P(2132019906));
        bznA05.A01.A08 = false;
        bznA05.A2Q(migColorScheme);
        anonymousClass273A01.A2P(bznA05.A2N());
        C26u c26uA01 = C26D.A01(c44101wk, null, 0);
        c26uA01.A0f(40.0f);
        c26uA01.A0L();
        BZM bzmA06 = C25491BxT.A06(c44101wk);
        bzmA06.A2R(c44101wk.A0P(2132020117));
        bzmA06.A01.A05 = zA0Q;
        bzmA06.A2Q(migColorScheme);
        bzmA06.A2P(AbstractC90174Ip.A0D(c44101wk, C25611BzP.class, "ManageAndOrganizeSection", 2036748691));
        c26uA01.A2O(bzmA06);
        AbstractC93744aC.A1E(c26uA01, EnumC45451zD.A07);
        c26uA01.A2V();
        AbstractC22352AkD.A1H(c26uA01, anonymousClass273A01);
        c51502PvA00.A04(anonymousClass273A01);
        AbstractC22354AkF.A1P(c45131yYA0W, c51502PvA00);
        AbstractC22352AkD.A1I(c44101wk);
        C25592Bz6 c25592Bz6 = new C25592Bz6();
        c25592Bz6.A00 = fbUserSession;
        c25592Bz6.A02 = migColorScheme;
        c25592Bz6.A03 = (ImmutableMap) bts.A00;
        c25592Bz6.A01 = c26788CjZ;
        c45131yYA0W.A01(c25592Bz6);
        C51502Pv c51502PvA002 = C2Pu.A00(c44101wk);
        c51502PvA002.A05(new C22721AqR(null, migColorScheme, 0));
        c45131yYA0W.A00(c51502PvA002);
        C51502Pv c51502PvA003 = C2Pu.A00(new C44101wk(c44101wk));
        BZN bznA052 = C25422BwM.A05(c44101wk);
        bznA052.A2P(fbUserSession);
        bznA052.A2R(c44101wk.A0P(2132019911));
        bznA052.A2Q(migColorScheme);
        c51502PvA003.A05(bznA052.A2N());
        c45131yYA0W.A00(c51502PvA003);
        C4GG c4ggA0e = C18N.A0e((ImmutableCollection) bts.A01);
        while (c4ggA0e.hasNext()) {
            ThreadSummary threadSummary = (ThreadSummary) c4ggA0e.next();
            C51502Pv c51502PvA004 = C2Pu.A00(new C44101wk(c44101wk));
            BZ4 bz4A05 = C25394Bvu.A05(new C41681s6(c44101wk, c44101wk.A07));
            bz4A05.A01.A01 = fbUserSession;
            bz4A05.A02.set(2);
            C24750yX.A0C(threadSummary.A1K);
            bz4A05.A2M(!AbstractC26448Cdf.A00(r0));
            C25394Bvu c25394Bvu = bz4A05.A01;
            c25394Bvu.A03 = threadSummary;
            BitSet bitSet = bz4A05.A02;
            bitSet.set(4);
            c25394Bvu.A04 = migColorScheme;
            bitSet.set(zA0Q ? 1 : 0);
            c25394Bvu.A00 = c0x0;
            bitSet.set(3);
            c25394Bvu.A02 = callerContext;
            bitSet.set(0);
            AbstractC88894Cm.A04(bitSet, bz4A05.A03);
            bz4A05.A0D();
            c51502PvA004.A05(bz4A05.A01);
            c45131yYA0W.A00(c51502PvA004);
        }
        C45141yZ c45141yZ = c45131yYA0W.A00;
        C24750yX.A0C(c45141yZ);
        return c45141yZ;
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
                C25611BzP c25611BzP = (C25611BzP) abstractC874845h;
                CallerContext callerContext = this.A02;
                CallerContext callerContext2 = c25611BzP.A02;
                if (callerContext == null) {
                    if (callerContext2 != null) {
                        return false;
                    }
                }
                BTS bts = this.A03;
                BTS bts2 = c25611BzP.A03;
                if (bts != null) {
                    if (!bts.equals(bts2)) {
                        return false;
                    }
                } else if (bts2 != null) {
                    return false;
                }
                MigColorScheme migColorScheme = this.A05;
                MigColorScheme migColorScheme2 = c25611BzP.A05;
                if (migColorScheme != null) {
                    if (!migColorScheme.equals(migColorScheme2)) {
                        return false;
                    }
                } else if (migColorScheme2 != null) {
                    return false;
                }
                FbUserSession fbUserSession = this.A01;
                FbUserSession fbUserSession2 = c25611BzP.A01;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                C0X0 c0x0 = this.A00;
                C0X0 c0x02 = c25611BzP.A00;
                if (c0x0 != null) {
                    if (!c0x0.equals(c0x02)) {
                        return false;
                    }
                } else if (c0x02 != null) {
                    return false;
                }
                C26788CjZ c26788CjZ = this.A04;
                C26788CjZ c26788CjZ2 = c25611BzP.A04;
                if (c26788CjZ != null) {
                    if (!c26788CjZ.equals(c26788CjZ2)) {
                        return false;
                    }
                } else if (c26788CjZ2 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }
}
