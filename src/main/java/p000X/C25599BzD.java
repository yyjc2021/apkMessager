package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphservice.interfaces.PaginableList;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.BzD, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25599BzD extends AbstractC874845h {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public G9X A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    public C25599BzD() {
        super("MontageArchiveGridSection");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0116  */
    @Override // p000X.AbstractC90174Ip
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0Q(C89744Gn c89744Gn, Object obj) throws Resources.NotFoundException {
        PaginableList paginableListA0E;
        boolean zEquals;
        switch (c89744Gn.A01) {
            case 239257522:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C41681s6 c41681s6 = c1gf.A00;
                C58462jc c58462jc = (C58462jc) ((C2QO) obj).A01;
                C25599BzD c25599BzD = (C25599BzD) c4aq;
                FbUserSession fbUserSession = c25599BzD.A00;
                G9X g9x = c25599BzD.A01;
                MigColorScheme migColorScheme = c25599BzD.A02;
                boolean zA0Q = C24750yX.A0Q(0, c41681s6, fbUserSession);
                int iA0A = AbstractC165627oS.A0A(g9x, migColorScheme, 2);
                MontageCard montageCardA04 = AbstractC26648ChH.A00.A04(c58462jc);
                if (montageCardA04 == null) {
                    return C2Q6.A02.A00();
                }
                C25434BwY c25434BwY = new C25434BwY();
                C24001BXa c24001BXa = new C24001BXa(c25434BwY, c41681s6, 0, 0);
                String[] strArr = {"fbUserSession", "listener", "migColorScheme", "montageCard"};
                c24001BXa.A03 = strArr;
                BitSet bitSetA1D = AbstractC93734aB.A1D(4);
                c24001BXa.A02 = bitSetA1D;
                c24001BXa.A01 = c25434BwY;
                c24001BXa.A00 = c41681s6;
                bitSetA1D.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c25434BwY.A00 = fbUserSession;
                bitSetA1D.set(0);
                c25434BwY.A02 = montageCardA04;
                bitSetA1D.set(iA0A);
                c25434BwY.A01 = g9x;
                bitSetA1D.set(zA0Q ? 1 : 0);
                c25434BwY.A03 = migColorScheme;
                AbstractC93744aC.A1G(c24001BXa, bitSetA1D, strArr, 2, 4);
                C25434BwY c25434BwY2 = c24001BXa.A01;
                C24750yX.A0C(c25434BwY2);
                return AbstractC22354AkF.A0d(c25434BwY2, AbstractC22352AkD.A0X());
            case 851046848:
                C82803sj c82803sj = (C82803sj) obj;
                Object obj2 = c82803sj.A01;
                Object obj3 = c82803sj.A00;
                C18P.A1I(obj2, obj3);
                zEquals = obj2.equals(obj3);
                break;
            case 947264300:
                C2QD c2qd = (C2QD) obj;
                HT4 ht4 = (HT4) c2qd.A01;
                HT4 ht42 = (HT4) c2qd.A00;
                C18P.A1I(ht4, ht42);
                String strA0m = ht4.A0m();
                if (strA0m != null) {
                    boolean zEquals2 = strA0m.equals(ht42.A0m());
                    zEquals = true;
                    if (!zEquals2) {
                        zEquals = false;
                        break;
                    }
                }
                break;
            case 1935729872:
                JTJ jtj = (JTJ) obj;
                C1GF c1gf2 = c89744Gn.A00;
                C4AQ c4aq2 = c1gf2.A01;
                C44101wk c44101wk = (C44101wk) c1gf2.A00;
                Object obj4 = jtj.A03;
                EnumC46569MFw enumC46569MFw = jtj.A01;
                C25599BzD c25599BzD2 = (C25599BzD) c4aq2;
                FbUserSession fbUserSession2 = c25599BzD2.A00;
                G9X g9x2 = c25599BzD2.A01;
                MigColorScheme migColorScheme2 = c25599BzD2.A02;
                C24750yX.A0I(c44101wk, fbUserSession2);
                C45131yY c45131yYA0N = AbstractC22355AkG.A0N(migColorScheme2, 3);
                if (enumC46569MFw != null && enumC46569MFw.ordinal() == 2 && obj4 != null) {
                    HT4 ht4A0J = C18N.A0J((HT4) obj4, C58462jc.class, -374028873, 338497492);
                    C58462jc c58462jcA0K = ht4A0J != null ? C18N.A0K(ht4A0J, -1114704486, 969972740) : null;
                    if (g9x2 == null) {
                        if (ht4A0J != null && c58462jcA0K != null) {
                            paginableListA0E = c58462jcA0K.A0E(ECE.A00(136), C58462jc.class, 133079778);
                            if (!paginableListA0E.list.isEmpty()) {
                                ImmutableList.Builder builder = ImmutableList.builder();
                                C4GG c4ggA0e = C18N.A0e(paginableListA0E.list);
                                while (c4ggA0e.hasNext()) {
                                    C58462jc c58462jc2 = (C58462jc) C18N.A0o(c4ggA0e);
                                    if (AbstractC26648ChH.A00.A04(c58462jc2) != null) {
                                        builder.add((Object) c58462jc2);
                                    }
                                }
                                PaginableList paginableListWithMetadata = PaginableList.withMetadata(builder.build(), paginableListA0E);
                                C51502Pv c51502PvA00 = C2Pu.A00(c44101wk);
                                C26u c26uA0Q = AbstractC22353AkE.A0Q(c44101wk, 0);
                                AbstractC165617oR.A1C(c26uA0Q, EnumC45451zD.A03);
                                C2HE c2heA0o = AbstractC165607oQ.A0o(c44101wk, false);
                                AbstractC22356AkH.A1N(c2heA0o, 2132027114);
                                c2heA0o.A2p(migColorScheme2);
                                AbstractC165607oQ.A1L(c26uA0Q, c2heA0o);
                                c51502PvA00.A04(c26uA0Q);
                                c51502PvA00.A01.A04 = 3;
                                AbstractC22354AkF.A1P(c45131yYA0N, c51502PvA00);
                                C25639Bzr c25639Bzr = new C25639Bzr();
                                c25639Bzr.A02 = paginableListWithMetadata;
                                c25639Bzr.A04 = AbstractC90174Ip.A0C(c44101wk, C25599BzD.class, "MontageArchiveGridSection");
                                c25639Bzr.A06 = AbstractC90174Ip.A0A(c44101wk, C25599BzD.class, "MontageArchiveGridSection");
                                c25639Bzr.A05 = AbstractC90174Ip.A0B(c44101wk, C25599BzD.class, "MontageArchiveGridSection");
                                c25639Bzr.A01 = 12;
                                c45131yYA0N.A01(c25639Bzr);
                            }
                        }
                    } else if (ht4A0J == null || c58462jcA0K == null) {
                        g9x2.A00(null);
                        if (ht4A0J != null) {
                            paginableListA0E = c58462jcA0K.A0E(ECE.A00(136), C58462jc.class, 133079778);
                            if (!paginableListA0E.list.isEmpty()) {
                            }
                        }
                    } else {
                        g9x2.A00(c58462jcA0K);
                        paginableListA0E = c58462jcA0K.A0E(ECE.A00(136), C58462jc.class, 133079778);
                        if (!paginableListA0E.list.isEmpty()) {
                        }
                    }
                }
                C45141yZ c45141yZ = c45131yYA0N.A00;
                C24750yX.A0C(c45141yZ);
                return c45141yZ;
            default:
                return null;
        }
        return Boolean.valueOf(zEquals);
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        FbUserSession fbUserSession = this.A00;
        C24750yX.A0I(c44101wk, fbUserSession);
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        C38742IXf c38742IXf = new C38742IXf();
        c38742IXf.A03 = fbUserSession;
        c38742IXf.A05 = new C25640Bzs();
        c38742IXf.A04 = AbstractC90174Ip.A06(c44101wk, C25599BzD.class, "MontageArchiveGridSection");
        c38742IXf.A01 = 3600L;
        return AbstractC22356AkH.A0O(c45131yYA0W, c38742IXf);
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
                C25599BzD c25599BzD = (C25599BzD) abstractC874845h;
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = c25599BzD.A00;
                if (fbUserSession == null) {
                    if (fbUserSession2 != null) {
                        return false;
                    }
                }
                G9X g9x = this.A01;
                G9X g9x2 = c25599BzD.A01;
                if (g9x != null) {
                    if (!g9x.equals(g9x2)) {
                        return false;
                    }
                } else if (g9x2 != null) {
                    return false;
                }
                MigColorScheme migColorScheme = this.A02;
                MigColorScheme migColorScheme2 = c25599BzD.A02;
                if (migColorScheme != null) {
                    if (!migColorScheme.equals(migColorScheme2)) {
                        return false;
                    }
                } else if (migColorScheme2 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }
}
