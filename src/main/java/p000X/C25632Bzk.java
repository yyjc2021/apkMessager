package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ShapeDrawable;
import android.net.Uri;
import android.text.Layout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.graphservice.interfaces.PaginableList;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$color.C01872;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bzk, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25632Bzk extends AbstractC874845h {
    public static final CallerContext A04 = CallerContext.A0B("IgMediaSharePickerGridItemSpec");

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C5X A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A03;

    public C25632Bzk() {
        super("IgMediaSharePickerGridSection");
    }

    @Override // p000X.AbstractC90174Ip
    public Object A0Q(C89744Gn c89744Gn, Object obj) throws Resources.NotFoundException {
        BKY bkyA0w;
        HT4 ht4A0J;
        Uri uriA04;
        String strA0f;
        String strA0t;
        int i;
        BKY bkyA0w2;
        String strA0n;
        HT4 ht4A0J2;
        PaginableList paginableListA0E;
        String strA0t2;
        switch (c89744Gn.A01) {
            case -1640855808:
                C4AQ c4aq = c89744Gn.A00.A01;
                C23859BOm c23859BOm = (C23859BOm) c89744Gn.A03[0];
                C5X c5x = ((C25632Bzk) c4aq).A02;
                C18P.A1I(c23859BOm, c5x);
                ((InterfaceC22289Aj9) C273418w.A0D(c5x.A01)).CrE();
                HT4 ht4 = (HT4) c23859BOm.A0R(BKW.class, -1576902188);
                if (ht4 == null || c23859BOm.A0t(-1958479549) == null || c23859BOm.A0t(2140787348) == null || (bkyA0w = c23859BOm.A0w()) == null || bkyA0w.A0n() == null || ht4.A0n() == null || c23859BOm.A0t(-1296184241) == null || c23859BOm.A0t(1713377546) == null || (ht4A0J = C18N.A0J(c23859BOm, BKX.class, 343042961, -192031863)) == null || ht4A0J.A0n() == null) {
                    C0NH c0nhA06 = C273418w.A06(c5x.A03);
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("instagram media metadata is null instagramMediaId = ");
                    sbA0k.append(c23859BOm.A0t(-1958479549));
                    sbA0k.append(", mediaUrl = ");
                    sbA0k.append(c23859BOm.A0t(2140787348));
                    sbA0k.append(", thumbnailUrl?.uri = ");
                    BKY bkyA0w3 = c23859BOm.A0w();
                    sbA0k.append(bkyA0w3 != null ? bkyA0w3.A0n() : null);
                    sbA0k.append(", image = ");
                    sbA0k.append(ht4);
                    sbA0k.append(", image uri =  ");
                    sbA0k.append(ht4 != null ? ht4.A0n() : null);
                    sbA0k.append(", media.instagramMediaOwnerId =  ");
                    sbA0k.append(c23859BOm.A0t(-1296184241));
                    sbA0k.append(", media.instagramMediaOwnerUsername = ");
                    sbA0k.append(c23859BOm.A0t(1713377546));
                    sbA0k.append(" media.instagramMediaOwnerProfileImage?.uri");
                    c0nhA06.DBI("IgMediaSharePickerPresenter", AnonymousClass001.A0e(AbstractC22361AkM.A0r(c23859BOm, BKX.class, 343042961, -192031863), sbA0k));
                    return null;
                }
                C0M4 c0m4 = c5x.A04.A00;
                C26176CWc c26176CWc = (C26176CWc) c0m4.get();
                FbUserSession fbUserSession = c5x.A00;
                String str = C5X.A00(c5x).A00.contentCategory;
                String strA0t3 = c23859BOm.A0t(-1958479549);
                C24750yX.A0F(strA0t3);
                String strA0t4 = c23859BOm.A0t(2140787348);
                C24750yX.A0F(strA0t4);
                BKY bkyA0w4 = c23859BOm.A0w();
                C24750yX.A0F(bkyA0w4);
                String strA0n2 = bkyA0w4.A0n();
                C24750yX.A0F(strA0n2);
                String strA0n3 = ht4.A0n();
                C24750yX.A0F(strA0n3);
                int iA05 = AbstractC165607oQ.A05(ht4);
                int iA04 = AbstractC165607oQ.A04(ht4);
                c0m4.get();
                String strA0v = c23859BOm.A0v(GraphQLStringDefUtil.A00(), "GraphQLInstagramMediaType", -902819486);
                Integer num = C24750yX.areEqual(strA0v, "IMAGE") ? C0RG.A00 : C24750yX.areEqual(strA0v, "VIDEO") ? C0RG.A01 : C0RG.A0Y;
                int intValue = c23859BOm.getIntValue(1402443813);
                String strA0t5 = c23859BOm.A0t(-1296184241);
                C24750yX.A0F(strA0t5);
                String strA0t6 = c23859BOm.A0t(1713377546);
                C24750yX.A0F(strA0t6);
                HT4 ht4A0J3 = C18N.A0J(c23859BOm, BKX.class, 343042961, -192031863);
                C24750yX.A0F(ht4A0J3);
                String strA0n4 = ht4A0J3.A0n();
                C24750yX.A0F(strA0n4);
                c26176CWc.A00(fbUserSession, num, "ig_media_picker", str, strA0t3, strA0t4, strA0n2, strA0n3, strA0t5, strA0t6, strA0n4, iA05, iA04, intValue);
                return null;
            case 239257522:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq2 = c1gf.A01;
                C44101wk c44101wk = (C44101wk) c1gf.A00;
                C23860BOn c23860BOn = (C23860BOn) ((C2QO) obj).A01;
                FbUserSession fbUserSession2 = ((C25632Bzk) c4aq2).A01;
                C24750yX.A0G(c44101wk, 0);
                C18P.A1I(fbUserSession2, c23860BOn);
                Context contextA00 = C41681s6.A00(c44101wk);
                AbstractC272018e.A07(contextA00, 82478);
                C36480HUx c36480HUx = (C36480HUx) C272118f.A01(101334);
                C26u c26uA01 = C26D.A01(c44101wk, null, 0);
                C23859BOm c23859BOmA0w = c23860BOn.A0w();
                if (c23859BOmA0w == null || (bkyA0w2 = c23859BOmA0w.A0w()) == null || (strA0n = bkyA0w2.A0n()) == null) {
                    uriA04 = null;
                } else {
                    try {
                        uriA04 = C0C4.A04(strA0n);
                    } catch (SecurityException | UnsupportedOperationException unused) {
                        uriA04 = null;
                    }
                }
                C53E c53eA06 = C53C.A06(c44101wk);
                c53eA06.A2T(A04);
                c53eA06.A2P(uriA04);
                if (c23859BOmA0w == null || (strA0t = c23859BOmA0w.A0t(1713377546)) == null) {
                    strA0f = null;
                } else {
                    String strA0v2 = c23859BOmA0w.A0v(GraphQLStringDefUtil.A00(), "GraphQLInstagramMediaType", -902819486);
                    if (!C24750yX.areEqual(strA0v2, "VIDEO")) {
                        i = C24750yX.areEqual(strA0v2, "IMAGE") ? 2132032160 : 2132032161;
                        strA0f = null;
                    }
                    strA0f = C18O.A0f(contextA00, strA0t, i);
                }
                c53eA06.A2L(strA0f);
                c53eA06.A2O(1.0f);
                c53eA06.A20(AnonymousClass277.ALL, AbstractC81593qX.A02(0.5f));
                c53eA06.A1a(c23859BOmA0w != null ? AbstractC90174Ip.A0F(c44101wk, C25632Bzk.class, "IgMediaSharePickerGridSection", new Object[]{c23859BOmA0w}, -1640855808) : null);
                c26uA01.A2P(AbstractC165617oR.A0E(c53eA06));
                C23859BOm c23859BOmA0w2 = c23860BOn.A0w();
                AnonymousClass271 anonymousClass271A0S = null;
                if (C24750yX.areEqual(c23859BOmA0w2 != null ? c23859BOmA0w2.A0v(GraphQLStringDefUtil.A00(), "GraphQLInstagramMediaType", -902819486) : null, "VIDEO")) {
                    long jA04 = AbstractC22355AkG.A04(c23859BOmA0w2.getIntValue(1402443813));
                    ShapeDrawable shapeDrawableA05 = AbstractC50172Iv.A05(16.0f, c44101wk.A0E.A03(C01872._name_removed__res_0x7f180053));
                    String strA00 = c36480HUx.A00(jA04);
                    C271918d c271918dA0J = AbstractC22352AkD.A0J(contextA00, 66203);
                    C2HE c2heA05 = C2H9.A05(c44101wk, 0);
                    c2heA05.A2t(false);
                    c2heA05.A2q(strA00);
                    c2heA05.A2T();
                    c2heA05.A2W();
                    c2heA05.A2p(AbstractC22354AkF.A0i(c271918dA0J));
                    c2heA05.A2O(Layout.Alignment.ALIGN_NORMAL);
                    c2heA05.A11(2.0f);
                    c2heA05.A10(4.0f);
                    C2H9 c2h9A2N = c2heA05.A2N();
                    AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c44101wk, null);
                    anonymousClass273A01.A0R();
                    anonymousClass273A01.A12(8.0f);
                    anonymousClass273A01.A1v(AnonymousClass277.RIGHT, 8.0f);
                    C1287564u c1287564u = new C1287564u(c44101wk);
                    c1287564u.A02(16.0f);
                    anonymousClass273A01.A1U(c1287564u.A01());
                    anonymousClass273A01.A1Q(shapeDrawableA05);
                    anonymousClass271A0S = AbstractC22352AkD.A0S(c2h9A2N, anonymousClass273A01);
                }
                return AbstractC22354AkF.A0d(AbstractC165607oQ.A0X(c26uA01, anonymousClass271A0S), AbstractC22352AkD.A0X());
            case 947264300:
                C2QD c2qd = (C2QD) obj;
                C23860BOn c23860BOn2 = (C23860BOn) c2qd.A01;
                C23860BOn c23860BOn3 = (C23860BOn) c2qd.A00;
                C18P.A1I(c23860BOn2, c23860BOn3);
                C23859BOm c23859BOmA0w3 = c23860BOn2.A0w();
                String strA0t7 = c23859BOmA0w3 != null ? c23859BOmA0w3.A0t(-1958479549) : null;
                C23859BOm c23859BOmA0w4 = c23860BOn3.A0w();
                return Boolean.valueOf(C24750yX.areEqual(strA0t7, c23859BOmA0w4 != null ? c23859BOmA0w4.A0t(-1958479549) : null));
            case 1935729872:
                JTJ jtj = (JTJ) obj;
                C1GF c1gf2 = c89744Gn.A00;
                C4AQ c4aq3 = c1gf2.A01;
                C44101wk c44101wk2 = (C44101wk) c1gf2.A00;
                HT4 ht42 = (HT4) jtj.A03;
                EnumC46569MFw enumC46569MFw = jtj.A01;
                EnumC36982HgW enumC36982HgW = jtj.A00;
                String str2 = (String) c89744Gn.A03[0];
                C5X c5x2 = ((C25632Bzk) c4aq3).A02;
                C24750yX.A0G(c44101wk2, 0);
                AbstractC22363AkO.A0u(2, c5x2, enumC46569MFw, enumC36982HgW, str2);
                C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
                int iOrdinal = enumC46569MFw.ordinal();
                if (iOrdinal != 3) {
                    if (iOrdinal == 0 || iOrdinal == 1) {
                        C51502Pv c51502PvA00 = C2Pu.A00(c44101wk2);
                        C57702iD c57702iDA05 = C57692iC.A05(c44101wk2);
                        AbstractC22357AkI.A1E(c57702iDA05);
                        c57702iDA05.A0D();
                        C57692iC c57692iC = c57702iDA05.A01;
                        C24750yX.A0C(c57692iC);
                        AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c44101wk2, null);
                        anonymousClass273A012.A0T();
                        anonymousClass273A012.A0a(56.0f);
                        anonymousClass273A012.A2U();
                        anonymousClass273A012.A2V();
                        AbstractC22360AkL.A1F(AbstractC22352AkD.A0S(c57692iC, anonymousClass273A012), c45131yYA0W, c51502PvA00);
                    } else {
                        if (iOrdinal != 2) {
                            throw C18N.A16();
                        }
                        if (ht42 != null && (ht4A0J2 = C18N.A0J(ht42, BKZ.class, 228019588, 1203762992)) != null && (paginableListA0E = ht4A0J2.A0E("ig_media_share_content_pagination", C23860BOn.class, -222855544)) != null && !paginableListA0E.list.isEmpty()) {
                            HT4 ht4A0J4 = C18N.A0J(ht4A0J2, BKV.class, -204054947, 868683973);
                            if (ht4A0J4 != null && (strA0t2 = ht4A0J4.A0t(918226379)) != null && c5x2.A0V().isPresent()) {
                                CTX ctx = (CTX) AbstractC93744aC.A0c(((EC0) c5x2.A0V().get()).getContext(), 1, 82476);
                                if (!ctx.A02) {
                                    C28051Cd c28051Cd = new C28051Cd("ig_media_share_account_info_seen_count_key");
                                    C28051Cd c28051Cd2 = new C28051Cd("ig_media_share_account_username_hash_key");
                                    int iHashCode = strA0t2.hashCode();
                                    if (C273418w.A0B(ctx.A00).Atr(c28051Cd2, 0) != iHashCode) {
                                        C48c c48cA0A = C273418w.A0A(ctx.A00);
                                        c48cA0A.Ck8(c28051Cd2, iHashCode);
                                        c48cA0A.Ck8(c28051Cd, 0);
                                        c48cA0A.commitImmediately();
                                    }
                                    long jA0B = C18N.A0B(C1CO.A08(), 36594435622308053L);
                                    int iAtr = C273418w.A0B(ctx.A00).Atr(c28051Cd, 0);
                                    ctx.A01 = ((long) iAtr) < jA0B;
                                    ctx.A02 = true;
                                    C48c c48cA0A2 = C273418w.A0A(ctx.A00);
                                    int i2 = iAtr + 1;
                                    int i3 = (int) jA0B;
                                    if (i2 > i3) {
                                        i2 = i3;
                                    }
                                    c48cA0A2.Ck8(c28051Cd, i2);
                                    c48cA0A2.commit();
                                }
                                if (ctx.A01) {
                                    BW0 bw0A00 = C5X.A00(c5x2);
                                    EnumC25967CLn enumC25967CLn = bw0A00.A00;
                                    List list = bw0A00.A02;
                                    boolean z = bw0A00.A03;
                                    C24750yX.A0G(enumC25967CLn, 0);
                                    C24750yX.A0G(list, 1);
                                    BW0 bw0 = new BW0();
                                    bw0.A00 = enumC25967CLn;
                                    bw0.A02 = list;
                                    bw0.A03 = z;
                                    bw0.A01 = strA0t2;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    c5x2.A0a(bw0);
                                }
                            }
                            C25639Bzr c25639Bzr = new C25639Bzr();
                            c25639Bzr.A07 = enumC36982HgW;
                            ((AbstractC874845h) c25639Bzr).A07 = str2;
                            c25639Bzr.A02 = paginableListA0E;
                            c25639Bzr.A00 = 10;
                            c25639Bzr.A04 = AbstractC90174Ip.A0C(c44101wk2, C25632Bzk.class, "IgMediaSharePickerGridSection");
                            c25639Bzr.A06 = AbstractC90174Ip.A0A(c44101wk2, C25632Bzk.class, "IgMediaSharePickerGridSection");
                            c45131yYA0W.A00.A00.add(c25639Bzr);
                        }
                    }
                }
                C45141yZ c45141yZ = c45131yYA0W.A00;
                C24750yX.A0C(c45141yZ);
                return c45141yZ;
            default:
                return null;
        }
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        FbUserSession fbUserSession = this.A01;
        String str = this.A03;
        int i = this.A00;
        C24750yX.A0G(c44101wk, 0);
        C18P.A1I(fbUserSession, str);
        int iA07 = ((HTD) C272118f.A01(67301)).A07();
        int iMin = Math.min(240, iA07 / i);
        int iMin2 = Math.min(720, iA07);
        C38742IXf c38742IXf = new C38742IXf();
        c38742IXf.A03 = fbUserSession;
        c38742IXf.A05 = new DJN(str, iMin, iMin2);
        c38742IXf.A04 = AbstractC90174Ip.A05(C1GE.A02, c44101wk, C25632Bzk.class, "IgMediaSharePickerGridSection", new Object[]{str}, 1935729872);
        ((AbstractC874845h) c38742IXf).A07 = str;
        c38742IXf.A01 = 0L;
        c38742IXf.A00 = 0L;
        c38742IXf.A07 = false;
        return AbstractC22356AkH.A0O(AbstractC22352AkD.A0W(), c38742IXf);
    }

    @Override // p000X.AbstractC874845h
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C25632Bzk c25632Bzk = (C25632Bzk) abstractC874845h;
                String str = this.A03;
                String str2 = c25632Bzk.A03;
                if (str != null) {
                    if (str.equals(str2)) {
                    }
                } else if (str2 != null) {
                    return false;
                }
                FbUserSession fbUserSession = this.A01;
                FbUserSession fbUserSession2 = c25632Bzk.A01;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                if (this.A00 == c25632Bzk.A00) {
                    C5X c5x = this.A02;
                    C5X c5x2 = c25632Bzk.A02;
                    if (c5x != null) {
                        if (!c5x.equals(c5x2)) {
                            return false;
                        }
                    } else if (c5x2 != null) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }
}
