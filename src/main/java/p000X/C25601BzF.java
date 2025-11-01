package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.BzF, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25601BzF extends AbstractC874845h {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C27222Cqr A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public List A03;

    public C25601BzF() {
        super("LandingPageSection");
    }

    @Override // p000X.AbstractC90174Ip
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        C1GB c1gb;
        C1GB c1gb2;
        C1GB c1gb3;
        String str;
        if (c89744Gn.A01 != 1463818325) {
            return null;
        }
        C1GF c1gf = c89744Gn.A00;
        C4AQ c4aq = c1gf.A01;
        C41681s6 c41681s6 = c1gf.A00;
        E7L e7l = (E7L) ((C2QO) obj).A01;
        C25601BzF c25601BzF = (C25601BzF) c4aq;
        FbUserSession fbUserSession = c25601BzF.A00;
        C27222Cqr c27222Cqr = c25601BzF.A01;
        MigColorScheme migColorScheme = c25601BzF.A02;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, fbUserSession);
        int iA0A = AbstractC165627oS.A0A(c27222Cqr, migColorScheme, 2);
        C24750yX.A0G(e7l, 4);
        C2Q5 c2q5A0X = AbstractC22352AkD.A0X();
        int iIntValue = e7l.BO5().intValue();
        switch (iIntValue) {
            case 0:
                C25373BvZ c25373BvZ = new C25373BvZ();
                BX3 bx3 = new BX3(c25373BvZ, c41681s6, 0, 0);
                String[] strArr = {"coverPhotoRow"};
                bx3.A03 = strArr;
                BitSet bitSetA1D = AbstractC93734aB.A1D(zA0Q ? 1 : 0);
                bx3.A02 = bitSetA1D;
                bx3.A01 = c25373BvZ;
                bx3.A00 = c41681s6;
                bitSetA1D.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c25373BvZ.A00 = (C28060DKf) e7l;
                AbstractC93744aC.A1G(bx3, bitSetA1D, strArr, 0, zA0Q ? 1 : 0);
                c1gb3 = bx3.A01;
                C24750yX.A0C(c1gb3);
                c1gb2 = c1gb3;
                return AbstractC22354AkF.A0d(c1gb2, c2q5A0X);
            case 1:
                C25385Bvl c25385Bvl = new C25385Bvl();
                BX5 bx5 = new BX5(c25385Bvl, c41681s6, 0, 0);
                String[] strArr2 = {"colorScheme", "fbUserSession", "headerRow"};
                bx5.A03 = strArr2;
                BitSet bitSetA1D2 = AbstractC93734aB.A1D(iA0A);
                bx5.A02 = bitSetA1D2;
                bx5.A01 = c25385Bvl;
                bx5.A00 = c41681s6;
                bitSetA1D2.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c25385Bvl.A00 = fbUserSession;
                bitSetA1D2.set(zA0Q ? 1 : 0);
                c25385Bvl.A01 = (C28065DKk) e7l;
                bitSetA1D2.set(2);
                c25385Bvl.A02 = migColorScheme;
                AbstractC93744aC.A1G(bx5, bitSetA1D2, strArr2, 0, iA0A);
                c1gb3 = bx5.A01;
                C24750yX.A0C(c1gb3);
                c1gb2 = c1gb3;
                return AbstractC22354AkF.A0d(c1gb2, c2q5A0X);
            case 2:
                C28062DKh c28062DKh = (C28062DKh) e7l;
                C29Y c29y = C29X.A02;
                C24750yX.A0G(c28062DKh, 2);
                C24750yX.A0G(c29y, 4);
                C24334Be7 c24334Be7 = new C24334Be7();
                c24334Be7.A00 = fbUserSession;
                c24334Be7.A02 = c28062DKh;
                c24334Be7.A03 = migColorScheme;
                c24334Be7.A01 = c29y;
                c1gb = c24334Be7;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c1gb2 = c1gb;
                return AbstractC22354AkF.A0d(c1gb2, c2q5A0X);
            case 3:
                C25314Buc c25314Buc = new C25314Buc();
                BX6 bx6 = new BX6(c25314Buc, c41681s6, 0, 0);
                String[] strArr3 = {"colorScheme", "fbUserSession", "icebreakerClickListener", "icebreakerRow"};
                bx6.A03 = strArr3;
                BitSet bitSetA1D3 = AbstractC93734aB.A1D(4);
                bx6.A02 = bitSetA1D3;
                bx6.A01 = c25314Buc;
                bx6.A00 = c41681s6;
                bitSetA1D3.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c25314Buc.A00 = fbUserSession;
                bitSetA1D3.set(zA0Q ? 1 : 0);
                c25314Buc.A01 = (C28064DKj) e7l;
                bitSetA1D3.set(iA0A);
                c25314Buc.A03 = migColorScheme;
                bitSetA1D3.set(0);
                c25314Buc.A02 = c27222Cqr;
                AbstractC93744aC.A1G(bx6, bitSetA1D3, strArr3, 2, 4);
                c1gb3 = bx6.A01;
                C24750yX.A0C(c1gb3);
                c1gb2 = c1gb3;
                return AbstractC22354AkF.A0d(c1gb2, c2q5A0X);
            case 4:
                C28061DKg c28061DKg = (C28061DKg) e7l;
                C29Y c29y2 = C29X.A02;
                C24750yX.A0G(c28061DKg, 2);
                C24750yX.A0G(c29y2, 4);
                C24333Be6 c24333Be6 = new C24333Be6();
                c24333Be6.A00 = fbUserSession;
                c24333Be6.A02 = c28061DKg;
                c24333Be6.A03 = migColorScheme;
                c24333Be6.A01 = c29y2;
                c1gb = c24333Be6;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c1gb2 = c1gb;
                return AbstractC22354AkF.A0d(c1gb2, c2q5A0X);
            case 5:
                C25296Btx c25296Btx = new C25296Btx();
                BX7 bx7 = new BX7(c25296Btx, c41681s6, 0, 0);
                String[] strArr4 = {"colorScheme", "fbUserSession", "innerSectionRow"};
                bx7.A03 = strArr4;
                BitSet bitSetA1D4 = AbstractC93734aB.A1D(iA0A);
                bx7.A02 = bitSetA1D4;
                bx7.A01 = c25296Btx;
                bx7.A00 = c41681s6;
                bitSetA1D4.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c25296Btx.A00 = fbUserSession;
                bitSetA1D4.set(zA0Q ? 1 : 0);
                c25296Btx.A01 = (C28063DKi) e7l;
                bitSetA1D4.set(2);
                c25296Btx.A02 = migColorScheme;
                AbstractC93744aC.A1G(bx7, bitSetA1D4, strArr4, 0, iA0A);
                c1gb3 = bx7.A01;
                C24750yX.A0C(c1gb3);
                c1gb2 = c1gb3;
                return AbstractC22354AkF.A0d(c1gb2, c2q5A0X);
            default:
                switch (iIntValue) {
                    case 1:
                        str = "HEADER";
                        break;
                    case 2:
                        str = "SECTION_HEADER";
                        break;
                    case 3:
                        str = "ICE_BREAKER";
                        break;
                    case 4:
                        str = "SECTION_CONTENT";
                        break;
                    case 5:
                        str = "INNER_SECTION";
                        break;
                    case 6:
                        str = "CTA";
                        break;
                    default:
                        str = "COVER_PHOTO";
                        break;
                }
                throw AnonymousClass001.A0L(AbstractC10760Rg.A0k("Row type ", str, AnonymousClass000.A00(22)));
        }
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        List list = this.A03;
        C45131yY c45131yYA0N = AbstractC22355AkG.A0N(list, 2);
        C2Q1 c2q1A0U = AbstractC22353AkE.A0U(c44101wk, list);
        c2q1A0U.A05(AbstractC90174Ip.A07(c44101wk, C25601BzF.class, "LandingPageSection"));
        c45131yYA0N.A00(c2q1A0U);
        C45141yZ c45141yZ = c45131yYA0N.A00;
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
                C25601BzF c25601BzF = (C25601BzF) abstractC874845h;
                MigColorScheme migColorScheme = this.A02;
                MigColorScheme migColorScheme2 = c25601BzF.A02;
                if (migColorScheme == null) {
                    if (migColorScheme2 != null) {
                        return false;
                    }
                }
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = c25601BzF.A00;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                C27222Cqr c27222Cqr = this.A01;
                C27222Cqr c27222Cqr2 = c25601BzF.A01;
                if (c27222Cqr != null) {
                    if (!c27222Cqr.equals(c27222Cqr2)) {
                        return false;
                    }
                } else if (c27222Cqr2 != null) {
                    return false;
                }
                List list = this.A03;
                List list2 = c25601BzF.A03;
                if (list != null) {
                    if (!list.equals(list2)) {
                        return false;
                    }
                } else if (list2 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }
}
