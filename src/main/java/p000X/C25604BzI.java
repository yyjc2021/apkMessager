package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.BzI */
/* loaded from: classes6.dex */
public final class C25604BzI extends AbstractC874845h {
    public C89744Gn A00;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A01;

    @Comparable(type = 6)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public List A02;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A03;

    public C25604BzI() {
        super("MigSegmentedControlSection");
        this.A03 = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0064  */
    @Override // p000X.AbstractC90174Ip
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        boolean zBau;
        C89744Gn c89744Gn2;
        switch (c89744Gn.A01) {
            case -680621655:
                C82803sj c82803sj = (C82803sj) obj;
                C120865mp c120865mp = (C120865mp) c82803sj.A01;
                C120865mp c120865mp2 = (C120865mp) c82803sj.A00;
                C18P.A1I(c120865mp, c120865mp2);
                if (!C24750yX.areEqual(c120865mp.A02, c120865mp2.A02) || c120865mp.A04 != c120865mp2.A04) {
                    zBau = false;
                    break;
                } else {
                    zBau = true;
                    if (!c120865mp.A03.Bas(c120865mp2.A03)) {
                    }
                }
                break;
            case 1171108835:
                C2QD c2qd = (C2QD) obj;
                C120865mp c120865mp3 = (C120865mp) c2qd.A01;
                C120865mp c120865mp4 = (C120865mp) c2qd.A00;
                C18P.A1I(c120865mp3, c120865mp4);
                zBau = c120865mp3.A03.Bau(c120865mp4.A03);
                break;
            case 1808847616:
                C2QO c2qo = (C2QO) obj;
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C44101wk c44101wk = (C44101wk) c1gf.A00;
                C120865mp c120865mp5 = (C120865mp) c2qo.A01;
                int i = c2qo.A00;
                C25604BzI c25604BzI = (C25604BzI) c4aq;
                ImmutableList immutableList = c25604BzI.A01;
                List list = c25604BzI.A02;
                C24750yX.A0G(c44101wk, 0);
                C18Q.A0W(immutableList, list, c120865mp5);
                C2Q5 c2q5A0X = AbstractC22352AkD.A0X();
                AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c44101wk, null);
                anonymousClass273A01.A2P((C1GB) list.get(i));
                anonymousClass273A01.A1a(AbstractC90174Ip.A0F(c44101wk, C25604BzI.class, "MigSegmentedControlSection", AnonymousClass001.A1Z(i), 1836887538));
                anonymousClass273A01.A20(AnonymousClass277.START, c120865mp5.A00);
                anonymousClass273A01.A20(AnonymousClass277.END, c120865mp5.A01);
                anonymousClass273A01.A2U();
                anonymousClass273A01.A0a(48.0f);
                anonymousClass273A01.A2A(AbstractC10760Rg.A0V("render-tab-", i));
                anonymousClass273A01.A2J(c120865mp5.A04);
                anonymousClass273A01.A2B(AbstractC114355Yz.A00(C41681s6.A00(c44101wk), i + 1, immutableList.size()));
                anonymousClass273A01.A0K();
                return AbstractC22354AkF.A0d(anonymousClass273A01.A00, c2q5A0X);
            case 1836887538:
                C1GF c1gf2 = c89744Gn.A00;
                C4AQ c4aq2 = c1gf2.A01;
                C44101wk c44101wk2 = (C44101wk) c1gf2.A00;
                int iA01 = AnonymousClass001.A01(c89744Gn.A03[0]);
                boolean z = ((C25604BzI) c4aq2).A03;
                C24750yX.A0G(c44101wk2, 0);
                if (z && c44101wk2.A0V() != null && (c89744Gn2 = ((C25604BzI) c44101wk2.A0V()).A00) != null) {
                    C27036Cnm c27036Cnm = new C27036Cnm();
                    c27036Cnm.A00 = iA01;
                    c89744Gn2.A00(c27036Cnm);
                    return null;
                }
                break;
            default:
                return null;
        }
        return Boolean.valueOf(zBau);
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        ImmutableList immutableList = this.A01;
        C24750yX.A0I(c44101wk, immutableList);
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        C2Q0 c2q0 = new C2Q0();
        c2q0.A05 = immutableList;
        c2q0.A02 = AbstractC90174Ip.A0E(c44101wk, C25604BzI.class, "MigSegmentedControlSection", 1808847616);
        c2q0.A01 = AbstractC90174Ip.A08(c44101wk, C25604BzI.class, "MigSegmentedControlSection");
        c2q0.A00 = AbstractC90174Ip.A09(c44101wk, C25604BzI.class, "MigSegmentedControlSection");
        return AbstractC22356AkH.A0O(c45131yYA0W, c2q0);
    }

    @Override // p000X.AbstractC874845h
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C25604BzI c25604BzI = (C25604BzI) abstractC874845h;
                List list = this.A02;
                List list2 = c25604BzI.A02;
                if (list != null) {
                    if (list2 != null && list.size() == c25604BzI.A02.size()) {
                        Iterator it = this.A02.iterator();
                        Iterator it2 = c25604BzI.A02.iterator();
                        while (it.hasNext() && it2.hasNext()) {
                            if (!((C1GB) it.next()).isEquivalentTo((C1GB) it2.next())) {
                                break;
                            }
                        }
                    }
                } else if (list2 != null) {
                    return false;
                }
                if (this.A03 == c25604BzI.A03) {
                    ImmutableList immutableList = this.A01;
                    ImmutableList immutableList2 = c25604BzI.A01;
                    if (immutableList != null) {
                        if (!immutableList.equals(immutableList2)) {
                            return false;
                        }
                    } else if (immutableList2 != null) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }
}
