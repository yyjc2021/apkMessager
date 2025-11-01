package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.google.common.collect.ImmutableList;

/* renamed from: X.BzO */
/* loaded from: classes6.dex */
public final class C25610BzO extends AbstractC874845h {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;
    public C89744Gn A01;
    public C89744Gn A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EB8 A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A04;

    public C25610BzO() {
        super("AlbumGroupSection");
    }

    @Override // p000X.AbstractC90174Ip
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        C89744Gn c89744Gn2;
        C2Q5 c2q5A0X;
        C1GB c1gbA0P;
        C89744Gn c89744Gn3;
        int i = c89744Gn.A01;
        if (i == -1351902487) {
            C44101wk c44101wk = (C44101wk) c89744Gn.A00.A00;
            GDY gdy = (GDY) c89744Gn.A03[0];
            C24750yX.A0G(c44101wk, 0);
            if (c44101wk.A0V() != null && (c89744Gn2 = ((C25610BzO) c44101wk.A0V()).A01) != null) {
                CoH coH = new CoH();
                coH.A00 = gdy;
                c89744Gn2.A00(coH);
            }
        } else {
            if (i == -1176411366) {
                C44101wk c44101wk2 = (C44101wk) c89744Gn.A00.A00;
                GDY gdy2 = (GDY) ((C2QO) obj).A01;
                C24750yX.A0G(c44101wk2, 0);
                if (c44101wk2.A0V() == null || (c89744Gn3 = ((C25610BzO) c44101wk2.A0V()).A02) == null) {
                    C18960nH.A0F("AlbumGroupSectionSpec", "EventHandler<RenderAlbumInfoEvent> was null.");
                    c2q5A0X = AbstractC22352AkD.A0X();
                    c1gbA0P = AbstractC22352AkD.A0P();
                } else {
                    c2q5A0X = AbstractC22352AkD.A0X();
                    C2GO c2goA00 = C2GL.A00(c44101wk2);
                    CoI coI = new CoI();
                    coI.A00 = gdy2;
                    c2goA00.A2P((C1GB) c89744Gn3.A00(coI));
                    c2goA00.A1a(AbstractC90174Ip.A0F(c44101wk2, C25610BzO.class, "AlbumGroupSection", new Object[]{gdy2}, -1351902487));
                    c1gbA0P = c2goA00.A2N();
                }
                c2q5A0X.A00 = c1gbA0P;
                return new C2Q6(c2q5A0X);
            }
            if (i == 1935729872) {
                JTJ jtj = (JTJ) obj;
                C44101wk c44101wk3 = (C44101wk) c89744Gn.A00.A00;
                ImmutableList immutableList = (ImmutableList) jtj.A03;
                EnumC46569MFw enumC46569MFw = jtj.A01;
                int iA04 = AbstractC93754aD.A04(c44101wk3, enumC46569MFw, 0);
                int iOrdinal = enumC46569MFw.ordinal();
                C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
                if (iOrdinal == iA04) {
                    C2Q1 c2q1A0U = AbstractC22353AkE.A0U(c44101wk3, immutableList);
                    c2q1A0U.A05(AbstractC90174Ip.A0E(c44101wk3, C25610BzO.class, "AlbumGroupSection", -1176411366));
                    c45131yYA0W.A01(c2q1A0U.A01());
                }
                C45141yZ c45141yZ = c45131yYA0W.A00;
                C24750yX.A0C(c45141yZ);
                return c45141yZ;
            }
        }
        return null;
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        EB8 eb8 = this.A03;
        String str = this.A04;
        AbstractC93764aE.A0j(0, c44101wk, eb8, str);
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        C38741IXe c38741IXe = new C38741IXe();
        c38741IXe.A02 = eb8;
        c38741IXe.A00 = AbstractC90174Ip.A06(c44101wk, C25610BzO.class, "AlbumGroupSection");
        c38741IXe.A03 = str;
        return AbstractC22356AkH.A0O(c45131yYA0W, c38741IXe);
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x001c, code lost:
    
        if (r1.equals(r0) == false) goto L42;
     */
    @Override // p000X.AbstractC874845h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C25610BzO c25610BzO = (C25610BzO) abstractC874845h;
                String str = this.A04;
                String str2 = c25610BzO.A04;
                if (str == null) {
                    if (str2 != null) {
                        return false;
                    }
                }
                EB8 eb8 = this.A03;
                EB8 eb82 = c25610BzO.A03;
                if (eb8 != null) {
                    if (!eb8.equals(eb82)) {
                        return false;
                    }
                } else if (eb82 != null) {
                    return false;
                }
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = c25610BzO.A00;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }
}
