package p000X;

import android.content.Intent;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.media.resharehub.model.ReshareHubPreviewModel;
import com.facebook.messaging.media.resharehub.model.ReshareHubTabModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.EzI, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32118EzI extends AbstractC874845h {
    public static final CallerContext A04 = CallerContext.A0B("ReshareHubMediaGallerySectionSpec");

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ReshareHubTabModel A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ENZ A03;

    public C32118EzI() {
        super("ReshareHubMediaGallerySection");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02a3  */
    @Override // p000X.AbstractC90174Ip
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        C31652EqF c31652EqFA0w;
        Uri uriA04;
        String strA0v;
        HT4 ht4A0J;
        HT4 ht4A0K;
        String strA0t;
        String strA0t2;
        switch (c89744Gn.A01) {
            case -1640855808:
                C4AQ c4aq = c89744Gn.A00.A01;
                Object[] objArr = c89744Gn.A03;
                int iA01 = AnonymousClass001.A01(objArr[0]);
                HT4 ht4 = (HT4) objArr[1];
                C32118EzI c32118EzI = (C32118EzI) c4aq;
                FbUserSession fbUserSession = c32118EzI.A00;
                ReshareHubTabModel reshareHubTabModel = c32118EzI.A01;
                AbstractC165637oT.A11(1, fbUserSession, reshareHubTabModel, ht4);
                AbstractC272018e.A05(147834);
                C1OF c1of = (C1OF) C272118f.A01(16587);
                HT4 ht4A0J2 = C18N.A0J(ht4, C31083Egm.class, -896505829, 928070719);
                HT4 ht4A0K2 = ht4A0J2 != null ? AbstractC165647oU.A0K(ht4A0J2, C58462jc.class, -114923296, -1322624493) : null;
                String strA0q = ht4A0K2 != null ? ht4A0K2.A0q() : null;
                if (strA0q == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                if (ht4A0K2 != null) {
                    int iA04 = AbstractC165607oQ.A04(ht4A0K2);
                    if (Integer.valueOf(iA04) != null) {
                        String strA0t3 = ht4.A0t(-1819551619);
                        if (strA0t3 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        HT4 ht4A0J3 = C18N.A0J(ht4A0K2, C58462jc.class, -147320908, 427103447);
                        if (ht4A0J3 == null || (strA0t2 = ht4A0J3.A0t(557119639)) == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        String strA0t4 = ht4A0J3.A0t(1980661520);
                        if (strA0t4 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        GraphQLStringDefUtil graphQLStringDefUtilA00 = GraphQLStringDefUtil.A00();
                        String strA00 = AbstractC93724aA.A00(21);
                        String strA0v2 = ht4.A0v(graphQLStringDefUtilA00, strA00, -537064932);
                        if (strA0v2 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        String strA0o = ht4A0K2.A0o();
                        if (strA0o == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        int iA05 = AbstractC165607oQ.A05(ht4A0K2);
                        if (Integer.valueOf(iA05) == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        String strA0t5 = ht4.A0t(-1819551619);
                        if (strA0t5 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        String str = reshareHubTabModel.A08;
                        C2N6.A07(str, "sessionId");
                        FLJ flj = reshareHubTabModel.A03;
                        C2N6.A07(flj, "tabType");
                        ThreadKey threadKey = reshareHubTabModel.A04;
                        ReshareHubPreviewModel reshareHubPreviewModel = new ReshareHubPreviewModel();
                        reshareHubPreviewModel.A05 = strA0q;
                        reshareHubPreviewModel.A00 = iA04;
                        reshareHubPreviewModel.A06 = strA0t3;
                        reshareHubPreviewModel.A07 = strA0t2;
                        reshareHubPreviewModel.A08 = strA0t4;
                        reshareHubPreviewModel.A01 = iA01;
                        reshareHubPreviewModel.A09 = strA0v2;
                        reshareHubPreviewModel.A0A = strA0o;
                        reshareHubPreviewModel.A02 = iA05;
                        reshareHubPreviewModel.A0B = strA0t5;
                        C2N6.A07(str, "sessionId");
                        reshareHubPreviewModel.A0C = str;
                        C2N6.A07(flj, "tabType");
                        reshareHubPreviewModel.A03 = flj;
                        reshareHubPreviewModel.A04 = threadKey;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        Intent intentA08 = AnonymousClass001.A08(AbstractC22351AkC.A00(480));
                        intentA08.putExtra(AbstractC22351AkC.A00(718), reshareHubPreviewModel);
                        C1OF.A02(intentA08, c1of);
                        String.valueOf(threadKey != null ? AbstractC165617oR.A0j(threadKey) : null);
                        C24750yX.A0C(str);
                        C24750yX.A0C(flj);
                        if (ht4.A0t(-1819551619) == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        if (ECG.A10(ht4, strA00, -537064932) == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        return null;
                    }
                }
                throw AnonymousClass001.A0P("Required value was null.");
            case 83572483:
                C4AQ c4aq2 = c89744Gn.A00.A01;
                HT4 ht42 = (HT4) c89744Gn.A03[1];
                ReshareHubTabModel reshareHubTabModel2 = ((C32118EzI) c4aq2).A01;
                C18O.A1L(reshareHubTabModel2, 1, ht42);
                AbstractC272018e.A05(147834);
                ThreadKey threadKey2 = reshareHubTabModel2.A04;
                String.valueOf(threadKey2 != null ? AbstractC165617oR.A0j(threadKey2) : null);
                C24750yX.A0C(reshareHubTabModel2.A08);
                C24750yX.A0C(reshareHubTabModel2.A03);
                if (ht42.A0t(-1819551619) == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                if (ht42.A0v(GraphQLStringDefUtil.A00(), AbstractC93724aA.A00(21), -537064932) == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                return null;
            case 239392008:
                C2QO c2qo = (C2QO) obj;
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq3 = c1gf.A01;
                C44101wk c44101wk = (C44101wk) c1gf.A00;
                C31084Egn c31084Egn = (C31084Egn) c2qo.A01;
                int i = c2qo.A00;
                C32118EzI c32118EzI2 = (C32118EzI) c4aq3;
                FbUserSession fbUserSession2 = c32118EzI2.A00;
                MigColorScheme migColorScheme = c32118EzI2.A02;
                C18O.A1L(c44101wk, 0, fbUserSession2);
                C45761zk c45761zkA0K = AbstractC22360AkL.A0K(migColorScheme, 4);
                C2Q5 c2q5 = new C2Q5();
                C24750yX.A0G(c45761zkA0K, 4);
                EEQ eeqA2N = null;
                if (c31084Egn == null || (ht4A0J = C18N.A0J(c31084Egn, C31083Egm.class, -896505829, 928070719)) == null || (ht4A0K = AbstractC165647oU.A0K(ht4A0J, C58462jc.class, -114923296, -1322624493)) == null || (strA0t = ht4A0K.A0t(1825632156)) == null) {
                    uriA04 = null;
                    if (c31084Egn == null) {
                        strA0v = null;
                    }
                    AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c44101wk, null);
                    if (c31084Egn != null) {
                        throw AnonymousClass001.A0O();
                    }
                    Integer numValueOf = Integer.valueOf(i);
                    anonymousClass273A01.A1d(AbstractC90174Ip.A0F(c44101wk, C32118EzI.class, "ReshareHubMediaGallerySection", new Object[]{numValueOf, c31084Egn}, 83572483));
                    anonymousClass273A01.A0z(0.5f);
                    anonymousClass273A01.A1a(AbstractC90174Ip.A0F(c44101wk, C32118EzI.class, "ReshareHubMediaGallerySection", new Object[]{numValueOf, c31084Egn}, -1640855808));
                    if (uriA04 != null) {
                        EEP eep = new EEP(c44101wk, new EEQ());
                        EEQ eeq = eep.A01;
                        eeq.A05 = fbUserSession2;
                        BitSet bitSet = eep.A02;
                        bitSet.set(1);
                        eeq.A06 = A04;
                        bitSet.set(0);
                        eeq.A04 = uriA04;
                        bitSet.set(2);
                        eeqA2N = eep.A2N();
                    }
                    anonymousClass273A01.A2P(eeqA2N);
                    if (C24750yX.areEqual(strA0v, "VIDEO") || C24750yX.areEqual(strA0v, "REEL")) {
                        C2GG c2ggA05 = C2GF.A05(anonymousClass273A01.A01);
                        c2ggA05.A2O();
                        c2ggA05.A0p(16.0f);
                        c2ggA05.A0a(16.0f);
                        c2ggA05.A0G();
                        AbstractC165617oR.A16(c2ggA05, EnumC34131dQ.A0P, c45761zkA0K);
                        c2ggA05.A2P(migColorScheme.BOc());
                        c2ggA05.A0R();
                        c2ggA05.A13(8.0f);
                        c2ggA05.A1v(AnonymousClass277.END, 8.0f);
                        c2ggA05.A0D();
                        anonymousClass273A01.A2P(c2ggA05.A00);
                    }
                    return AbstractC22354AkF.A0d(anonymousClass273A01.A00, c2q5);
                }
                try {
                    uriA04 = C0C4.A04(strA0t);
                } catch (SecurityException | UnsupportedOperationException unused) {
                    uriA04 = null;
                }
                strA0v = c31084Egn.A0v(GraphQLStringDefUtil.A00(), AbstractC93724aA.A00(21), -537064932);
                AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c44101wk, null);
                if (c31084Egn != null) {
                }
                break;
            case 947264300:
                C2QD c2qd = (C2QD) obj;
                HT4 ht43 = (HT4) c2qd.A01;
                HT4 ht44 = (HT4) c2qd.A00;
                return Boolean.valueOf(C24750yX.areEqual(ht43 != null ? ht43.A0t(-1819551619) : null, ht44 != null ? ht44.A0t(-1819551619) : null));
            case 1935729872:
                JTJ jtj = (JTJ) obj;
                C44101wk c44101wk2 = (C44101wk) c89744Gn.A00.A00;
                C31653EqG c31653EqG = (C31653EqG) jtj.A03;
                EnumC36982HgW enumC36982HgW = jtj.A00;
                C24750yX.A0G(c44101wk2, 0);
                C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
                if (EnumC36982HgW.FROM_NETWORK.equals(enumC36982HgW)) {
                    if (c31653EqG == null || (c31652EqFA0w = c31653EqG.A0w()) == null || c31652EqFA0w.A0w().isEmpty()) {
                        throw AnonymousClass001.A0P("Check failed.");
                    }
                    C31652EqF c31652EqFA0w2 = c31653EqG.A0w();
                    ImmutableList immutableListA0w = c31652EqFA0w2 != null ? c31652EqFA0w2.A0w() : null;
                    if (immutableListA0w == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    if (AbstractC165607oQ.A0x((C31085Ego) immutableListA0w.get(0), C31084Egn.class, 1097546742, -861086544).isEmpty()) {
                        throw AnonymousClass001.A0P("Check failed.");
                    }
                    C2Q1 c2q1A00 = C2Q0.A00(c44101wk2);
                    C31652EqF c31652EqFA0w3 = c31653EqG.A0w();
                    if (c31652EqFA0w3 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    c2q1A00.A06(AbstractC165607oQ.A0x((C31085Ego) c31652EqFA0w3.A0w().get(0), C31084Egn.class, 1097546742, -861086544));
                    c2q1A00.A05(AbstractC90174Ip.A0E(c44101wk2, C32118EzI.class, "ReshareHubMediaGallerySection", 239392008));
                    c2q1A00.A04(AbstractC90174Ip.A0A(c44101wk2, C32118EzI.class, "ReshareHubMediaGallerySection"));
                    c45131yYA0W.A00(c2q1A00);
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
        ENZ enz = this.A03;
        C24750yX.A0G(c44101wk, 0);
        C45141yZ c45141yZ = new C45141yZ();
        C38738IXb c38738IXb = new C38738IXb();
        c38738IXb.A04 = enz;
        c38738IXb.A01 = AbstractC90174Ip.A06(c44101wk, C32118EzI.class, "ReshareHubMediaGallerySection");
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
                C32118EzI c32118EzI = (C32118EzI) abstractC874845h;
                MigColorScheme migColorScheme = this.A02;
                MigColorScheme migColorScheme2 = c32118EzI.A02;
                if (migColorScheme == null) {
                    if (migColorScheme2 != null) {
                        return false;
                    }
                }
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = c32118EzI.A00;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                ENZ enz = this.A03;
                ENZ enz2 = c32118EzI.A03;
                if (enz != null) {
                    if (!enz.equals(enz2)) {
                        return false;
                    }
                } else if (enz2 != null) {
                    return false;
                }
                ReshareHubTabModel reshareHubTabModel = this.A01;
                ReshareHubTabModel reshareHubTabModel2 = c32118EzI.A01;
                if (reshareHubTabModel != null) {
                    if (!reshareHubTabModel.equals(reshareHubTabModel2)) {
                        return false;
                    }
                } else if (reshareHubTabModel2 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }
}
