package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.GestureDetector;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.data.repository.threadsummary.interfaces.ThreadSummaryDataModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.msys.thread.componentcreator.threadview.initparams.ThreadViewAiBotParamsMetadata;
import com.facebook.messaging.msys.thread.componentcreator.threadview.initparams.ThreadViewDisableProfileImgParamsMetadata;
import com.facebook.messaging.nativepagereply.faq.data.model.AutomatedResponseCustomQuestionListModel;
import com.facebook.messaging.nativepagereply.faq.data.model.AutomatedResponseCustomQuestionModel;
import com.facebook.messaging.nativepagereply.filters.bottomsheet.BusinessInboxFiltersBottomSheetDialogFragment;
import com.facebook.messaging.nativepagereply.plugins.biimthreadactionsystem.dataload.BiimThreadActionSystemDataLoader;
import com.facebook.messaging.nativepagereply.privatereply.commentview.menusheet.PrivateReplyCommentViewMenuBottomSheet;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$style.C01942;
import com.facebook.stickers.model.Sticker;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.externalshare.event.ClearExternalSharePreviewEvent;
import com.facebook.xapp.messaging.composer.externalshare.event.UseDataFetchExternalSharePreviewEvent;
import com.facebook.xapp.messaging.composer.messagereply.event.ClearMessageReplySummaryEvent;
import com.facebook.xapp.messaging.composer.profile.event.ClearProfileDirectorySummaryEvent;
import com.facebook.xapp.messaging.composer.quickreply.event.QuickReplyImpressionLoggingEvent;
import com.facebook.xapp.messaging.composer.quickreply.event.QuickReplyLoggingEvent;
import com.facebook.xapp.messaging.composer.quickreply.event.QuickReplyMenuSelectedEvent;
import com.facebook.xapp.messaging.composer.quickreply.event.QuickReplyTapLoggingEvent;
import com.facebook.xapp.messaging.composer.sticker.event.ActivateStickers;
import com.facebook.xapp.messaging.generatedsticker.event.GeneratedStickerSendEvent;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.profiledirectory.model.ProfileDirectorySummary;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.8rp */
/* loaded from: classes5.dex */
public final class C187458rp extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f503$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C187458rp(Object obj, int i) {
        super(1);
        this.f503$t = i;
        this.A00 = obj;
    }

    @NeverInline
    public static Object A00(Object obj, C187458rp c187458rp) {
        C24750yX.A0G(obj, 0);
        return c187458rp.A00;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.util.AbstractCollection, java.util.ArrayList] */
    public static Object A01(Object obj, C187458rp c187458rp) {
        Object value;
        BTB btb;
        ?? A0t;
        List list = (List) obj;
        C23129Axg c23129Axg = (C23129Axg) A00(list, c187458rp);
        C0WC c0wc = c23129Axg.A0E;
        do {
            value = c0wc.getValue();
            btb = (BTB) value;
            A0t = list;
            if (c23129Axg.A01()) {
                boolean zA1W = C18O.A1W(c23129Axg.A0A, C70z.A0A);
                A0t = AnonymousClass001.A0t();
                Iterator it = list.iterator();
                if (zA1W) {
                    while (it.hasNext()) {
                        Object next = it.next();
                        if (C24750yX.areEqual(((EAW) next).BLV(), COD.A08.type)) {
                            A0t.add(next);
                        }
                    }
                } else {
                    while (it.hasNext()) {
                        Object next2 = it.next();
                        if (!C24750yX.areEqual(((EAW) next2).BLV(), COD.A07.type)) {
                            A0t.add(next2);
                        }
                    }
                }
            }
        } while (!c0wc.AH4(value, BTB.A00(btb, null, null, null, null, A0t, 61)));
        return C0Es.A00;
    }

    public static Object A02(Object obj, C187458rp c187458rp) {
        CJV cjv;
        Object value;
        boolean z;
        boolean z2;
        boolean z3;
        List list;
        List list2;
        CharSequence charSequence;
        String str;
        boolean z4;
        CXs cXs = ((C24622Bil) c187458rp.A00).A02;
        String strA0r = AbstractC93744aC.A0r(((C27484Cvt) obj).A00());
        C24750yX.A0G(strA0r, 0);
        C23149Ay1 c23149Ay1 = ((C50) cXs).A03;
        BRD brd = c23149Ay1.A0A;
        if (brd == null) {
            BTO btoA02 = c23149Ay1.A02();
            brd = btoA02 != null ? (BRD) btoA02.A00 : null;
        }
        if (strA0r.length() == 0) {
            cjv = CJV.A02;
        } else {
            cjv = strA0r.equals(brd != null ? brd.A01 : null) ? CJV.A03 : CJV.A04;
        }
        C0WC c0wc = c23149Ay1.A0F;
        do {
            value = c0wc.getValue();
            C23937BRo c23937BRo = (C23937BRo) value;
            z = c23937BRo.A08;
            z2 = c23937BRo.A06;
            z3 = c23937BRo.A07;
            list = c23937BRo.A04;
            list2 = c23937BRo.A03;
            charSequence = c23937BRo.A01;
            str = c23937BRo.A02;
            z4 = c23937BRo.A05;
            C18P.A1K(list, list2);
        } while (!c0wc.AH4(value, new C23937BRo(cjv, charSequence, str, list, list2, z, z2, z3, z4)));
        return C0Es.A00;
    }

    public static Object A03(Object obj, C187458rp c187458rp) {
        C2YD c2yd = (C2YD) obj;
        C24750yX.A0G(c2yd, 0);
        Object obj2 = c187458rp.A00;
        c2yd.A00(C149956yZ.class, new C188458uW(obj2, 28));
        c2yd.A00(C6EJ.class, new C188458uW(obj2, 29));
        c2yd.A00(C139186fT.class, new C188458uW(obj2, 30));
        c2yd.A00(C7pR.class, new C188458uW(obj2, 31));
        c2yd.A00(C7pV.class, new C188458uW(obj2, 32));
        c2yd.A00(C142726lw.class, new C188458uW(obj2, 33));
        c2yd.A00(C7pS.class, AY4.A00);
        c2yd.A02(AY5.A00);
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:174:0x0150 A[PHI: r4
      0x0150: PHI (r4v37 X.F4S) = (r4v36 X.F4S), (r4v39 X.F4S), (r4v39 X.F4S) binds: [B:173:0x013c, B:152:0x00d6, B:154:0x00df] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0266  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A04(Object obj, C187458rp c187458rp, int i) throws Resources.NotFoundException {
        C127095yq c127095yq;
        Map mapA0E;
        ThreadViewDisableProfileImgParamsMetadata threadViewDisableProfileImgParamsMetadata;
        F4S f4s;
        ThreadKey threadKey;
        Long lA0j;
        Function0 function0;
        switch (i) {
            case 30:
                B4Z.A01((B4Z) c187458rp.A00);
                return C0Es.A00;
            case 31:
                C140626hx c140626hx = (C140626hx) obj;
                C24750yX.A0G(c140626hx, 0);
                C186848qi.A04(c140626hx, 18);
                c140626hx.A0B(new C187238rR(c140626hx, 19));
                C273418w c273418wA00 = C273518x.A00(67762);
                C273418w c273418wA002 = C273518x.A00(148146);
                InterfaceC22070Af6 interfaceC22070Af6 = c140626hx.A07;
                C149256xQ c149256xQ = (C149256xQ) interfaceC22070Af6;
                MigColorScheme migColorSchemeAf6 = c149256xQ.Af6();
                EnumC51172Oe enumC51172Oe = EnumC51172Oe.A0T;
                C165937ox c165937ox = new C165937ox(enumC51172Oe);
                C17700kr c17700kr = C17700kr.A00;
                C167007rZ c167007rZ = new C167007rZ();
                C165777oh c165777oh = (C165777oh) interfaceC22070Af6;
                boolean z = c165777oh.A01;
                C165847oo c165847oo = C165847oo.A00;
                C165947oy c165947oy = C165947oy.A01;
                C165957oz c165957oz = new C165957oz(migColorSchemeAf6, c165847oo, c167007rZ, c165947oy, c165937ox, c17700kr, z, false, true);
                c140626hx.A0C(new C22394Aku(28, c273418wA00, c140626hx, c273418wA002));
                c140626hx.A0B(new C22393Akt(44, c165957oz, c140626hx));
                C34781ei c34781ei = (C34781ei) C272118f.A01(67762);
                ThreadKey threadKeyBIw = c140626hx.BIw();
                boolean z2 = c34781ei.A1U(AbstractC93744aC.A0n(threadKeyBIw)) || ((threadViewDisableProfileImgParamsMetadata = (ThreadViewDisableProfileImgParamsMetadata) c140626hx.BIu().A00(ThreadViewDisableProfileImgParamsMetadata.A01)) != null && threadViewDisableProfileImgParamsMetadata.A00);
                HeterogeneousMap heterogeneousMapBIu = c140626hx.BIu();
                AnonymousClass289 anonymousClass289 = ThreadViewAiBotParamsMetadata.A10;
                ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata = (ThreadViewAiBotParamsMetadata) heterogeneousMapBIu.A00(anonymousClass289);
                boolean z3 = threadViewAiBotParamsMetadata != null ? threadViewAiBotParamsMetadata.A0b : false;
                ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata2 = (ThreadViewAiBotParamsMetadata) heterogeneousMapBIu.A00(anonymousClass289);
                boolean z4 = threadViewAiBotParamsMetadata2 != null ? threadViewAiBotParamsMetadata2.A0Z : false;
                ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata3 = (ThreadViewAiBotParamsMetadata) heterogeneousMapBIu.A00(anonymousClass289);
                boolean z5 = threadViewAiBotParamsMetadata3 != null ? threadViewAiBotParamsMetadata3.A0a : false;
                ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata4 = (ThreadViewAiBotParamsMetadata) heterogeneousMapBIu.A00(anonymousClass289);
                boolean z6 = threadViewAiBotParamsMetadata4 != null ? threadViewAiBotParamsMetadata4.A0P : false;
                FbUserSession fbUserSession = (FbUserSession) c187458rp.A00;
                String strA0n = AbstractC93744aC.A0n(threadKeyBIw);
                C24750yX.A0G(fbUserSession, 0);
                if (C24750yX.areEqual(strA0n, C34781ei.A0E(fbUserSession))) {
                    boolean z7 = C18N.A1X(C1CO.A08(), 36321052369831017L);
                    AnonymousClass713 anonymousClass713 = (AnonymousClass713) c149256xQ.AzV().getValue();
                    C24750yX.A0G(anonymousClass713, 0);
                    c140626hx.A0C(new C21751AZm(C186848qi.A03(new C1512872a(anonymousClass713), new C187258rT(c140626hx, 39)), c140626hx, AnonymousClass277.VERTICAL, z7));
                    c140626hx.A0B(new C22400Al0(28, c140626hx, null, true));
                    InterfaceC22349AkA interfaceC22349AkA = c149256xQ.A0W;
                    C72g.A00(interfaceC22349AkA.Ao4(), null, new C21376AKc(), null, null, c140626hx, c149256xQ.A0F, true, false, false, false, false, false);
                    C78I.A00(c140626hx);
                    C78M.A00(c140626hx);
                    AK8 ak8 = new AK8();
                    ak8.A00 = true;
                    ak8.A01 = true;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C74V.A00(ak8, c140626hx);
                    C272118f.A01(67762);
                    if (C34781ei.A0P()) {
                        ThreadKey threadKeyBIw2 = interfaceC22349AkA.BIw();
                        InterfaceC90084Ig interfaceC90084IgAr1 = interfaceC22349AkA.Ar1();
                        AbstractC93764aE.A0j(1, migColorSchemeAf6, threadKeyBIw2, interfaceC90084IgAr1);
                        AMO amo = new AMO();
                        amo.A01 = migColorSchemeAf6;
                        amo.A00 = threadKeyBIw2;
                        amo.A02 = interfaceC90084IgAr1;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c140626hx.A08.add(amo);
                    }
                    if (z6) {
                        boolean zA0Y = C34781ei.A0Y(fbUserSession);
                        int i2 = R.id._name_removed__res_0x7f0b00dc;
                        if (zA0Y) {
                            i2 = R.id._name_removed__res_0x7f0b0082;
                        }
                        ThreadKey threadKeyBIw3 = c140626hx.BIw();
                        C24750yX.A0G(threadKeyBIw3, 0);
                        AbstractC165667oW.A00((C165677oX) c149256xQ.A0I.getValue(), c140626hx, i2, true, true, threadKeyBIw3.A18());
                    } else {
                        AbstractC165667oW.A01(c140626hx);
                    }
                    C272118f.A01(67762);
                    boolean zA0H = C34781ei.A0H();
                    boolean zA0G = C34781ei.A0G();
                    int iA00 = C34781ei.A00();
                    boolean zA0I = C34781ei.A0I();
                    EnumC1517478e enumC1517478e = EnumC1517478e.A02;
                    boolean zA0F = C34781ei.A0F();
                    Integer numValueOf = Integer.valueOf(migColorSchemeAf6.B7S());
                    Integer numValueOf2 = Integer.valueOf(migColorSchemeAf6.BCT());
                    Integer numValueOf3 = Integer.valueOf(migColorSchemeAf6.BCT());
                    Context contextAZ5 = interfaceC22349AkA.AZ5();
                    Integer numValueOf4 = Integer.valueOf(contextAZ5.getResources().getDimensionPixelSize(C2IH.A06.textSizeResId));
                    Integer numValueOf5 = Integer.valueOf(C01942._name_removed__res_0x7f1f071f);
                    Integer numValueOf6 = Integer.valueOf(C01942._name_removed__res_0x7f1f071e);
                    FbUserSession fbUserSessionAo4 = interfaceC22349AkA.Ao4();
                    if (C34781ei.A0Z(fbUserSessionAo4)) {
                        int dimensionPixelSize = contextAZ5.getResources().getDimensionPixelSize(2132344832);
                        int dimensionPixelSize2 = contextAZ5.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19001b);
                        if (zA0I) {
                            C03R[] c03rArr = {C18N.A17(EnumC140136h7.A02, new IF2(AbstractC165627oS.A02(contextAZ5), contextAZ5.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19000e))), C18N.A17(EnumC140136h7.A03, new IF2(AbstractC165627oS.A02(contextAZ5), contextAZ5.getResources().getDimensionPixelSize(2132344832))), C18N.A17(EnumC140136h7.A04, new IF2(contextAZ5.getResources().getDimensionPixelSize(2132344832), contextAZ5.getResources().getDimensionPixelSize(2132344832))), C18N.A17(EnumC140136h7.A05, new IF2(contextAZ5.getResources().getDimensionPixelSize(2132344832), contextAZ5.getResources().getDimensionPixelSize(2132344832)))};
                            mapA0E = new C06A(4);
                            int i3 = 0;
                            do {
                                C03R c03r = c03rArr[i3];
                                mapA0E.put(c03r.first, c03r.second);
                                i3++;
                            } while (i3 < 4);
                        } else {
                            mapA0E = C05A.A0E();
                        }
                        c127095yq = new C127095yq(mapA0E, dimensionPixelSize, dimensionPixelSize2, iA00, 76);
                    } else {
                        c127095yq = null;
                    }
                    AbstractC1517778h.A00((zA0H || zA0G) ? new C127105yr(contextAZ5.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f1900c8), zA0H, zA0G, C34781ei.A0a(fbUserSessionAo4)) : null, c127095yq, c140626hx, enumC1517478e, numValueOf, numValueOf2, numValueOf3, numValueOf4, numValueOf5, numValueOf6, true, true, true, true, zA0F);
                    AbstractC165887os.A00(c140626hx);
                    AbstractC165897ot.A00(c140626hx);
                    C165957oz c165957oz2 = new C165957oz(migColorSchemeAf6, c165847oo, new C167007rZ(), c165947oy, new C165937ox(enumC51172Oe), c17700kr, z, false, true);
                    C186848qi.A04(c140626hx, 17);
                    c140626hx.A0B(new C22393Akt(41, c165957oz2, c140626hx));
                    C7p5.A02(c140626hx);
                    AbstractC165977pA.A00(c140626hx);
                    AbstractC166067pJ.A00(c140626hx);
                    AbstractC166077pK.A00(c140626hx);
                    AnonymousClass709 anonymousClass709 = AnonymousClass709.A0g;
                    Function0 c187258rT = z3 ? new C187258rT(c140626hx, 40) : new C22430AlU(25, c140626hx, z6);
                    C149366xb c149366xb = C149366xb.A00;
                    C1508570e c1508570eA02 = C186848qi.A02(anonymousClass709, c149366xb, c187258rT);
                    c140626hx.A0C(new C187238rR(c1508570eA02, 29));
                    c140626hx.A0B(new C187238rR(c1508570eA02, 30));
                    C149336xY c149336xYA01 = C186848qi.A01(EnumC149266xR.A0y, c149366xb, new C187258rT(c140626hx, 24));
                    c140626hx.A09(new C187258rT(c149336xYA01, 22));
                    c140626hx.A0A(new C187258rT(c149336xYA01, 23));
                    if (!z5) {
                        C87Y.A00(c140626hx);
                    }
                    AbstractC166867qx.A00(C186848qi.A01(EnumC149266xR.A0v, C166847qv.A00, C21734AYv.A00), c140626hx, new C149536xs(new C187258rT(c140626hx, 19)), false);
                    C87Z.A00(c140626hx);
                    C7r4.A00(null, c140626hx, false);
                    C7rD.A00(c140626hx);
                    AbstractC166457qI.A01(c140626hx, new C149536xs(new C187248rS(c140626hx, 28)), false);
                    C7rE.A00(c140626hx);
                    AO1 ao1 = new AO1();
                    ao1.A00 = migColorSchemeAf6;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC166117pP.A00(c140626hx, ao1);
                    AbstractC166157pZ.A00(c140626hx, z2);
                    AbstractC166247pi.A00(new C166237ph(false), c140626hx);
                    AbstractC166297pn.A00(c140626hx, z2);
                    C7qD.A00(c140626hx);
                    C0K4 c0k4 = c165777oh.A00;
                    C149536xs c149536xs = new C149536xs(C21730AYr.A00);
                    C24750yX.A0G(c0k4, 1);
                    c140626hx.A0A(new C187248rS(C186848qi.A01(EnumC149266xR.A02, c149366xb, new C187348rc(17, c149536xs, c0k4, c140626hx)), 22));
                    AbstractC204169mb.A00(c140626hx, true, false);
                    c140626hx.A0A(new C187248rS(C186848qi.A01(EnumC149266xR.A0V, new C166107pN(), new C187248rS(c140626hx, 25)), 24));
                    C7rH.A01(c140626hx);
                    if (!c149256xQ.A0P) {
                        c140626hx.A09(new C187248rS(c140626hx, 23));
                    }
                    AbstractC166917rI.A00(c140626hx, z2, z4);
                    AbstractC167037rc.A00(c140626hx);
                    AbstractC166537qQ.A00(c140626hx, z);
                    AbstractC1732587a.A00(c140626hx);
                    if (!AbstractC31971Xk.A00(c140626hx.AZ5())) {
                        C4H5 c4h5Adn = c140626hx.Adn();
                        C24750yX.A0H(migColorSchemeAf6, 1, c4h5Adn);
                        C28494Dbk c28494Dbk = new C28494Dbk();
                        c28494Dbk.A00 = migColorSchemeAf6;
                        c28494Dbk.A01 = c4h5Adn;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c140626hx.A08.add(c28494Dbk);
                    }
                    AnonymousClass788.A00(null, null, c140626hx, false);
                }
                return C0Es.A00;
            case 32:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            default:
                C27632Cyy c27632Cyy = (C27632Cyy) obj;
                AbstractC165637oT.A1C(c27632Cyy);
                AccessibilityNodeInfoCompat accessibilityNodeInfoCompatA02 = c27632Cyy.A02();
                C0QJ c0qj = C0QJ.A04;
                AbstractC165627oS.A1D(accessibilityNodeInfoCompatA02, AbstractC480029j.A08((C479229a) c187458rp.A00, 2132021850));
                return C0Es.A00;
            case 34:
                List list = (List) obj;
                C24750yX.A0G(list, 0);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((C170507xi) c187458rp.A00).A04.ARf((ComposerEvent) it.next());
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return A03(obj, c187458rp);
            case 36:
                BTF btf = (BTF) obj;
                f4s = (F4S) c187458rp.A00;
                f4s.A06 = Integer.valueOf(btf.A00);
                f4s.A02 = (C31747Erm) btf.A01;
                f4s.A1d();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                f4s = (F4S) c187458rp.A00;
                ThreadSummary threadSummary = ((ThreadSummaryDataModel) obj).A00;
                f4s.A04 = threadSummary;
                if (threadSummary != null) {
                    if (ThreadKey.A0a(threadSummary.A0i)) {
                        ThreadKey threadKey2 = threadSummary.A0g;
                        f4s.A07 = threadKey2 != null ? C18O.A0g(threadKey2) : null;
                        f4s.A08 = AbstractC165617oR.A0q(threadSummary.A06);
                        ThreadSummary threadSummary2 = f4s.A04;
                        if (threadSummary2 != null && threadSummary2.A0g != null) {
                            GDW gdw = (GDW) C273418w.A0D(f4s.A0B);
                            FbUserSession fbUserSession2 = f4s.A00;
                            if (fbUserSession2 == null) {
                                C18N.A1A();
                                throw C0RU.createAndThrow();
                            }
                            Context contextRequireContext = f4s.requireContext();
                            ThreadSummary threadSummary3 = f4s.A04;
                            if (threadSummary3 == null || (threadKey = threadSummary3.A0g) == null || (lA0j = AbstractC165617oR.A0j(threadKey)) == null) {
                                throw AnonymousClass001.A0O();
                            }
                            gdw.A00(contextRequireContext, fbUserSession2, lA0j.longValue()).observe(f4s, new HUD(new C187458rp(f4s, 36), 20));
                        }
                    } else {
                        f4s.A1d();
                    }
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return A07(c187458rp);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return A08(c187458rp);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return A09(c187458rp);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C9T6 c9t6 = (C9T6) obj;
                BiimThreadActionSystemDataLoader biimThreadActionSystemDataLoader = (BiimThreadActionSystemDataLoader) A00(c9t6, c187458rp);
                C9T6 c9t62 = biimThreadActionSystemDataLoader.A00;
                if (c9t62 != null) {
                    c9t62.DGk();
                }
                if (biimThreadActionSystemDataLoader.A02) {
                    c9t6.addResultCallback(biimThreadActionSystemDataLoader.A09);
                    biimThreadActionSystemDataLoader.A00 = c9t6;
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                CHG chg = MigBottomSheetDialogFragment.A00;
                C25038BpT c25038BpT = (C25038BpT) c187458rp.A00;
                Typeface typeface = C25038BpT.A08;
                BOZ boz = c25038BpT.A03;
                C24750yX.A0G(boz, 1);
                Bundle bundleA0G = C18N.A0G();
                NQ3.A07(bundleA0G, boz, "comm_item");
                PrivateReplyCommentViewMenuBottomSheet privateReplyCommentViewMenuBottomSheet = new PrivateReplyCommentViewMenuBottomSheet();
                privateReplyCommentViewMenuBottomSheet.setArguments(bundleA0G);
                C0X0 c0x0 = c25038BpT.A00;
                Map map = C08O.A03;
                privateReplyCommentViewMenuBottomSheet.A0x(c0x0, AbstractC069208n.A01(PrivateReplyCommentViewMenuBottomSheet.class));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C170877yM c170877yM = (C170877yM) obj;
                C24750yX.A0G(c170877yM, 0);
                AbstractC167517se.A02(((CVh) c187458rp.A00).A07, c170877yM.A01());
                return C0Es.A00;
            case 44:
                function0 = ((C9KK) c187458rp.A00).A02;
                function0.invoke();
                return C0Es.A00;
            case 45:
                C49412Fr c49412Fr = (C49412Fr) obj;
                C25251Bt6 c25251Bt6 = (C25251Bt6) A00(c49412Fr, c187458rp);
                c49412Fr.A02(new C22595AoE(c25251Bt6, 13), new Object[]{c25251Bt6.A02, c25251Bt6.A00});
                return C0Es.A00;
            case 46:
                ((Number) obj).floatValue();
                ((C24792BlV) c187458rp.A00).A03.A01.A1X().Bmq();
                return C0Es.A00;
            case 47:
                ((C2JG) A00(obj, c187458rp)).A03(obj);
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                function0 = ((C24255Bcq) c187458rp.A00).A02;
                function0.invoke();
                return C0Es.A00;
        }
    }

    public static Object A05(Object obj, C187458rp c187458rp, int i) {
        if (29 - i != 0) {
            return A04(obj, c187458rp, i);
        }
        String str = (String) obj;
        C24750yX.A0G(str, 0);
        AnonymousClass849 anonymousClass849 = (AnonymousClass849) c187458rp.A00;
        C62082rd c62082rd = anonymousClass849.A01;
        AbstractC41147Jcw.A01(c62082rd.requireContext(), c62082rd.requireActivity(), null, new KOK(1), new C39671Isz(anonymousClass849.A00, null, new C40982JaC(CKR.A0A, new C41779JnP(60.0f, 1662, false, false), null, null, null, str, null, 257407, false, anonymousClass849.A02.A16())), AbstractC36434HSp.A00(38), true);
        return C0Es.A00;
    }

    public static Object A06(Object obj, C187458rp c187458rp, int i) {
        switch (i) {
            case 12:
                ((C141416jX) c187458rp.A00).A00();
                break;
            case 24:
                CharSequence charSequence = (CharSequence) obj;
                ((EBO) A00(charSequence, c187458rp)).D5M(charSequence);
                break;
            case 28:
                GCR gcr = (GCR) C272118f.A01(99754);
                String queryParameter = ((C195479Ju) c187458rp.A00).A00.getQueryParameter("world_id");
                if (queryParameter != null) {
                    gcr.A01(FMO.QUICKSILVER, EnumC56834SXw.A03, queryParameter, null);
                    break;
                }
                break;
            default:
                return A05(obj, c187458rp, i);
        }
        return C0Es.A00;
    }

    public static Object A07(C187458rp c187458rp) {
        String str;
        ImmutableList immutableListM410of;
        String str2;
        F4K f4k = ((C25167BrY) c187458rp.A00).A01.A01;
        GE2 ge2 = f4k.A01;
        if (ge2 == null) {
            str = "faqLogger";
        } else {
            FbUserSession fbUserSession = ge2.A00;
            C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "messenger_business_faq_setting_delete_question_button_click");
            if (c62112rgA0A.isSampled()) {
                C62112rg.A06(c62112rgA0A, "business_inbox_faq");
                C62112rg.A03(new C9BL(), c62112rgA0A, fbUserSession);
            }
            C179398by c179398by = f4k.A03;
            str = "faqDetailsStorageHandler";
            if (c179398by != null) {
                AutomatedResponseCustomQuestionListModel automatedResponseCustomQuestionListModel = c179398by.A00().A00;
                if (automatedResponseCustomQuestionListModel == null || (immutableListM410of = automatedResponseCustomQuestionListModel.A00) == null) {
                    immutableListM410of = ImmutableList.m410of();
                }
                C179398by c179398by2 = f4k.A03;
                if (c179398by2 != null) {
                    if (C24750yX.areEqual(((C32987Fgk) AbstractC29061Hl.A06(c179398by2.A00, 100674)).A06, "success")) {
                        C24750yX.A0F(immutableListM410of);
                        AutomatedResponseCustomQuestionModel automatedResponseCustomQuestionModel = f4k.A02;
                        str = "editingFAQModel";
                        if (automatedResponseCustomQuestionModel != null) {
                            if (F4K.A04(f4k, automatedResponseCustomQuestionModel, immutableListM410of)) {
                                AutomatedResponseCustomQuestionModel automatedResponseCustomQuestionModel2 = f4k.A02;
                                if (automatedResponseCustomQuestionModel2 != null) {
                                    F4K.A02(f4k, f4k.A0E, automatedResponseCustomQuestionModel2, immutableListM410of, "delete");
                                    return C0Es.A00;
                                }
                            } else {
                                str2 = "Disable delete FAQ list since editing faq is no valid";
                            }
                        }
                    } else {
                        str2 = "Disable delete FAQ list since fetching faq details status is not success";
                    }
                    F4K.A03(f4k, str2);
                    return C0Es.A00;
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static Object A08(C187458rp c187458rp) {
        ImmutableList immutableList;
        C34204GCh c34204GCh = ((C31972Ewc) c187458rp.A00).A01;
        F4J f4j = c34204GCh.A02;
        GE2 ge2 = f4j.A01;
        if (ge2 == null) {
            C24750yX.A0O("faqLogger");
            throw C0RU.createAndThrow();
        }
        FbUserSession fbUserSession = ge2.A00;
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(1644));
        if (c62112rgA0A.isSampled()) {
            C62112rg.A06(c62112rgA0A, "business_inbox_faq");
            C62112rg.A03(new C9BK(), c62112rgA0A, fbUserSession);
        }
        AutomatedResponseCustomQuestionListModel automatedResponseCustomQuestionListModel = c34204GCh.A01.A00;
        f4j.A1e(AbstractC33211Fln.A00("", (automatedResponseCustomQuestionListModel == null || (immutableList = automatedResponseCustomQuestionListModel.A00) == null) ? 0 : immutableList.size()), "add");
        return C0Es.A00;
    }

    public static Object A09(C187458rp c187458rp) {
        C207659tM c207659tM = ((C28235DRh) c187458rp.A00).A01;
        C273418w c273418w = c207659tM.A01;
        CHG chg = MigBottomSheetDialogFragment.A00;
        C273418w.A0G(c273418w);
        BusinessInboxFiltersBottomSheetDialogFragment businessInboxFiltersBottomSheetDialogFragment = c207659tM.A02;
        FbUserSession fbUserSession = businessInboxFiltersBottomSheetDialogFragment.fbUserSession;
        String str = c207659tM.A03;
        C24750yX.A0G(fbUserSession, 0);
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "messenger_business_inbox_filter_clear_button_click");
        if (c62112rgA0A.isSampled()) {
            C62112rg.A06(c62112rgA0A, C18M.A00(1058));
            c62112rgA0A.A7h(new C9BO(), "event_data");
            AbstractC93744aC.A1A(c62112rgA0A, Long.parseLong(str));
            c62112rgA0A.Beo();
        }
        ((C35331fn) C273418w.A0D(c207659tM.A00)).A00(EnumC28201Db.A02);
        businessInboxFiltersBottomSheetDialogFragment.A0z();
        return C0Es.A00;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Function0 function0;
        boolean zOnTouchEvent;
        C4H5 c4h5;
        ComposerEvent composerEvent;
        ProfileDirectorySummary profileDirectorySummary;
        ThreadKey threadKey;
        C62112rg c62112rgA0A;
        AnonymousClass088 anonymousClass088;
        String str;
        Function1 function1;
        Object objA07;
        Object value;
        Object value2;
        boolean z;
        CJV cjv;
        boolean z2;
        boolean z3;
        List list;
        CharSequence charSequence;
        String str2;
        boolean z4;
        int i = this.f503$t;
        switch (i) {
            case 0:
                function0 = ((C9NX) this.A00).A04;
                function0.invoke();
                return C0Es.A00;
            case 1:
                C112665Pu c112665Pu = (C112665Pu) obj;
                zOnTouchEvent = ((GestureDetector) A00(c112665Pu, this)).onTouchEvent(c112665Pu.A00());
                return Boolean.valueOf(zOnTouchEvent);
            case 2:
                function0 = ((C9NX) this.A00).A03;
                function0.invoke();
                return C0Es.A00;
            case 3:
                Sticker sticker = (Sticker) obj;
                ((C7rY) A00(sticker, this)).A0T.ARf(new GeneratedStickerSendEvent(sticker));
                return C0Es.A00;
            case 4:
                c4h5 = ((C9OP) this.A00).A00;
                composerEvent = ClearMessageReplySummaryEvent.A03;
                c4h5.ARf(composerEvent);
                return C0Es.A00;
            case 5:
                AbstractC272018e.A05(69160);
                C9NQ c9nq = (C9NQ) this.A00;
                FbUserSession fbUserSession = c9nq.A00;
                profileDirectorySummary = c9nq.A03;
                threadKey = c9nq.A01;
                AbstractC93764aE.A13(fbUserSession, profileDirectorySummary, threadKey);
                C272118f.A01(69011);
                if (C18N.A1X(C1CO.A03(), 72342711147570222L)) {
                    c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "profile_directory_messaging_event");
                    if (c62112rgA0A.isSampled()) {
                        c62112rgA0A.A5q(EnumC26002CNc.ONE_PX_IMPRESSION, "event_type");
                        c62112rgA0A.A5q(CND.THREAD_VIEW, "major_surface");
                        c62112rgA0A.A5q(CNU.BANNER, AbstractC93724aA.A00(51));
                        anonymousClass088 = CNT.COMPOSER_BANNER;
                        str = "minor_surface";
                        c62112rgA0A.A5q(anonymousClass088, str);
                        AbstractC93734aB.A1M(c62112rgA0A, C210169zR.A00(profileDirectorySummary.A00));
                        c62112rgA0A.A6X("target_user_id", AbstractC18180ln.A0g(profileDirectorySummary.A05));
                        c62112rgA0A.A5N(AbstractC22351AkC.A00(575), Boolean.valueOf(threadKey.A15()));
                        c62112rgA0A.Beo();
                    }
                }
                return C0Es.A00;
            case 6:
                C9NQ c9nq2 = (C9NQ) this.A00;
                c9nq2.A02.ARf(ClearProfileDirectorySummaryEvent.A03);
                AbstractC272018e.A05(69160);
                FbUserSession fbUserSession2 = c9nq2.A00;
                profileDirectorySummary = c9nq2.A03;
                threadKey = c9nq2.A01;
                AbstractC93764aE.A13(fbUserSession2, profileDirectorySummary, threadKey);
                C272118f.A01(69011);
                if (C18N.A1X(C1CO.A03(), 72342711147570222L)) {
                    c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "profile_directory_messaging_event");
                    if (c62112rgA0A.isSampled()) {
                        c62112rgA0A.A5q(EnumC26002CNc.SINGLE_CLICK, "event_type");
                        c62112rgA0A.A5q(CND.THREAD_VIEW, "major_surface");
                        c62112rgA0A.A5q(CNU.BUTTON, AbstractC93724aA.A00(51));
                        c62112rgA0A.A5q(CNT.COMPOSER_BANNER, "minor_surface");
                        anonymousClass088 = C4SG.DISMISS_BUTTON;
                        str = "button_type";
                        c62112rgA0A.A5q(anonymousClass088, str);
                        AbstractC93734aB.A1M(c62112rgA0A, C210169zR.A00(profileDirectorySummary.A00));
                        c62112rgA0A.A6X("target_user_id", AbstractC18180ln.A0g(profileDirectorySummary.A05));
                        c62112rgA0A.A5N(AbstractC22351AkC.A00(575), Boolean.valueOf(threadKey.A15()));
                        c62112rgA0A.Beo();
                    }
                }
                return C0Es.A00;
            case 7:
                C9OX c9ox = (C9OX) this.A00;
                List list2 = c9ox.A08;
                C9YD c9yd = c9ox.A01;
                C24750yX.A0G(c9yd, 0);
                ArrayList arrayListA1E = AbstractC16250gj.A1E(new QuickReplyImpressionLoggingEvent(list2, AbstractC061004r.A0I(c9yd, AbstractC204519nD.A00), false));
                EBF ebf = c9ox.A05;
                if (ebf != null) {
                    arrayListA1E.add(new QuickReplyLoggingEvent(ebf, "tray_impression"));
                }
                c9ox.A09.invoke(arrayListA1E);
                return C0Es.A00;
            case 8:
                function1 = ((C9OY) this.A00).A05;
                objA07 = C24750yX.A07(new ActivateStickers(null, true));
                function1.invoke(objA07);
                return C0Es.A00;
            case 9:
                C9HX c9hx = (C9HX) obj;
                C9OY c9oy = (C9OY) A00(c9hx, this);
                return C9OY.A08(c9oy, c9hx, c9oy.A08);
            case 10:
                C9HX c9hx2 = (C9HX) obj;
                C24750yX.A0G(c9hx2, 0);
                QuickReplyMenuSelectedEvent quickReplyMenuSelectedEvent = new QuickReplyMenuSelectedEvent(c9hx2.A04, c9hx2.A07, C24750yX.areEqual(c9hx2.A09, "creator_side_pill") ? c9hx2.A08 : null);
                C9OY c9oy2 = (C9OY) this.A00;
                ArrayList arrayListA1E2 = AbstractC16250gj.A1E(quickReplyMenuSelectedEvent, new QuickReplyTapLoggingEvent(c9hx2, c9oy2.A06, false, c9oy2.A08));
                EBF ebf2 = c9oy2.A04;
                if (ebf2 == null) {
                    return arrayListA1E2;
                }
                arrayListA1E2.add(new QuickReplyLoggingEvent(ebf2, "tray_item_tap"));
                return arrayListA1E2;
            case 11:
                List list3 = (List) obj;
                ((AnonymousClass794) A00(list3, this)).A09(new BTR(list3, 2));
                return C0Es.A00;
            case 12:
            case 24:
            case 28:
            case 29:
            case 30:
            case 31:
            default:
                return A06(obj, this, i);
            case 13:
                function0 = ((C1719880y) this.A00).A00;
                function0.invoke();
                return C0Es.A00;
            case 14:
                function0 = ((C1719880y) this.A00).A01;
                function0.invoke();
                return C0Es.A00;
            case 15:
                function0 = ((C9N2) this.A00).A00;
                function0.invoke();
                return C0Es.A00;
            case 16:
                function0 = ((C9N2) this.A00).A01;
                function0.invoke();
                return C0Es.A00;
            case 17:
                return A02(obj, this);
            case 18:
                function0 = ((C196509Nt) this.A00).A04;
                function0.invoke();
                return C0Es.A00;
            case 19:
                String str3 = (String) obj;
                C0WC c0wc = ((C25175Brg) A00(str3, this)).A04.A0E;
                CJV cjv2 = str3.length() == 0 ? CJV.A02 : str3.equals(((BTB) c0wc.getValue()).A03) ? CJV.A03 : CJV.A04;
                do {
                    value = c0wc.getValue();
                } while (!c0wc.AH4(value, BTB.A00((BTB) value, cjv2, null, null, null, null, 55)));
                return C0Es.A00;
            case 20:
                function1 = ((C24791BlU) this.A00).A07;
                objA07 = AbstractC93744aC.A0r(((C27484Cvt) obj).A00());
                function1.invoke(objA07);
                return C0Es.A00;
            case 21:
                C195809Lb c195809Lb = (C195809Lb) this.A00;
                function1 = c195809Lb.A02;
                objA07 = c195809Lb.A01;
                function1.invoke(objA07);
                return C0Es.A00;
            case 22:
                C195809Lb c195809Lb2 = (C195809Lb) A00(obj, this);
                zOnTouchEvent = c195809Lb2.A05 ? false : AbstractC165627oS.A1Z(obj, c195809Lb2.A03);
                return Boolean.valueOf(zOnTouchEvent);
            case 23:
                return A01(obj, this);
            case 25:
                List list4 = (List) obj;
                C0WC c0wc2 = ((C23149Ay1) A00(list4, this)).A0F;
                do {
                    value2 = c0wc2.getValue();
                    C23937BRo c23937BRo = (C23937BRo) value2;
                    z = c23937BRo.A08;
                    cjv = c23937BRo.A00;
                    z2 = c23937BRo.A06;
                    z3 = c23937BRo.A07;
                    list = c23937BRo.A04;
                    charSequence = c23937BRo.A01;
                    str2 = c23937BRo.A02;
                    z4 = c23937BRo.A05;
                    C18O.A1M(cjv, 1, list);
                } while (!c0wc2.AH4(value2, new C23937BRo(cjv, charSequence, str2, list, list4, z, z2, z3, z4)));
                return C0Es.A00;
            case 26:
                c4h5 = ((C9N3) this.A00).A02;
                composerEvent = ClearExternalSharePreviewEvent.A03;
                c4h5.ARf(composerEvent);
                return C0Es.A00;
            case 27:
                c4h5 = ((C9N3) this.A00).A02;
                composerEvent = UseDataFetchExternalSharePreviewEvent.A03;
                c4h5.ARf(composerEvent);
                return C0Es.A00;
            case 32:
                C140626hx c140626hx = (C140626hx) obj;
                C24750yX.A0G(c140626hx, 0);
                AbstractC1510170y.A00(c140626hx);
                c140626hx.A0C(new C187238rR(c140626hx, 11));
                c140626hx.A0B(new C187238rR(c140626hx, 12));
                C72g.A01(c140626hx);
                C72v.A00(c140626hx);
                C74V.A00(new C74H(true), c140626hx);
                AnonymousClass788.A01(c140626hx);
                C78B.A00(c140626hx);
                C78D.A00(c140626hx);
                C78I.A00(c140626hx);
                C78M.A00(c140626hx);
                AbstractC1517378d.A00(c140626hx);
                AbstractC165667oW.A02(c140626hx, true);
                AbstractC165877or.A02(c140626hx);
                C22393Akt c22393Akt = new C22393Akt(36, new C149536xs(new C187248rS(c140626hx, 45)), c140626hx);
                List list5 = c140626hx.A09;
                list5.add(c22393Akt);
                AbstractC165887os.A00(c140626hx);
                AbstractC165897ot.A00(c140626hx);
                AbstractC165907ou.A00(c140626hx);
                C7p5.A01(c140626hx);
                AbstractC165977pA.A00(c140626hx);
                AbstractC166017pE.A00(c140626hx);
                AbstractC166067pJ.A00(c140626hx);
                AbstractC166077pK.A00(c140626hx);
                AbstractC166087pL.A00(c140626hx);
                AbstractC166097pM.A00(c140626hx);
                C149256xQ c149256xQ = (C149256xQ) c140626hx.A07;
                AbstractC166117pP.A00(c140626hx, new C7pO(c149256xQ.Af6()));
                AbstractC166157pZ.A00(c140626hx, false);
                AbstractC166247pi.A00(new C166237ph(true), c140626hx);
                AbstractC166257pj.A00(c140626hx);
                AbstractC166297pn.A00(c140626hx, false);
                C7q7.A00(c140626hx);
                C7qD.A00(c140626hx);
                AbstractC166447qH.A00(c140626hx);
                AbstractC204169mb.A00(c140626hx, ((MobileConfigUnsafeContext) c140626hx.A06()).AcD(C1DO.A0A, 36320322220605674L), true);
                AbstractC166457qI.A01(c140626hx, new C149536xs(new C187248rS(c140626hx, 29)), false);
                AbstractC166487qL.A00(c140626hx);
                AbstractC166517qO.A00(c140626hx);
                AbstractC166537qQ.A00(c140626hx, false);
                AbstractC166797qq.A00(c140626hx, false);
                AbstractC166827qt.A00(c140626hx);
                AbstractC166837qu.A00(c140626hx);
                AbstractC204159ma.A00((FbUserSession) this.A00, c140626hx);
                C7r0.A00(c140626hx, false);
                C7r4.A00(null, c140626hx, true);
                C7rC.A00(c140626hx);
                C7rD.A00(c140626hx);
                C7rE.A00(c140626hx);
                C7rH.A00(c140626hx);
                AbstractC166917rI.A00(c140626hx, false, false);
                AbstractC167037rc.A00(c140626hx);
                AbstractC167047rd.A00(c140626hx, ((MobileConfigUnsafeContext) c140626hx.A06()).Ac4(36315739494230189L));
                AbstractC167167rp.A00(c140626hx);
                AbstractC167197rs.A00(c140626hx);
                AbstractC167237rw.A00(c140626hx);
                list5.add(new C187238rR(c140626hx, 15));
                c140626hx.A09(new C187248rS(C186848qi.A01(EnumC149266xR.A0T, new C167267rz(c149256xQ.A0W.Ao4()), new C187248rS(c140626hx, 47)), 46));
                c140626hx.A0C(new C187238rR(c140626hx, 5));
                c140626hx.A0B(new C187238rR(c140626hx, 6));
                C7rH.A01(c140626hx);
                list5.add(new C187238rR(c140626hx, 16));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C140626hx c140626hx2 = (C140626hx) obj;
                C24750yX.A0G(c140626hx2, 0);
                AbstractC1510170y.A01(c140626hx2, true);
                C72g.A02(c140626hx2);
                C72v.A00(c140626hx2);
                C74V.A00(new C87W(true), c140626hx2);
                AnonymousClass788.A00(null, null, c140626hx2, false);
                C78B.A00(c140626hx2);
                C78D.A00(c140626hx2);
                C78I.A00(c140626hx2);
                C78M.A00(c140626hx2);
                AbstractC1517378d.A00(c140626hx2);
                AbstractC165667oW.A01(c140626hx2);
                AbstractC165877or.A02(c140626hx2);
                c140626hx2.A09.add(new C22393Akt(36, new C149536xs(new C187248rS(c140626hx2, 45)), c140626hx2));
                AbstractC165887os.A00(c140626hx2);
                AbstractC165897ot.A00(c140626hx2);
                AbstractC165907ou.A00(c140626hx2);
                C7p5.A02(c140626hx2);
                AbstractC165977pA.A00(c140626hx2);
                AbstractC166017pE.A00(c140626hx2);
                AbstractC166067pJ.A00(c140626hx2);
                AbstractC166077pK.A00(c140626hx2);
                AbstractC166087pL.A00(c140626hx2);
                AbstractC166097pM.A00(c140626hx2);
                InterfaceC22070Af6 interfaceC22070Af6 = c140626hx2.A07;
                MigColorScheme migColorSchemeAf6 = ((C149256xQ) interfaceC22070Af6).Af6();
                AbstractC166117pP.A00(c140626hx2, new C7pO(migColorSchemeAf6));
                AbstractC166157pZ.A00(c140626hx2, false);
                AbstractC166247pi.A00(new C166237ph(true), c140626hx2);
                AbstractC166257pj.A00(c140626hx2);
                C87X.A00(c140626hx2);
                AbstractC166297pn.A00(c140626hx2, false);
                C7q7.A00(c140626hx2);
                C7qD.A00(c140626hx2);
                AbstractC166447qH.A00(c140626hx2);
                AbstractC204169mb.A00(c140626hx2, true, true);
                AbstractC166457qI.A01(c140626hx2, new C149536xs(new C187248rS(c140626hx2, 29)), false);
                AbstractC166487qL.A00(c140626hx2);
                AbstractC166517qO.A00(c140626hx2);
                AbstractC166537qQ.A00(c140626hx2, false);
                C87Y.A00(c140626hx2);
                AbstractC166827qt.A00(c140626hx2);
                AbstractC166837qu.A00(c140626hx2);
                AbstractC204159ma.A00((FbUserSession) this.A00, c140626hx2);
                C87Z.A00(c140626hx2);
                InterfaceC22349AkA interfaceC22349AkA = (InterfaceC22349AkA) interfaceC22070Af6;
                C24750yX.A0G(interfaceC22349AkA, 0);
                ThreadKey threadKeyBIw = interfaceC22349AkA.BIw();
                C7r4.A00(threadKeyBIw.A1J() ? new C207499t2(threadKeyBIw, interfaceC22349AkA.Ar1(), AbstractC167417sT.A00(interfaceC22349AkA)) : null, c140626hx2, false);
                C7rD.A00(c140626hx2);
                C7rE.A00(c140626hx2);
                C7rH.A00(c140626hx2);
                AbstractC166917rI.A00(c140626hx2, false, false);
                AbstractC167037rc.A00(c140626hx2);
                AbstractC167047rd.A00(c140626hx2, true);
                AbstractC167167rp.A00(c140626hx2);
                AbstractC167197rs.A00(c140626hx2);
                AbstractC167237rw.A00(c140626hx2);
                C7rC.A00(c140626hx2);
                ThreadKey threadKeyBIw2 = c140626hx2.BIw();
                if (threadKeyBIw2.A1J()) {
                    c140626hx2.A08.add(new AMQ(c140626hx2.Ao4(), threadKeyBIw2, new C21373AJy(), migColorSchemeAf6));
                }
                AbstractC1732587a.A00(c140626hx2);
                C7rH.A01(c140626hx2);
                return C0Es.A00;
        }
    }
}
