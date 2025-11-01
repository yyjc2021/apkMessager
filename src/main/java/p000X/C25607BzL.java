package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.BzL */
/* loaded from: classes6.dex */
public final class C25607BzL extends AbstractC874845h {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC30117E9d A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ImmutableList A03;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A04;

    public C25607BzL() {
        super("HorizontalUsersRowSection");
    }

    @Override // p000X.AbstractC90174Ip
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        CTT ctt;
        CTT ctt2;
        StringBuilder sbA0n;
        int i = c89744Gn.A01;
        if (i == -680621655) {
            C82803sj c82803sj = (C82803sj) obj;
            C41681s6 c41681s6 = c89744Gn.A00.A00;
            ctt = (CTT) c82803sj.A01;
            ctt2 = (CTT) c82803sj.A00;
            C24750yX.A0G(c41681s6, 0);
        } else {
            if (i == 239257522) {
                C4AQ c4aq = c89744Gn.A00.A01;
                CTT ctt3 = (CTT) ((C2QO) obj).A01;
                C25607BzL c25607BzL = (C25607BzL) c4aq;
                FbUserSession fbUserSession = c25607BzL.A00;
                InterfaceC30117E9d interfaceC30117E9d = c25607BzL.A01;
                C24750yX.A0G(fbUserSession, 1);
                C18O.A1L(interfaceC30117E9d, 2, ctt3);
                C2Q5 c2q5A0X = AbstractC22352AkD.A0X();
                User user = ctt3.A02;
                ThreadSummary threadSummary = ctt3.A00;
                MigColorScheme migColorScheme = ctt3.A01;
                C29Y c29y = C29X.A02;
                C29X c29xA0V = AbstractC165637oT.A0V(C0RG.A0u, true, 2);
                User user2 = ctt3.A02;
                String string = "horizontal_row_user_item_tag";
                if (user2 == null) {
                    ThreadSummary threadSummary2 = ctt3.A00;
                    if (threadSummary2 != null) {
                        sbA0n = AnonymousClass001.A0n("horizontal_row_user_item_tag");
                        sbA0n.append(threadSummary2.A0i);
                    }
                    C29X c29xA01 = C61692qy.A01(c29xA0V, C0RG.A0D, string, 2);
                    C24750yX.A0G(migColorScheme, 5);
                    C25021BpC c25021BpC = new C25021BpC();
                    c25021BpC.A00 = fbUserSession;
                    c25021BpC.A03 = interfaceC30117E9d;
                    c25021BpC.A05 = user;
                    c25021BpC.A02 = threadSummary;
                    c25021BpC.A04 = migColorScheme;
                    c25021BpC.A01 = c29xA01;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return AbstractC22354AkF.A0d(c25021BpC, c2q5A0X);
                }
                sbA0n = AnonymousClass001.A0n("horizontal_row_user_item_tag");
                sbA0n.append(user2.A17);
                string = sbA0n.toString();
                C29X c29xA012 = C61692qy.A01(c29xA0V, C0RG.A0D, string, 2);
                C24750yX.A0G(migColorScheme, 5);
                C25021BpC c25021BpC2 = new C25021BpC();
                c25021BpC2.A00 = fbUserSession;
                c25021BpC2.A03 = interfaceC30117E9d;
                c25021BpC2.A05 = user;
                c25021BpC2.A02 = threadSummary;
                c25021BpC2.A04 = migColorScheme;
                c25021BpC2.A01 = c29xA012;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return AbstractC22354AkF.A0d(c25021BpC2, c2q5A0X);
            }
            if (i != 1171108835) {
                return null;
            }
            C2QD c2qd = (C2QD) obj;
            ctt = (CTT) c2qd.A01;
            ctt2 = (CTT) c2qd.A00;
        }
        C18P.A1I(ctt, ctt2);
        User user3 = ctt.A02;
        User user4 = ctt2.A02;
        boolean z = user3 != null ? !(user4 == null || !C24750yX.areEqual(user3.A0n, user4.A0n)) : user4 == null;
        ThreadSummary threadSummary3 = ctt.A00;
        ThreadSummary threadSummary4 = ctt2.A00;
        return Boolean.valueOf(C24750yX.areEqual(ctt.A01, ctt2.A01) && z && (threadSummary3 != null ? !(threadSummary4 == null || !threadSummary3.A0i.equals(threadSummary4.A0i)) : threadSummary4 == null));
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        ImmutableList immutableList = this.A04;
        MigColorScheme migColorScheme = this.A02;
        ImmutableList immutableList2 = this.A03;
        AbstractC93764aE.A0j(0, c44101wk, immutableList, migColorScheme);
        ImmutableList.Builder builder = ImmutableList.builder();
        builder.addAll(new C36721iF(new C28510Dc0(migColorScheme, 13), immutableList));
        if (immutableList2 != null) {
            C4GG c4ggA0e = C18N.A0e(immutableList2);
            while (c4ggA0e.hasNext()) {
                ThreadSummary threadSummary = (ThreadSummary) c4ggA0e.next();
                CTT ctt = new CTT();
                ctt.A02 = null;
                ctt.A00 = threadSummary;
                ctt.A01 = migColorScheme;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                builder.add((Object) ctt);
            }
        }
        ImmutableList immutableListA01 = C1C4.A01(builder);
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        C51502Pv c51502PvA00 = C2Pu.A00(c44101wk);
        C26u c26uA00 = C26D.A00(c44101wk);
        c26uA00.A0L();
        C28u c28u = C28u.FLEX_START;
        c26uA00.A2Q(c28u);
        EnumC45451zD enumC45451zD = EnumC45451zD.A05;
        c26uA00.A0p(AbstractC165607oQ.A02(enumC45451zD));
        c51502PvA00.A04(c26uA00);
        ((C4DK) c51502PvA00).A00.A07 = "start_padding";
        AbstractC22354AkF.A1P(c45131yYA0W, c51502PvA00);
        C2Q1 c2q1A0U = AbstractC22353AkE.A0U(c44101wk, immutableListA01);
        ((C4DK) c2q1A0U).A00.A07 = "userItems";
        c2q1A0U.A04(AbstractC90174Ip.A08(c44101wk, C25607BzL.class, "HorizontalUsersRowSection"));
        c2q1A0U.A03(AbstractC90174Ip.A09(c44101wk, C25607BzL.class, "HorizontalUsersRowSection"));
        c2q1A0U.A05(AbstractC90174Ip.A0C(c44101wk, C25607BzL.class, "HorizontalUsersRowSection"));
        c45131yYA0W.A00(c2q1A0U);
        C51502Pv c51502PvA002 = C2Pu.A00(c44101wk);
        C26u c26uA002 = C26D.A00(c44101wk);
        c26uA002.A0L();
        c26uA002.A2Q(c28u);
        c26uA002.A0p(AbstractC165607oQ.A02(enumC45451zD));
        c51502PvA002.A04(c26uA002);
        ((C4DK) c51502PvA002).A00.A07 = "end_padding";
        return AbstractC22356AkH.A0O(c45131yYA0W, c51502PvA002.A01());
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x001c, code lost:
    
        if (r1.equals(r0) == false) goto L56;
     */
    @Override // p000X.AbstractC874845h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C25607BzL c25607BzL = (C25607BzL) abstractC874845h;
                MigColorScheme migColorScheme = this.A02;
                MigColorScheme migColorScheme2 = c25607BzL.A02;
                if (migColorScheme == null) {
                    if (migColorScheme2 != null) {
                        return false;
                    }
                }
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = c25607BzL.A00;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                ImmutableList immutableList = this.A03;
                ImmutableList immutableList2 = c25607BzL.A03;
                if (immutableList != null) {
                    if (!immutableList.equals(immutableList2)) {
                        return false;
                    }
                } else if (immutableList2 != null) {
                    return false;
                }
                InterfaceC30117E9d interfaceC30117E9d = this.A01;
                InterfaceC30117E9d interfaceC30117E9d2 = c25607BzL.A01;
                if (interfaceC30117E9d != null) {
                    if (!interfaceC30117E9d.equals(interfaceC30117E9d2)) {
                        return false;
                    }
                } else if (interfaceC30117E9d2 != null) {
                    return false;
                }
                ImmutableList immutableList3 = this.A04;
                ImmutableList immutableList4 = c25607BzL.A04;
                if (immutableList3 != null) {
                    if (!immutableList3.equals(immutableList4)) {
                        return false;
                    }
                } else if (immutableList4 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }
}
