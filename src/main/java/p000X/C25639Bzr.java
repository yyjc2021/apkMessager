package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphservice.interfaces.PaginableList;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

@Deprecated
/* renamed from: X.Bzr, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25639Bzr extends AbstractC874845h {
    public static final EnumC36982HgW A08 = EnumC36982HgW.UNSET;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public PaginableList A02;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A03;

    @Comparable(type = 12)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C89744Gn A04;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A05;

    @Comparable(type = 12)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C89744Gn A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC36982HgW A07;

    public C25639Bzr() {
        super("PaginableListSection");
        this.A07 = A08;
        this.A00 = 5;
        this.A01 = 10;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0U(AbstractC64162vT abstractC64162vT, AbstractC64162vT abstractC64162vT2) {
        ((C25513Bxp) abstractC64162vT2).A00 = ((C25513Bxp) abstractC64162vT).A00;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0a(C44101wk c44101wk) {
        ((C25513Bxp) super.A03).A00 = true;
    }

    @Override // p000X.AbstractC90174Ip
    public boolean A0h(AbstractC874845h abstractC874845h, AbstractC874845h abstractC874845h2) {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        C25623Bzb c25623Bzb;
        C25513Bxp c25513Bxp = (C25513Bxp) super.A03;
        PaginableList paginableList = this.A02;
        C89744Gn c89744Gn = this.A06;
        C89744Gn c89744Gn2 = this.A04;
        C89744Gn c89744Gn3 = this.A05;
        C1GB c1gb = this.A03;
        EnumC36982HgW enumC36982HgW = this.A07;
        int i = this.A01;
        int i2 = this.A00;
        boolean z = c25513Bxp.A00;
        FbUserSession fbUserSessionA0N = AbstractC22358AkJ.A0N(c44101wk.A0C);
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        if (z) {
            C38746IXj c38746IXj = new C38746IXj();
            c38746IXj.A05 = paginableList;
            c38746IXj.A0F = enumC36982HgW;
            c38746IXj.A0B = c89744Gn2;
            c38746IXj.A08 = c89744Gn;
            c38746IXj.A07 = c89744Gn3;
            c38746IXj.A06 = AbstractC165627oS.A0U(c1gb);
            c38746IXj.A01 = i2;
            c38746IXj.A02 = i;
            c38746IXj.A0H = true;
            c38746IXj.A00 = 1;
            c38746IXj.A0I = false;
            C52052Sj c52052SjA0H = c38746IXj.A0E;
            if (c52052SjA0H == null) {
                c52052SjA0H = AbstractC90174Ip.A0H(c38746IXj, c44101wk, 388289342);
            }
            c38746IXj.A0E = c52052SjA0H;
            C52052Sj c52052SjA0H2 = c38746IXj.A0C;
            if (c52052SjA0H2 == null) {
                c52052SjA0H2 = AbstractC90174Ip.A0H(c38746IXj, c44101wk, -684146657);
            }
            c38746IXj.A0C = c52052SjA0H2;
            C52052Sj c52052SjA0H3 = c38746IXj.A0D;
            if (c52052SjA0H3 == null) {
                c52052SjA0H3 = AbstractC90174Ip.A0H(c38746IXj, c44101wk, -323305309);
            }
            c38746IXj.A0D = c52052SjA0H3;
            c25623Bzb = c38746IXj;
        } else {
            C25623Bzb c25623Bzb2 = new C25623Bzb();
            c25623Bzb2.A03 = fbUserSessionA0N;
            c25623Bzb2.A04 = paginableList;
            c25623Bzb2.A06 = c89744Gn2;
            c25623Bzb2.A08 = c89744Gn;
            c25623Bzb2.A07 = c89744Gn3;
            c25623Bzb2.A05 = AbstractC165627oS.A0U(c1gb);
            c25623Bzb2.A02 = i;
            c25623Bzb2.A01 = i2;
            c25623Bzb2.A09 = true;
            c25623Bzb2.A00 = 1;
            c25623Bzb = c25623Bzb2;
        }
        c45131yYA0W.A01(c25623Bzb);
        return c45131yYA0W.A00;
    }

    @Override // p000X.AbstractC874845h
    public /* bridge */ /* synthetic */ AbstractC64162vT A0j() {
        return new C25513Bxp();
    }

    @Override // p000X.AbstractC874845h
    public /* bridge */ /* synthetic */ AbstractC874845h A0k(boolean z) {
        C25639Bzr c25639Bzr = (C25639Bzr) super.A0k(z);
        c25639Bzr.A03 = AbstractC93754aD.A0R(c25639Bzr.A03);
        if (!z) {
            ((AbstractC874845h) c25639Bzr).A03 = new C25513Bxp();
        }
        return c25639Bzr;
    }

    @Override // p000X.AbstractC874845h
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C25639Bzr c25639Bzr = (C25639Bzr) abstractC874845h;
                EnumC36982HgW enumC36982HgW = this.A07;
                EnumC36982HgW enumC36982HgW2 = c25639Bzr.A07;
                if (enumC36982HgW != null) {
                    if (enumC36982HgW.equals(enumC36982HgW2)) {
                    }
                } else if (enumC36982HgW2 != null) {
                    return false;
                }
                C89744Gn c89744Gn = this.A04;
                C89744Gn c89744Gn2 = c25639Bzr.A04;
                if (c89744Gn != null) {
                    if (!c89744Gn.isEquivalentTo(c89744Gn2)) {
                        return false;
                    }
                } else if (c89744Gn2 != null) {
                    return false;
                }
                C89744Gn c89744Gn3 = this.A05;
                C89744Gn c89744Gn4 = c25639Bzr.A05;
                if (c89744Gn3 != null) {
                    if (!c89744Gn3.isEquivalentTo(c89744Gn4)) {
                        return false;
                    }
                } else if (c89744Gn4 != null) {
                    return false;
                }
                C89744Gn c89744Gn5 = this.A06;
                C89744Gn c89744Gn6 = c25639Bzr.A06;
                if (c89744Gn5 != null) {
                    if (!c89744Gn5.isEquivalentTo(c89744Gn6)) {
                        return false;
                    }
                } else if (c89744Gn6 != null) {
                    return false;
                }
                C1GB c1gb = this.A03;
                C1GB c1gb2 = c25639Bzr.A03;
                if (c1gb != null) {
                    if (!C82753sd.A05(c1gb, c1gb2, z)) {
                        return false;
                    }
                } else if (c1gb2 != null) {
                    return false;
                }
                if (this.A00 == c25639Bzr.A00 && this.A01 == c25639Bzr.A01) {
                    PaginableList paginableList = this.A02;
                    PaginableList paginableList2 = c25639Bzr.A02;
                    if (paginableList != null) {
                        if (!paginableList.equals(paginableList2)) {
                            return false;
                        }
                    } else if (paginableList2 != null) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }
}
