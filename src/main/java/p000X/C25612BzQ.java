package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.BzQ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25612BzQ extends AbstractC874845h {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public long A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C44811xz A03;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A04;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A05;

    public C25612BzQ() {
        super("HScrollSection");
        this.A05 = true;
        this.A00 = 80;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC90174Ip
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        boolean zA00;
        switch (c89744Gn.A01) {
            case -1351902487:
                C22776ArT c22776ArT = (C22776ArT) AbstractC22354AkF.A0v(c89744Gn);
                if (c22776ArT != null) {
                    E88 e88 = c22776ArT.A02;
                    C30246EEu c30246EEu = c22776ArT.A03;
                    C24750yX.A0F(c30246EEu);
                    int i = c22776ArT.A00;
                    e88.Bum(c30246EEu, i / c22776ArT.A01, i);
                    return null;
                }
                return null;
            case 239257522:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C44101wk c44101wk = (C44101wk) c1gf.A00;
                C22777ArU c22777ArU = (C22777ArU) ((C2QO) obj).A01;
                C25612BzQ c25612BzQ = (C25612BzQ) c4aq;
                FbUserSession fbUserSession = c25612BzQ.A02;
                C44811xz c44811xz = c25612BzQ.A03;
                int i2 = c25612BzQ.A00;
                boolean z = c25612BzQ.A05;
                C24750yX.A0I(c44101wk, fbUserSession);
                C24750yX.A0G(c22777ArU, 5);
                InterfaceC162287iU interfaceC162287iU = c22777ArU.A00;
                EFT eft = c22777ArU.A03;
                if (interfaceC162287iU == null) {
                    return C2Q6.A02.A00();
                }
                C2Q5 c2q5A0X = AbstractC22352AkD.A0X();
                E7D e7d = c22777ArU.A01;
                C89744Gn c89744GnA0F = AbstractC90174Ip.A0F(c44101wk, C25612BzQ.class, "HScrollSection", new Object[]{c22777ArU.A02}, -1351902487);
                MigColorScheme migColorScheme = c22777ArU.A04;
                C24772BlB c24772BlB = new C24772BlB();
                c24772BlB.A01 = fbUserSession;
                c24772BlB.A04 = e7d;
                c24772BlB.A03 = interfaceC162287iU;
                c24772BlB.A02 = c89744GnA0F;
                c24772BlB.A06 = eft;
                c24772BlB.A07 = migColorScheme;
                c24772BlB.A00 = i2;
                c24772BlB.A08 = z;
                c24772BlB.A05 = c44811xz;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return AbstractC22354AkF.A0d(c24772BlB, c2q5A0X);
            case 851046848:
                C82803sj c82803sj = (C82803sj) obj;
                C22777ArU c22777ArU2 = (C22777ArU) c82803sj.A01;
                C22777ArU c22777ArU3 = (C22777ArU) c82803sj.A00;
                C18P.A1I(c22777ArU2, c22777ArU3);
                zA00 = c22777ArU2.A00(c22777ArU3);
                break;
            case 947264300:
                C2QD c2qd = (C2QD) obj;
                C22777ArU c22777ArU4 = (C22777ArU) c2qd.A01;
                C22777ArU c22777ArU5 = (C22777ArU) c2qd.A00;
                C18P.A1I(c22777ArU4, c22777ArU5);
                zA00 = c22777ArU4.A01(c22777ArU5);
                break;
            default:
                return null;
        }
        return Boolean.valueOf(zA00);
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        long j = this.A01;
        ImmutableList immutableList = this.A04;
        AbstractC93754aD.A1K(c44101wk, immutableList);
        C45141yZ c45141yZ = new C45141yZ();
        C2Q0 c2q0 = new C2Q0();
        c2q0.A07 = AbstractC10760Rg.A0W("SEARCH_HSCROLL_KEY", j);
        c2q0.A05 = immutableList;
        c2q0.A02 = AbstractC90174Ip.A0C(c44101wk, C25612BzQ.class, "HScrollSection");
        c2q0.A01 = AbstractC90174Ip.A0A(c44101wk, C25612BzQ.class, "HScrollSection");
        c2q0.A00 = AbstractC90174Ip.A0B(c44101wk, C25612BzQ.class, "HScrollSection");
        c45141yZ.A00.add(c2q0);
        return c45141yZ;
    }

    @Override // p000X.AbstractC874845h
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C25612BzQ c25612BzQ = (C25612BzQ) abstractC874845h;
                if (this.A05 == c25612BzQ.A05) {
                    FbUserSession fbUserSession = this.A02;
                    FbUserSession fbUserSession2 = c25612BzQ.A02;
                    if (fbUserSession != null) {
                        if (fbUserSession.equals(fbUserSession2)) {
                        }
                    } else if (fbUserSession2 != null) {
                        return false;
                    }
                    if (this.A01 == c25612BzQ.A01) {
                        C44811xz c44811xz = this.A03;
                        C44811xz c44811xz2 = c25612BzQ.A03;
                        if (c44811xz != null) {
                            if (!c44811xz.equals(c44811xz2)) {
                                return false;
                            }
                        } else if (c44811xz2 != null) {
                            return false;
                        }
                        if (this.A00 == c25612BzQ.A00) {
                            ImmutableList immutableList = this.A04;
                            ImmutableList immutableList2 = c25612BzQ.A04;
                            if (immutableList != null) {
                                if (!immutableList.equals(immutableList2)) {
                                    return false;
                                }
                            } else if (immutableList2 != null) {
                                return false;
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }
}
