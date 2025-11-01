package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R;
import com.facebook.orca.R$style.C01942;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IXW extends AbstractC874845h {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C40591JKh A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EnumC46569MFw A02;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A03;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableSet A04;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A05;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A06;

    public IXW() {
        super("StickersListGroupSection");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:55:0x013f A[PHI: r10
      0x013f: PHI (r10v5 java.lang.String) = (r10v0 java.lang.String), (r10v6 java.lang.String) binds: [B:54:0x013d, B:52:0x0139] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0153 A[PHI: r10
      0x0153: PHI (r10v1 java.lang.String) = (r10v0 java.lang.String), (r10v5 java.lang.String), (r10v5 java.lang.String) binds: [B:54:0x013d, B:56:0x014b, B:58:0x0151] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0157 A[PHI: r9 r10
      0x0157: PHI (r9v2 java.lang.String) = (r9v0 java.lang.String), (r9v3 java.lang.String) binds: [B:60:0x0155, B:58:0x0151] A[DONT_GENERATE, DONT_INLINE]
      0x0157: PHI (r10v3 java.lang.String) = (r10v1 java.lang.String), (r10v5 java.lang.String) binds: [B:60:0x0155, B:58:0x0151] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.AbstractC90174Ip
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        String str;
        String strA0n;
        String strA0n2;
        String strA0n3;
        C58462jc c58462jcA13;
        boolean zAreEqual;
        switch (c89744Gn.A01) {
            case -409511959:
                C4AQ c4aq = c89744Gn.A00.A01;
                Object[] objArr = c89744Gn.A03;
                Object objA1I = AbstractC36435HSq.A1I(objArr);
                String str2 = (String) objArr[1];
                C40591JKh c40591JKh = ((IXW) c4aq).A01;
                AbstractC93764aE.A0j(1, c40591JKh, objA1I, str2);
                C37774HxE c37774HxE = c40591JKh.A00;
                Context context = c37774HxE.getContext();
                if (context != null) {
                    C42028Ju8 c42028Ju8 = (C42028Ju8) C273418w.A0D(c37774HxE.A09);
                    if (c37774HxE.A01 == null) {
                        C18N.A1A();
                        throw C0RU.createAndThrow();
                    }
                    C42028Ju8.A05(c42028Ju8, "avatar_stickers_list", "sticker_click");
                    C273418w.A0G(c37774HxE.A0D);
                    C41582Jjy c41582Jjy = (C41582Jjy) C273418w.A0D(c37774HxE.A0E);
                    FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
                    JPZ jpz = new JPZ(context, c41582Jjy);
                    C24750yX.A0G(fbUserSessionA08, 0);
                    C2CD c2cdA00 = C2CD.A00(C0C4.A04(str2));
                    if (c2cdA00 != null) {
                        C4AG c4agA09 = ((C2DT) C272118f.A01(32785)).A09(c2cdA00, C41582Jjy.A01);
                        if (c4agA09 != null) {
                            c4agA09.DDv(new C37848Hyn(0, context, jpz, c41582Jjy), C273418w.A0E(c41582Jjy.A00));
                            return null;
                        }
                    }
                }
                return null;
            case 239257522:
                C2QO c2qo = (C2QO) obj;
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq2 = c1gf.A01;
                C44101wk c44101wk = (C44101wk) c1gf.A00;
                int i = c2qo.A00;
                C58462jc c58462jc = (C58462jc) c2qo.A01;
                IXW ixw = (IXW) c4aq2;
                FbUserSession fbUserSession = ixw.A00;
                boolean z = ixw.A06;
                C24750yX.A0G(c44101wk, 0);
                AbstractC22360AkL.A1N(fbUserSession, c58462jc);
                C58462jc c58462jcA14 = c58462jc.A14();
                String strA0m = c58462jcA14 != null ? c58462jcA14.A0m() : null;
                str = "";
                if (strA0m == null) {
                    strA0m = "";
                }
                if (c58462jcA14 == null || (c58462jcA13 = c58462jcA14.A13()) == null || (strA0n = c58462jcA13.A0n()) == null) {
                    strA0n = "";
                    if (c58462jcA14 != null) {
                        HT4 ht4A0J = C18N.A0J(c58462jcA14, C58462jc.class, -457128021, 1286822468);
                        if (ht4A0J == null || (strA0n2 = ht4A0J.A0n()) == null) {
                            strA0n2 = "";
                            if (c58462jcA14 != null) {
                                String strA0s = c58462jcA14.A0s();
                                str = strA0s != null ? strA0s : "";
                                HT4 ht4A0J2 = C18N.A0J(c58462jcA14, C58462jc.class, -1421463617, 1021618906);
                                if (ht4A0J2 != null && (strA0n3 = ht4A0J2.A0n()) != null) {
                                    if (C18N.A1V(C1DO.A0A, C1CO.A08(), 36316778871402010L)) {
                                        strA0n = strA0n3;
                                    }
                                }
                            }
                        }
                    }
                }
                C2Q5 c2q5 = new C2Q5();
                C25357BvJ c25357BvJ = new C25357BvJ();
                IGF igf = new IGF(c25357BvJ, c44101wk, 0, 0);
                igf.A03 = new String[]{"fbUserSession", "index", "thumbnailUri"};
                BitSet bitSetA1D = AbstractC93734aB.A1D(3);
                igf.A02 = bitSetA1D;
                igf.A00 = c25357BvJ;
                igf.A01 = c44101wk;
                bitSetA1D.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c25357BvJ.A01 = fbUserSession;
                bitSetA1D.set(0);
                c25357BvJ.A02 = strA0n;
                bitSetA1D.set(2);
                c25357BvJ.A00 = i & 3;
                bitSetA1D.set(1);
                igf.A1a(AbstractC90174Ip.A0F(c44101wk, IXW.class, "StickersListGroupSection", new Object[]{strA0m, strA0n2}, -409511959));
                igf.A2L(str);
                igf.A28(z ? "android.widget.Button" : null);
                AbstractC88894Cm.A05(igf.A02, igf.A03, 3);
                igf.A0D();
                return AbstractC22354AkF.A0d(igf.A00, c2q5);
            case 851046848:
                C82803sj c82803sj = (C82803sj) obj;
                C58462jc c58462jc2 = (C58462jc) c82803sj.A01;
                C58462jc c58462jc3 = (C58462jc) c82803sj.A00;
                if (c58462jc2 != null && c58462jc3 != null) {
                    C58462jc c58462jcA142 = c58462jc2.A14();
                    C58462jc c58462jcA143 = c58462jc3.A14();
                    if (c58462jcA142 != null && c58462jcA143 != null) {
                        C58462jc c58462jcA132 = c58462jcA142.A13();
                        C58462jc c58462jcA133 = c58462jcA143.A13();
                        String strA0n4 = c58462jcA133;
                        strA0n4 = c58462jcA133;
                        String str3 = c58462jcA132;
                        str3 = c58462jcA132;
                        if (c58462jcA132 != null && c58462jcA133 != null) {
                            String strA0n5 = c58462jcA132.A0n();
                            strA0n4 = c58462jcA133.A0n();
                            str3 = strA0n5;
                        }
                        zAreEqual = C24750yX.areEqual(str3, strA0n4);
                        break;
                    } else {
                        zAreEqual = C24750yX.areEqual(c58462jcA142, c58462jcA143);
                        break;
                    }
                } else {
                    zAreEqual = C24750yX.areEqual(c58462jc2, c58462jc3);
                    break;
                }
            case 947264300:
                C2QD c2qd = (C2QD) obj;
                C58462jc c58462jc4 = (C58462jc) c2qd.A01;
                C58462jc c58462jc5 = (C58462jc) c2qd.A00;
                if (c58462jc4 != null && c58462jc5 != null) {
                    C58462jc c58462jcA0K = C18N.A0K(c58462jc4, 1634011452, 157289253);
                    C58462jc c58462jcA0K2 = C18N.A0K(c58462jc5, 1634011452, 157289253);
                    String strA0m2 = c58462jcA0K2;
                    strA0m2 = c58462jcA0K2;
                    String str4 = c58462jcA0K;
                    str4 = c58462jcA0K;
                    if (c58462jcA0K != null && c58462jcA0K2 != null) {
                        String strA0m3 = c58462jcA0K.A0m();
                        strA0m2 = c58462jcA0K2.A0m();
                        str4 = strA0m3;
                    }
                    zAreEqual = C24750yX.areEqual(str4, strA0m2);
                    break;
                } else {
                    zAreEqual = C24750yX.areEqual(c58462jc4, c58462jc5);
                    break;
                }
            default:
                return null;
        }
        return Boolean.valueOf(zAreEqual);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        ImmutableList immutableListBuild;
        ImmutableList immutableListM410of;
        C4DK c4dk;
        C58462jc c58462jcA0K;
        boolean z = this.A05;
        ImmutableList immutableList = this.A03;
        ImmutableSet immutableSet = this.A04;
        EnumC46569MFw enumC46569MFw = this.A02;
        C24750yX.A0G(c44101wk, 0);
        C24750yX.A0G(immutableList, 2);
        C18O.A1M(immutableSet, 3, enumC46569MFw);
        FbNetworkManager fbNetworkManager = (FbNetworkManager) C272118f.A01(65824);
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        int iOrdinal = enumC46569MFw.ordinal();
        if (iOrdinal != 2) {
            if (iOrdinal == 3) {
                int i = fbNetworkManager.A0R() ? 2132023194 : 2132029133;
                C51502Pv c51502PvA00 = C2Pu.A00(new C44101wk(c44101wk));
                c51502PvA00.A03();
                C38380IJd c38380IJdA05 = IVF.A05(c44101wk);
                c38380IJdA05.A01.A00 = 16;
                c38380IJdA05.A2P(i);
                IVF ivf = c38380IJdA05.A01;
                ivf.A01 = C01942._name_removed__res_0x7f1f046a;
                ivf.A04 = true;
                c51502PvA00.A05(c38380IJdA05.A2N());
                c45131yYA0W.A01(c51502PvA00.A01());
            }
        } else if (z) {
            ImmutableList.Builder builder = ImmutableList.builder();
            C4GG c4ggA0e = C18N.A0e(immutableList);
            while (c4ggA0e.hasNext()) {
                builder.addAll(((C32978FgW) c4ggA0e.next()).A01);
            }
            ImmutableList immutableListA01 = C1C4.A01(builder);
            int size = immutableListA01.size();
            if (size == 0) {
                immutableListBuild = ImmutableList.m410of();
            } else {
                C58462jc c58462jc = (C58462jc) immutableListA01.get(0);
                C58462jc c58462jcA0K2 = C18N.A0K(c58462jc, 1634011452, 157289253);
                String strA0m = c58462jcA0K2 != null ? c58462jcA0K2.A0m() : null;
                ImmutableList.Builder builder2 = ImmutableList.builder();
                builder2.add((Object) c58462jc);
                int i2 = 1;
                while (i2 < size) {
                    C58462jc c58462jc2 = (C58462jc) immutableListA01.get(i2);
                    C58462jc c58462jcA0K3 = C18N.A0K(c58462jc2, 1634011452, 157289253);
                    String strA0m2 = c58462jcA0K3 != null ? c58462jcA0K3.A0m() : null;
                    if (!C24750yX.areEqual(strA0m, strA0m2)) {
                        builder2.add((Object) c58462jc2);
                    }
                    i2++;
                    strA0m = strA0m2;
                }
                immutableListBuild = builder2.build();
            }
            C24750yX.A0C(immutableListBuild);
            if (immutableSet.isEmpty() || immutableListA01.isEmpty()) {
                immutableListM410of = ImmutableList.m410of();
            } else {
                ImmutableList.Builder builder3 = ImmutableList.builder();
                C4GG c4ggA0e2 = C18N.A0e(immutableListA01);
                while (c4ggA0e2.hasNext()) {
                    C58462jc c58462jcA0S = ECF.A0S(c4ggA0e2);
                    if (immutableSet.contains((c58462jcA0S == null || (c58462jcA0K = C18N.A0K(c58462jcA0S, 1634011452, 157289253)) == null) ? null : c58462jcA0K.A0m())) {
                        builder3.add((Object) c58462jcA0S);
                    }
                }
                immutableListM410of = builder3.build();
            }
            C24750yX.A0C(immutableListM410of);
            if (!immutableListM410of.isEmpty()) {
                C51502Pv c51502PvA002 = C2Pu.A00(c44101wk);
                C2IM c2imA05 = C2IK.A05(c44101wk, 0);
                c2imA05.A0P();
                c2imA05.A2r(2132022581);
                c2imA05.A2v(C43911wQ.A01(c44101wk.A0C, C0RG.A0N));
                c2imA05.A2p(R.attr._name_removed__res_0x7f0404fb);
                c2imA05.A2j(20.0f);
                c2imA05.A2a(24.0f);
                c51502PvA002.A04(c2imA05);
                c51502PvA002.A03();
                c45131yYA0W.A00(c51502PvA002);
                C2Q0 c2q0 = new C2Q0();
                c2q0.A05 = immutableListM410of;
                c2q0.A02 = AbstractC90174Ip.A0C(c44101wk, IXW.class, "StickersListGroupSection");
                c2q0.A01 = AbstractC90174Ip.A0A(c44101wk, IXW.class, "StickersListGroupSection");
                c2q0.A00 = AbstractC90174Ip.A0B(c44101wk, IXW.class, "StickersListGroupSection");
                c45131yYA0W.A01(c2q0);
            }
            C51502Pv c51502PvA003 = C2Pu.A00(c44101wk);
            C2IM c2imA052 = C2IK.A05(c44101wk, 0);
            c2imA052.A0P();
            c2imA052.A0y(immutableListM410of.isEmpty() ? 0.0f : 20.0f);
            c2imA052.A2r(2132022580);
            c2imA052.A2v(C43911wQ.A01(c44101wk.A0C, C0RG.A0N));
            c2imA052.A2p(R.attr._name_removed__res_0x7f0404fb);
            c2imA052.A2j(20.0f);
            c2imA052.A2a(24.0f);
            c2imA052.A2D(true);
            c51502PvA003.A04(c2imA052);
            c51502PvA003.A03();
            c45131yYA0W.A00(c51502PvA003);
            if (immutableListBuild.isEmpty()) {
                C51502Pv c51502PvA004 = C2Pu.A00(c44101wk);
                C2IM c2imA053 = C2IK.A05(c44101wk, 0);
                c2imA053.A2r(2132022579);
                c2imA053.A2i(18.0f);
                c2imA053.A2W();
                c2imA053.A11(10.0f);
                c51502PvA004.A04(c2imA053);
                c51502PvA004.A03();
                c4dk = c51502PvA004;
            } else {
                C2Q1 c2q1A0U = AbstractC22353AkE.A0U(c44101wk, immutableListBuild);
                c2q1A0U.A05(AbstractC90174Ip.A0C(c44101wk, IXW.class, "StickersListGroupSection"));
                c2q1A0U.A04(AbstractC90174Ip.A0A(c44101wk, IXW.class, "StickersListGroupSection"));
                c2q1A0U.A03(AbstractC90174Ip.A0B(c44101wk, IXW.class, "StickersListGroupSection"));
                c4dk = c2q1A0U;
            }
            c45131yYA0W.A00(c4dk);
        }
        C45141yZ c45141yZ = c45131yYA0W.A00;
        C24750yX.A0C(c45141yZ);
        return c45141yZ;
    }

    @Override // p000X.AbstractC874845h
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                IXW ixw = (IXW) abstractC874845h;
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = ixw.A00;
                if (fbUserSession != null) {
                    if (fbUserSession.equals(fbUserSession2)) {
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                if (this.A05 == ixw.A05 && this.A06 == ixw.A06) {
                    C40591JKh c40591JKh = this.A01;
                    C40591JKh c40591JKh2 = ixw.A01;
                    if (c40591JKh != null) {
                        if (!c40591JKh.equals(c40591JKh2)) {
                            return false;
                        }
                    } else if (c40591JKh2 != null) {
                        return false;
                    }
                    ImmutableSet immutableSet = this.A04;
                    ImmutableSet immutableSet2 = ixw.A04;
                    if (immutableSet != null) {
                        if (!immutableSet.equals(immutableSet2)) {
                            return false;
                        }
                    } else if (immutableSet2 != null) {
                        return false;
                    }
                    EnumC46569MFw enumC46569MFw = this.A02;
                    EnumC46569MFw enumC46569MFw2 = ixw.A02;
                    if (enumC46569MFw != null) {
                        if (!enumC46569MFw.equals(enumC46569MFw2)) {
                            return false;
                        }
                    } else if (enumC46569MFw2 != null) {
                        return false;
                    }
                    ImmutableList immutableList = this.A03;
                    ImmutableList immutableList2 = ixw.A03;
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
