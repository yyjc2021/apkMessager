package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.modelmanager.versionfetcher.ARDRemoteModelVersionFetcher;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.graphql.error.GraphQLError;
import com.facebook.graphql.error.GraphServicesExceptionMigrationAdapter;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.business.common.calltoaction.model.AdCallToAction;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.business.montageads.models.MontageAdsImage;
import com.facebook.messaging.business.montageads.models.MontageAdsMediaInfo;
import com.facebook.messaging.business.montageads.models.MontageAdsVideo;
import com.facebook.messaging.business.montageads.models.SingleMontageAd;
import com.facebook.messaging.montage.model.MontageBucket;
import com.facebook.messaging.montage.viewer.MontageViewerFragment;
import com.facebook.messaging.nativepagereply.orders.threadsettings.model.BusinessInboxPlacedOrder;
import com.facebook.messaging.users.displayname.ChangeDisplayNameSettingsFragment;
import com.facebook.orca.R$color.C01872;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.user.model.Name;
import com.facebook.zero.zerobalance.ZeroBalanceResultForPreFetchRecommendationsController;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class ED5 extends C45I {

    /* renamed from: $t */
    public final int f1615$t;
    public final Object A00;

    public ED5(Object obj, int i) {
        this.f1615$t = i;
        this.A00 = obj;
    }

    public static final int A00(String str, int i) {
        if (str != null && str.length() != 0) {
            if (!C24750yX.A0W("#", 1, str)) {
                str = AbstractC10760Rg.A0N(str, '#');
            }
            try {
                int color = Color.parseColor(str);
                return Color.argb(Color.blue(color), Color.alpha(color), Color.red(color), Color.green(color));
            } catch (IllegalArgumentException unused) {
            }
        }
        return i;
    }

    public static void A01(C30291EGv c30291EGv, Object obj, AbstractMap abstractMap, int i, int i2) {
        SingleMontageAd singleMontageAd = (SingleMontageAd) obj;
        C2N6.A06(singleMontageAd);
        String str = singleMontageAd.A07;
        String str2 = singleMontageAd.A08;
        String str3 = singleMontageAd.A09;
        boolean z = singleMontageAd.A0E;
        Uri uri = singleMontageAd.A01;
        String str4 = singleMontageAd.A0A;
        boolean z2 = singleMontageAd.A0F;
        boolean z3 = singleMontageAd.A0G;
        ImmutableList immutableList = singleMontageAd.A04;
        String str5 = singleMontageAd.A0B;
        Uri uri2 = singleMontageAd.A02;
        ImmutableList immutableList2 = singleMontageAd.A05;
        String str6 = singleMontageAd.A0C;
        SingleMontageAd singleMontageAd2 = new SingleMontageAd(uri, uri2, singleMontageAd.A03, immutableList, immutableList2, singleMontageAd.A06, str, str2, str3, str4, str5, str6, singleMontageAd.A0D, i - i2, z, z2, z3);
        abstractMap.put(singleMontageAd2.A0A, Integer.valueOf(i));
        c30291EGv.A0B(new C30294EGz(singleMontageAd2), i);
    }

    /* JADX WARN: Removed duplicated region for block: B:1092:0x04a8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1094:0x0487 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1138:0x03a6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:704:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:708:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:712:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:716:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:720:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:724:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:728:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:732:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:736:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:773:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:775:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:776:0x0412  */
    /* JADX WARN: Removed duplicated region for block: B:785:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:789:0x0463  */
    /* JADX WARN: Removed duplicated region for block: B:838:0x0550  */
    @Override // p000X.C45I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        ExecutorService executorServiceA18;
        Runnable runnableC30442ENh;
        InterfaceC36277HMd interfaceC36277HMd;
        HT4 ht4A0J;
        Function1 function1;
        Object objA0n;
        Object obj2;
        HT4 ht4A0J2;
        ImmutableList immutableList;
        ImmutableList immutableList2;
        C30294EGz c30294EGzA07;
        ImmutableList immutableList3;
        int i;
        C30294EGz c30294EGzA072;
        ImmutableList immutableList4;
        int i2;
        ImmutableList immutableList5;
        MontageAdsVideo montageAdsVideo;
        String strA0m;
        String strA0n;
        String strA0t;
        String strA0t2;
        String strA0t3;
        String strA0t4;
        ImmutableList immutableListA0d;
        C4GG c4ggA0l;
        ImmutableList immutableListA01;
        C4GG c4ggA0e;
        ImmutableList immutableListBuild;
        String strA0p;
        String strA0n2;
        StringBuilder sbA0k;
        String str;
        MontageAdsImage montageAdsImage;
        MontageAdsVideo montageAdsVideo2;
        CallToAction callToActionA00;
        HT4 ht4A0J3;
        int iA00;
        int iA002;
        String strA0m2;
        String str2;
        HT4 ht4;
        HT4 ht4A0J4;
        HT4 ht4A0J5;
        switch (this.f1615$t) {
            case 0:
                boolean zA1U = AnonymousClass001.A1U(obj);
                ED0 ed0 = (ED0) this.A00;
                ((AbstractC30205ECy) ed0).A01 = zA1U;
                C0M4 c0m4 = ed0.A01.A00;
                ((AbstractC30205ECy) ed0).A00 = C18P.A0F(c0m4);
                long jA0F = C18P.A0F(c0m4);
                executorServiceA18 = ECH.A18(ed0.A02);
                runnableC30442ENh = new RunnableC30442ENh(ed0, zA1U ? 1 : 0, jA0F);
                executorServiceA18.submit(runnableC30442ENh);
                return;
            case 1:
                ((C56Z) C273418w.A0D(((C32730FaF) this.A00).A03)).A02();
                return;
            case 2:
                HT4 ht42 = (HT4) obj;
                if (ht42 == null || (interfaceC36277HMd = (InterfaceC36277HMd) this.A00) == null || (ht4A0J = C18N.A0J(ht42, C30813EcQ.class, -893155968, -1275366948)) == null) {
                    return;
                }
                interfaceC36277HMd.C5Q(ht4A0J.A0t(1093664268), ht4A0J.getBooleanValue(781589047), ht4A0J.getBooleanValue(-1086834574), ht4A0J.getBooleanValue(1870924728), ht4A0J.getBooleanValue(-1032378393), ht4A0J.getBooleanValue(-669133711));
                return;
            case 3:
                TreeJNI treeJNI = (TreeJNI) obj;
                if (treeJNI != null) {
                    function1 = (Function1) this.A00;
                    objA0n = AbstractC22355AkG.A0n(treeJNI, 1140594442);
                    function1.invoke(objA0n);
                    return;
                }
                return;
            case 4:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                if (abstractC1519679d == null || (obj2 = abstractC1519679d.A03) == null) {
                    ((G9I) this.A00).A00(ECF.A1I("Fetch success but result is null"));
                    return;
                }
                G9I g9i = (G9I) this.A00;
                HT4 ht43 = (HT4) obj2;
                C24750yX.A0G(ht43, 0);
                C32732FaH c32732FaH = g9i.A00;
                C33716FuQ c33716FuQ = (C33716FuQ) C273418w.A0D(c32732FaH.A01);
                C24750yX.A0G(c32732FaH.A00, 0);
                HT4 ht4A0F = AbstractC165607oQ.A0F(ht43, C58462jc.class, 976033733);
                if (ht4A0F == null || (ht4A0J2 = C18N.A0J(ht4A0F, C58462jc.class, -1951705030, 1274213878)) == null) {
                    return;
                }
                int intValue = ht4A0J2.getIntValue(-1134403897);
                if (intValue <= 0) {
                    intValue = 3;
                }
                int intValue2 = ht4A0J2.getIntValue(-753081718);
                int i3 = intValue2 > 0 ? intValue2 : 3;
                ImmutableList.Builder builder = ImmutableList.builder();
                ImmutableList.Builder builder2 = ImmutableList.builder();
                ImmutableList.Builder builder3 = ImmutableList.builder();
                C4GG c4ggA0e2 = C18N.A0e(ht4A0J2.A0b(-1958906151, C58462jc.class));
                while (c4ggA0e2.hasNext()) {
                    C58462jc c58462jc = (C58462jc) AbstractC93734aB.A0V(c4ggA0e2).A0T(C58462jc.class, -1758117064);
                    if (c58462jc != null) {
                        C24750yX.A0F(builder2);
                        C24750yX.A0F(builder3);
                        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                        String strA0t5 = c58462jc.A0t(92655287);
                        String strA0t6 = c58462jc.A0t(-2005255391);
                        HT4 ht4A0J6 = C18N.A0J(c58462jc, C58462jc.class, -1152373461, 1484465849);
                        if (ht4A0J6 != null) {
                            strA0m = ht4A0J6.A0m();
                            HT4 ht4A0O = ECF.A0O(ht4A0J6, C58462jc.class, 758802542);
                            strA0n = ht4A0O != null ? ht4A0O.A0n() : null;
                            strA0t = c58462jc.A0t(-1359893700);
                            strA0t2 = c58462jc.A0t(910033828);
                            strA0t3 = c58462jc.A0t(-1381017590);
                            strA0t4 = c58462jc.A0t(1058756799);
                            immutableListA0d = c58462jc.A0d(GraphQLStringDefUtil.A00(), "GraphQLMessengerAdProductType", -1242153459);
                            if (strA0t5 != null || strA0t5.length() == 0) {
                                builderA0x.add((Object) "adId");
                                builder2.add((Object) "");
                            } else {
                                builder2.add((Object) strA0t5);
                            }
                            if (strA0t6 != null || strA0t6.length() == 0) {
                                builderA0x.add((Object) "clientToken");
                            }
                            if (strA0m != null || strA0m.length() == 0) {
                                builderA0x.add((Object) "pageId");
                            }
                            if (strA0n != null || strA0n.length() == 0) {
                                builderA0x.add((Object) "pageProfilePicture");
                            }
                            if (strA0t != null || strA0t.length() == 0) {
                                builderA0x.add((Object) "adTitle");
                            }
                            if (strA0t2 != null || strA0t2.length() == 0) {
                                builderA0x.add((Object) AbstractC93724aA.A00(929));
                            }
                            if (strA0t3 != null || strA0t3.length() == 0) {
                                builderA0x.add((Object) "adHelpUri");
                            }
                            if (strA0t4 != null || strA0t4.length() == 0) {
                                builderA0x.add((Object) "adReportingUri");
                            }
                            if (immutableListA0d != null || immutableListA0d.isEmpty()) {
                                builderA0x.add((Object) "adProductTypes");
                            }
                            ImmutableList.Builder builder4 = ImmutableList.builder();
                            c4ggA0l = ECI.A0l(c58462jc, C58462jc.class, 189528236, -33555908);
                            while (c4ggA0l.hasNext()) {
                                HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0l);
                                if (ht4A0V != null) {
                                    String strA0t7 = ht4A0V.A0t(2116204999);
                                    AdCallToAction adCallToAction = null;
                                    if (strA0t7 == null || strA0t7.length() == 0) {
                                        strA0n2 = "itemId";
                                        builderA0x.add((Object) strA0n2);
                                    } else {
                                        HT4 ht4A0Q = ECF.A0Q(ht4A0V, C58462jc.class, -1559828390);
                                        if (ht4A0Q == null) {
                                            HT4 ht4A0J7 = C18N.A0J(ht4A0V, C58462jc.class, 112202875, 1321813799);
                                            if (ht4A0J7 == null) {
                                                sbA0k = AnonymousClass001.A0k();
                                                str = "adMedia-";
                                            } else {
                                                String strA0t8 = ht4A0J7.A0t(752641086);
                                                if (strA0t8 == null || strA0t8.length() == 0 || (strA0m2 = ht4A0J7.A0m()) == null || strA0m2.length() == 0) {
                                                    sbA0k = AnonymousClass001.A0k();
                                                    str = "adVideoUri-";
                                                } else {
                                                    int iA04 = AbstractC165607oQ.A04(ht4A0J7);
                                                    int iA05 = AbstractC165607oQ.A05(ht4A0J7);
                                                    Uri uriA04 = null;
                                                    try {
                                                        uriA04 = C0C4.A04(strA0t8);
                                                    } catch (SecurityException | UnsupportedOperationException unused) {
                                                    }
                                                    String strA0t9 = ht4A0J7.A0t(1128191036);
                                                    int intValue3 = ht4A0J7.getIntValue(115581542);
                                                    montageAdsVideo2 = new MontageAdsVideo();
                                                    montageAdsVideo2.A04 = strA0t9;
                                                    montageAdsVideo2.A00 = intValue3;
                                                    montageAdsVideo2.A01 = iA04;
                                                    montageAdsVideo2.A05 = strA0m2;
                                                    montageAdsVideo2.A03 = uriA04;
                                                    montageAdsVideo2.A02 = iA05;
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    montageAdsImage = null;
                                                    callToActionA00 = AbstractC121895oX.A00((C121885oW) ht4A0V.A0L(-178465831, C121885oW.class, 423528630));
                                                    if (callToActionA00 == null) {
                                                        C121935oc c121935oc = new C121935oc(callToActionA00);
                                                        c121935oc.A00 = c58462jc.A0t(-2005255391);
                                                        adCallToAction = new AdCallToAction(c121935oc);
                                                    } else {
                                                        ImmutableList immutableListA0d2 = c58462jc.A0d(GraphQLStringDefUtil.A00(), "GraphQLMessengerAdProductType", -1242153459);
                                                        if (immutableListA0d2 == null) {
                                                            throw AnonymousClass001.A0P("Required value was null.");
                                                        }
                                                        if (!immutableListA0d2.contains("NO_CTA")) {
                                                            sbA0k = AnonymousClass001.A0k();
                                                            str = "adCTA-";
                                                        }
                                                    }
                                                    int i4 = -16777216;
                                                    ht4A0J3 = C18N.A0J(ht4A0V, C58462jc.class, 1289360394, 1603591358);
                                                    if (ht4A0J3 == null) {
                                                        int iA003 = A00(ht4A0J3.A0t(102907897), -16777216);
                                                        iA002 = A00(ht4A0J3.A0t(-1713266609), -16777216);
                                                        iA00 = A00(ht4A0J3.A0t(968206282), -1);
                                                        i4 = iA003;
                                                    } else {
                                                        iA00 = -1;
                                                        iA002 = -16777216;
                                                    }
                                                    String strA0i = ht4A0V.A0i();
                                                    MontageAdsMediaInfo montageAdsMediaInfo = new MontageAdsMediaInfo();
                                                    montageAdsMediaInfo.A00 = iA002;
                                                    montageAdsMediaInfo.A03 = adCallToAction;
                                                    montageAdsMediaInfo.A01 = iA00;
                                                    montageAdsMediaInfo.A04 = montageAdsImage;
                                                    montageAdsMediaInfo.A06 = strA0t7;
                                                    montageAdsMediaInfo.A07 = strA0i;
                                                    montageAdsMediaInfo.A02 = i4;
                                                    montageAdsMediaInfo.A05 = montageAdsVideo2;
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    builder4.add((Object) montageAdsMediaInfo);
                                                }
                                            }
                                            strA0n2 = C18P.A0n(str, strA0t7, sbA0k);
                                            builderA0x.add((Object) strA0n2);
                                        } else {
                                            String strA0n3 = ht4A0Q.A0n();
                                            if (strA0n3 == null || strA0n3.length() == 0) {
                                                sbA0k = AnonymousClass001.A0k();
                                                str = "adImageUri-";
                                                strA0n2 = C18P.A0n(str, strA0t7, sbA0k);
                                                builderA0x.add((Object) strA0n2);
                                            } else {
                                                int iA042 = AbstractC165607oQ.A04(ht4A0Q);
                                                int iA052 = AbstractC165607oQ.A05(ht4A0Q);
                                                Uri uriA042 = null;
                                                try {
                                                    uriA042 = C0C4.A04(strA0n3);
                                                } catch (SecurityException | UnsupportedOperationException unused2) {
                                                }
                                                montageAdsImage = new MontageAdsImage();
                                                montageAdsImage.A00 = iA042;
                                                montageAdsImage.A02 = uriA042;
                                                montageAdsImage.A01 = iA052;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                montageAdsVideo2 = null;
                                                callToActionA00 = AbstractC121895oX.A00((C121885oW) ht4A0V.A0L(-178465831, C121885oW.class, 423528630));
                                                if (callToActionA00 == null) {
                                                }
                                                int i42 = -16777216;
                                                ht4A0J3 = C18N.A0J(ht4A0V, C58462jc.class, 1289360394, 1603591358);
                                                if (ht4A0J3 == null) {
                                                }
                                                String strA0i2 = ht4A0V.A0i();
                                                MontageAdsMediaInfo montageAdsMediaInfo2 = new MontageAdsMediaInfo();
                                                montageAdsMediaInfo2.A00 = iA002;
                                                montageAdsMediaInfo2.A03 = adCallToAction;
                                                montageAdsMediaInfo2.A01 = iA00;
                                                montageAdsMediaInfo2.A04 = montageAdsImage;
                                                montageAdsMediaInfo2.A06 = strA0t7;
                                                montageAdsMediaInfo2.A07 = strA0i2;
                                                montageAdsMediaInfo2.A02 = i42;
                                                montageAdsMediaInfo2.A05 = montageAdsVideo2;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                builder4.add((Object) montageAdsMediaInfo2);
                                            }
                                        }
                                    }
                                }
                            }
                            immutableListA01 = C1C4.A01(builder4);
                            if (immutableListA01.isEmpty()) {
                                builderA0x.add((Object) "adDisplayInfos");
                            }
                            ImmutableList.Builder builder5 = ImmutableList.builder();
                            c4ggA0e = C18N.A0e(c58462jc.A1K(2146026906, 2014443466));
                            while (c4ggA0e.hasNext()) {
                                HT4 ht4A0V2 = AbstractC93734aB.A0V(c4ggA0e);
                                if (ht4A0V2 != null && (strA0p = ht4A0V2.A0p()) != null && strA0p.length() != 0) {
                                    builder5.add((Object) strA0p);
                                }
                            }
                            ImmutableList immutableListA012 = C1C4.A01(builder5);
                            immutableListBuild = builderA0x.build();
                            if (immutableListBuild.isEmpty()) {
                                C62112rg c62112rgA0A = C18O.A0A(GQH.A00(c33716FuQ.A00), "mn_story_ads_error_ad_invalidated");
                                if (c62112rgA0A.isSampled()) {
                                    c62112rgA0A.A7u("invalidation_reasons", immutableListBuild);
                                    ECF.A1N(c62112rgA0A, strA0t6);
                                    c62112rgA0A.Beo();
                                }
                            } else if (strA0t5 != null && strA0t5.length() != 0 && strA0t6 != null && strA0t6.length() != 0 && strA0m != null && strA0m.length() != 0 && strA0n != null && strA0n.length() != 0 && strA0t != null && strA0t.length() != 0 && strA0t2 != null && strA0t2.length() != 0 && strA0t3 != null && strA0t3.length() != 0 && strA0t4 != null && strA0t4.length() != 0 && immutableListA0d != null && !immutableListA0d.isEmpty()) {
                                builder3.add((Object) strA0t5);
                                ImmutableList.m410of();
                                ImmutableList.m410of();
                                ImmutableList.m410of();
                                HT4 ht4A0J8 = C18N.A0J(c58462jc, C58462jc.class, -1152579819, 1043117198);
                                String strA0n4 = ht4A0J8 != null ? ht4A0J8.A0n() : null;
                                String strA0t10 = c58462jc.A0t(878301664);
                                Uri uriA043 = null;
                                try {
                                    uriA043 = C0C4.A04(strA0t2);
                                } catch (SecurityException | UnsupportedOperationException unused3) {
                                }
                                Uri uriA044 = null;
                                try {
                                    uriA044 = C0C4.A04(strA0t3);
                                } catch (SecurityException | UnsupportedOperationException unused4) {
                                }
                                Uri uriA045 = null;
                                try {
                                    uriA045 = C0C4.A04(strA0t4);
                                } catch (SecurityException | UnsupportedOperationException unused5) {
                                }
                                builder.add((Object) new SingleMontageAd(uriA044, uriA043, uriA045, immutableListA01, immutableListA0d, immutableListA012, strA0n4, strA0t6, strA0t10, strA0t5, strA0m, strA0n, strA0t, 0, c58462jc.getBooleanValue(-4850153), c58462jc.getBooleanValue(-1748081561), c58462jc.getBooleanValue(-376876422)));
                            }
                        } else {
                            strA0m = null;
                        }
                        strA0t = c58462jc.A0t(-1359893700);
                        strA0t2 = c58462jc.A0t(910033828);
                        strA0t3 = c58462jc.A0t(-1381017590);
                        strA0t4 = c58462jc.A0t(1058756799);
                        immutableListA0d = c58462jc.A0d(GraphQLStringDefUtil.A00(), "GraphQLMessengerAdProductType", -1242153459);
                        if (strA0t5 != null) {
                            builderA0x.add((Object) "adId");
                            builder2.add((Object) "");
                            if (strA0t6 != null) {
                                builderA0x.add((Object) "clientToken");
                                if (strA0m != null) {
                                    builderA0x.add((Object) "pageId");
                                    if (strA0n != null) {
                                        builderA0x.add((Object) "pageProfilePicture");
                                        if (strA0t != null) {
                                            builderA0x.add((Object) "adTitle");
                                            if (strA0t2 != null) {
                                                builderA0x.add((Object) AbstractC93724aA.A00(929));
                                                if (strA0t3 != null) {
                                                    builderA0x.add((Object) "adHelpUri");
                                                    if (strA0t4 != null) {
                                                        builderA0x.add((Object) "adReportingUri");
                                                        if (immutableListA0d != null) {
                                                            builderA0x.add((Object) "adProductTypes");
                                                            ImmutableList.Builder builder42 = ImmutableList.builder();
                                                            c4ggA0l = ECI.A0l(c58462jc, C58462jc.class, 189528236, -33555908);
                                                            while (c4ggA0l.hasNext()) {
                                                            }
                                                            immutableListA01 = C1C4.A01(builder42);
                                                            if (immutableListA01.isEmpty()) {
                                                            }
                                                            ImmutableList.Builder builder52 = ImmutableList.builder();
                                                            c4ggA0e = C18N.A0e(c58462jc.A1K(2146026906, 2014443466));
                                                            while (c4ggA0e.hasNext()) {
                                                            }
                                                            ImmutableList immutableListA0122 = C1C4.A01(builder52);
                                                            immutableListBuild = builderA0x.build();
                                                            if (immutableListBuild.isEmpty()) {
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                GQH gqh = c33716FuQ.A00;
                ImmutableList immutableListBuild2 = builder2.build();
                ImmutableList immutableListBuild3 = builder3.build();
                int intValue4 = ht4A0J2.getIntValue(-753081718);
                int intValue5 = ht4A0J2.getIntValue(-1134403897);
                InterfaceC12540aG interfaceC12540aGA00 = GQH.A00(gqh);
                String strA00 = C18M.A00(1794);
                C1OD c1od = C1OD.A02;
                C62112rg c62112rgA00 = C1NF.A00((C1NF) interfaceC12540aGA00, c1od, strA00);
                if (c62112rgA00.isSampled()) {
                    c62112rgA00.A69("ads_gap", Integer.valueOf(intValue5));
                    c62112rgA00.A69("ads_gap_first_ad", Integer.valueOf(intValue4));
                    c62112rgA00.A7u("fetched_ad_ids", immutableListBuild2);
                    c62112rgA00.A7u("valid_ad_ids", immutableListBuild3);
                    GQH.A01(c62112rgA00, gqh);
                }
                ImmutableList immutableListA013 = C1C4.A01(builder);
                if (immutableListA013.isEmpty()) {
                    return;
                }
                HashSet hashSetA0x = AnonymousClass001.A0x();
                Set setUnmodifiableSet = Collections.unmodifiableSet(AbstractC93764aE.A0e("singleMontageAds", hashSetA0x, hashSetA0x));
                MontageViewerFragment montageViewerFragment = g9i.A01.A00;
                if (montageViewerFragment.A0M == null || montageViewerFragment.A0I == null) {
                    return;
                }
                C34647Gcz c34647Gcz = (C34647Gcz) ECG.A0t(montageViewerFragment.A08);
                C30291EGv c30291EGv = montageViewerFragment.A0M;
                AbstractC39246IkN abstractC39246IkN = montageViewerFragment.A0O;
                int iA0I = abstractC39246IkN.A0I();
                if (c30291EGv != null) {
                    if (setUnmodifiableSet.contains("singleMontageAds")) {
                        immutableList = immutableListA013;
                    } else {
                        if (AbstractC32587FQl.A00 == null) {
                            if (AbstractC32587FQl.A00 == null) {
                                AbstractC32587FQl.A00 = ImmutableList.m410of();
                            }
                        }
                        immutableList = AbstractC32587FQl.A00;
                    }
                    HashMap map = new HashMap(immutableList.size());
                    int iA043 = c30291EGv.A04();
                    int i5 = i3 + iA0I;
                    C30294EGz c30294EGzA073 = c30291EGv.A07(iA0I);
                    if (c30294EGzA073 == null || c30294EGzA073.A03 == null) {
                        return;
                    }
                    FbUserSession fbUserSession = c34647Gcz.A00;
                    if (C18N.A1X(C1CO.A08(), 2342154604068933051L)) {
                        if (setUnmodifiableSet.contains("singleMontageAds")) {
                            immutableList5 = immutableListA013;
                        } else {
                            if (AbstractC32587FQl.A00 == null && AbstractC32587FQl.A00 == null) {
                                AbstractC32587FQl.A00 = ImmutableList.m410of();
                            }
                            immutableList5 = AbstractC32587FQl.A00;
                        }
                        C4GG c4ggA0e3 = C18N.A0e(immutableList5);
                        while (c4ggA0e3.hasNext()) {
                            SingleMontageAd singleMontageAd = (SingleMontageAd) c4ggA0e3.next();
                            if (singleMontageAd != null && (montageAdsVideo = ECH.A0H(singleMontageAd, 0).A05) != null) {
                                ((C123085qr) C273418w.A0D(c34647Gcz.A01)).A0A(montageAdsVideo.A03, fbUserSession, EnumC139346fk.A0K, montageAdsVideo.A05, montageAdsVideo.A04);
                            }
                        }
                    }
                    C30294EGz c30294EGzA074 = c30291EGv.A07(iA0I);
                    C24750yX.A0F(c30294EGzA074);
                    MontageBucket montageBucket = c30294EGzA074.A03;
                    C24750yX.A0F(montageBucket);
                    if (montageBucket.A03()) {
                        i5++;
                    }
                    int iMax = Math.max(i5, abstractC39246IkN.A0I() + 1);
                    if (iMax <= c30291EGv.A04() && ((c30294EGzA072 = c30291EGv.A07(iMax - 1)) == null || ((i2 = c30294EGzA072.A00) != 4 && i2 != 10))) {
                        if (C18N.A1X(c34647Gcz.A03.A00, 36322959329742382L)) {
                            iMax = C34647Gcz.A00(c30291EGv, iMax);
                        }
                        if (setUnmodifiableSet.contains("singleMontageAds")) {
                            immutableList4 = immutableListA013;
                        } else {
                            if (AbstractC32587FQl.A00 == null && AbstractC32587FQl.A00 == null) {
                                AbstractC32587FQl.A00 = ImmutableList.m410of();
                            }
                            immutableList4 = AbstractC32587FQl.A00;
                        }
                        A01(c30291EGv, immutableList4.get(0), map, iMax, iA0I);
                    }
                    int i6 = intValue + 1;
                    int iA004 = iMax + i6;
                    int i7 = 1;
                    while (true) {
                        if (setUnmodifiableSet.contains("singleMontageAds")) {
                            immutableList2 = immutableListA013;
                        } else {
                            if (AbstractC32587FQl.A00 == null && AbstractC32587FQl.A00 == null) {
                                AbstractC32587FQl.A00 = ImmutableList.m410of();
                            }
                            immutableList2 = AbstractC32587FQl.A00;
                        }
                        if (i7 < immutableList2.size() && iA004 <= c30291EGv.A04() && ((c30294EGzA07 = c30291EGv.A07(iA004 - 1)) == null || ((i = c30294EGzA07.A00) != 4 && i != 10))) {
                            if (C18N.A1X(c34647Gcz.A03.A00, 36322959329742382L)) {
                                iA004 = C34647Gcz.A00(c30291EGv, iA004);
                            }
                            if (setUnmodifiableSet.contains("singleMontageAds")) {
                                immutableList3 = immutableListA013;
                            } else {
                                if (AbstractC32587FQl.A00 == null) {
                                    if (AbstractC32587FQl.A00 == null) {
                                        AbstractC32587FQl.A00 = ImmutableList.m410of();
                                    }
                                }
                                immutableList3 = AbstractC32587FQl.A00;
                            }
                            A01(c30291EGv, immutableList3.get(i7), map, iA004, iA0I);
                            i7++;
                            iA004 += i6;
                        }
                    }
                    GQH gqh2 = (GQH) C273418w.A0D(c34647Gcz.A02);
                    int iA0I2 = abstractC39246IkN.A0I();
                    C62112rg c62112rgA0K = AbstractC93734aB.A0K(c1od, GQH.A00(gqh2), C18M.A00(1800));
                    if (c62112rgA0K.isSampled()) {
                        c62112rgA0K.A6Z("ad_positions", map);
                        c62112rgA0K.A69(AbstractC93724aA.A00(1087), Integer.valueOf(iA0I2));
                        c62112rgA0K.A69("num_total_story_buckets", Integer.valueOf(iA043));
                        c62112rgA0K.A69("start_index", Integer.valueOf(iA0I));
                        GQH.A01(c62112rgA0K, gqh2);
                    }
                    if (map.size() > 0) {
                        montageViewerFragment.A0M.A08();
                        montageViewerFragment.A0I.A06();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                List<GBb> list = (List) obj;
                C34649Gd1 c34649Gd1 = (C34649Gd1) this.A00;
                CallerContext callerContext = C34649Gd1.A04;
                C34310GHo c34310GHo = (C34310GHo) c34649Gd1.A00.get();
                C24750yX.A0G(list, 0);
                for (GBb gBb : list) {
                    if (gBb != null) {
                        C34310GHo.A00(gBb, c34310GHo, null, null, null, null, gBb.A0E, null);
                    }
                }
                int i8 = 0;
                int i9 = 0;
                int i10 = 0;
                int i11 = 0;
                int i12 = 0;
                int i13 = 0;
                int i14 = 0;
                int i15 = 0;
                int i16 = 0;
                int i17 = 0;
                int i18 = 0;
                int i19 = 0;
                int i20 = -1;
                int i21 = -1;
                int i22 = -1;
                for (GBb gBb2 : list) {
                    if (gBb2 == null) {
                        i19++;
                    } else {
                        if (i20 == -1 && (i20 = gBb2.A00) == -1) {
                            i20 = 0;
                        }
                        if (i21 == -1 && (i21 = gBb2.A02) == -1) {
                            i21 = 0;
                        }
                        if (i22 == -1 && (i22 = gBb2.A01) == -1) {
                            i22 = 0;
                        }
                        int i23 = gBb2.A04;
                        if (i23 == -1) {
                            i23 = 0;
                        }
                        i8 += i23;
                        int i24 = gBb2.A06;
                        if (i24 == -1) {
                            i24 = 0;
                        }
                        i9 += i24;
                        int i25 = gBb2.A08;
                        if (i25 == -1) {
                            i25 = 0;
                        }
                        i10 += i25;
                        int i26 = gBb2.A07;
                        if (i26 == -1) {
                            i26 = 0;
                        }
                        i11 += i26;
                        int i27 = gBb2.A05;
                        if (i27 == -1) {
                            i27 = 0;
                        }
                        i12 += i27;
                        int i28 = gBb2.A0A;
                        if (i28 == -1) {
                            i28 = 0;
                        }
                        i13 += i28;
                        int i29 = gBb2.A09;
                        if (i29 == -1) {
                            i29 = 0;
                        }
                        i14 += i29;
                        int i30 = gBb2.A03;
                        if (i30 == -1) {
                            i30 = 0;
                        }
                        i15 += i30;
                        if (gBb2.A0C != null) {
                            i16++;
                        }
                        if (gBb2.A0B != null) {
                            i17++;
                        }
                        if (gBb2.A0D != null) {
                            i18++;
                        }
                    }
                }
                C34310GHo.A00(new GBb(null, null, null, "all", i20, i22, i21, i15, i8, i12, i9, i11, i10, i14, i13), c34310GHo, Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(i19), "all", null);
                return;
            case 6:
                boolean zA1U2 = AnonymousClass001.A1U(obj);
                C36264HLp c36264HLp = (C36264HLp) this.A00;
                ((AbstractC30205ECy) c36264HLp).A01 = zA1U2;
                ((AbstractC30205ECy) c36264HLp).A00 = C273418w.A00(c36264HLp.A01);
                long jA00 = C273418w.A00(c36264HLp.A01);
                executorServiceA18 = ECH.A18(c36264HLp.A02);
                runnableC30442ENh = new RunnableC36064HDg(c36264HLp, zA1U2 ? 1 : 0, jA00);
                executorServiceA18.submit(runnableC30442ENh);
                return;
            case 7:
                C22571Anq c22571Anq = (C22571Anq) obj;
                C24750yX.A0G(c22571Anq, 0);
                C33979FzH c33979FzH = (C33979FzH) this.A00;
                Map map2 = (Map) c22571Anq.A00;
                C24750yX.A0G(map2, 0);
                GBc gBc = c33979FzH.A00;
                gBc.A0E = AnonymousClass001.A0w();
                Iterator itA12 = AnonymousClass001.A12(map2);
                while (itA12.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                    Object key = entryA13.getKey();
                    Iterator itA10 = AbstractC22353AkE.A10(entryA13.getValue());
                    while (itA10.hasNext()) {
                        Object next = itA10.next();
                        if (gBc.A0C.containsKey(next)) {
                            str2 = "IG_FOLLOWEES";
                        } else if (gBc.A0D.containsKey(next)) {
                            str2 = "IG_FOLLOWERS";
                        }
                        HashMap map3 = gBc.A0E;
                        if (map3 != null) {
                            Object obj3 = map3.get(key);
                            Object obj4 = obj3;
                            if (obj3 == null) {
                                HashMap mapA0w = AnonymousClass001.A0w();
                                map3.put(key, mapA0w);
                                obj4 = mapA0w;
                            }
                            AbstractMap abstractMap = (AbstractMap) obj4;
                            if (abstractMap != null) {
                                abstractMap.put(str2, AbstractC93754aD.A0t(String.valueOf((str2.equals("IG_FOLLOWEES") ? gBc.A0C : gBc.A0D).get(next))));
                            }
                        }
                    }
                }
                return;
            case 8:
                List list2 = (List) obj;
                C33775FvW c33775FvW = ((C32901FeO) this.A00).A02;
                if (c33775FvW == null || list2 == null) {
                    return;
                }
                EWI ewi = c33775FvW.A00;
                ewi.A0H = list2;
                if (!list2.isEmpty() || ewi.A0J) {
                    EWI.A06(ewi);
                    return;
                }
                return;
            case 9:
                Collection collection = (Collection) obj;
                GLL.A01((GLL) this.A00, collection != null ? AnonymousClass001.A0v(collection) : null);
                return;
            case 10:
                AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj;
                if (abstractC1519679d2 == null || (ht4 = (HT4) abstractC1519679d2.A03) == null || (ht4A0J4 = C18N.A0J(ht4, C31236EjI.class, 609399012, -1041753355)) == null || (ht4A0J5 = C18N.A0J(ht4A0J4, C31235EjH.class, -1008770331, 185478833)) == null) {
                    return;
                }
                ImmutableList immutableListA0q = AbstractC22354AkF.A0q(ht4A0J5, C31234EjG.class, 1429460935);
                ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
                Iterator<E> it = immutableListA0q.iterator();
                while (it.hasNext()) {
                    HT4 ht4A0N = AbstractC22353AkE.A0N(AbstractC93734aB.A0V(it), C31233EjF.class, -1600335948);
                    if (ht4A0N == null) {
                        return;
                    }
                    HT4 ht4A0J9 = C18N.A0J(ht4A0N, C31232EjE.class, -708769478, -1568400098);
                    String strA0t11 = ht4A0J9 != null ? ht4A0J9.A0t(1814466875) : null;
                    String strA0t12 = ht4A0N.A0t(1234304940);
                    String strA0t13 = ht4A0N.A0t(-891202214);
                    if (strA0t11 != null && strA0t12 != null && strA0t13 != null) {
                        builderA0x2.add((Object) new BusinessInboxPlacedOrder(ECF.A07(ht4A0N, 2129561852), strA0t11, strA0t12, strA0t13));
                    }
                }
                function1 = (Function1) this.A00;
                objA0n = C1C4.A01(builderA0x2);
                function1.invoke(objA0n);
                return;
            case 11:
                Name name = (Name) obj;
                ChangeDisplayNameSettingsFragment changeDisplayNameSettingsFragment = (ChangeDisplayNameSettingsFragment) this.A00;
                if (name != null) {
                    GPW gpw = changeDisplayNameSettingsFragment.A07;
                    if (gpw == null) {
                        C24750yX.A0O("editProfileLogger");
                        throw C0RU.createAndThrow();
                    }
                    GPW.A01(gpw, "edit_name_preview_completed");
                    C23061AwO c23061AwOA0V = AbstractC22355AkG.A0V(changeDisplayNameSettingsFragment, AbstractC22358AkJ.A0l());
                    c23061AwOA0V.A0P(AbstractC22356AkH.A0q(changeDisplayNameSettingsFragment, name.displayName, 2132021927));
                    c23061AwOA0V.A05(2132021926);
                    c23061AwOA0V.A0D(new GUR(name, changeDisplayNameSettingsFragment, 21), 2132021925);
                    c23061AwOA0V.A07(null);
                    c23061AwOA0V.A03();
                    return;
                }
                return;
            case 12:
                ((C34699Gdr) this.A00).A01.CHR(null, obj);
                return;
            default:
                Object objBAr = ((InterfaceC50532OXf) obj).BAr();
                if (objBAr != null) {
                    TreeJNI treeJNI2 = (TreeJNI) objBAr;
                    if (treeJNI2.hasFieldValue(115180)) {
                        ZeroBalanceResultForPreFetchRecommendationsController.A00(((H71) this.A00).A01, Math.max(treeJNI2.getIntValue(115180), ARDRemoteModelVersionFetcher.REQUEST_CACHE_TTL_SECONDS));
                        return;
                    }
                }
                ZeroBalanceResultForPreFetchRecommendationsController.A00(((H71) this.A00).A01, ARDRemoteModelVersionFetcher.REQUEST_CACHE_TTL_SECONDS);
                return;
        }
    }

    @Override // p000X.C45I
    public void A03(Throwable th) throws Resources.NotFoundException {
        C273418w c273418w;
        EWI ewi;
        View view;
        switch (this.f1615$t) {
            case 0:
                C24750yX.A0G(th, 0);
                c273418w = ((ED0) this.A00).A04;
                break;
            case 1:
                C24750yX.A0G(th, 0);
                C18960nH.A0H("sa_last_seen_timestamp_mutation", "Error in updating last seen time for SA: %s", th);
                return;
            case 2:
            case 3:
            case 10:
            default:
                return;
            case 4:
                C24750yX.A0G(th, 0);
                ((G9I) this.A00).A00(th);
                return;
            case 5:
                C34649Gd1 c34649Gd1 = (C34649Gd1) this.A00;
                CallerContext callerContext = C34649Gd1.A04;
                C1BN.A0G(AbstractC272018e.A09(c34649Gd1.A02, 65552));
                C34310GHo c34310GHo = (C34310GHo) c34649Gd1.A00.get();
                C24750yX.A0G(th, 1);
                C34310GHo.A00(null, c34310GHo, null, null, null, null, "all", th);
                return;
            case 6:
                C24750yX.A0G(th, 0);
                c273418w = ((C36264HLp) this.A00).A04;
                break;
            case 7:
                GBc.A00(((C33979FzH) this.A00).A00, "Compare OBID GraphQL failed");
                return;
            case 8:
                C33775FvW c33775FvW = ((C32901FeO) this.A00).A02;
                if (c33775FvW == null || (view = (ewi = c33775FvW.A00).mView) == null) {
                    return;
                }
                String string = AbstractC93744aC.A05(ewi).getString(2132023212);
                Context context = ewi.getContext();
                Preconditions.checkNotNull(context);
                EWI.A04(view, ewi, string, context.getColor(C01872._name_removed__res_0x7f18025b));
                return;
            case 9:
                C24750yX.A0G(th, 0);
                C18960nH.A0Q("MontageAudiencePickerController", th, "Failed to fetch audience from GraphQL");
                ((GLL) this.A00).A03();
                return;
            case 11:
                C24750yX.A0G(th, 0);
                ChangeDisplayNameSettingsFragment changeDisplayNameSettingsFragment = (ChangeDisplayNameSettingsFragment) this.A00;
                GPW gpw = changeDisplayNameSettingsFragment.A07;
                if (gpw == null) {
                    C24750yX.A0O("editProfileLogger");
                    throw C0RU.createAndThrow();
                }
                if (changeDisplayNameSettingsFragment.A02 == null) {
                    throw AnonymousClass001.A0O();
                }
                C2R7 c2r7A0H = ECF.A0H("edit_name_preview_failed");
                GraphQLError graphQLErrorFromException = GraphServicesExceptionMigrationAdapter.getGraphQLErrorFromException(th);
                if (graphQLErrorFromException != null) {
                    c2r7A0H.A0C(TraceFieldType.ErrorCode, graphQLErrorFromException.code);
                } else {
                    c2r7A0H.A0E(TraceFieldType.ErrorCode, th.getMessage());
                }
                GPW.A00(c2r7A0H, gpw);
                ChangeDisplayNameSettingsFragment.A02(changeDisplayNameSettingsFragment, th);
                return;
            case 12:
                ((C34699Gdr) this.A00).A01.CCM(null, th);
                return;
            case 13:
                ZeroBalanceResultForPreFetchRecommendationsController.A00(((H71) this.A00).A01, ARDRemoteModelVersionFetcher.REQUEST_CACHE_TTL_SECONDS);
                return;
        }
        ((AbstractC90454Kb) C273418w.A0D(c273418w)).A05("", "", th.getMessage());
    }

    @Override // p000X.C45I
    public void A04(CancellationException cancellationException) {
        if (13 - this.f1615$t == 0) {
            ZeroBalanceResultForPreFetchRecommendationsController.A00(((H71) this.A00).A01, ARDRemoteModelVersionFetcher.REQUEST_CACHE_TTL_SECONDS);
        }
    }
}
