package p000X;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Parcelable;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.graphservice.interfaces.PaginableList;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.business.accountlink.plugins.implementations.accountlink.AccountLinkCTAHandler;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.montage.viewer.MontageViewerActivity;
import com.facebook.messaging.nativepagereply.faq.data.model.AutomatedResponseCustomQuestionListModel;
import com.facebook.messaging.nativepagereply.faq.data.model.AutomatedResponseCustomQuestionSettingModel;
import com.facebook.messaging.nativepagereply.orders.threadsettings.model.BusinessInboxPlacedOrder;
import com.facebook.messaging.sharing.mediapreview.MediaSharePreviewPlayableView;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.stickers.service.models.FetchTrendingStickersMessengerResult;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.video.player.FbVideoView;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.EWi */
/* loaded from: classes7.dex */
public final class C30616EWi extends C45I {

    /* renamed from: $t */
    public final int f1707$t;
    public final Object A00;
    public final Object A01;

    public C30616EWi(Object obj, Object obj2, int i) {
        this.f1707$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:519:0x064c  */
    /* JADX WARN: Type inference failed for: r3v41, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v42, types: [X.G3H] */
    @Override // p000X.C45I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void A02(Object obj) throws Resources.NotFoundException {
        HT4 ht4A0O;
        MII mii;
        HT4 ht4A0J;
        HT4 ht4A0J2;
        HT4 ht4A0J3;
        HT4 ht4A0J4;
        QuickPerformanceLogger quickPerformanceLoggerA0C;
        short s;
        HT4 ht4A0J5;
        HT4 ht4;
        HT4 ht42;
        PaginableList paginableListA0E;
        ImmutableList immutableList;
        Object obj2;
        AbstractCollection abstractCollectionM410of;
        String strA0o;
        HT4 ht4A0N;
        HT4 ht4A0J6;
        HT4 ht4A0N2;
        HT4 ht4A0N3;
        HT4 ht4A0O2;
        String strA0n;
        TreeJNI treeJNIA0T;
        Uri uriA01;
        C32749Fam c32749Fam;
        HT4 ht4A0J7;
        Class cls;
        int i;
        C31225Ej7 c31225Ej7;
        G3H g3h;
        Object obj3;
        C4G2 c4g2;
        C33847Fwp c33847Fwp;
        switch (this.f1707$t) {
            case 0:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                C24750yX.A0G(abstractC1519679d, 0);
                InterfaceC36326HOb interfaceC36326HOb = (InterfaceC36326HOb) this.A00;
                if (interfaceC36326HOb != null) {
                    interfaceC36326HOb.CXk((C58462jc) abstractC1519679d.A03);
                    return;
                }
                return;
            case 1:
                AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj;
                if (abstractC1519679d2 != null) {
                    Object obj4 = abstractC1519679d2.A03;
                    G35 g35 = (G35) this.A00;
                    if (obj4 != null) {
                        HT4 ht43 = (HT4) obj4;
                        if (ht43 == null || (ht4A0J5 = C18N.A0J(ht43, C58462jc.class, -1324803046, 995511260)) == null) {
                            throw AnonymousClass001.A0O();
                        }
                        String strA0t = ht4A0J5.A0t(-1780147386);
                        if (strA0t == null || strA0t.length() == 0) {
                            ((C32838Fd5) C273418w.A0D(g35.A01.A03)).A00(g35.A00);
                            quickPerformanceLoggerA0C = C273418w.A0C(((C200479eX) this.A01).A03);
                            s = 2;
                        } else {
                            try {
                                Uri uriA04 = C0C4.A04(strA0t);
                                if (uriA04 != null) {
                                    AccountLinkCTAHandler accountLinkCTAHandler = g35.A01;
                                    ((GTB) C273418w.A0D(accountLinkCTAHandler.A04)).A0B(accountLinkCTAHandler.A00, uriA04, g35.A00);
                                    C273418w.A0G(accountLinkCTAHandler.A01);
                                    String str = g35.A03;
                                    String str2 = g35.A02;
                                    C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "ls_account_linking_complete");
                                    if (c62112rgA0A.isSampled()) {
                                        AbstractC22363AkO.A1C(new EQF(), c62112rgA0A, str);
                                        EQE eqe = new EQE();
                                        eqe.A07("id", str2);
                                        c62112rgA0A.A7h(eqe, "cta");
                                        c62112rgA0A.Beo();
                                    }
                                }
                            } catch (SecurityException | UnsupportedOperationException unused) {
                            }
                            quickPerformanceLoggerA0C = C273418w.A0C(((C200479eX) this.A01).A03);
                            s = 2;
                        }
                    } else {
                        ((C32838Fd5) C273418w.A0D(g35.A01.A03)).A00(g35.A00);
                        C200479eX c200479eX = (C200479eX) this.A01;
                        C273418w.A06(c200479eX.A02).DBI("AccountLinkTaskManager", "Messenger platform account link return null data");
                        quickPerformanceLoggerA0C = C273418w.A0C(c200479eX.A03);
                        s = 3;
                    }
                    quickPerformanceLoggerA0C.markerEnd(508626044, s);
                    return;
                }
                return;
            case 2:
                G02 g02 = (G02) ((C32898FeI) this.A00).A03.get();
                AbstractC93744aC.A0O(g02.A01).flowEndSuccess(g02.A00);
                return;
            case 3:
                AbstractC1519679d abstractC1519679d3 = (AbstractC1519679d) obj;
                if (abstractC1519679d3 == null || (ht4 = (HT4) abstractC1519679d3.A03) == null || (ht42 = (HT4) ht4.A0V(C30793Ec4.class, -445326435)) == null || (paginableListA0E = ht42.A0E("buyer_hub_orders_paginating", C31636Epz.class, 1736438095)) == null || (immutableList = paginableListA0E.list) == null) {
                    return;
                }
                ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                C273418w c273418w = (C273418w) this.A01;
                Iterator<E> it = immutableList.iterator();
                while (it.hasNext()) {
                    C31636Epz c31636Epz = (C31636Epz) it.next();
                    C273418w.A0G(c273418w);
                    BusinessInboxPlacedOrder businessInboxPlacedOrderA02 = C34426GQx.A02(c31636Epz.A0w());
                    if (businessInboxPlacedOrderA02 != null) {
                        builderA0x.add((Object) businessInboxPlacedOrderA02);
                    }
                }
                ((Function1) this.A00).invoke(C1C4.A01(builderA0x));
                return;
            case 4:
                return;
            case 5:
                HT4 ht44 = (HT4) obj;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                if (ht44 != null) {
                    Iterator<E> it2 = AbstractC165607oQ.A0x(ht44, C30852Ed3.class, 1197722116, -1278560832).iterator();
                    while (it2.hasNext()) {
                        HT4 ht4A0V = AbstractC93734aB.A0V(it2);
                        C24750yX.A0F(ht4A0V);
                        HT4 ht4A0J8 = C18N.A0J(ht4A0V, C30851Ed2.class, -340323263, -879458831);
                        if (ht4A0J8 != null && (ht4A0O = AbstractC22353AkE.A0O(ht4A0J8, C30850Ed1.class, 645370618, -797562815, -644503905)) != null && (mii = (MII) ht4A0O.A0h(MII.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1583758243)) != null) {
                            C32957Ffz c32957Ffz = new C32957Ffz();
                            c32957Ffz.A00 = mii;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0t.add(c32957Ffz);
                        }
                    }
                }
                AbstractC22352AkD.A1V(this.A00, arrayListA0t);
                return;
            case 6:
                AbstractC1519679d abstractC1519679d4 = (AbstractC1519679d) obj;
                if (abstractC1519679d4 == null || (obj2 = abstractC1519679d4.A03) == null) {
                    C18N.A0I(((GJ0) this.A00).A02).DBI("ThreadSettingsPageInfoLoader", "Messenger Platform thread setting return error");
                    return;
                }
                HT4 ht45 = (HT4) obj2;
                if (ht45.A0U(C30843Ecu.class, 370583340) != null) {
                    G05 g05 = (G05) ((GJ0) this.A00).A03.get();
                    HT4 ht4A0P = ECF.A0P(ht45, C30843Ecu.class, 370583340);
                    if (ht4A0P != null) {
                        AnonymousClass154 anonymousClass154 = new AnonymousClass154();
                        HT4 ht4A0J9 = C18N.A0J(ht4A0P, C30842Ect.class, -1680075641, -544460215);
                        if (ht4A0J9 != null) {
                            ImmutableList immutableListA0q = AbstractC22354AkF.A0q(ht4A0J9, C30841Ecs.class, -1727054883);
                            ArrayList arrayListA1R = AnonymousClass177.A1R(immutableListA0q);
                            Iterator<E> it3 = immutableListA0q.iterator();
                            while (it3.hasNext()) {
                                HT4 ht4A0V2 = AbstractC93734aB.A0V(it3);
                                HT4 ht4A0N4 = AbstractC22353AkE.A0N(ht4A0V2, C30840Ecr.class, -1205693920);
                                if (ht4A0N4 == null || (strA0o = ht4A0N4.A0o()) == null || (ht4A0N = AbstractC22353AkE.A0N(ht4A0V2, C30840Ecr.class, -1205693920)) == null || (ht4A0J6 = C18N.A0J(ht4A0N, C30839Ecq.class, 954925063, -643877966)) == null || ht4A0J6.A0k() == null || (ht4A0N2 = AbstractC22353AkE.A0N(ht4A0V2, C30840Ecr.class, -1205693920)) == null || (ht4A0N3 = AbstractC22360AkL.A0N(ht4A0N2, C30838Ecp.class, -1422944994, -912449883)) == null || (ht4A0O2 = ECF.A0O(ht4A0N3, C30837Eco.class, -1546549577)) == null || (strA0n = ht4A0O2.A0n()) == null || (treeJNIA0T = ht4A0V2.A0T(C30840Ecr.class, -1205693920)) == null) {
                                    return;
                                }
                                long timeValue = treeJNIA0T.getTimeValue(1932333101);
                                Uri uriA012 = C0C4.A01(anonymousClass154, strA0o);
                                if (uriA012 == null || (uriA01 = C0C4.A01(anonymousClass154, strA0n)) == null) {
                                    return;
                                }
                                String strA12 = AbstractC22357AkI.A12(((C56862gg) C273418w.A0D(g05.A01)).A01(), timeValue * 1000);
                                C24750yX.A0F(strA12);
                                C24750yX.A0G(strA12, 4);
                                FUE fue = new FUE();
                                fue.A01 = uriA012;
                                fue.A00 = uriA01;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA1R.add(fue);
                            }
                            abstractCollectionM410of = AnonymousClass001.A0t();
                            Iterator it4 = arrayListA1R.iterator();
                            while (it4.hasNext()) {
                                ECI.A1V(abstractCollectionM410of, it4);
                            }
                        } else {
                            abstractCollectionM410of = ImmutableList.m410of();
                        }
                        ImmutableList immutableListA02 = C1C4.A02(AbstractC93734aB.A0x(), abstractCollectionM410of);
                        AbstractC22357AkI.A1P(immutableListA02);
                        FSS fss = new FSS();
                        fss.A00 = immutableListA02;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        ((C33710FuK) this.A01).A00.A05.A00(fss, null);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                C36171hI c36171hI = (C36171hI) obj;
                C24750yX.A0G(c36171hI, 0);
                FWf fWf = (FWf) this.A01;
                ImmutableList immutableList2 = c36171hI.A00;
                C24750yX.A0B(immutableList2);
                LinkedList linkedListA11 = C18N.A11();
                Iterator<E> it5 = immutableList2.iterator();
                while (it5.hasNext()) {
                    linkedListA11.add(String.valueOf(((MontageBucketPreview) it5.next()).A03.A00));
                }
                Context context = fWf.A00;
                Intent intentA1B = MontageViewerActivity.A1B(context, EnumC143056mU.A0K, linkedListA11);
                C24750yX.A0C(intentA1B);
                AbstractC22362AkN.A15(context, intentA1B, fWf.A02);
                return;
            case 8:
                C34649Gd1 c34649Gd1 = (C34649Gd1) this.A00;
                CallerContext callerContext = C34649Gd1.A04;
                C32786Fbm c32786Fbm = (C32786Fbm) c34649Gd1.A01.get();
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                C24750yX.A0G(fbUserSession, 0);
                try {
                    ECH.A0p(c32786Fbm.A01).execute(new RunnableC36049HCr(fbUserSession, c32786Fbm));
                    return;
                } catch (Exception e) {
                    C18960nH.A0Q("SearchCacheUpdater", e, "Exception ensuring search cache index is populated");
                    return;
                }
            case 9:
                HT4 ht46 = (HT4) ECI.A0v(obj);
                if (ht46 == null || (ht4A0J = C18N.A0J(ht46, C30905Edu.class, 1902570450, 234591111)) == null || ht4A0J.A0L(-1476146057, C30904Edt.class, -1367353585) == null || (ht4A0J2 = C18N.A0J(ht46, C30905Edu.class, 1902570450, 234591111)) == null || (ht4A0J3 = C18N.A0J(ht4A0J2, C30904Edt.class, -1476146057, -1367353585)) == null) {
                    return;
                }
                ht4A0J3.A0t(3355);
                return;
            case 10:
                C34697Gdp c34697Gdp = (C34697Gdp) this.A01;
                C4G2 c4g22 = c34697Gdp.A01;
                if (c4g22 != null) {
                    c4g22.CCl(this.A00, C0CW.A01.A00(obj));
                }
                c34697Gdp.A00 = null;
                C273418w.A0C(c34697Gdp.A03).markerEnd(R.attr.handwritingBoundsOffsetTop, (short) 2);
                return;
            case 11:
                HT4 ht47 = (HT4) obj;
                c32749Fam = (C32749Fam) this.A01;
                ((GE2) C273418w.A0D(c32749Fam.A03)).A03("Location: BusinessInboxFAQMutator, Success Message: Create FAQ setting successfully");
                if (ht47 != null && (ht4A0J7 = C18N.A0J(ht47, C31209Eir.class, 134675082, 1708428734)) != null) {
                    cls = C31208Eiq.class;
                    i = 1651397006;
                    break;
                } else {
                    return;
                }
                break;
            case 12:
                HT4 ht48 = (HT4) obj;
                C32749Fam c32749Fam2 = (C32749Fam) this.A01;
                ((GE2) C273418w.A0D(c32749Fam2.A03)).A03("Location: BusinessInboxFAQMutator, Success Message: Update FAQ list successfully");
                if (ht48 == null || (ht4A0J4 = C18N.A0J(ht48, C31221Ej3.class, 897310091, -736348897)) == null) {
                    return;
                }
                ImmutableList immutableListA0x = AbstractC165607oQ.A0x(ht4A0J4, C31220Ej2.class, 1824377875, -465374729);
                HPH hph = (HPH) this.A00;
                ImmutableList.Builder builder = ImmutableList.builder();
                Iterator<E> it6 = immutableListA0x.iterator();
                int i2 = 0;
                while (it6.hasNext()) {
                    Object next = it6.next();
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        AbstractC16250gj.A1L();
                        throw C0RU.createAndThrow();
                    }
                    builder.add((Object) ((C32987Fgk) C273418w.A0D(c32749Fam2.A02)).A00((C31228EjA) AbstractC165607oQ.A0H((HT4) next, C31228EjA.class, 89602242, 480262938), i2));
                    i2 = i3;
                }
                C179408bz c179408bz = (C179408bz) C273418w.A0D(c32749Fam2.A01);
                ImmutableList.m410of();
                ImmutableList immutableListBuild = builder.build();
                C2N6.A07(immutableListBuild, "questions");
                AutomatedResponseCustomQuestionListModel automatedResponseCustomQuestionListModel = new AutomatedResponseCustomQuestionListModel();
                C2N6.A07(immutableListBuild, "questions");
                automatedResponseCustomQuestionListModel.A00 = immutableListBuild;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c179408bz.A03(automatedResponseCustomQuestionListModel);
                hph.onSuccess();
                return;
            case 13:
                HT4 ht49 = (HT4) obj;
                c32749Fam = (C32749Fam) this.A01;
                ((GE2) C273418w.A0D(c32749Fam.A03)).A03("Location: BusinessInboxFAQMutator, Success Message: Update FAQ setting successfully");
                if (ht49 != null && (ht4A0J7 = C18N.A0J(ht49, C31212Eiu.class, -1762037603, -61386774)) != null) {
                    cls = C31211Eit.class;
                    i = 1960220259;
                    break;
                } else {
                    return;
                }
                break;
            case 14:
                ImmutableList immutableList3 = (ImmutableList) obj;
                C34686Gde c34686Gde = (C34686Gde) this.A00;
                CallerContext callerContext2 = C34686Gde.A0B;
                Preconditions.checkNotNull(c34686Gde.A03);
                if (immutableList3 != null) {
                    C4G2 c4g23 = c34686Gde.A03;
                    obj3 = this.A01;
                    C33847Fwp c33847Fwp2 = new C33847Fwp();
                    c33847Fwp2.A00 = immutableList3;
                    c33847Fwp = c33847Fwp2;
                    c4g2 = c4g23;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c4g2.CCl(obj3, c33847Fwp);
                    return;
                }
                return;
            case 15:
                C34703Gdv c34703Gdv = (C34703Gdv) this.A01;
                C4G2 c4g24 = c34703Gdv.A01;
                if (c4g24 != null) {
                    c4g24.CHR(this.A00, obj);
                }
                C4G2 c4g25 = c34703Gdv.A01;
                if (c4g25 != null) {
                    c4g25.CCl(this.A00, obj);
                    return;
                }
                return;
            case 16:
                C34702Gdu c34702Gdu = (C34702Gdu) this.A01;
                C4G2 c4g26 = c34702Gdu.A03;
                if (c4g26 != null) {
                    c4g26.CCl(this.A00, obj);
                }
                C4G2 c4g27 = c34702Gdu.A03;
                if (c4g27 != null) {
                    c4g27.CHR(this.A00, obj);
                    return;
                }
                return;
            case 17:
                MediaResource mediaResource = (MediaResource) obj;
                C24750yX.A0G(mediaResource, 0);
                MediaSharePreviewPlayableView mediaSharePreviewPlayableView = (MediaSharePreviewPlayableView) this.A01;
                C5VO c5vo = mediaResource.A0R;
                if (c5vo == C5VO.A0I) {
                    FbDraweeView fbDraweeView = (FbDraweeView) AbstractC07540Bh.A02(mediaSharePreviewPlayableView, com.facebook.orca.R.id._name_removed__res_0x7f0b1050);
                    mediaSharePreviewPlayableView.A03 = fbDraweeView;
                    Uri uri = mediaResource.A0E;
                    if (uri == null) {
                        ECH.A1C(fbDraweeView);
                        FbDraweeView fbDraweeView2 = mediaSharePreviewPlayableView.A03;
                        C24750yX.A0F(fbDraweeView2);
                        fbDraweeView2.A05(null);
                    } else {
                        C24750yX.A0F(fbDraweeView);
                        fbDraweeView.setVisibility(0);
                        FbDraweeView fbDraweeView3 = mediaSharePreviewPlayableView.A03;
                        C24750yX.A0F(fbDraweeView3);
                        C2F8 c2f8A01 = C2F8.A01(uri);
                        c2f8A01.A0C = IEK.A00(mediaResource);
                        C2CD c2cdA04 = c2f8A01.A04();
                        CallerContext callerContextA06 = CallerContext.A06(MediaSharePreviewPlayableView.class);
                        C24750yX.A0G(fbDraweeView3, 0);
                        FhY.A00(callerContextA06, fbDraweeView3, C53Y.A01(c2cdA04));
                    }
                    FbUserSession fbUserSession2 = (FbUserSession) this.A00;
                    FbVideoView fbVideoView = (FbVideoView) AbstractC07540Bh.A02(mediaSharePreviewPlayableView, com.facebook.orca.R.id._name_removed__res_0x7f0b0a71);
                    mediaSharePreviewPlayableView.A06 = fbVideoView;
                    C24750yX.A0F(fbVideoView);
                    fbVideoView.A0S(FKZ.A02);
                    FbVideoView fbVideoView2 = mediaSharePreviewPlayableView.A06;
                    C24750yX.A0F(fbVideoView2);
                    fbVideoView2.A0U(true);
                    Parcelable.Creator creator = VideoDataSource.CREATOR;
                    C45V c45v = new C45V();
                    c45v.A03 = mediaResource.A0G;
                    c45v.A04 = C4DM.A03;
                    c45v.A05 = mediaResource.A17 ? EnumC90224Ix.A02 : EnumC90224Ix.A03;
                    VideoDataSource videoDataSource = new VideoDataSource(c45v);
                    C6J1 c6j1 = new C6J1();
                    c6j1.A0Z = videoDataSource;
                    c6j1.A03(mediaResource.A02());
                    c6j1.A0N = (int) mediaResource.A08;
                    c6j1.A27 = true;
                    VideoPlayerParams videoPlayerParams = new VideoPlayerParams(c6j1);
                    FbVideoView fbVideoView3 = mediaSharePreviewPlayableView.A06;
                    C24750yX.A0F(fbVideoView3);
                    C6J8 c6j8 = new C6J8(fbUserSession2);
                    c6j8.A02 = videoPlayerParams;
                    fbVideoView3.A0P(c6j8.A01());
                    FbVideoView fbVideoView4 = mediaSharePreviewPlayableView.A06;
                    C24750yX.A0F(fbVideoView4);
                    EnumC105054wK enumC105054wK = EnumC105054wK.A09;
                    fbVideoView4.D1c(enumC105054wK, true);
                    FbVideoView fbVideoView5 = mediaSharePreviewPlayableView.A06;
                    C24750yX.A0F(fbVideoView5);
                    fbVideoView5.A0O(PlayerOrigin.A0b);
                    mediaSharePreviewPlayableView.A08 = true;
                    FbVideoView fbVideoView6 = mediaSharePreviewPlayableView.A06;
                    if (fbVideoView6 != null && !fbVideoView6.Bbl() && mediaSharePreviewPlayableView.A08) {
                        FbVideoView fbVideoView7 = mediaSharePreviewPlayableView.A06;
                        C24750yX.A0F(fbVideoView7);
                        fbVideoView7.setVisibility(0);
                        FbVideoView fbVideoView8 = mediaSharePreviewPlayableView.A06;
                        C24750yX.A0F(fbVideoView8);
                        fbVideoView8.ChJ(enumC105054wK);
                    }
                    String strA00 = ((C36480HUx) C273418w.A0D(mediaSharePreviewPlayableView.A0B)).A00(mediaResource.A00());
                    TextView textView = mediaSharePreviewPlayableView.A01;
                    C24750yX.A0F(textView);
                    textView.setText(strA00);
                } else {
                    if (c5vo != C5VO.A04) {
                        return;
                    }
                    mediaSharePreviewPlayableView.A00 = (ImageView) AbstractC07540Bh.A02(mediaSharePreviewPlayableView, com.facebook.orca.R.id._name_removed__res_0x7f0b017b);
                    TextView textView2 = mediaSharePreviewPlayableView.A01;
                    C24750yX.A0F(textView2);
                    int iRound = Math.round(mediaResource.A08 / 1000.0f);
                    String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(AbstractC93724aA.A00(221), Integer.valueOf(iRound / 60), Integer.valueOf(iRound % 60));
                    C24750yX.A0C(strLocaleSafe);
                    textView2.setText(strLocaleSafe);
                }
                TextView textView3 = mediaSharePreviewPlayableView.A01;
                C24750yX.A0F(textView3);
                textView3.setVisibility(0);
                return;
            default:
                FetchTrendingStickersMessengerResult fetchTrendingStickersMessengerResult = (FetchTrendingStickersMessengerResult) ((OperationResult) obj).A09();
                C34704Gdw c34704Gdw = (C34704Gdw) this.A00;
                CallerContext callerContext3 = C34704Gdw.A05;
                C4G2 c4g28 = c34704Gdw.A00;
                if (c4g28 != null) {
                    obj3 = this.A01;
                    ImmutableList immutableList4 = fetchTrendingStickersMessengerResult.A00;
                    String str3 = fetchTrendingStickersMessengerResult.A01;
                    FWB fwb = new FWB();
                    fwb.A01 = immutableList4;
                    fwb.A00 = str3;
                    c33847Fwp = fwb;
                    c4g2 = c4g28;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c4g2.CCl(obj3, c33847Fwp);
                    return;
                }
                return;
        }
        HT4 ht4A0J10 = C18N.A0J(ht4A0J7, cls, 344200471, i);
        if (ht4A0J10 == null || (c31225Ej7 = (C31225Ej7) AbstractC165607oQ.A0H(ht4A0J10, C31225Ej7.class, 1341054326, -493910118)) == null) {
            return;
        }
        AutomatedResponseCustomQuestionSettingModel automatedResponseCustomQuestionSettingModel = ((C179408bz) C273418w.A0D(c32749Fam.A01)).A02().A01;
        C179408bz c179408bz2 = (C179408bz) C273418w.A0D(c32749Fam.A01);
        if (automatedResponseCustomQuestionSettingModel == null) {
            g3h = new G3H();
        } else {
            Object obj5 = new Object();
            g3h.A02 = automatedResponseCustomQuestionSettingModel.A02;
            g3h.A00 = automatedResponseCustomQuestionSettingModel.A00;
            g3h.A03 = automatedResponseCustomQuestionSettingModel.A03;
            g3h.A01 = automatedResponseCustomQuestionSettingModel.A01;
            g3h = obj5;
        }
        FML fml = FML.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
        ImmutableList immutableListA0e = c31225Ej7.A0e(fml, -2014337440);
        C24750yX.A0C(immutableListA0e);
        ImmutableList.Builder builder2 = ImmutableList.builder();
        C4GG c4ggA0e = C18N.A0e(immutableListA0e);
        while (c4ggA0e.hasNext()) {
            builder2.add((Object) c4ggA0e.next().toString());
        }
        ImmutableList immutableListA01 = C1C4.A01(builder2);
        g3h.A00 = immutableListA01;
        C2N6.A07(immutableListA01, "faqPlatforms");
        ImmutableList immutableListA0e2 = c31225Ej7.A0e(fml, -2014337440);
        C24750yX.A0C(immutableListA0e2);
        g3h.A02 = immutableListA0e2.contains(FML.MESSENGER);
        g3h.A01 = c31225Ej7.A0m();
        C179408bz.A01(new AutomatedResponseCustomQuestionSettingModel(g3h), c179408bz2, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00d1  */
    @Override // p000X.C45I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A03(Throwable th) throws Resources.NotFoundException {
        QuickPerformanceLogger quickPerformanceLoggerA0C;
        int i;
        C0NH c0nhA06;
        String name;
        String str;
        GE2 ge2;
        String str2;
        C4G2 c4g2;
        Object obj;
        switch (this.f1707$t) {
            case 0:
                C24750yX.A0G(th, 0);
                C273418w.A06(((C32895FeF) this.A01).A03).DBI("FBExtensionValidateAppController", "FBExtension validate app GQL query fails");
                InterfaceC36326HOb interfaceC36326HOb = (InterfaceC36326HOb) this.A00;
                if (interfaceC36326HOb != null) {
                    interfaceC36326HOb.C4I();
                    break;
                }
                break;
            case 1:
                G35 g35 = (G35) this.A00;
                ((C32838Fd5) C273418w.A0D(g35.A01.A03)).A00(g35.A00);
                C200479eX c200479eX = (C200479eX) this.A01;
                C273418w.A06(c200479eX.A02).DBI("AccountLinkTaskManager", "Messenger platform account link mutation fails");
                quickPerformanceLoggerA0C = C273418w.A0C(c200479eX.A03);
                i = 508626044;
                quickPerformanceLoggerA0C.markerEnd(i, (short) 3);
                break;
            case 2:
                C32898FeI c32898FeI = (C32898FeI) this.A00;
                G02 g02 = (G02) c32898FeI.A03.get();
                AbstractC93744aC.A0O(g02.A01).flowEndFail(g02.A00, AbstractC22351AkC.A00(539), th.toString());
                C18N.A0I(c32898FeI.A01).DBI("MessengerAdsSendMessageUtil", "Messenger Inbox Ads send failed");
                break;
            case 3:
                C24750yX.A0G(th, 0);
                C18960nH.A0H("ConsumerThreadSettingsOrderHistoryGraphqlHandler", "Could not fetch thread settings order history items", th);
                break;
            case 4:
                C24750yX.A0G(th, 0);
                C273418w.A06(((C32698FYf) this.A01).A02).softReport("ComposerShortcutsInteractionGQLController", AbstractC10760Rg.A0Z("Can't get request mutation result for: ", ((EnumC32464FLg) this.A00).tag), th);
                break;
            case 9:
                C24750yX.A0G(th, 0);
                c0nhA06 = C273418w.A06(((G26) this.A01).A01);
                name = "EventReminderMutator";
                str = "Failed to create an event reminder.";
                c0nhA06.softReport(name, str, th);
                break;
            case 10:
                C24750yX.A0G(th, 0);
                C34697Gdp c34697Gdp = (C34697Gdp) this.A01;
                C4G2 c4g22 = c34697Gdp.A01;
                if (c4g22 != null) {
                    c4g22.CCM(this.A00, th);
                }
                c34697Gdp.A00 = null;
                quickPerformanceLoggerA0C = C273418w.A0C(c34697Gdp.A03);
                i = R.attr.handwritingBoundsOffsetTop;
                quickPerformanceLoggerA0C.markerEnd(i, (short) 3);
                break;
            case 11:
                ge2 = (GE2) C273418w.A0D(((C32749Fam) this.A01).A03);
                str2 = "Location: BusinessInboxFAQMutator, Error Message: Fail to create FAQ setting, ";
                ge2.A04(AbstractC10760Rg.A0Z(str2, th != null ? th.getMessage() : null));
                ((HPH) this.A00).C4r();
                break;
            case 12:
                ge2 = (GE2) C273418w.A0D(((C32749Fam) this.A01).A03);
                str2 = "Location: BusinessInboxFAQMutator, Error Message: Fail to update FAQ list, ";
                ge2.A04(AbstractC10760Rg.A0Z(str2, th != null ? th.getMessage() : null));
                ((HPH) this.A00).C4r();
                break;
            case 13:
                ge2 = (GE2) C273418w.A0D(((C32749Fam) this.A01).A03);
                str2 = "Location: BusinessInboxFAQMutator, Error Message: Fail to update FAQ setting, ";
                ge2.A04(AbstractC10760Rg.A0Z(str2, th != null ? th.getMessage() : null));
                ((HPH) this.A00).C4r();
                break;
            case 14:
                C34686Gde c34686Gde = (C34686Gde) this.A00;
                CallerContext callerContext = C34686Gde.A0B;
                Preconditions.checkNotNull(c34686Gde.A03);
                c4g2 = c34686Gde.A03;
                obj = this.A01;
                c4g2.CCM(obj, th);
                break;
            case 15:
                C24750yX.A0G(th, 0);
                c4g2 = ((C34703Gdv) this.A01).A01;
                if (c4g2 == null) {
                    obj = this.A00;
                    c4g2.CCM(obj, th);
                    break;
                }
                break;
            case 16:
                C24750yX.A0G(th, 0);
                c4g2 = ((C34702Gdu) this.A01).A03;
                if (c4g2 == null) {
                }
                break;
            case 17:
                C24750yX.A0G(th, 0);
                MediaSharePreviewPlayableView mediaSharePreviewPlayableView = (MediaSharePreviewPlayableView) this.A01;
                ImageView imageView = mediaSharePreviewPlayableView.A00;
                if (imageView != null) {
                    imageView.setVisibility(4);
                }
                FbVideoView fbVideoView = mediaSharePreviewPlayableView.A06;
                if (fbVideoView != null) {
                    fbVideoView.setVisibility(4);
                }
                AbstractC93754aD.A17(mediaSharePreviewPlayableView.A03);
                TextView textView = mediaSharePreviewPlayableView.A01;
                C24750yX.A0F(textView);
                textView.setVisibility(4);
                c0nhA06 = C273418w.A06(mediaSharePreviewPlayableView.A09);
                name = MediaSharePreviewPlayableView.class.getName();
                str = "Failed to fetch media resource for playable";
                c0nhA06.softReport(name, str, th);
                break;
            case 18:
                C34704Gdw c34704Gdw = (C34704Gdw) this.A00;
                CallerContext callerContext2 = C34704Gdw.A05;
                c4g2 = c34704Gdw.A00;
                if (c4g2 == null) {
                }
                obj = this.A01;
                c4g2.CCM(obj, th);
                break;
        }
    }
}
