package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphservice.interfaces.PaginableList;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.EzH, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32117EzH extends AbstractC874845h {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C33842Fwk A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ENZ A03;

    public C32117EzH() {
        super("PageContactsListSection");
    }

    public static C58462jc A00(List list) {
        return ((C58462jc) list.get(0)).A10();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01ea  */
    @Override // p000X.AbstractC90174Ip
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        C58462jc c58462jcA00;
        MigColorScheme migColorScheme;
        int intValue;
        C58462jc c58462jc;
        C58462jc c58462jcA0K;
        ImmutableList immutableListA1J;
        boolean zEquals;
        Object objA0K;
        C58462jc c58462jcA0K2;
        ImmutableList immutableListA1J2;
        C45131yY c45131yYA0W;
        HT4 ht4A0P;
        PaginableList paginableListA0E;
        switch (c89744Gn.A01) {
            case 239257522:
                C2QO c2qo = (C2QO) obj;
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C41681s6 c41681s6 = c1gf.A00;
                int i = c2qo.A00;
                FVA fva = (FVA) c2qo.A01;
                C32117EzH c32117EzH = (C32117EzH) c4aq;
                FbUserSession fbUserSession = c32117EzH.A00;
                C33842Fwk c33842Fwk = c32117EzH.A01;
                if (fva == null || (c58462jc = fva.A00) == null || (c58462jcA0K = C18N.A0K(c58462jc, -2140152721, 1065359590)) == null || (immutableListA1J = c58462jcA0K.A1J(859421598)) == null || immutableListA1J.size() != 1) {
                    c58462jcA00 = null;
                    migColorScheme = null;
                    intValue = 0;
                } else {
                    c58462jcA00 = A00(immutableListA1J);
                    migColorScheme = fva.A01;
                    intValue = c58462jc.getIntValue(1949198463);
                }
                C2Q5 c2q5 = new C2Q5();
                Ex6 ex6 = new Ex6();
                C31832Eu7 c31832Eu7 = new C31832Eu7(ex6, c41681s6, 0, 0);
                String[] strArr = {"colorScheme", "contactModel", "fbUserSession", "index", "pageContactsItemClickListener", "unreadCount"};
                c31832Eu7.A03 = strArr;
                BitSet bitSetA1D = AbstractC93734aB.A1D(6);
                c31832Eu7.A02 = bitSetA1D;
                c31832Eu7.A01 = ex6;
                c31832Eu7.A00 = c41681s6;
                bitSetA1D.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                ex6.A02 = fbUserSession;
                bitSetA1D.set(2);
                ex6.A00 = i;
                bitSetA1D.set(3);
                ex6.A03 = c58462jcA00;
                bitSetA1D.set(1);
                ex6.A01 = intValue;
                bitSetA1D.set(5);
                ex6.A04 = c33842Fwk;
                bitSetA1D.set(4);
                ex6.A05 = migColorScheme;
                AbstractC93744aC.A1G(c31832Eu7, bitSetA1D, strArr, 0, 6);
                return AbstractC22354AkF.A0d(c31832Eu7.A01, c2q5);
            case 1048520160:
                C82803sj c82803sj = (C82803sj) obj;
                FVA fva2 = (FVA) c82803sj.A01;
                FVA fva3 = (FVA) c82803sj.A00;
                zEquals = false;
                if (fva2 != null && fva3 != null && A00(C18N.A0K(fva2.A00, -2140152721, 1065359590).A1J(859421598)).A0l().equals(A00(C18N.A0K(fva3.A00, -2140152721, 1065359590).A1J(859421598)).A0l()) && fva2.A01.equals(fva3.A01)) {
                    zEquals = true;
                    break;
                }
                break;
            case 1171108835:
                C2QD c2qd = (C2QD) obj;
                FVA fva4 = (FVA) c2qd.A01;
                FVA fva5 = (FVA) c2qd.A00;
                C58462jc c58462jc2 = fva4.A00;
                C58462jc c58462jc3 = fva5.A00;
                zEquals = true;
                if (c58462jc2 != null) {
                    if (c58462jc3 == null) {
                        zEquals = false;
                        break;
                    } else {
                        C58462jc c58462jcA0K3 = C18N.A0K(c58462jc2, -2140152721, 1065359590);
                        if (c58462jcA0K3 == null || (c58462jcA0K2 = C18N.A0K(c58462jc3, -2140152721, 1065359590)) == null) {
                            if (c58462jcA0K3 == null) {
                                objA0K = C18N.A0K(c58462jc3, -2140152721, 1065359590);
                                if (objA0K != null) {
                                }
                            }
                            zEquals = false;
                        } else {
                            ImmutableList immutableListA1J3 = c58462jcA0K3.A1J(859421598);
                            if (immutableListA1J3 == null || (immutableListA1J2 = c58462jcA0K2.A1J(859421598)) == null) {
                                if (immutableListA1J3 == null) {
                                    objA0K = c58462jcA0K2.A1J(859421598);
                                    if (objA0K != null) {
                                    }
                                }
                                zEquals = false;
                            } else if (immutableListA1J3.isEmpty() || immutableListA1J2.isEmpty()) {
                                if (!immutableListA1J3.isEmpty() || !immutableListA1J2.isEmpty()) {
                                }
                            } else if (A00(immutableListA1J3) == null || A00(immutableListA1J2) == null) {
                                if (A00(immutableListA1J3) == null) {
                                    objA0K = A00(immutableListA1J2);
                                    if (objA0K != null) {
                                    }
                                }
                                zEquals = false;
                            } else if (A00(immutableListA1J3).A0m() != null && A00(immutableListA1J2).A0m() != null) {
                                zEquals = A00(immutableListA1J3).A0m().equals(A00(immutableListA1J2).A0m());
                                break;
                            } else {
                                if (A00(immutableListA1J3).A0m() == null) {
                                    objA0K = A00(immutableListA1J2).A0m();
                                    if (objA0K != null) {
                                    }
                                }
                                zEquals = false;
                            }
                        }
                    }
                } else if (c58462jc3 != null) {
                }
                break;
            case 1935729872:
                JTJ jtj = (JTJ) obj;
                C1GF c1gf2 = c89744Gn.A00;
                C4AQ c4aq2 = c1gf2.A01;
                C44101wk c44101wk = (C44101wk) c1gf2.A00;
                HT4 ht4 = (HT4) jtj.A03;
                EnumC36982HgW enumC36982HgW = jtj.A00;
                EnumC46569MFw enumC46569MFw = jtj.A01;
                Throwable th = jtj.A04;
                MigColorScheme migColorScheme2 = ((C32117EzH) c4aq2).A02;
                C0NH c0nhA0D = C18O.A0D();
                C33838Fwg c33838Fwg = (C33838Fwg) C272118f.A01(99582);
                if (enumC46569MFw == null) {
                    c45131yYA0W = AbstractC22352AkD.A0W();
                } else {
                    int iOrdinal = enumC46569MFw.ordinal();
                    if (iOrdinal == 0 || iOrdinal == 1) {
                        c45131yYA0W = AbstractC22352AkD.A0W();
                        C51502Pv c51502PvA00 = C2Pu.A00(c44101wk);
                        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c44101wk, null);
                        AbstractC165617oR.A1A(anonymousClass273A01);
                        ECL.A0L(c44101wk, anonymousClass273A01, migColorScheme2);
                        c51502PvA00.A05(anonymousClass273A01.A00);
                        c45131yYA0W.A00(c51502PvA00);
                    } else {
                        if (iOrdinal == 3) {
                            c0nhA0D.DBI("PageContactsListSection", AnonymousClass001.A0Z(th, "Download error: ", AnonymousClass001.A0k()));
                        } else if (iOrdinal == 2) {
                            c45131yYA0W = AbstractC22352AkD.A0W();
                            if (ht4 != null && (ht4A0P = ECF.A0P(ht4, C58462jc.class, -2009495093)) != null && (paginableListA0E = ht4A0P.A0E("latest_messenger_threads_connection", C58462jc.class, -435755371)) != null) {
                                ImmutableList immutableList = paginableListA0E.list;
                                ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                                for (int i2 = 0; i2 < immutableList.size(); i2++) {
                                    if (immutableList.get(i2) != 0) {
                                        C58462jc c58462jc4 = (C58462jc) immutableList.get(i2);
                                        FVA fva6 = new FVA();
                                        fva6.A00 = c58462jc4;
                                        fva6.A01 = migColorScheme2;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        builderA0x.add((Object) fva6);
                                    }
                                }
                                PaginableList paginableListWithMetadata = PaginableList.withMetadata(builderA0x.build(), paginableListA0E);
                                int size = paginableListA0E.list.size();
                                synchronized (c33838Fwg) {
                                    c33838Fwg.A00.set(size);
                                }
                                C38746IXj c38746IXj = new C38746IXj();
                                c38746IXj.A05 = paginableListWithMetadata;
                                c38746IXj.A0B = AbstractC90174Ip.A0C(c44101wk, C32117EzH.class, "PageContactsListSection");
                                c38746IXj.A0H = true;
                                AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c44101wk, null);
                                AbstractC165617oR.A1A(anonymousClass273A012);
                                ECL.A0L(c44101wk, anonymousClass273A012, migColorScheme2);
                                c38746IXj.A06 = AbstractC165627oS.A0U(anonymousClass273A012.A00);
                                c38746IXj.A01 = 10;
                                c38746IXj.A08 = AbstractC90174Ip.A08(c44101wk, C32117EzH.class, "PageContactsListSection");
                                c38746IXj.A0F = enumC36982HgW;
                                c38746IXj.A02 = 25;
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
                                c45131yYA0W.A01(c38746IXj);
                            }
                        }
                        c45131yYA0W = AbstractC22352AkD.A0W();
                    }
                }
                return c45131yYA0W.A00;
            default:
                return null;
        }
        return Boolean.valueOf(zEquals);
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        ENZ enz = this.A03;
        C45141yZ c45141yZ = new C45141yZ();
        C38738IXb c38738IXb = new C38738IXb();
        c38738IXb.A04 = enz;
        c38738IXb.A01 = AbstractC90174Ip.A06(c44101wk, C32117EzH.class, "PageContactsListSection");
        c45141yZ.A00.add(c38738IXb);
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
                C32117EzH c32117EzH = (C32117EzH) abstractC874845h;
                MigColorScheme migColorScheme = this.A02;
                MigColorScheme migColorScheme2 = c32117EzH.A02;
                if (migColorScheme == null) {
                    if (migColorScheme2 != null) {
                        return false;
                    }
                }
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = c32117EzH.A00;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                C33842Fwk c33842Fwk = this.A01;
                C33842Fwk c33842Fwk2 = c32117EzH.A01;
                if (c33842Fwk != null) {
                    if (!c33842Fwk.equals(c33842Fwk2)) {
                        return false;
                    }
                } else if (c33842Fwk2 != null) {
                    return false;
                }
                ENZ enz = this.A03;
                ENZ enz2 = c32117EzH.A03;
                if (enz != null) {
                    if (!enz.equals(enz2)) {
                        return false;
                    }
                } else if (enz2 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }
}
