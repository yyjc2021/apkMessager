package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphservice.interfaces.PaginableList;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Bzb, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25623Bzb extends AbstractC874845h {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public PaginableList A04;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A05;

    @Comparable(type = 12)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C89744Gn A06;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A07;

    @Comparable(type = 12)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C89744Gn A08;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A09;

    public C25623Bzb() {
        super("PaginableInternalListSection");
        this.A09 = true;
        this.A00 = 1;
        this.A01 = 5;
        this.A02 = 10;
    }

    @Override // p000X.AbstractC90174Ip
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        if (c89744Gn.A01 != 1463818325) {
            return null;
        }
        C48024MsH c48024MsH = (C48024MsH) obj;
        C1GF c1gf = c89744Gn.A00;
        C4AQ c4aq = c1gf.A01;
        C44101wk c44101wk = (C44101wk) c1gf.A00;
        EnumC46569MFw enumC46569MFw = c48024MsH.A00;
        ImmutableList immutableList = c48024MsH.A01;
        C25623Bzb c25623Bzb = (C25623Bzb) c4aq;
        C89744Gn c89744Gn2 = c25623Bzb.A08;
        C89744Gn c89744Gn3 = c25623Bzb.A06;
        C89744Gn c89744Gn4 = c25623Bzb.A07;
        C1GB c1gb = c25623Bzb.A05;
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        C2Q0 c2q0 = new C2Q0();
        c2q0.A05 = immutableList;
        c2q0.A02 = c89744Gn3;
        c2q0.A01 = c89744Gn2;
        c2q0.A00 = c89744Gn4;
        c45131yYA0W.A01(c2q0);
        if (enumC46569MFw == EnumC46569MFw.DOWNLOADING_STATE) {
            C51502Pv c51502PvA00 = C2Pu.A00(c44101wk);
            if (c1gb == null) {
                C1287364s c1287364sA05 = C1287264r.A05(c44101wk);
                c1287364sA05.A0D();
                c1gb = c1287364sA05.A01;
            }
            c51502PvA00.A05(c1gb);
            c51502PvA00.A06(false);
            AbstractC22354AkF.A1P(c45131yYA0W, c51502PvA00);
        }
        return c45131yYA0W.A00;
    }

    @Override // p000X.AbstractC90174Ip
    public boolean A0h(AbstractC874845h abstractC874845h, AbstractC874845h abstractC874845h2) {
        return true;
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        FbUserSession fbUserSession = this.A03;
        PaginableList paginableList = this.A04;
        int i = this.A02;
        int i2 = this.A01;
        boolean z = this.A09;
        int i3 = this.A00;
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        C46169Lse c46169Lse = new C46169Lse();
        c46169Lse.A03 = fbUserSession;
        c46169Lse.A04 = paginableList;
        c46169Lse.A02 = i;
        c46169Lse.A01 = i2;
        c46169Lse.A07 = z;
        c46169Lse.A00 = i3;
        c46169Lse.A05 = AbstractC90174Ip.A07(c44101wk, C25623Bzb.class, "PaginableInternalListSection");
        c45131yYA0W.A01(c46169Lse);
        return c45131yYA0W.A00;
    }

    @Override // p000X.AbstractC874845h
    public /* bridge */ /* synthetic */ AbstractC874845h A0k(boolean z) {
        C25623Bzb c25623Bzb = (C25623Bzb) super.A0k(z);
        c25623Bzb.A05 = AbstractC93754aD.A0R(c25623Bzb.A05);
        return c25623Bzb;
    }

    @Override // p000X.AbstractC874845h
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C25623Bzb c25623Bzb = (C25623Bzb) abstractC874845h;
                if (this.A09 == c25623Bzb.A09) {
                    C89744Gn c89744Gn = this.A06;
                    C89744Gn c89744Gn2 = c25623Bzb.A06;
                    if (c89744Gn != null) {
                        if (c89744Gn.isEquivalentTo(c89744Gn2)) {
                        }
                    } else if (c89744Gn2 != null) {
                        return false;
                    }
                    FbUserSession fbUserSession = this.A03;
                    FbUserSession fbUserSession2 = c25623Bzb.A03;
                    if (fbUserSession != null) {
                        if (!fbUserSession.equals(fbUserSession2)) {
                            return false;
                        }
                    } else if (fbUserSession2 != null) {
                        return false;
                    }
                    if (this.A00 == c25623Bzb.A00) {
                        C89744Gn c89744Gn3 = this.A07;
                        C89744Gn c89744Gn4 = c25623Bzb.A07;
                        if (c89744Gn3 != null) {
                            if (!c89744Gn3.isEquivalentTo(c89744Gn4)) {
                                return false;
                            }
                        } else if (c89744Gn4 != null) {
                            return false;
                        }
                        C89744Gn c89744Gn5 = this.A08;
                        C89744Gn c89744Gn6 = c25623Bzb.A08;
                        if (c89744Gn5 != null) {
                            if (!c89744Gn5.isEquivalentTo(c89744Gn6)) {
                                return false;
                            }
                        } else if (c89744Gn6 != null) {
                            return false;
                        }
                        C1GB c1gb = this.A05;
                        C1GB c1gb2 = c25623Bzb.A05;
                        if (c1gb != null) {
                            if (!C82753sd.A05(c1gb, c1gb2, z)) {
                                return false;
                            }
                        } else if (c1gb2 != null) {
                            return false;
                        }
                        if (this.A01 == c25623Bzb.A01 && this.A02 == c25623Bzb.A02) {
                            PaginableList paginableList = this.A04;
                            PaginableList paginableList2 = c25623Bzb.A04;
                            if (paginableList != null) {
                                if (!paginableList.equals(paginableList2)) {
                                    return false;
                                }
                            } else if (paginableList2 != null) {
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
