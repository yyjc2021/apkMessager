package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.Layout;
import android.text.TextUtils;
import android.util.SparseArray;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.8tm */
/* loaded from: classes5.dex */
public abstract class AbstractC188148tm implements C2YB {
    /* JADX WARN: Multi-variable type inference failed */
    public C1GB A03(C188138tl c188138tl, C41681s6 c41681s6, Object obj) {
        C1GB c1gbA2N;
        C26u c26uA01;
        C2H9 c2h9A2N;
        C2H9 c2h9A2N2;
        C51532Py c51532PyA2N;
        Uri uri;
        Uri uriA04;
        C9LY c9ly;
        if (this instanceof C188598uk) {
            C188598uk c188598uk = (C188598uk) this;
            C139186fT c139186fT = (C139186fT) obj;
            AbstractC93764aE.A13(c41681s6, c139186fT, c188138tl);
            InterfaceC164647mX interfaceC164647mX = (InterfaceC164647mX) c188138tl.A02;
            return new C188298uG(c188598uk.A00, c188598uk.A01, c188598uk.A02, c188598uk.A03, interfaceC164647mX, c139186fT, c188598uk.A04, c188598uk.A05, c188598uk.A06, c188598uk.A07, c188598uk.A08, c188138tl.A05, c188138tl.A04);
        }
        if (this instanceof C9XC) {
            C9XC c9xc = (C9XC) this;
            C7pR c7pR = (C7pR) obj;
            int iA04 = AbstractC93754aD.A04(c7pR, c188138tl, 1);
            InterfaceC164647mX interfaceC164647mX2 = (InterfaceC164647mX) c188138tl.A02;
            if (!(interfaceC164647mX2 instanceof C113955Wf)) {
                return null;
            }
            MigColorScheme migColorScheme = c9xc.A00;
            InterfaceC22078AfE interfaceC22078AfE = c9xc.A02;
            InterfaceC875945w interfaceC875945w = c9xc.A01;
            C24750yX.A0K(interfaceC164647mX2, "null cannot be cast to non-null type com.facebook.xapp.messaging.threadview.model.xma.XmaMessage");
            C113955Wf c113955Wf = (C113955Wf) interfaceC164647mX2;
            C24750yX.A0G(migColorScheme, 1);
            C18O.A1L(interfaceC22078AfE, iA04, interfaceC875945w);
            C24750yX.A0G(c113955Wf, 5);
            C195969Lr c195969Lr = new C195969Lr();
            c195969Lr.A01 = migColorScheme;
            c195969Lr.A05 = interfaceC22078AfE;
            c195969Lr.A02 = interfaceC875945w;
            c195969Lr.A04 = c7pR;
            c195969Lr.A03 = c113955Wf;
            c195969Lr.A00 = C273518x.A00(65554);
            c9ly = c195969Lr;
        } else if (this instanceof C9X8) {
            C7pW c7pW = (C7pW) obj;
            C18P.A1I(c7pW, c188138tl);
            MigColorScheme migColorScheme2 = ((C9X8) this).A00;
            C24750yX.A0G(migColorScheme2, 3);
            C195629Kj c195629Kj = new C195629Kj();
            c195629Kj.A02 = c7pW;
            c195629Kj.A00 = c188138tl;
            c195629Kj.A01 = migColorScheme2;
            c9ly = c195629Kj;
        } else {
            if (!(this instanceof C9X9)) {
                if (this instanceof C9XD) {
                    C9XD c9xd = (C9XD) this;
                    C7pV c7pV = (C7pV) obj;
                    C24750yX.A0I(c41681s6, c7pV);
                    InterfaceC164647mX interfaceC164647mX3 = (InterfaceC164647mX) c188138tl.A02;
                    C24750yX.A0K(interfaceC164647mX3, "null cannot be cast to non-null type com.facebook.xapp.messaging.threadview.model.xma.XmaMessage");
                    C113955Wf c113955Wf2 = (C113955Wf) interfaceC164647mX3;
                    C26u c26uA00 = C26D.A00(c41681s6);
                    FbUserSession fbUserSession = c9xd.A00;
                    MigColorScheme migColorScheme3 = c9xd.A02;
                    boolean z = c9xd.A03;
                    ThreadKey threadKey = c9xd.A01;
                    C24750yX.A0G(fbUserSession, 1);
                    C18O.A1L(migColorScheme3, 2, c113955Wf2);
                    C24750yX.A0G(threadKey, 6);
                    C195979Ls c195979Ls = new C195979Ls();
                    c195979Ls.A00 = fbUserSession;
                    c195979Ls.A02 = migColorScheme3;
                    c195979Ls.A03 = c113955Wf2;
                    c195979Ls.A04 = c7pV;
                    c195979Ls.A05 = z;
                    c195979Ls.A01 = threadKey;
                    return AbstractC165617oR.A0G(c26uA00, c195979Ls);
                }
                if (this instanceof C9XF) {
                    C9XF c9xf = (C9XF) this;
                    C7pU c7pU = (C7pU) obj;
                    boolean zA0Q = C24750yX.A0Q(0, c41681s6, c7pU);
                    InterfaceC164647mX interfaceC164647mX4 = (InterfaceC164647mX) c188138tl.A02;
                    C24750yX.A0K(interfaceC164647mX4, "null cannot be cast to non-null type com.facebook.xapp.messaging.threadview.model.xma.XmaMessage");
                    C113955Wf c113955Wf3 = (C113955Wf) interfaceC164647mX4;
                    C26T c26t = null;
                    c26uA01 = C26D.A01(c41681s6, null, 0);
                    InterfaceC22064Af0 interfaceC22064Af0 = c113955Wf3.A06;
                    C24750yX.A0K(interfaceC22064Af0, "null cannot be cast to non-null type com.facebook.xapp.messaging.threadview.model.xma.media.image.ImageXmaMedia");
                    String str = ((C139886ge) interfaceC22064Af0).A00.A0G;
                    C24750yX.A0C(str);
                    Float fAZg = interfaceC22064Af0 != null ? interfaceC22064Af0.AZg() : null;
                    C84Z c84zA07 = C84Z.A07(c41681s6);
                    FbUserSession fbUserSession2 = c9xf.A00;
                    c84zA07.A2P(fbUserSession2);
                    MigColorScheme migColorScheme4 = c9xf.A01;
                    c84zA07.A2Q(migColorScheme4);
                    try {
                        uriA04 = C0C4.A04(str);
                    } catch (SecurityException | UnsupportedOperationException unused) {
                        uriA04 = null;
                    }
                    C84Y c84y = c84zA07.A01;
                    c84y.A01 = uriA04;
                    c84y.A00 = fAZg != null ? fAZg.floatValue() : 1.0f;
                    c26uA01.A2P(c84zA07.A2N());
                    if (!C24750yX.areEqual(((AbstractC187088rA) c113955Wf3).A05.A06, ((FbUserSessionImpl) fbUserSession2).A00) && c7pU.A02) {
                        Drawable drawableA01 = AbstractC50172Iv.A01(EnumC44601xd.A04, migColorScheme4, 24.0f);
                        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
                        c26uA012.A0a(36.0f);
                        C28u c28u = C28u.CENTER;
                        c26uA012.A1o(c28u);
                        c26uA012.A2V();
                        c26uA012.A0R();
                        c26uA012.A22(AnonymousClass277.BOTTOM, 24);
                        c26uA012.A0q(90.0f);
                        C29Y c29y = C29X.A02;
                        Integer num = C0RG.A00;
                        AbstractC49322Fi.A00(c26uA012, C61692qy.A01(null, num, drawableA01, 2));
                        c26uA012.A2P(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, C61692qy.A01(null, num, c28u, zA0Q ? 1 : 0), null, EnumC49722Gy.A04, C29V.A04, null, C29T.A03, migColorScheme4, null, c41681s6.A0K(2132035604), null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, zA0Q, false, zA0Q, false, false, false, false));
                        AbstractC165617oR.A1L(c26uA012, new C22394Aku(46, c113955Wf3, c9xf, c7pU));
                        c26t = c26uA012.A00;
                    }
                    c26uA01.A2P(c26t);
                    AbstractC165617oR.A1L(c26uA01, C187128rE.A00(c9xf, c113955Wf3, 37));
                } else {
                    if (this instanceof C9XE) {
                        return new C479929i();
                    }
                    if (!(this instanceof C9XA)) {
                        C9XB c9xb = (C9XB) this;
                        C6EJ c6ej = (C6EJ) obj;
                        boolean zA0V = C24750yX.A0V(c41681s6, c6ej);
                        InterfaceC164647mX interfaceC164647mX5 = (InterfaceC164647mX) c188138tl.A02;
                        InterfaceC22290AjA interfaceC22290AjA = c9xb.A01;
                        C24750yX.A0G(interfaceC22290AjA, zA0V ? 1 : 0);
                        C24750yX.A0G(interfaceC164647mX5, 2);
                        Context contextA00 = C41681s6.A00(c41681s6);
                        String hexString = Integer.toHexString(interfaceC22290AjA.AzL(contextA00, interfaceC164647mX5));
                        String strA00 = C18M.A00(224);
                        C24750yX.A0K(hexString, strA00);
                        C03R c03rA17 = C18N.A17("bk_xma_background_color", hexString);
                        String hexString2 = Integer.toHexString(interfaceC22290AjA.BIY(contextA00, interfaceC164647mX5));
                        C24750yX.A0K(hexString2, strA00);
                        Map mapA0y = AbstractC93754aD.A0y("bk_xma_text_color", hexString2, c03rA17);
                        ThreadKey threadKey2 = c9xb.A00;
                        Object obj2 = c188138tl.A00;
                        C24750yX.A0G(obj2, zA0V ? 1 : 0);
                        SparseArray sparseArray = new SparseArray();
                        if (threadKey2 != null) {
                            sparseArray.put(R.id._name_removed__res_0x7f0b026f, threadKey2);
                        }
                        sparseArray.put(R.id._name_removed__res_0x7f0b026e, obj2);
                        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(contextA00);
                        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
                        anonymousClass273A01.A2P(new HXW(sparseArray, fbUserSessionA08, null, c6ej.A01, mapA0y));
                        return anonymousClass273A01.A00;
                    }
                    C9XA c9xa = (C9XA) this;
                    C149956yZ c149956yZ = (C149956yZ) obj;
                    boolean zA0Q2 = C24750yX.A0Q(0, c41681s6, c149956yZ);
                    AbstractC165637oT.A12(c41681s6.A0C);
                    BTI bti = c149956yZ.A00;
                    boolean zAreEqual = C24750yX.areEqual((bti == null || (uri = (Uri) bti.A01) == null) ? null : uri.getScheme(), "ls");
                    BTI bti2 = c149956yZ.A00;
                    if (zAreEqual) {
                        c1gbA2N = null;
                        if (bti2 != null) {
                            C83K c83kA01 = C83G.A01(bti2.A01.toString());
                            MigColorScheme migColorScheme5 = c9xa.A00;
                            C29Y c29y2 = C29X.A02;
                            c1gbA2N = new C83L(C61682qx.A00(null, C0RG.A0B, 0, C18O.A05(EnumC45451zD.A05)), c83kA01, migColorScheme5);
                        }
                    } else if (bti2 == null) {
                        c1gbA2N = null;
                    } else {
                        boolean zA1W = C18O.A1W(bti2.A00, EnumC198339Yo.CIRCLE);
                        C57392hg c57392hgA05 = C56852gf.A05(c41681s6);
                        c57392hgA05.A2Q(AbstractC53282Ze.A06);
                        c57392hgA05.A2R(c9xa.A00);
                        c57392hgA05.A2P((Uri) bti2.A01);
                        c57392hgA05.A01.A04 = zA1W ? EnumC53302Zg.CIRCULAR : EnumC53302Zg.ROUND_RECT;
                        AbstractC165617oR.A1E(c57392hgA05, EnumC45451zD.A05);
                        c1gbA2N = c57392hgA05.A2N();
                    }
                    c26uA01 = C26D.A01(c41681s6, null, 0);
                    MigColorScheme migColorScheme6 = c9xa.A00;
                    c26uA01.A1Q(AbstractC50172Iv.A01(EnumC41021qm.A0B, migColorScheme6, 0.0f));
                    AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
                    anonymousClass273A012.A2P(c1gbA2N);
                    C26u c26uA013 = C26D.A01(c41681s6, null, 0);
                    C2HE c2heA05 = C2H9.A05(c41681s6, 0);
                    c2heA05.A2q(c149956yZ.A04);
                    c2heA05.A2b();
                    c2heA05.A2U();
                    c2heA05.A2g(zA0Q2 ? 1 : 0);
                    c2heA05.A2p(migColorScheme6);
                    AbstractC165607oQ.A1L(c26uA013, c2heA05);
                    String str2 = c149956yZ.A03;
                    if (str2 == null || str2.length() == 0) {
                        c2h9A2N = null;
                    } else {
                        C2HE c2heA052 = C2H9.A05(c41681s6, 0);
                        AbstractC165627oS.A1O(c2heA052, str2);
                        c2heA052.A2g(2);
                        c2heA052.A2p(migColorScheme6);
                        c2h9A2N = c2heA052.A2N();
                    }
                    c26uA013.A2P(c2h9A2N);
                    String str3 = c149956yZ.A02;
                    if (str3 == null || str3.length() == 0) {
                        c2h9A2N2 = null;
                    } else {
                        C2HE c2heA053 = C2H9.A05(c41681s6, 0);
                        AbstractC165627oS.A1O(c2heA053, str3);
                        c2heA053.A2g(zA0Q2 ? 1 : 0);
                        c2heA053.A2p(migColorScheme6);
                        c2h9A2N2 = c2heA053.A2N();
                    }
                    c26uA013.A2P(c2h9A2N2);
                    c26uA013.A0G();
                    c26uA013.A0K();
                    anonymousClass273A012.A2P(c26uA013.A00);
                    EnumC198289Yj enumC198289Yj = c149956yZ.A01;
                    C2GF c2gf = null;
                    if (enumC198289Yj != null) {
                        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
                        if (enumC198289Yj.ordinal() == zA0Q2) {
                            int iA05 = c45761zkA0O.A05(EnumC34131dQ.A1u, EnumC45771zl.SIZE_24);
                            C2GG c2ggA05 = C2GF.A05(c41681s6);
                            c2ggA05.A2S(iA05);
                            c2ggA05.A2P(migColorScheme6.BCT());
                            c2ggA05.A0G();
                            c2ggA05.A0D();
                            c2gf = c2ggA05.A00;
                        }
                    }
                    anonymousClass273A012.A2P(c2gf);
                    AbstractC165617oR.A1F(anonymousClass273A012, EnumC45451zD.A05);
                    AbstractC165607oQ.A1K(c26uA01, anonymousClass273A012);
                    boolean z2 = c188138tl.A06;
                    boolean zA1S = AnonymousClass001.A1S(c1gbA2N);
                    if (z2) {
                        C51542Pz c51542PzA05 = C51532Py.A05(c41681s6);
                        c51542PzA05.A2Q(migColorScheme6.Aw9());
                        c51542PzA05.A2P(0.5f);
                        c51542PzA05.A2R(0);
                        c51542PzA05.A0T();
                        if (zA1S) {
                            c51542PzA05.A1t(AnonymousClass277.START, r4.A00() + 36);
                        }
                        c51532PyA2N = c51542PzA05.A2N();
                    } else {
                        c51532PyA2N = null;
                    }
                    c26uA01.A2P(c51532PyA2N);
                    AbstractC93744aC.A1D(c26uA01, EnumC45451zD.A04);
                }
                return c26uA01.A00;
            }
            C9X9 c9x9 = (C9X9) this;
            C166127pQ c166127pQ = (C166127pQ) obj;
            int iA042 = AbstractC93754aD.A04(c166127pQ, c188138tl, 1);
            InterfaceC164647mX interfaceC164647mX6 = (InterfaceC164647mX) c188138tl.A02;
            if (!(interfaceC164647mX6 instanceof C113955Wf)) {
                return null;
            }
            MigColorScheme migColorScheme7 = c9x9.A00;
            InterfaceC22078AfE interfaceC22078AfE2 = c9x9.A02;
            InterfaceC875945w interfaceC875945w2 = c9x9.A01;
            C24750yX.A0K(interfaceC164647mX6, "null cannot be cast to non-null type com.facebook.xapp.messaging.threadview.model.xma.XmaMessage");
            C113955Wf c113955Wf4 = (C113955Wf) interfaceC164647mX6;
            C24750yX.A0G(migColorScheme7, 1);
            C18O.A1L(interfaceC22078AfE2, iA042, interfaceC875945w2);
            C24750yX.A0G(c113955Wf4, 5);
            C9LY c9ly2 = new C9LY();
            c9ly2.A00 = migColorScheme7;
            c9ly2.A04 = interfaceC22078AfE2;
            c9ly2.A01 = interfaceC875945w2;
            c9ly2.A03 = c166127pQ;
            c9ly2.A02 = c113955Wf4;
            c9ly = c9ly2;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9ly;
    }

    @Override // p000X.C2YB
    public final C1GB Cpm(C41681s6 c41681s6, Object obj, Object obj2) {
        Class<?> cls;
        C24750yX.A0G(c41681s6, 0);
        if (obj2 instanceof C188138tl) {
            C188138tl c188138tl = (C188138tl) obj2;
            if (c188138tl.f556$t == 1) {
                return A03(c188138tl, c41681s6, obj);
            }
        }
        Class<?> cls2 = getClass();
        Map map = C08O.A03;
        C24750yX.A0G(cls2, 1);
        throw AnonymousClass001.A0L(AbstractC10760Rg.A0k(AbstractC069208n.A01(cls2), " expects XmaSingleTemplateRenderContext auxiliary data, got: ", (obj2 == null || (cls = obj2.getClass()) == null) ? null : cls.getSimpleName()));
    }
}
