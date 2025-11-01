package p000X;

import android.content.Context;
import android.graphics.PointF;
import android.view.View;
import android.widget.FrameLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.litho.LithoView;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.montage.logging.storyevent.MessengerStoryViewerLoggerData;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.resources.p103ui.FbFrameLayout;
import com.facebook.user.model.User;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.EyJ */
/* loaded from: classes7.dex */
public final class C32059EyJ extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EJK A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C30281EGj A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C30317EHx A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C27501CwE A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EnumC143056mU A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC36408HRi A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EKN A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C33195FlW A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A09;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A0A;

    public C32059EyJ() {
        super("StoryViewerTappableStickerComponent");
    }

    public static C31829Eu4 A05(C41681s6 c41681s6) {
        C32059EyJ c32059EyJ = new C32059EyJ();
        C31829Eu4 c31829Eu4 = new C31829Eu4(c32059EyJ, c41681s6, 0, 0);
        c31829Eu4.A03 = new String[]{"appNavigationDelegate", "bucketEvents", "currentCard", "fbUserSession", "montageLaunchSource", "stickerType", "storyCardOverlay", "storyViewerContext", "storyViewerInterruptManager", "tappableStickerDelegate", "viewerSessionId"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(11);
        c31829Eu4.A02 = bitSetA1D;
        c31829Eu4.A01 = c32059EyJ;
        c31829Eu4.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c31829Eu4;
    }

    public static final void A06(View view, FbUserSession fbUserSession, InterfaceC44228KtA interfaceC44228KtA, InterfaceC44229KtB interfaceC44229KtB, HMQ hmq, C41681s6 c41681s6, C2Pl c2Pl, String str, int[] iArr, double d, boolean z) {
        if (C18N.A1X(ECF.A0w(98439), 72340842839218159L)) {
            z = true;
        }
        view.post(new RunnableC36111HFb(view, fbUserSession, interfaceC44228KtA, interfaceC44229KtB, hmq, c41681s6, c2Pl, str, iArr, d, z));
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x006a, code lost:
    
        if (r11 != false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x006c, code lost:
    
        r1 = r18.getTop();
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x00d2, code lost:
    
        if (r11 != false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x00d4, code lost:
    
        r1 = r18.getTop();
        r0 = r18.getHeight();
     */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A07(View view, InterfaceC44228KtA interfaceC44228KtA, InterfaceC44229KtB interfaceC44229KtB, I04 i04, int[] iArr, double d) {
        int i;
        int i2;
        int i3;
        boolean z;
        float f;
        float f2;
        float rotation;
        PointF pointF;
        int i4;
        Integer num = C0RG.A01;
        i04.A0Q(num);
        if (iArr == null) {
            i = 1;
            C24750yX.A0G(view, 1);
            if (d < 0.3d) {
                z = false;
            } else {
                z = true;
                num = C0RG.A00;
            }
            i04.A0G(num);
            double[] dArr = new double[2];
            float rotation2 = view.getRotation();
            float rotation3 = view.getRotation();
            if (rotation2 > 0.0f) {
                f = 360.0f;
                f2 = rotation3 % 360.0f;
            } else {
                f = 360.0f;
                f2 = -(Math.abs(rotation3) % 360.0f);
            }
            double d2 = f2;
            float rotation4 = view.getRotation();
            float rotation5 = view.getRotation();
            if (rotation4 > 180.0f) {
                rotation = rotation5 - f;
            } else {
                if (rotation5 < -180.0f) {
                    rotation = view.getRotation() + f;
                }
                pointF = new PointF(view.getLeft() + (view.getWidth() / 2), 0.0f);
                i4 = z ? -10 : 10;
                if (d2 > -90.0d || d2 >= 90.0d) {
                    if ((d2 < -90.0d || d2 < -180.0d) && (d2 <= 90.0d || d2 > 180.0d)) {
                        int top = view.getTop();
                        int height = view.getHeight() / 2;
                        int top2 = top + height;
                        float f3 = top2;
                        pointF.y = f3;
                        PointF pointFA00 = JCD.A00(pointF.x, f3, view.getLeft(), view.getTop(), view.getRotation());
                        dArr[0] = pointFA00.x - view.getLeft();
                        double top3 = (pointFA00.y - view.getTop()) + i4;
                        dArr[1] = top3;
                        i2 = (int) dArr[0];
                        i3 = (int) top3;
                    }
                }
            }
            d2 = rotation;
            pointF = new PointF(view.getLeft() + (view.getWidth() / 2), 0.0f);
            if (z) {
            }
            if (d2 > -90.0d) {
                if (d2 < -90.0d) {
                    int top4 = view.getTop();
                    int height2 = view.getHeight() / 2;
                    int top22 = top4 + height2;
                    float f32 = top22;
                    pointF.y = f32;
                    PointF pointFA002 = JCD.A00(pointF.x, f32, view.getLeft(), view.getTop(), view.getRotation());
                    dArr[0] = pointFA002.x - view.getLeft();
                    double top32 = (pointFA002.y - view.getTop()) + i4;
                    dArr[1] = top32;
                    i2 = (int) dArr[0];
                    i3 = (int) top32;
                } else {
                    int top42 = view.getTop();
                    int height22 = view.getHeight() / 2;
                    int top222 = top42 + height22;
                    float f322 = top222;
                    pointF.y = f322;
                    PointF pointFA0022 = JCD.A00(pointF.x, f322, view.getLeft(), view.getTop(), view.getRotation());
                    dArr[0] = pointFA0022.x - view.getLeft();
                    double top322 = (pointFA0022.y - view.getTop()) + i4;
                    dArr[1] = top322;
                    i2 = (int) dArr[0];
                    i3 = (int) top322;
                }
            }
        } else {
            i = 1;
            C24750yX.A0G(view, 1);
            i04.A0G(C0RG.A00);
            PointF pointFA003 = JCD.A00(iArr[0], iArr[1], view.getLeft(), view.getTop(), view.getRotation());
            int iA02 = AbstractC81593qX.A02(12.0f);
            i2 = (int) pointFA003.x;
            i3 = ((int) pointFA003.y) - iA02;
        }
        i04.A0E(view, i2, i3, i, i);
        i04.A0L = interfaceC44229KtB;
        i04.A0K = interfaceC44228KtA;
        i04.A08();
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == 829436257) {
            C24750yX.A0G(c89744Gn.A03[0], 2);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C32090Eyo();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:258:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x0518  */
    /* JADX WARN: Removed duplicated region for block: B:439:0x05b4  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x0670  */
    /* JADX WARN: Removed duplicated region for block: B:489:? A[RETURN, SYNTHETIC] */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        int i;
        boolean zEquals;
        String strA0l;
        String strA0u;
        ImmutableList immutableListA0x;
        HT4 ht4;
        Enum enumA0h;
        View.OnClickListener f1g;
        C30753EbQ c30753EbQA0w;
        C31631Epu c31631Epu;
        String strA0o;
        String strA0v;
        C58462jc c58462jcAcP;
        HT4 ht4A0G;
        String strA0t;
        String str;
        HT4 ht4A0J;
        String strA0m;
        C58462jc c58462jcAcP2;
        String strA0t2;
        HT4 ht4A0J2;
        String strA0t3;
        HT4 ht4A0J3;
        HT4 ht4A0J4;
        C58462jc c58462jcAcP3;
        C58462jc c58462jcAcP4;
        String strA0o2;
        EIM eimAyG;
        HT4 ht4A0J5;
        HT4 ht4A0J6;
        String strA0o3;
        String str2;
        C32090Eyo c32090Eyo = (C32090Eyo) AbstractC165617oR.A0K(c41681s6);
        FrameLayout frameLayout = (FrameLayout) obj;
        FbUserSession fbUserSession = this.A00;
        C30281EGj c30281EGj = this.A02;
        InterfaceC36408HRi interfaceC36408HRi = this.A06;
        String str3 = this.A0A;
        EKN ekn = this.A07;
        C27501CwE c27501CwE = this.A04;
        EJK ejk = this.A01;
        String str4 = this.A09;
        C33195FlW c33195FlW = this.A08;
        EnumC143056mU enumC143056mU = this.A05;
        C45611zV c45611zV = c32090Eyo.A00;
        G0U g0u = c32090Eyo.A01;
        boolean zA1W = AbstractC93744aC.A1W(frameLayout);
        AbstractC22363AkO.A1V(fbUserSession, c30281EGj, interfaceC36408HRi, str3, ekn);
        AbstractC22362AkN.A1U(c27501CwE, ejk, str4);
        C24750yX.A0G(c33195FlW, 11);
        AbstractC22357AkI.A1Q(enumC143056mU, 12, c45611zV);
        C24750yX.A0G(g0u, 14);
        C271918d c271918dA0Q = AbstractC22358AkJ.A0Q(c41681s6, 99052);
        C271918d c271918dA00 = C271918d.A00(101141);
        C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 101144);
        EIG eig = (EIG) interfaceC36408HRi;
        if (AbstractC33166Fl3.A00((EJN) eig.A06.get()) != null) {
            if (frameLayout.getChildCount() == 0) {
                frameLayout.addView(new LithoView(c41681s6));
            }
            String str5 = eig.A01.A0G;
            if (str5 == null) {
                throw AnonymousClass001.A0O();
            }
            c41681s6.A06(C1GE.A03, C32059EyJ.class, "StoryViewerTappableStickerComponent", new Object[]{g0u}, 829436257);
            View childAt = frameLayout.getChildAt(zA1W ? 1 : 0);
            C24750yX.A0K(childAt, C18M.A00(14));
            childAt.setId(R.id._name_removed__res_0x7f0b1661);
            int iHashCode = str4.hashCode();
            switch (iHashCode) {
                case -1187750771:
                    i = !str4.equals("StoryOverlayLocationSticker") ? 2132021509 : 2132024846;
                    strA0u = c41681s6.A0P(i);
                    break;
                case 464250483:
                    zEquals = str4.equals("StoryOverlayResharedPost");
                    i = 2132031723;
                    if (!zEquals) {
                    }
                    strA0u = c41681s6.A0P(i);
                    break;
                case 612587614:
                    if (str4.equals("StoryOverlayTagSticker")) {
                        i = 2132033863;
                        if ("LOCATION".equals(ejk.A0u(GraphQLStringDefUtil.A00(), "GraphQLStoryOverlayTagType"))) {
                        }
                    }
                    strA0u = c41681s6.A0P(i);
                    break;
                case 1936822056:
                    zEquals = str4.equals("StoryOverlayLinkSticker");
                    i = 2132024697;
                    if (!zEquals) {
                    }
                    strA0u = c41681s6.A0P(i);
                    break;
                case 2034282950:
                    if (str4.equals("StoryOverlayResharedContent")) {
                        C31671EqY c31671EqY = (C31671EqY) ejk.A0L(109770997, C31671EqY.class, 2137293684);
                        if (c31671EqY == null || (immutableListA0x = c31671EqY.A0x()) == null || (ht4 = (HT4) AbstractC12100Xa.A0V(immutableListA0x)) == null || (strA0l = ht4.A0l()) == null) {
                            strA0l = "";
                        }
                        strA0u = AbstractC165617oR.A0u(c41681s6, strA0l, 2132031724);
                        break;
                    }
                    strA0u = c41681s6.A0P(i);
                    break;
            }
            childAt.setContentDescription(strA0u);
            C2KC.A01(childAt, C0RG.A01);
            C02P c02p = (C02P) C272118f.A01(131141);
            FUz fUz = (FUz) c271918dA0Q.get();
            Object objA01 = C272118f.A01(3);
            G9Y g9y = (G9Y) C272118f.A01(101147);
            FZM fzm = (FZM) c29931LmA0L.get();
            C34302GHg c34302GHg = (C34302GHg) C272118f.A01(101148);
            C33168Fl5 c33168Fl5 = (C33168Fl5) c271918dA00.get();
            C272118f.A01(98519);
            C2Pl c2Pl = (C2Pl) C272118f.A01(98439);
            switch (iHashCode) {
                case -2135965385:
                    if (str4.equals("StoryOverlayFundraiserSticker")) {
                        C58462jc c58462jcAcP5 = ejk.AcP();
                        if (c58462jcAcP5 != null) {
                            double dA03 = ECF.A03(c58462jcAcP5);
                            if (Double.valueOf(dA03) != null) {
                                f1g = new ViewOnClickListenerC34495GaT(fbUserSession, ejk, c41681s6, g9y, c33168Fl5, c2Pl, c27501CwE, interfaceC36408HRi, ekn, dA03);
                                K0Y k0y = new K0Y(zA1W ? 1 : 0);
                                eimAyG = interfaceC36408HRi.AyG();
                                if (eimAyG == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                int i2 = eimAyG.A02;
                                EIM eimAyG2 = interfaceC36408HRi.AyG();
                                if (eimAyG2 == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                IFC ifc = new IFC(i2, eimAyG2.A01, zA1W ? 1 : 0);
                                C58462jc c58462jcAcP6 = ejk.AcP();
                                if (c58462jcAcP6 != null) {
                                    EKY.A01.A01(childAt, ((EKY) fUz.A00.get()).A02(childAt, fbUserSession, c58462jcAcP6, ifc, childAt.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19002f) * 2));
                                }
                                childAt.setOnClickListener(f1g);
                                if (f1g instanceof AbstractViewOnClickListenerC34511Gaj) {
                                    AbstractViewOnClickListenerC34511Gaj abstractViewOnClickListenerC34511Gaj = (AbstractViewOnClickListenerC34511Gaj) f1g;
                                    abstractViewOnClickListenerC34511Gaj.A00 = k0y;
                                    childAt.setOnTouchListener(abstractViewOnClickListenerC34511Gaj);
                                } else {
                                    childAt.setOnTouchListener(k0y);
                                }
                            }
                        }
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    if (str4.equals("StoryOverlayLinkSticker")) {
                        return;
                    }
                    User userA0Y = C18P.A0Y();
                    c29931LmA0L.get();
                    if ((userA0Y != null && (str2 = userA0Y.A17) != null && str2.equals(interfaceC36408HRi.AaJ())) || (ht4A0J5 = C18N.A0J(ejk, C30750EbN.class, -1165975421, 2032681868)) == null || (ht4A0J6 = C18N.A0J(ht4A0J5, C31631Epu.class, -1606223187, 367766694)) == null || (strA0o3 = ht4A0J6.A0o()) == null) {
                        return;
                    }
                    if ("https://m.facebook.com/coronavirus_info/".equals(strA0o3) || C24750yX.A0W("https://www.fb.me/msg/", 1, strA0o3)) {
                        g0u.A01 = frameLayout;
                        g0u.A00 = childAt;
                        return;
                    }
                    return;
                case -2032097609:
                    if (str4.equals("StoryOverlayResharedFbShortsSticker") && (c58462jcAcP4 = ejk.AcP()) != null && (strA0o2 = ejk.A0o()) != null) {
                        double dA032 = ECF.A03(c58462jcAcP4);
                        if (Double.valueOf(dA032) == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        f1g = new F1E(fbUserSession, new C34843GgK(fbUserSession, c41681s6, c45611zV, strA0o2), c41681s6, g9y, c2Pl, ekn, str5, dA032);
                        K0Y k0y2 = new K0Y(zA1W ? 1 : 0);
                        eimAyG = interfaceC36408HRi.AyG();
                        if (eimAyG == null) {
                        }
                    }
                    if (str4.equals("StoryOverlayLinkSticker")) {
                    }
                    break;
                case -1187750771:
                    if (str4.equals("StoryOverlayLocationSticker") && (ht4A0J3 = C18N.A0J(ejk, C58462jc.class, 596101811, -1841702770)) != null && (ht4A0J4 = C18N.A0J(ht4A0J3, C58462jc.class, -1796733735, -101348027)) != null && (c58462jcAcP3 = ejk.AcP()) != null) {
                        String strA0m2 = ht4A0J4.A0m();
                        if (strA0m2 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        double dA033 = ECF.A03(c58462jcAcP3);
                        if (Double.valueOf(dA033) == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        f1g = new ViewOnClickListenerC34493GaR(fbUserSession, new C34846GgN(fbUserSession, c41681s6, c45611zV, c34302GHg, str5, strA0m2, 1), c41681s6, g9y, c34302GHg, c2Pl, ekn, str5, dA033);
                        K0Y k0y22 = new K0Y(zA1W ? 1 : 0);
                        eimAyG = interfaceC36408HRi.AyG();
                        if (eimAyG == null) {
                        }
                    }
                    if (str4.equals("StoryOverlayLinkSticker")) {
                    }
                    break;
                case -491147773:
                    if (str4.equals("XFBStoryOverlayCommunitySticker") && (ht4A0J2 = C18N.A0J(ejk, C58462jc.class, -1480249367, -1944712356)) != null && (strA0t3 = ht4A0J2.A0t(-1788203942)) != null) {
                        C33827FwQ c33827FwQ = (C33827FwQ) AbstractC272018e.A05(101126);
                        MessengerStoryViewerLoggerData messengerStoryViewerLoggerData = new MessengerStoryViewerLoggerData(enumC143056mU, AbstractC18180ln.A0g(str5), null, null, AbstractC22355AkG.A06(fbUserSession), zA1W);
                        C34351GJl.A00(null, C2KN.A05, C2KO.A04, C2KS.A07, null, (C34351GJl) C273418w.A0D(c33827FwQ.A00), messengerStoryViewerLoggerData);
                        f1g = new GaL(c27501CwE, c41681s6, messengerStoryViewerLoggerData, fbUserSession, c33827FwQ, strA0t3, 1);
                        K0Y k0y222 = new K0Y(zA1W ? 1 : 0);
                        eimAyG = interfaceC36408HRi.AyG();
                        if (eimAyG == null) {
                        }
                    }
                    if (str4.equals("StoryOverlayLinkSticker")) {
                    }
                    break;
                case 464250483:
                    if (str4.equals("StoryOverlayResharedPost") && (ht4A0J = C18N.A0J(ejk, C30751EbO.class, -1842344294, 1051092418)) != null && (strA0m = ht4A0J.A0m()) != null && (c58462jcAcP2 = ejk.AcP()) != null && (strA0t2 = ejk.A0t(1851392783)) != null) {
                        String strA0o4 = ht4A0J.A0o();
                        if (strA0o4 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        f1g = new F1F(fbUserSession, new C34844GgL(fzm, c27501CwE, interfaceC36408HRi, strA0m, strA0o4), c41681s6, fzm, c2Pl, interfaceC36408HRi, ekn, strA0m, strA0t2, ECF.A03(c58462jcAcP2));
                        K0Y k0y2222 = new K0Y(zA1W ? 1 : 0);
                        eimAyG = interfaceC36408HRi.AyG();
                        if (eimAyG == null) {
                        }
                    }
                    if (str4.equals("StoryOverlayLinkSticker")) {
                    }
                    break;
                case 612587614:
                    if (str4.equals("StoryOverlayTagSticker")) {
                        String strA0u2 = ejk.A0u(GraphQLStringDefUtil.A00(), "GraphQLStoryOverlayTagType");
                        String strA0t4 = ejk.A0t(-881241120);
                        if (strA0t4 != null && strA0u2 != null) {
                            switch (strA0u2.hashCode()) {
                                case -1938479473:
                                    str = "PEOPLE";
                                    if (strA0u2.equals(str)) {
                                        HT4 ht4A0J7 = C18N.A0J(ejk, C58462jc.class, -309425751, 1332447303);
                                        strA0t = ht4A0J7 != null ? ht4A0J7.A0l() : null;
                                        C58462jc c58462jcAcP7 = ejk.AcP();
                                        if (c58462jcAcP7 == null) {
                                            throw AnonymousClass001.A0P("Required value was null.");
                                        }
                                        double dA034 = ECF.A03(c58462jcAcP7);
                                        String strA0t5 = ejk.A0t(224242782);
                                        String strA0t6 = ejk.A0t(-724103475);
                                        if (strA0t4.length() != 0) {
                                            boolean z = strA0t4.equals(ConstantsKt.CAMERA_ID_FRONT) ? false : true;
                                            f1g = new ViewOnClickListenerC34500GaY(fbUserSession, c02p, new C34847GgO(fbUserSession, g9y, c27501CwE, interfaceC36408HRi, str3, str5, strA0t4, strA0t6, strA0u2), c41681s6, g9y, c2Pl, interfaceC36408HRi, ekn, str5, str3, strA0t4, strA0t, strA0t5, strA0u2, dA034, z);
                                            K0Y k0y22222 = new K0Y(zA1W ? 1 : 0);
                                            eimAyG = interfaceC36408HRi.AyG();
                                            if (eimAyG == null) {
                                            }
                                        }
                                    }
                                    break;
                                case -1611296843:
                                    if (strA0u2.equals("LOCATION")) {
                                        C58462jc c58462jcAcP8 = ejk.AcP();
                                        if (c58462jcAcP8 == null) {
                                            throw AnonymousClass001.A0P("Required value was null.");
                                        }
                                        f1g = new ViewOnClickListenerC34493GaR(fbUserSession, new C34846GgN(fbUserSession, c41681s6, c45611zV, c34302GHg, str5, strA0t4, 1), c41681s6, g9y, c34302GHg, c2Pl, ekn, str5, ECF.A03(c58462jcAcP8));
                                        K0Y k0y222222 = new K0Y(zA1W ? 1 : 0);
                                        eimAyG = interfaceC36408HRi.AyG();
                                        if (eimAyG == null) {
                                        }
                                    }
                                    break;
                                case 2448015:
                                    str = "PAGE";
                                    if (strA0u2.equals(str)) {
                                    }
                                    break;
                                case 66353786:
                                    if (strA0u2.equals("EVENT")) {
                                        C58462jc c58462jcAcP9 = ejk.AcP();
                                        if (c58462jcAcP9 == null) {
                                            throw AnonymousClass001.A0P("Required value was null.");
                                        }
                                        f1g = new ViewOnClickListenerC34490GaO(fbUserSession, new C42382K5k(c27501CwE, zA1W ? 1 : 0), c41681s6, g9y, c2Pl, ekn, str5, ECF.A03(c58462jcAcP9));
                                        K0Y k0y2222222 = new K0Y(zA1W ? 1 : 0);
                                        eimAyG = interfaceC36408HRi.AyG();
                                        if (eimAyG == null) {
                                        }
                                    }
                                    break;
                            }
                        }
                    }
                    if (str4.equals("StoryOverlayLinkSticker")) {
                    }
                    break;
                case 814842842:
                    if (str4.equals("StoryOverlayDynamicBrandSticker")) {
                        String strA0t7 = ejk.A0t(-499995626);
                        if (strA0t7 != null) {
                            f1g = new ViewOnClickListenerC34482GaE(c41681s6, objA01, strA0t7, 1);
                            K0Y k0y22222222 = new K0Y(zA1W ? 1 : 0);
                            eimAyG = interfaceC36408HRi.AyG();
                            if (eimAyG == null) {
                            }
                        }
                    }
                    if (str4.equals("StoryOverlayLinkSticker")) {
                    }
                    break;
                case 1936822056:
                    if (str4.equals("StoryOverlayLinkSticker")) {
                        HT4 ht4A0J8 = C18N.A0J(ejk, C30750EbN.class, -1165975421, 2032681868);
                        if (ht4A0J8 != null && (c31631Epu = (C31631Epu) ht4A0J8.A0L(-1606223187, C31631Epu.class, 367766694)) != null && (strA0o = c31631Epu.A0o()) != null && (strA0v = ejk.A0v(GraphQLStringDefUtil.A00(), "GraphQLStoryOverlayLinkStickerStyle", -1491735382)) != null && (c58462jcAcP = ejk.AcP()) != null) {
                            ImmutableList immutableListA0w = c31631Epu.A0w();
                            if (immutableListA0w != null) {
                                ht4A0G = AbstractC165607oQ.A0G(immutableListA0w, zA1W ? 1 : 0);
                                if (ht4A0G != null) {
                                    strA0t = ht4A0G.A0t(1108410966);
                                }
                            } else {
                                ht4A0G = null;
                            }
                            if (strA0t == null) {
                                strA0t = "";
                            }
                            if (ht4A0G == null || (strA0t = ht4A0G.A0t(1806572395)) == null) {
                                strA0t = "";
                            }
                            if (C24750yX.A0W("https://www.fb.me/msg/", 1, strA0o)) {
                                f1g = ViewOnClickListenerC34510Gai.A00(c27501CwE, 62);
                            } else {
                                double dA035 = ECF.A03(c58462jcAcP);
                                if (Double.valueOf(dA035) == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                f1g = new F1H(fbUserSession, new C34839GgG(ekn, zA1W ? 1 : 0), new C34842GgJ(fzm, c27501CwE, strA0o, str5), c41681s6, c2Pl, c27501CwE, ekn, RunnableC36114HFe.A00, new HAC(ekn), strA0t, strA0t, strA0v, strA0o, dA035);
                            }
                        }
                        K0Y k0y222222222 = new K0Y(zA1W ? 1 : 0);
                        eimAyG = interfaceC36408HRi.AyG();
                        if (eimAyG == null) {
                        }
                    }
                    if (str4.equals("StoryOverlayLinkSticker")) {
                    }
                    break;
                case 2034282950:
                    if (str4.equals("StoryOverlayResharedContent")) {
                        C31671EqY c31671EqY2 = (C31671EqY) ejk.A0L(109770997, C31671EqY.class, 2137293684);
                        if (c31671EqY2 == null || (c30753EbQA0w = c31671EqY2.A0w()) == null || (enumA0h = c30753EbQA0w.A0h(SXW.A03, -2034615233)) == null) {
                            enumA0h = SXW.A02;
                        }
                        boolean zA1W2 = C18O.A1W(enumA0h, SXW.A01);
                        String strA0t8 = ejk.A0t(1169975446);
                        if (ejk.AcP() != null && (zA1W2 || strA0t8 != null)) {
                            f1g = new F1G(fbUserSession, new C34839GgG(ekn, 1), new C34848GgP(c31671EqY2, ejk, c30281EGj, fzm, c27501CwE, interfaceC36408HRi, new H5N(ekn, 2), str3, strA0t8, zA1W2), c31671EqY2, ejk, c41681s6, fzm, c2Pl, interfaceC36408HRi, ekn, str3, zA1W2);
                            K0Y k0y2222222222 = new K0Y(zA1W ? 1 : 0);
                            eimAyG = interfaceC36408HRi.AyG();
                            if (eimAyG == null) {
                            }
                        }
                    }
                    if (str4.equals("StoryOverlayLinkSticker")) {
                    }
                    break;
                default:
                    if (str4.equals("StoryOverlayLinkSticker")) {
                    }
                    break;
            }
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C32090Eyo c32090Eyo = (C32090Eyo) abstractC64162vT;
        Object objA05 = AbstractC272018e.A05(98361);
        Object objA052 = AbstractC272018e.A05(101153);
        if (objA05 != null) {
            c32090Eyo.A00 = (C45611zV) objA05;
        }
        if (objA052 != null) {
            c32090Eyo.A01 = (G0U) objA052;
        }
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:97:0x001c, code lost:
    
        if (r1.equals(r0) == false) goto L98;
     */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                C32059EyJ c32059EyJ = (C32059EyJ) c1gb;
                C27501CwE c27501CwE = this.A04;
                C27501CwE c27501CwE2 = c32059EyJ.A04;
                if (c27501CwE == null) {
                    if (c27501CwE2 != null) {
                        return false;
                    }
                }
                C33195FlW c33195FlW = this.A08;
                C33195FlW c33195FlW2 = c32059EyJ.A08;
                if (c33195FlW != null) {
                    if (!c33195FlW.equals(c33195FlW2)) {
                        return false;
                    }
                } else if (c33195FlW2 != null) {
                    return false;
                }
                InterfaceC36408HRi interfaceC36408HRi = this.A06;
                InterfaceC36408HRi interfaceC36408HRi2 = c32059EyJ.A06;
                if (interfaceC36408HRi != null) {
                    if (!interfaceC36408HRi.equals(interfaceC36408HRi2)) {
                        return false;
                    }
                } else if (interfaceC36408HRi2 != null) {
                    return false;
                }
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = c32059EyJ.A00;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                EnumC143056mU enumC143056mU = this.A05;
                EnumC143056mU enumC143056mU2 = c32059EyJ.A05;
                if (enumC143056mU != null) {
                    if (!enumC143056mU.equals(enumC143056mU2)) {
                        return false;
                    }
                } else if (enumC143056mU2 != null) {
                    return false;
                }
                String str = this.A09;
                String str2 = c32059EyJ.A09;
                if (str != null) {
                    if (!str.equals(str2)) {
                        return false;
                    }
                } else if (str2 != null) {
                    return false;
                }
                EJK ejk = this.A01;
                EJK ejk2 = c32059EyJ.A01;
                if (ejk != null) {
                    if (!ejk.equals(ejk2)) {
                        return false;
                    }
                } else if (ejk2 != null) {
                    return false;
                }
                C30281EGj c30281EGj = this.A02;
                C30281EGj c30281EGj2 = c32059EyJ.A02;
                if (c30281EGj != null) {
                    if (!c30281EGj.equals(c30281EGj2)) {
                        return false;
                    }
                } else if (c30281EGj2 != null) {
                    return false;
                }
                C30317EHx c30317EHx = this.A03;
                C30317EHx c30317EHx2 = c32059EyJ.A03;
                if (c30317EHx != null) {
                    if (!c30317EHx.equals(c30317EHx2)) {
                        return false;
                    }
                } else if (c30317EHx2 != null) {
                    return false;
                }
                EKN ekn = this.A07;
                EKN ekn2 = c32059EyJ.A07;
                if (ekn != null) {
                    if (!ekn.equals(ekn2)) {
                        return false;
                    }
                } else if (ekn2 != null) {
                    return false;
                }
                String str3 = this.A0A;
                String str4 = c32059EyJ.A0A;
                if (str3 != null) {
                    if (!str3.equals(str4)) {
                        return false;
                    }
                } else if (str4 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.C1GB
    public EnumC472725y getMountType() {
        return EnumC472725y.VIEW;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        C24750yX.A0G(context, 0);
        FbFrameLayout fbFrameLayout = new FbFrameLayout(context);
        fbFrameLayout.setClipChildren(false);
        fbFrameLayout.setClipToPadding(false);
        AbstractC22359AkK.A19(fbFrameLayout);
        return fbFrameLayout;
    }
}
