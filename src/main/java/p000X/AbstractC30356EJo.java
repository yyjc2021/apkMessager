package p000X;

import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.graphservice.interfaces.Tree;
import com.facebook.graphservice.tree.TreeBuilderJNI;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.montage.forked.viewer.model.ViewerInfo;
import com.facebook.messaging.montage.forked.viewer.overlays.slider.model.FbSliderVoteModel;
import com.facebook.messaging.montage.forked.viewer.overlays.slider.model.FbSliderVotesModel;
import com.facebook.messaging.montage.model.cards.MontageAddYoursSticker;
import com.facebook.messaging.montage.model.cards.MontageEventsSticker;
import com.facebook.messaging.montage.model.cards.MontageFeedbackOverlay;
import com.facebook.messaging.montage.model.cards.MontageFeedbackPoll;
import com.facebook.messaging.montage.model.cards.MontageFeedbackPollOption;
import com.facebook.messaging.montage.model.cards.MontageFundraiserSticker;
import com.facebook.messaging.montage.model.cards.MontageLinkSticker;
import com.facebook.messaging.montage.model.cards.MontageMusicSticker;
import com.facebook.messaging.montage.model.cards.MontageReactionSticker;
import com.facebook.messaging.montage.model.cards.MontageSliderSticker;
import com.facebook.messaging.montage.model.cards.MontageStickerAnimationAsset;
import com.facebook.messaging.montage.model.cards.MontageStickerOverlayBounds;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.tigon.tigonhuc.HucClient;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.EJo */
/* loaded from: classes7.dex */
public abstract class AbstractC30356EJo {
    public static final C273418w A00 = C273318u.A00(147849);

    /* JADX WARN: Multi-variable type inference failed */
    public static final MontageFeedbackOverlay A00(InterfaceC39441nf interfaceC39441nf) {
        Class<C31631Epu> cls;
        int i;
        HSF hsf = (HSF) interfaceC39441nf;
        HT4 ht4 = (HT4) hsf;
        String strA0v = ht4.A0v(GraphQLStringDefUtil.A00(), "GraphQLStoryOverlayLinkStickerStyle", -1491735382);
        if (strA0v == null) {
            strA0v = "";
        }
        String strA0t = ht4.A0t(-55181656);
        String str = strA0t != null ? strA0t : "";
        MontageStickerOverlayBounds montageStickerOverlayBoundsA0Z = ECK.A0Z();
        C58462jc c58462jcAcP = hsf.AcP();
        if (c58462jcAcP != null) {
            montageStickerOverlayBoundsA0Z = A0B(c58462jcAcP);
        }
        GB1 gb1 = new GB1();
        gb1.A00(montageStickerOverlayBoundsA0Z);
        gb1.A03 = strA0v;
        C2N6.A07(strA0v, "style");
        gb1.A04 = str;
        C30750EbN c30750EbNAwD = hsf.AwD();
        if (c30750EbNAwD != null) {
            switch (c30750EbNAwD.mTypeTag) {
                case -1675512395:
                    cls = C31631Epu.class;
                    i = 20882207;
                    break;
                case 2032681868:
                    cls = C31631Epu.class;
                    i = 367766694;
                    break;
            }
            C31631Epu c31631Epu = (C31631Epu) c30750EbNAwD.A0L(-1606223187, cls, i);
            if (c31631Epu != null) {
                ImmutableList immutableListA0w = c31631Epu.A0w();
                if (C0DB.A00(immutableListA0w)) {
                    gb1.A02 = AbstractC165607oQ.A0G(immutableListA0w, 0).A0t(1108410966);
                    gb1.A01 = AbstractC165607oQ.A0G(immutableListA0w, 0).A0t(1806572395);
                }
            }
        }
        return new MontageFeedbackOverlay(new MontageLinkSticker(gb1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final MontageFeedbackOverlay A01(InterfaceC39441nf interfaceC39441nf) {
        GL9 gl9 = new GL9();
        HSG hsg = (HSG) interfaceC39441nf;
        C58462jc c58462jcAcP = hsg.AcP();
        if (c58462jcAcP != null) {
            gl9.A02 = A0A(c58462jcAcP);
        }
        String strA0t = ((HT4) hsg).A0t(1851392783);
        if (strA0t != null) {
            gl9.A08 = strA0t;
        }
        C30751EbO c30751EbOAZk = hsg.AZk();
        if (c30751EbOAZk != null) {
            String strA0m = c30751EbOAZk.A0m();
            if (strA0m != null) {
                gl9.A06 = strA0m;
            }
            String strA0o = c30751EbOAZk.A0o();
            if (strA0o != null) {
                gl9.A07 = strA0o;
            }
        }
        return GL9.A00(gl9, FKS.A02);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0173  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final MontageFeedbackOverlay A02(InterfaceC39441nf interfaceC39441nf) {
        TreeJNI treeJNIA01;
        Tree result;
        Tree result2;
        String strA0k;
        HT4 ht4A0J;
        String strA0m;
        TreeBuilderJNI treeBuilderJNI;
        TreeBuilderJNI treeBuilderJNI2;
        C64Z c64z;
        C64Z c64zA00 = EJK.A00("StoryOverlaySliderPollSticker");
        HSC hsc = (HSC) interfaceC39441nf;
        HT4 ht4 = (HT4) hsc;
        String strA0t = ht4.A0t(2036780306);
        c64zA00.setString("background_color", strA0t);
        String strA0t2 = ht4.A0t(96632902);
        c64zA00.setString("emoji", strA0t2);
        String strA0t3 = ht4.A0t(-1648472118);
        c64zA00.setString("question_text_color", strA0t3);
        String strA0v = ht4.A0v(GraphQLStringDefUtil.A00(), "GraphQLStoryOverlaySliderStyle", -1792537389);
        c64zA00.A09(strA0v, "slider_style");
        C58462jc c58462jcBOS = hsc.BOS();
        if (c58462jcBOS == null) {
            treeJNIA01 = null;
        } else if (c58462jcBOS.isValidGraphServicesJNIModel()) {
            treeJNIA01 = c58462jcBOS.reinterpret(C58462jc.class, 1291861580);
        } else if ((c58462jcBOS instanceof Tree) && c58462jcBOS.isValidGraphServicesJNIModel() && (c64z = (C64Z) C58482jf.A00().newTreeBuilder(C18M.A00(306), C64Z.class, 1291861580, c58462jcBOS)) != null) {
            treeJNIA01 = c64z.A01();
        }
        c64zA00.setTree("voting_control_bounds", (Tree) treeJNIA01);
        C58462jc c58462jcA0K = C18N.A0K(ht4, -1030340122, -1672642741);
        if (c58462jcA0K == null) {
            result = null;
        } else if (c58462jcA0K.isValidGraphServicesJNIModel()) {
            result = c58462jcA0K.reinterpret(C58462jc.class, -1672642741);
        } else if ((c58462jcA0K instanceof Tree) && c58462jcA0K.isValidGraphServicesJNIModel() && (treeBuilderJNI2 = (TreeBuilderJNI) C58482jf.A00().newTreeBuilder("TextWithEntities", C64Z.class, -1672642741, c58462jcA0K)) != null) {
            result = treeBuilderJNI2.getResult(C58462jc.class, -1672642741);
        }
        c64zA00.setTree("question_text", result);
        C58462jc c58462jcA0K2 = C18N.A0K(ht4, -57918371, 864418276);
        if (c58462jcA0K2 == null) {
            result2 = null;
        } else if (c58462jcA0K2.isValidGraphServicesJNIModel()) {
            result2 = c58462jcA0K2.reinterpret(C58462jc.class, 864418276);
        } else if ((c58462jcA0K2 instanceof Tree) && c58462jcA0K2.isValidGraphServicesJNIModel() && (treeBuilderJNI = (TreeBuilderJNI) C58482jf.A00().newTreeBuilder("StoryCardSliderPoll", C64Z.class, 864418276, c58462jcA0K2)) != null) {
            result2 = treeBuilderJNI.getResult(C58462jc.class, 864418276);
        }
        c64zA00.setTree("slider_poll", result2);
        EJK ejk = (EJK) c64zA00.getResult(EJK.class, 431007235);
        ImmutableList.Builder builder = ImmutableList.builder();
        HT4 ht4A0J2 = C18N.A0J((HT4) interfaceC39441nf, C58462jc.class, 112397001, -677900950);
        if (ht4A0J2 != null) {
            C4GG c4ggA0e = C18N.A0e(ht4A0J2.A0a(-1664183594, C58462jc.class));
            while (c4ggA0e.hasNext()) {
                HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0e);
                if (ht4A0V != null && (ht4A0J = C18N.A0J(ht4A0V, C58462jc.class, -991716523, 495850845)) != null && ht4A0J.A0l() != null && (strA0m = ht4A0J.A0m()) != null) {
                    float doubleValue = (float) ht4A0V.getDoubleValue(3625706);
                    ViewerInfo viewerInfo = new ViewerInfo();
                    viewerInfo.A00 = strA0m;
                    viewerInfo.A01 = null;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    FbSliderVoteModel fbSliderVoteModel = new FbSliderVoteModel();
                    fbSliderVoteModel.A00 = doubleValue;
                    fbSliderVoteModel.A01 = viewerInfo;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builder.add((Object) fbSliderVoteModel);
                }
            }
        }
        ImmutableList.m410of();
        String strA0m2 = c58462jcA0K2 != null ? c58462jcA0K2.A0m() : null;
        ImmutableList immutableListBuild = builder.build();
        C2N6.A07(immutableListBuild, "votes");
        FbSliderVotesModel fbSliderVotesModel = new FbSliderVotesModel();
        fbSliderVotesModel.A03 = false;
        fbSliderVotesModel.A01 = "";
        fbSliderVotesModel.A02 = strA0m2;
        C2N6.A07(immutableListBuild, "votes");
        fbSliderVotesModel.A00 = immutableListBuild;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        MontageStickerOverlayBounds montageStickerOverlayBounds = new MontageStickerOverlayBounds(0.0d, 0.0d, 0.0d, 0.0d, 0.0d);
        if (c58462jcBOS != null) {
            montageStickerOverlayBounds = A0A(c58462jcBOS);
        }
        if (strA0v == null) {
            strA0v = "ig_slider";
        }
        if (c58462jcA0K == null || (strA0k = c58462jcA0K.A0k()) == null) {
            strA0k = "";
        }
        HashSet hashSetA0x = AnonymousClass001.A0x();
        HashSet hashSetA0e = AbstractC93764aE.A0e("stickerBounds", hashSetA0x, hashSetA0x);
        MontageSliderSticker montageSliderSticker = new MontageSliderSticker();
        montageSliderSticker.A03 = strA0t;
        montageSliderSticker.A04 = strA0t2;
        montageSliderSticker.A05 = strA0k;
        montageSliderSticker.A00 = ejk;
        montageSliderSticker.A02 = montageStickerOverlayBounds;
        montageSliderSticker.A06 = strA0v;
        montageSliderSticker.A07 = strA0t3;
        montageSliderSticker.A01 = fbSliderVotesModel;
        montageSliderSticker.A08 = Collections.unmodifiableSet(hashSetA0e);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new MontageFeedbackOverlay(montageSliderSticker);
    }

    public static final MontageFeedbackOverlay A03(InterfaceC39441nf interfaceC39441nf) {
        ImmutableList immutableListA1J;
        String strA0m;
        double dA00;
        double dA01;
        String strA0t;
        C30361EJt c30361EJt = (C30361EJt) interfaceC39441nf;
        C58462jc c58462jcA0K = C18N.A0K(c30361EJt, 61559079, 252701261);
        Preconditions.checkNotNull(c58462jcA0K);
        C58462jc c58462jcAcP = c30361EJt.AcP();
        HT4 ht4A0J = C18N.A0J(c58462jcA0K, C58462jc.class, 1445967214, 1058418060);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        String strA0m2 = c58462jcA0K.A0m();
        Preconditions.checkNotNull(strA0m2);
        String strA0m3 = ht4A0J != null ? ht4A0J.A0m() : null;
        String str = "";
        if (strA0m3 == null) {
            strA0m3 = "";
        }
        if (ht4A0J != null && (strA0t = ht4A0J.A0t(846386620)) != null) {
            str = strA0t;
        }
        MontageStickerOverlayBounds montageStickerOverlayBounds = new MontageStickerOverlayBounds(c58462jcAcP != null ? ECF.A02(c58462jcAcP) : 0.0d, c58462jcAcP != null ? ECF.A03(c58462jcAcP) : 0.0d, c58462jcAcP != null ? ECF.A04(c58462jcAcP) : 0.0d, c58462jcAcP != null ? ECF.A00(c58462jcAcP) : 0.0d, c58462jcAcP != null ? ECF.A01(c58462jcAcP) : 0.0d);
        if (ht4A0J != null) {
            C4GG c4ggA0l = ECI.A0l(ht4A0J, C58462jc.class, 1616278368, -1756893728);
            while (c4ggA0l.hasNext()) {
                HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0l);
                HT4 ht4A0J2 = C18N.A0J(ht4A0V, C58462jc.class, 93121264, 2129091275);
                if (ht4A0J2 != null) {
                    TreeJNI treeJNIA0L = ht4A0J2.A0L(-525984962, C58462jc.class, 1291861580);
                    String strA0m4 = ht4A0J2.A0m();
                    String strValueOf = String.valueOf(ht4A0V.A0u(GraphQLStringDefUtil.A00(), "GraphQLInspirationsAnimationAssetType"));
                    String strA0t2 = ht4A0J2.A0t(-1934345189);
                    double dA02 = treeJNIA0L != null ? ECF.A02(treeJNIA0L) : 0.0d;
                    double dA03 = treeJNIA0L != null ? ECF.A03(treeJNIA0L) : 0.0d;
                    double dA04 = treeJNIA0L != null ? ECF.A04(treeJNIA0L) : 0.0d;
                    if (treeJNIA0L != null) {
                        dA00 = ECF.A00(treeJNIA0L);
                        dA01 = ECF.A01(treeJNIA0L);
                    } else {
                        dA00 = 0.0d;
                        dA01 = 0.0d;
                    }
                    MontageStickerOverlayBounds montageStickerOverlayBounds2 = new MontageStickerOverlayBounds(dA02, dA03, dA04, dA00, dA01);
                    C24750yX.A0F(strValueOf);
                    C24750yX.A0F(strA0m4);
                    C24750yX.A0F(strA0t2);
                    arrayListA0t.add(new MontageStickerAnimationAsset(montageStickerOverlayBounds2, strValueOf, strA0m4, strA0t2));
                }
            }
        }
        C1F6 c1f6A17 = ECF.A17();
        C58462jc c58462jcA0K2 = C18N.A0K(c58462jcA0K, 304989928, -2006162290);
        if (c58462jcA0K2 != null && (immutableListA1J = c58462jcA0K2.A1J(746345224)) != null) {
            C4GG c4ggA0e = C18N.A0e(immutableListA1J);
            while (c4ggA0e.hasNext()) {
                HT4 ht4A0J3 = C18N.A0J(AbstractC93734aB.A0V(c4ggA0e), C58462jc.class, 1080394658, 733183825);
                if (ht4A0J3 != null && (strA0m = ht4A0J3.A0m()) != null) {
                    c1f6A17.A08(strA0m);
                }
            }
        }
        return new MontageFeedbackOverlay(new MontageReactionSticker(montageStickerOverlayBounds, C18N.A0d(arrayListA0t), c1f6A17.build(), strA0m2, strA0m3, str));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final MontageFeedbackOverlay A04(HS0 hs0) {
        HT4 ht4A0J;
        HT4 ht4A0Q;
        G5y g5y = new G5y();
        HT4 ht4 = (HT4) hs0;
        C58462jc c58462jcA0K = C18N.A0K(ht4, 1900313591, 1291861580);
        if (c58462jcA0K != null) {
            g5y.A00 = A0B(c58462jcA0K);
        }
        String strA0v = ht4.A0v(GraphQLStringDefUtil.A00(), "GraphQLStoryOverlayEventStickerVersion", -938524714);
        if (strA0v != null) {
            g5y.A0A = String.valueOf(strA0v);
        }
        String strA0v2 = ht4.A0v(GraphQLStringDefUtil.A00(), "GraphQLStoryOverlayEventInfoBarStyle", -1315146631);
        if (strA0v2 != null) {
            g5y.A05 = String.valueOf(strA0v2);
        }
        String strA0t = ht4.A0t(506553748);
        if (strA0t != null) {
            g5y.A09 = strA0t;
        }
        C58462jc c58462jcA0K2 = C18N.A0K(ht4, 96891546, -1189293645);
        if (c58462jcA0K2 != null) {
            g5y.A06 = c58462jcA0K2.A0l();
            g5y.A04 = c58462jcA0K2.A0m();
            g5y.A03 = c58462jcA0K2.A0t(-1763614670);
            g5y.A0E = c58462jcA0K2.getBooleanValue(-1893791606);
            g5y.A0D = c58462jcA0K2.getBooleanValue(-1217437898);
            Enum enumA0h = c58462jcA0K2.A0h(EnumC32470FLm.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1211949328);
            if (enumA0h != null) {
                g5y.A01 = String.valueOf(enumA0h);
            }
            HT4 ht4A0J2 = C18N.A0J(c58462jcA0K2, C58462jc.class, 446812962, 1745482795);
            if (ht4A0J2 != null) {
                g5y.A08 = ht4A0J2.A0l();
                g5y.A07 = ht4A0J2.A0t(1515823801);
            }
            Enum enumA0h2 = c58462jcA0K2.A0h(EnumC32472FLo.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1255634543);
            if (enumA0h2 != null) {
                g5y.A0C = String.valueOf(enumA0h2);
            }
            Enum enumA0h3 = c58462jcA0K2.A0h(PgM.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1143112006);
            if (enumA0h3 != null) {
                g5y.A0B = String.valueOf(enumA0h3);
            }
            HT4 ht4A0J3 = C18N.A0J(c58462jcA0K2, C58462jc.class, 178851754, -516302431);
            if (ht4A0J3 != null && (ht4A0J = C18N.A0J(ht4A0J3, C58462jc.class, 106642994, 1306371006)) != null && (ht4A0Q = ECF.A0Q(ht4A0J, C58462jc.class, -1389918428)) != null) {
                g5y.A02 = ht4A0Q.A0n();
            }
        } else {
            C18960nH.A0E("MontageFeedbackOverlayHelper", "event info bar event is null");
        }
        return new MontageFeedbackOverlay(new MontageEventsSticker(g5y));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final MontageFeedbackOverlay A05(HSE hse) {
        Class<C30747EbK> cls;
        int i;
        Class<C30746EbJ> cls2;
        int i2;
        HT4 ht4A0J;
        Class<C30745EbI> cls3;
        int i3;
        HT4 ht4 = (HT4) hse;
        String strA0v = ht4.A0v(GraphQLStringDefUtil.A00(), "GraphQLStoryOverlayFundraiserStyle", 620927995);
        if (strA0v == null) {
            strA0v = "";
        }
        MontageStickerOverlayBounds montageStickerOverlayBoundsA0Z = ECK.A0Z();
        C58462jc c58462jcAcP = hse.AcP();
        if (c58462jcAcP != null) {
            montageStickerOverlayBoundsA0Z = A0B(c58462jcAcP);
        }
        String strA0t = ht4.A0t(-761937713);
        Preconditions.checkNotNull(strA0t);
        GBY gby = new GBY();
        gby.A08 = strA0t;
        ECF.A1W(strA0t);
        GBY gbyA00 = gby.A00(montageStickerOverlayBoundsA0Z);
        gbyA00.A0A = strA0v;
        gbyA00.A06 = ht4.A0m();
        C30748EbL c30748EbLAq5 = hse.Aq5();
        if (c30748EbLAq5 != null) {
            gbyA00.A04 = c30748EbLAq5.A0t(-1304921495);
            gbyA00.A00 = c30748EbLAq5.getDoubleValue(-1651107436);
            gbyA00.A07 = c30748EbLAq5.getTypeName();
            switch (c30748EbLAq5.mTypeTag) {
                case -53184509:
                    cls = C30747EbK.class;
                    i = 194526665;
                    break;
                case 1279791693:
                    cls = C30747EbK.class;
                    i = 167738572;
                    break;
                default:
                    switch (c30748EbLAq5.mTypeTag) {
                        case -53184509:
                            cls2 = C30746EbJ.class;
                            i2 = 1314774946;
                            break;
                        case 1279791693:
                            cls2 = C30746EbJ.class;
                            i2 = -293479819;
                            break;
                    }
                    ht4A0J = C18N.A0J(c30748EbLAq5, cls2, -565102875, i2);
                    if (ht4A0J != null) {
                        gbyA00.A03 = ht4A0J.getTypeName();
                        switch (ht4A0J.mTypeTag) {
                            case -293479819:
                                cls3 = C30745EbI.class;
                                i3 = 1339923578;
                                break;
                            case 1314774946:
                                cls3 = C30745EbI.class;
                                i3 = -1238802408;
                                break;
                        }
                        HT4 ht4A0O = ECF.A0O(ht4A0J, cls3, i3);
                        if (ht4A0O != null) {
                            gbyA00.A02 = ht4A0O.A0n();
                            break;
                        }
                    }
                    break;
            }
            HT4 ht4A0J2 = C18N.A0J(c30748EbLAq5, cls, -60537909, i);
            if (ht4A0J2 != null) {
                gbyA00.A05 = ht4A0J2.A0k();
            }
            switch (c30748EbLAq5.mTypeTag) {
                case -53184509:
                    break;
                case 1279791693:
                    break;
            }
            ht4A0J = C18N.A0J(c30748EbLAq5, cls2, -565102875, i2);
            if (ht4A0J != null) {
            }
        }
        return new MontageFeedbackOverlay(null, null, null, null, null, null, new MontageFundraiserSticker(gbyA00), null, null, null, null, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final MontageFeedbackOverlay A06(HSH hsh) {
        SXW sxw;
        GL9 gl9 = new GL9();
        C58462jc c58462jcAcP = hsh.AcP();
        if (c58462jcAcP != null) {
            gl9.A02 = A0A(c58462jcAcP);
        }
        C31671EqY c31671EqYBFz = hsh.BFz();
        if (c31671EqYBFz != null) {
            C30753EbQ c30753EbQA0w = c31671EqYBFz.A0w();
            if (c30753EbQA0w != null && (sxw = (SXW) c30753EbQA0w.A0h(SXW.A03, -2034615233)) != null) {
                gl9.A01(sxw);
            }
            ImmutableList immutableListA0x = c31671EqYBFz.A0x();
            if (!immutableListA0x.isEmpty()) {
                gl9.A05 = ((TreeJNI) immutableListA0x.get(0)).getTypeName();
                gl9.A03 = AbstractC165607oQ.A0G(immutableListA0x, 0).A0m();
                gl9.A04 = AbstractC165607oQ.A0G(immutableListA0x, 0).A0l();
            }
        }
        HT4 ht4 = (HT4) hsh;
        String strA0t = ht4.A0t(-1469381355);
        if (strA0t != null) {
            gl9.A08 = strA0t;
        }
        String strA0t2 = ht4.A0t(1169975446);
        if (strA0t2 != null) {
            try {
                strA0t2 = URLDecoder.decode(strA0t2, "UTF-8");
            } catch (UnsupportedEncodingException unused) {
            }
            gl9.A07 = strA0t2;
        }
        gl9.A06 = ht4.A0t(-1602699443);
        return GL9.A00(gl9, FKS.A03);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final MontageFeedbackOverlay A07(HSI hsi) {
        String strA0k;
        double dA00;
        ImmutableList immutableListA1J;
        HT4 ht4 = (HT4) hsi;
        C58462jc c58462jcA0K = C18N.A0K(ht4, 3446719, 1261774150);
        Preconditions.checkNotNull(c58462jcA0K);
        C58462jc c58462jcBOS = hsi.BOS();
        String strA0m = c58462jcA0K.A0m();
        String strA0v = ht4.A0v(GraphQLStringDefUtil.A00(), "GraphQLStoryOverlayPollStyle", 109780401);
        if (strA0v == null) {
            strA0v = "UNSET_OR_UNRECOGNIZED_ENUM_VALUE";
        }
        C58462jc c58462jcA0K2 = C18N.A0K(ht4, -1030340122, -1672642741);
        if (c58462jcA0K2 == null || (strA0k = c58462jcA0K2.A0k()) == null) {
            strA0k = "";
        }
        String strA0o = c58462jcA0K.A0o();
        boolean booleanValue = c58462jcA0K.getBooleanValue(-282985720);
        boolean booleanValue2 = ((TreeJNI) hsi).getBooleanValue(-1456068130);
        int intValue = c58462jcA0K.getIntValue(1760627594);
        double dA01 = 0.0d;
        double dA02 = c58462jcBOS != null ? ECF.A02(c58462jcBOS) : 0.0d;
        double dA03 = c58462jcBOS != null ? ECF.A03(c58462jcBOS) : 0.0d;
        double dA04 = c58462jcBOS != null ? ECF.A04(c58462jcBOS) : 0.0d;
        if (c58462jcBOS != null) {
            dA00 = ECF.A00(c58462jcBOS);
            dA01 = ECF.A01(c58462jcBOS);
        } else {
            dA00 = 0.0d;
        }
        MontageStickerOverlayBounds montageStickerOverlayBounds = new MontageStickerOverlayBounds(dA02, dA03, dA04, dA00, dA01);
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        C4GG c4ggA0l = ECI.A0l(c58462jcA0K, C58462jc.class, -892168674, -2112583108);
        while (c4ggA0l.hasNext()) {
            HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0l);
            C1F6 c1f6A17 = ECF.A17();
            C58462jc c58462jcA0K3 = C18N.A0K(ht4A0V, -810660181, 596962671);
            if (c58462jcA0K3 != null && (immutableListA1J = c58462jcA0K3.A1J(500969110)) != null) {
                C4GG c4ggA0e = C18N.A0e(immutableListA1J);
                while (c4ggA0e.hasNext()) {
                    String strA12 = ECI.A12(c4ggA0e);
                    if (strA12 != null) {
                        c1f6A17.A08(strA12);
                    }
                }
            }
            builderA0x.add((Object) new MontageFeedbackPollOption(c1f6A17.build(), ht4A0V.A0k(), ht4A0V.getIntValue(100346066), ht4A0V.getIntValue(2082975610), ht4A0V.getIntValue(-1021072371)));
        }
        return new MontageFeedbackOverlay(new MontageFeedbackPoll(null, montageStickerOverlayBounds, C18N.A0d(AnonymousClass001.A0v(C1C4.A01(builderA0x))), strA0m, strA0v, strA0k, strA0o, intValue, booleanValue, booleanValue2));
    }

    public static final MontageFeedbackOverlay A08(C31193Eib c31193Eib) {
        C24750yX.A0G(c31193Eib, 0);
        C64Z c64zA00 = EJK.A00("StoryOverlayAddYoursSticker");
        c64zA00.setString("prompt_text", c31193Eib.A0t(1634460456));
        HT4 ht4A0J = C18N.A0J(c31193Eib, C31192Eia.class, 1900313591, 527810799);
        TreeJNI treeJNIA0H = ht4A0J != null ? AbstractC165607oQ.A0H(ht4A0J, C58462jc.class, 1236184964, 1291861580) : null;
        c64zA00.setString("sticker_id", c31193Eib.A0t(1176256058));
        C64Z c64zA002 = C58462jc.A00();
        c64zA002.A06("x", treeJNIA0H != null ? ECF.A02(treeJNIA0H) : 0.0d);
        c64zA002.A06("y", treeJNIA0H != null ? ECF.A03(treeJNIA0H) : 0.0d);
        c64zA002.A06(Property.ICON_TEXT_FIT_WIDTH, treeJNIA0H != null ? ECF.A04(treeJNIA0H) : 0.0d);
        c64zA002.A06(Property.ICON_TEXT_FIT_HEIGHT, treeJNIA0H != null ? ECF.A00(treeJNIA0H) : 0.0d);
        c64zA002.A06("rotation", treeJNIA0H != null ? ECF.A01(treeJNIA0H) : 0.0d);
        c64zA00.setTree("sticker_bounds", (Tree) c64zA002.A01());
        C64Z c64zA0R = ECF.A0R(C58482jf.A00(), AbstractC76793hO.A00(343), -1956241102);
        HT4 ht4A0J2 = C18N.A0J(c31193Eib, C31191EiZ.class, -979805852, -892050531);
        ECF.A1O(c64zA0R, ht4A0J2 != null ? ht4A0J2.A0m() : null);
        TreeJNI treeJNIA0L = c31193Eib.A0L(-979805852, C31191EiZ.class, -892050531);
        c64zA0R.A0A("is_disabled", treeJNIA0L != null ? treeJNIA0L.getBooleanValue(-464089615) : false);
        c64zA00.setTree("prompt", c64zA0R.getResult(C58462jc.class, -1956241102));
        c64zA00.setString("add_yours_sticker_id", c31193Eib.A0t(1176256058));
        c64zA00.A0A(AbstractC76793hO.A00(531), c31193Eib.getBooleanValue(-558343180));
        return new MontageFeedbackOverlay(new MontageAddYoursSticker((EJK) c64zA00.getResult(EJK.class, 431007235)));
    }

    public static final MontageFeedbackOverlay A09(C30366EJy c30366EJy) {
        double dA00;
        String strA0t;
        EKD ekdA0w;
        String strA0t2;
        EKD ekdA0w2;
        String strA0t3;
        String strA0t4;
        HT4 ht4A0J;
        String strA0n;
        HT4 ht4A0J2 = C18N.A0J(c30366EJy, EKC.class, -1383205195, -1349716425);
        TreeJNI treeJNIA0H = ht4A0J2 != null ? AbstractC165607oQ.A0H(ht4A0J2, C58462jc.class, 1236184964, 1291861580) : null;
        double dA01 = 0.0d;
        double dA02 = treeJNIA0H != null ? ECF.A02(treeJNIA0H) : 0.0d;
        double dA03 = treeJNIA0H != null ? ECF.A03(treeJNIA0H) : 0.0d;
        double dA04 = treeJNIA0H != null ? ECF.A04(treeJNIA0H) : 0.0d;
        if (treeJNIA0H != null) {
            dA00 = ECF.A00(treeJNIA0H);
            dA01 = ECF.A01(treeJNIA0H);
        } else {
            dA00 = 0.0d;
        }
        MontageStickerOverlayBounds montageStickerOverlayBounds = new MontageStickerOverlayBounds(dA02, dA03, dA04, dA00, dA01);
        EKD ekdA0w3 = c30366EJy.A0w();
        if (ekdA0w3 != null && (strA0t = ekdA0w3.A0t(-2028672891)) != null && (ekdA0w = c30366EJy.A0w()) != null && (strA0t2 = ekdA0w.A0t(-1698851154)) != null && (ekdA0w2 = c30366EJy.A0w()) != null && (strA0t3 = ekdA0w2.A0t(-461949816)) != null) {
            EKD ekdA0w4 = c30366EJy.A0w();
            if (ekdA0w4 == null || (strA0t4 = ekdA0w4.A0t(-1463088713)) == null) {
                strA0t4 = "";
            }
            HT4 ht4A0J3 = C18N.A0J(c30366EJy, EKB.class, 768356679, -562890321);
            if (ht4A0J3 != null && (ht4A0J = C18N.A0J(ht4A0J3, EKA.class, -58807444, -1912363824)) != null && (strA0n = ht4A0J.A0n()) != null) {
                return new MontageFeedbackOverlay(new MontageMusicSticker(montageStickerOverlayBounds, null, null, strA0n, strA0t3, strA0t4, strA0t, strA0t2, 0L, 0L));
            }
        }
        return null;
    }

    public static MontageStickerOverlayBounds A0A(TreeJNI treeJNI) {
        return new MontageStickerOverlayBounds(treeJNI.getDoubleValue(HucClient.BODY_UPLOAD_TIMEOUT_SECONDS), treeJNI.getDoubleValue(121), treeJNI.getDoubleValue(113126854), treeJNI.getDoubleValue(-1221029593), treeJNI.getDoubleValue(-40300674));
    }

    public static MontageStickerOverlayBounds A0B(TreeJNI treeJNI) {
        MontageStickerOverlayBounds.MontageStickerOverlayBoundsBuilder montageStickerOverlayBoundsBuilder = new MontageStickerOverlayBounds.MontageStickerOverlayBoundsBuilder();
        montageStickerOverlayBoundsBuilder.A00 = treeJNI.getDoubleValue(HucClient.BODY_UPLOAD_TIMEOUT_SECONDS);
        montageStickerOverlayBoundsBuilder.A01 = treeJNI.getDoubleValue(121);
        montageStickerOverlayBoundsBuilder.A04 = treeJNI.getDoubleValue(113126854);
        montageStickerOverlayBoundsBuilder.A02 = treeJNI.getDoubleValue(-1221029593);
        montageStickerOverlayBoundsBuilder.A03 = treeJNI.getDoubleValue(-40300674);
        return montageStickerOverlayBoundsBuilder.A00();
    }

    public static final ImmutableList A0C(ImmutableList immutableList) {
        MontageFeedbackOverlay montageFeedbackOverlayA08;
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        if (C0DB.A00(immutableList)) {
            C4GG c4ggA0e = C18N.A0e(immutableList);
            while (c4ggA0e.hasNext()) {
                C30361EJt c30361EJt = (C30361EJt) c4ggA0e.next();
                C31193Eib c31193Eib = (C31193Eib) c30361EJt.A0W(C31193Eib.class, -2052045001, 677509763, -1720278224);
                if (c31193Eib == null) {
                    C30366EJy c30366EJy = (C30366EJy) c30361EJt.A0W(C30366EJy.class, 315161951, 1502358707, -1865625179);
                    if (c30366EJy != null) {
                        A00.A00.get();
                        if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341328169016093L)) {
                            Preconditions.checkNotNull(c30366EJy);
                            C24750yX.A0C(c30366EJy);
                            montageFeedbackOverlayA08 = A09(c30366EJy);
                            if (montageFeedbackOverlayA08 != null) {
                                builderA0x.add((Object) montageFeedbackOverlayA08);
                            }
                        }
                    } else {
                        if (C18N.A0K(c30361EJt, 3446719, 1261774150) != null) {
                            montageFeedbackOverlayA08 = A07(c30361EJt);
                        } else if (C18N.A0K(c30361EJt, 61559079, 252701261) != null) {
                            montageFeedbackOverlayA08 = A03(c30361EJt);
                        } else if (C18N.A0K(c30361EJt, -57918371, 864418276) != null) {
                            montageFeedbackOverlayA08 = A02(c30361EJt);
                        } else if (c30361EJt.A0L(-779283193, C58462jc.class, -2086494645) != null) {
                            montageFeedbackOverlayA08 = A04(c30361EJt);
                        } else if (c30361EJt.A0t(-55181656) != null) {
                            montageFeedbackOverlayA08 = A00(c30361EJt);
                        } else if (c30361EJt.A0t(-761937713) != null) {
                            montageFeedbackOverlayA08 = A05(c30361EJt);
                        } else if (c30361EJt.AZk() != null) {
                            montageFeedbackOverlayA08 = A01(c30361EJt);
                        } else if (c30361EJt.BFz() != null) {
                            montageFeedbackOverlayA08 = A06(c30361EJt);
                        }
                        builderA0x.add((Object) montageFeedbackOverlayA08);
                    }
                } else if (C18N.A1X(AbstractC165617oR.A0Q(A00), 72341328167508750L)) {
                    montageFeedbackOverlayA08 = A08(c31193Eib);
                    builderA0x.add((Object) montageFeedbackOverlayA08);
                }
            }
        }
        return C1C4.A01(builderA0x);
    }
}
