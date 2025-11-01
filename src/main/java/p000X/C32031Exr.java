package p000X;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import java.util.BitSet;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.Exr, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32031Exr extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EJK A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC36408HRi A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EKN A03;

    public C32031Exr() {
        super("EventsStickerOverlayComponent");
    }

    public static C31825Eu0 A05(C41681s6 c41681s6) {
        C32031Exr c32031Exr = new C32031Exr();
        C31825Eu0 c31825Eu0 = new C31825Eu0(c32031Exr, c41681s6, 0, 0);
        c31825Eu0.A03 = new String[]{"delegate", "eventsStickerOverlay", "fbUserSession", "storyCard"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(4);
        c31825Eu0.A02 = bitSetA1D;
        c31825Eu0.A01 = c32031Exr;
        c31825Eu0.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c31825Eu0;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        String strA0m;
        View viewB19;
        LithoView lithoView;
        ComponentTree componentTree;
        C2HB c2hb;
        C30281EGj c30281EGj;
        int i = c89744Gn.A01;
        if (i == -1351902487) {
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq = c1gf.A01;
            C41681s6 c41681s6 = c1gf.A00;
            C32031Exr c32031Exr = (C32031Exr) c4aq;
            C32068EyS c32068EyS = (C32068EyS) AbstractC165617oR.A0K(c41681s6);
            FbUserSession fbUserSession = c32031Exr.A00;
            InterfaceC36408HRi interfaceC36408HRi = c32031Exr.A02;
            EJK ejk = c32031Exr.A01;
            EKN ekn = c32031Exr.A03;
            C45611zV c45611zV = c32068EyS.A00;
            C18Q.A0J(1, fbUserSession, interfaceC36408HRi, ejk, ekn);
            C24750yX.A0G(c45611zV, 5);
            C33822FwJ c33822FwJ = (C33822FwJ) AbstractC272018e.A05(101158);
            C02P c02p = (C02P) AbstractC93734aB.A11();
            GSD gsd = (GSD) C272118f.A01(101175);
            String str = ((EIG) interfaceC36408HRi).A01.A0G;
            C58462jc c58462jcA0K = C18N.A0K(ejk, 96891546, -1189293645);
            if (c58462jcA0K != null && str != null && str.length() != 0 && (strA0m = c58462jcA0K.A0m()) != null && strA0m.length() != 0) {
                Context contextA00 = C41681s6.A00(c41681s6);
                I04 i04A00 = JEK.A00(contextA00, AbstractC93744aC.A0k(contextA00.getResources(), 2132022748), C01932._name_removed__res_0x7f1e021c);
                i04A00.A0G(C0RG.A00);
                C18O.A1O(gsd, 5, c02p);
                i04A00.A0O(new C34845GgM(fbUserSession, gsd, c02p, c41681s6, c45611zV, strA0m));
                i04A00.A0L = new C34840GgH(ekn, 4);
                i04A00.A0I(true);
                C30300EHf c30300EHf = ekn.A01;
                if (c30300EHf != null && (c30281EGj = c30300EHf.A00) != null) {
                    C30281EGj.A00(c30281EGj).A02(EnumC30323EIe.A0E);
                }
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("$");
                String strA0b = AnonymousClass001.A0b(new Object[]{"EventsStickerOverlayComponentSpec"}[0], sbA0k);
                C20F c20f = c41681s6.A0D;
                if (c20f != null && (viewB19 = c20f.A02.B19()) != null && (viewB19 instanceof LithoView) && (componentTree = (lithoView = (LithoView) viewB19).A00) != null && (c2hb = componentTree.A06) != null) {
                    if (c41681s6.A02 != null) {
                        strA0b = strA0b == null ? c41681s6.A0O() : C29A.getKeyWithSeparator(c41681s6.A0O(), strA0b);
                        if (strA0b == null) {
                            throw C18N.A0j();
                        }
                    } else if (strA0b != null) {
                    }
                    AbstractC42311tU.A00();
                    Map map = c2hb.A09.A0L;
                    Rect rect = (Rect) map.get(strA0b);
                    if (!map.containsKey(strA0b) || rect == null) {
                        C2Nt.A01(C0RG.A01, C18M.A00(775), AbstractC10760Rg.A0k(C18M.A00(686), strA0b, C18M.A00(626)));
                    } else {
                        int i2 = rect.left;
                        int i3 = rect.top;
                        i04A00.A0E(lithoView, i2, i3 - 10, rect.right - i2, rect.bottom - i3);
                        i04A00.A08();
                    }
                }
                C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "stories_event_sticker_unit_tapped");
                if (c62112rgA0A.isSampled()) {
                    C02P c02p2 = c33822FwJ.A00;
                    C24750yX.A0G(c02p2, 0);
                    int iOrdinal = c02p2.ordinal();
                    c62112rgA0A.A7f("surface", iOrdinal != 1 ? iOrdinal != 0 ? XplatRemoteAsset.UNKNOWN : "messenger_story" : "facebook_story");
                    c62112rgA0A.A7f(AbstractC76793hO.A00(HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH), "event_info_bar");
                    c62112rgA0A.A7f("action_type", "click");
                    c62112rgA0A.A7f("event_id", strA0m);
                    c62112rgA0A.A7f("story_id", str);
                    c62112rgA0A.A7f("events_story_type", "personal");
                    c62112rgA0A.Beo();
                    return null;
                }
            }
        } else if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        String strA0v;
        C58462jc c58462jcA0K;
        HT4 ht4A0J;
        HT4 ht4A0Q;
        AbstractC88894Cm abstractC88894CmA01;
        FbUserSession fbUserSession = this.A00;
        InterfaceC36408HRi interfaceC36408HRi = this.A02;
        EJK ejk = this.A01;
        EKN ekn = this.A03;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, fbUserSession);
        int iA0A = AbstractC165627oS.A0A(interfaceC36408HRi, ejk, 2);
        C24750yX.A0G(ekn, 4);
        Context context = c41681s6.A0C;
        EKY eky = (EKY) AbstractC165607oQ.A13(context, 101161);
        EIG eig = (EIG) interfaceC36408HRi;
        String str = eig.A01.A0G;
        EJN ejn = (EJN) eig.A06.get();
        C58462jc c58462jcA0K2 = C18N.A0K(ejk, 1900313591, 1291861580);
        String strA0n = null;
        if (AbstractC33166Fl3.A00(ejn) != null && str != null && str.length() != 0 && (strA0v = ejk.A0v(GraphQLStringDefUtil.A00(), "GraphQLStoryOverlayEventStickerVersion", -938524714)) != null && c58462jcA0K2 != null) {
            EIM eimAyG = interfaceC36408HRi.AyG();
            if (eimAyG == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            int i = eimAyG.A02;
            EIM eimAyG2 = interfaceC36408HRi.AyG();
            if (eimAyG2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            EKZ ekzA03 = eky.A03(fbUserSession, c58462jcA0K2, new IFC(i, eimAyG2.A01, 0), null, context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19002f));
            int iHashCode = strA0v.hashCode();
            if (iHashCode != 78406) {
                if (iHashCode == 83500 && strA0v.equals("TWO") && (c58462jcA0K = C18N.A0K(ejk, 96891546, -1189293645)) != null) {
                    double dA04 = ECF.A04(c58462jcA0K2) / 0.800000011920929d;
                    if (dA04 < 0.75d) {
                        abstractC88894CmA01 = AbstractC474926y.A01(c41681s6, null);
                    } else {
                        C25463Bx1 c25463Bx1 = new C25463Bx1();
                        C31828Eu3 c31828Eu3 = new C31828Eu3(c25463Bx1, c41681s6, 0, 0);
                        c31828Eu3.A03 = new String[]{"coverPhotoUri", "drawNullMediaPlaceholder", "eventLocation", "eventName", "eventTimeSentence", "fbUserSession", "gradientColor"};
                        BitSet bitSetA1D = AbstractC93734aB.A1D(7);
                        c31828Eu3.A02 = bitSetA1D;
                        c31828Eu3.A01 = c25463Bx1;
                        c31828Eu3.A00 = c41681s6;
                        bitSetA1D.clear();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c25463Bx1.A02 = fbUserSession;
                        bitSetA1D.set(5);
                        c31828Eu3.A01.A01 = C0DG.A03(ejk.A0t(506553748), -16777216);
                        BitSet bitSet = c31828Eu3.A02;
                        bitSet.set(6);
                        bitSet.set(zA0Q ? 1 : 0);
                        c31828Eu3.A01.A05 = c58462jcA0K.A0l();
                        c31828Eu3.A02.set(iA0A);
                        c31828Eu3.A01.A06 = c58462jcA0K.A0t(-1763614670);
                        c31828Eu3.A02.set(4);
                        HT4 ht4A0J2 = C18N.A0J(c58462jcA0K, C58462jc.class, 446812962, 1745482795);
                        c31828Eu3.A01.A04 = ht4A0J2 != null ? ht4A0J2.A0l() : null;
                        c31828Eu3.A02.set(2);
                        HT4 ht4A0J3 = C18N.A0J(c58462jcA0K, C58462jc.class, 178851754, -516302431);
                        if (ht4A0J3 != null && (ht4A0J = C18N.A0J(ht4A0J3, C58462jc.class, 106642994, 1306371006)) != null && (ht4A0Q = ECF.A0Q(ht4A0J, C58462jc.class, -1389918428)) != null) {
                            strA0n = ht4A0Q.A0n();
                        }
                        C25463Bx1 c25463Bx12 = c31828Eu3.A01;
                        c25463Bx12.A03 = strA0n;
                        c31828Eu3.A02.set(0);
                        c25463Bx12.A00 = (float) dA04;
                        abstractC88894CmA01 = c31828Eu3;
                    }
                    abstractC88894CmA01.A29("EventsStickerOverlayComponentSpec");
                    AbstractC165607oQ.A1N(abstractC88894CmA01, c41681s6, C32031Exr.class, "EventsStickerOverlayComponent");
                    abstractC88894CmA01.A0R();
                    AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
                    RectF rectF = ekzA03.A01;
                    abstractC88894CmA01.A22(anonymousClass277, (int) rectF.top);
                    abstractC88894CmA01.A22(AnonymousClass277.START, (int) rectF.left);
                    abstractC88894CmA01.A1J((int) rectF.width());
                    abstractC88894CmA01.A19((int) rectF.height());
                    abstractC88894CmA01.A0j((float) ekzA03.A00);
                    return abstractC88894CmA01.A2N();
                }
            } else if (strA0v.equals("ONE")) {
                C31996ExI c31996ExI = new C31996ExI();
                C31826Eu1 c31826Eu1 = new C31826Eu1(c31996ExI, c41681s6, 0, 0);
                c31826Eu1.A03 = new String[]{"eventsStickerOverlay", "fbUserSession", "stickerHeight", "stickerWidth", "storyId"};
                BitSet bitSetA1D2 = AbstractC93734aB.A1D(5);
                c31826Eu1.A02 = bitSetA1D2;
                c31826Eu1.A01 = c31996ExI;
                c31826Eu1.A00 = c41681s6;
                bitSetA1D2.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c31996ExI.A02 = fbUserSession;
                bitSetA1D2.set(zA0Q ? 1 : 0);
                c31826Eu1.A29("EventsStickerOverlayComponentSpec");
                C31996ExI c31996ExI2 = c31826Eu1.A01;
                c31996ExI2.A04 = str;
                BitSet bitSet2 = c31826Eu1.A02;
                bitSet2.set(4);
                c31996ExI2.A03 = ejk;
                bitSet2.set(0);
                RectF rectF2 = ekzA03.A01;
                c31826Eu1.A01.A01 = (int) rectF2.width();
                c31826Eu1.A02.set(iA0A);
                c31826Eu1.A01.A00 = Math.max((int) rectF2.height(), C0CS.A00(context, 80.0f));
                c31826Eu1.A02.set(2);
                AbstractC165607oQ.A1N(c31826Eu1, c41681s6, C32031Exr.class, "EventsStickerOverlayComponent");
                c31826Eu1.A0R();
                c31826Eu1.A22(AnonymousClass277.TOP, (int) rectF2.top);
                c31826Eu1.A22(AnonymousClass277.START, (int) rectF2.left);
                AbstractC88894Cm.A05(c31826Eu1.A02, c31826Eu1.A03, 5);
                c31826Eu1.A0D();
                return c31826Eu1.A01;
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C32068EyS();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C32068EyS c32068EyS = (C32068EyS) abstractC64162vT;
        Object objA05 = AbstractC272018e.A05(98361);
        if (objA05 != null) {
            c32068EyS.A00 = (C45611zV) objA05;
        }
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, this.A01, this.A00, this.A02};
    }
}
