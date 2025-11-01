package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* renamed from: X.BzJ */
/* loaded from: classes6.dex */
public final class C25605BzJ extends AbstractC874845h {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public CYW A02;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A03;

    public C25605BzJ() {
        super("CryptoKeysDeviceKeyListSection");
    }

    @Override // p000X.AbstractC90174Ip
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        String str;
        Object obj2;
        int i = c89744Gn.A01;
        if (i == 851046848) {
            C82803sj c82803sj = (C82803sj) obj;
            str = (String) c82803sj.A01;
            obj2 = c82803sj.A00;
        } else {
            if (i != 947264300) {
                if (i != 1463818325) {
                    return null;
                }
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C41681s6 c41681s6 = c1gf.A00;
                String str2 = (String) ((C2QO) obj).A01;
                C25605BzJ c25605BzJ = (C25605BzJ) c4aq;
                MigColorScheme migColorScheme = c25605BzJ.A01;
                boolean z = c25605BzJ.A03;
                AbstractC165637oT.A11(0, c41681s6, migColorScheme, str2);
                C2Q5 c2q5A0X = AbstractC22352AkD.A0X();
                C26u c26uA00 = C26D.A00(c41681s6);
                C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s6, false);
                c2heA0o.A2h(2132031889);
                c2heA0o.A2b();
                c2heA0o.A2V();
                c2heA0o.A2p(migColorScheme);
                AnonymousClass277 anonymousClass277 = AnonymousClass277.ALL;
                EnumC45451zD enumC45451zD = EnumC45451zD.A04;
                AbstractC22355AkG.A1F(c2heA0o, enumC45451zD);
                c2heA0o.A2D(true);
                AbstractC165607oQ.A1L(c26uA00, c2heA0o);
                C2HE c2heA0i = AbstractC22359AkK.A0i(c41681s6, str2, false);
                c2heA0i.A15(z ? -14737633 : migColorScheme.AeB());
                c2heA0i.A2d();
                c2heA0i.A2U();
                c2heA0i.A2p(migColorScheme);
                if (z) {
                    anonymousClass277 = AnonymousClass277.HORIZONTAL;
                }
                C18O.A13(c2heA0i, enumC45451zD, anonymousClass277);
                AbstractC165607oQ.A1L(c26uA00, c2heA0i);
                c2q5A0X.A03(c26uA00);
                return new C2Q6(c2q5A0X);
            }
            C2QD c2qd = (C2QD) obj;
            str = (String) c2qd.A01;
            obj2 = c2qd.A00;
        }
        C18P.A1I(str, obj2);
        return Boolean.valueOf(str.equals(obj2));
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) throws Resources.NotFoundException {
        int i;
        int i2;
        String strA0l;
        C2H9 c2h9A2N;
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A01;
        CYW cyw = this.A02;
        boolean z = this.A03;
        C24750yX.A0G(c44101wk, 0);
        AbstractC93764aE.A0j(1, fbUserSession, migColorScheme, cyw);
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        C51502Pv c51502PvA00 = C2Pu.A00(c44101wk);
        C26u c26uA01 = C26D.A01(c44101wk, null, 0);
        BZC bzcA05 = C25466Bx4.A05(c44101wk);
        bzcA05.A2P(fbUserSession);
        List list = cyw.A04;
        int size = list.size();
        String str = cyw.A01;
        Resources resourcesA09 = AbstractC165607oQ.A09(c44101wk);
        if (size == 1) {
            if (str == null) {
                i2 = 2132031887;
                strA0l = resourcesA09.getString(i2);
            } else {
                i = 2132031888;
                if (z) {
                    i = 2132031890;
                }
                strA0l = AbstractC93744aC.A0l(resourcesA09, str, i);
            }
        } else if (str == null) {
            i2 = 2132031891;
            strA0l = resourcesA09.getString(i2);
        } else {
            i = 2132031892;
            strA0l = AbstractC93744aC.A0l(resourcesA09, str, i);
        }
        bzcA05.A2Q(strA0l);
        bzcA05.A01.A08 = true;
        AbstractC165617oR.A1G(bzcA05, EnumC45451zD.A03);
        c26uA01.A2O(bzcA05);
        if (z) {
            c2h9A2N = null;
        } else {
            C2HE c2heA0o = AbstractC165607oQ.A0o(c44101wk, false);
            AbstractC22356AkH.A1N(c2heA0o, 2132031886);
            c2heA0o.A2p(migColorScheme);
            AbstractC22355AkG.A1F(c2heA0o, EnumC45451zD.A04);
            c2h9A2N = c2heA0o.A2N();
        }
        c26uA01.A2P(c2h9A2N);
        c51502PvA00.A04(c26uA01);
        c45131yYA0W.A00(c51502PvA00);
        C2Q1 c2q1A00 = C2Q0.A00(c44101wk);
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Iterable) list);
        C24750yX.A0C(immutableListCopyOf);
        c2q1A00.A06(immutableListCopyOf);
        return AbstractC22363AkO.A0R(c45131yYA0W, c44101wk, c2q1A00, C25605BzJ.class, "CryptoKeysDeviceKeyListSection");
    }

    @Override // p000X.AbstractC874845h
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C25605BzJ c25605BzJ = (C25605BzJ) abstractC874845h;
                MigColorScheme migColorScheme = this.A01;
                MigColorScheme migColorScheme2 = c25605BzJ.A01;
                if (migColorScheme != null) {
                    if (migColorScheme.equals(migColorScheme2)) {
                    }
                } else if (migColorScheme2 != null) {
                    return false;
                }
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = c25605BzJ.A00;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                if (this.A03 == c25605BzJ.A03) {
                    CYW cyw = this.A02;
                    CYW cyw2 = c25605BzJ.A02;
                    if (cyw != null) {
                        if (!cyw.equals(cyw2)) {
                            return false;
                        }
                    } else if (cyw2 != null) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }
}
