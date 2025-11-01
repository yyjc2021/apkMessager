package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.guidedaction.GuidedActionItem;
import com.facebook.messaging.marketplace.banner.plugins.marketplacethreadbanner.MarketplaceThreadBanner;
import com.facebook.messaging.model.threads.MarketplaceThreadData;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.composer.art.circularpicker.CircularArtPickerView;
import com.facebook.messaging.montage.model.art.ArtPickerCategory;
import com.facebook.messaging.montage.model.art.ArtPickerSection;
import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.CompositionInfo;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.messaging.montage.model.art.PlaceholderItem;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.rapidreporting.model.DialogStateData;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes8.dex */
public final class KJP implements C4LW {

    /* renamed from: $t */
    public final int f2445$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public KJP(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f2445$t = i;
        this.A00 = obj2;
        this.A01 = obj;
        this.A02 = obj3;
        this.A03 = obj4;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        String str;
        String str2;
        C41865Jql c41865Jql;
        EffectItem effectItem;
        CompositionInfo compositionInfo;
        Object obj;
        switch (this.f2445$t) {
            case 0:
                str = "MarketplaceBannerObserver";
                str2 = "msg onFailure: ";
                C18960nH.A0I(str, str2, th);
                break;
            case 1:
                str = "MarketplaceBannerObserver";
                str2 = "item onFailure: ";
                C18960nH.A0I(str, str2, th);
                break;
            case 2:
                c41865Jql = (C41865Jql) this.A03;
                effectItem = (EffectItem) ((BaseItem) this.A02);
                compositionInfo = (CompositionInfo) this.A01;
                obj = this.A00;
                C41865Jql.A01((C39197Iiv) obj, c41865Jql, compositionInfo, effectItem);
                break;
            case 3:
                c41865Jql = (C41865Jql) this.A03;
                effectItem = (EffectItem) this.A02;
                compositionInfo = (CompositionInfo) this.A01;
                obj = (View) this.A00;
                C41865Jql.A01((C39197Iiv) obj, c41865Jql, compositionInfo, effectItem);
                break;
            case 4:
                CircularArtPickerView.A04((CircularArtPickerView) this.A02);
                break;
            case 5:
                ((C41800Jnn) this.A03).A07(C0RG.A00);
                break;
            default:
                C24750yX.A0G(th, 0);
                C273418w.A06(((HVS) this.A03).A00).softReport(HVS.A05, "Failed to write the client autoplay setting to the server.", th);
                break;
        }
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        MarketplaceThreadBanner marketplaceThreadBanner;
        C0M4 c0m4;
        FbUserSession fbUserSession;
        LC1 lc1;
        ThreadSummary threadSummary;
        MarketplaceThreadData marketplaceThreadData;
        InterfaceC164787ml interfaceC164787ml;
        InterfaceC164787ml interfaceC164787ml2;
        C41865Jql c41865Jql;
        EffectItem effectItem;
        CompositionInfo compositionInfo;
        Object obj2;
        Map map;
        Object obj3;
        HT4 ht4A0J;
        C58462jc c58462jcA0K;
        ImmutableList immutableListA0Z;
        HT4 ht4A0J2;
        HT4 ht4A0J3;
        switch (this.f2445$t) {
            case 0:
                InterfaceC50532OXf interfaceC50532OXf = (InterfaceC50532OXf) obj;
                if (interfaceC50532OXf != null) {
                    marketplaceThreadBanner = (MarketplaceThreadBanner) this.A00;
                    marketplaceThreadBanner.A00 = (C58462jc) interfaceC50532OXf.BAr();
                    c0m4 = marketplaceThreadBanner.A04;
                    MWF mwf = (MWF) c0m4.get();
                    fbUserSession = marketplaceThreadBanner.A02;
                    C58462jc c58462jc = marketplaceThreadBanner.A00;
                    ((C6WK) mwf.A0B.get()).A02(c58462jc);
                    C0M4 c0m42 = mwf.A0G;
                    ((AbstractC1518678r) c0m42.get()).D1K(c58462jc);
                    C0M4 c0m43 = mwf.A0U;
                    ((AbstractC1518678r) c0m43.get()).D1K(c58462jc);
                    C58462jc c58462jcA0K2 = C18N.A0K(c58462jc, 869797367, -538753547);
                    if (c58462jcA0K2 != null) {
                        String strA0m = c58462jcA0K2.A0m();
                        ((C7LA) c0m42.get()).A04 = strA0m;
                        ((C7LA) mwf.A0H.get()).A04 = strA0m;
                        ((C7LA) c0m43.get()).A04 = strA0m;
                        ((C135266Vw) mwf.A0P.get()).A02 = strA0m;
                        ((C6W1) mwf.A0O.get()).A02 = strA0m;
                    }
                    Context context = (Context) this.A01;
                    C60P c60p = (C60P) this.A02;
                    lc1 = (LC1) this.A03;
                    threadSummary = c60p.A02;
                    if (threadSummary != null || (marketplaceThreadData = threadSummary.A0l) == null || marketplaceThreadData.A05 == null) {
                        lc1.A00();
                        return;
                    }
                    C58462jc c58462jc2 = marketplaceThreadBanner.A00;
                    C0CX c0cx = C0CW.A01;
                    String str = (String) AbstractC42030JuA.A00(AbstractC42030JuA.A00(AbstractC42030JuA.A00(c0cx.A00(c58462jc2), 2), 3), 4).A00;
                    String str2 = (String) AbstractC42030JuA.A00(AbstractC42030JuA.A00(AbstractC42030JuA.A00(c0cx.A00(marketplaceThreadBanner.A00), 6), 7), 8).A00;
                    String str3 = ((EnumC39971Ixs) AbstractC42030JuA.A00(AbstractC42030JuA.A00(AbstractC42030JuA.A00(AbstractC42030JuA.A00(c0cx.A00(marketplaceThreadBanner.A00), 0), 5), 9), 10).A00) == EnumC39971Ixs.BSG ? "ls://circleicon?icon=friends_generic&iconColor=staticwhite&circleColor=blue" : "ls://circleicon?icon=marketplace&iconColor=staticwhite&circleColor=blue";
                    MWF mwf2 = (MWF) c0m4.get();
                    ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) ((C6WK) mwf2.A0B.get()).A05);
                    ImmutableList.Builder builder = ImmutableList.builder();
                    Iterator<E> it = immutableListCopyOf.iterator();
                    while (it.hasNext()) {
                        InterfaceC164787ml interfaceC164787ml3 = (InterfaceC164787ml) it.next();
                        builder.add((Object) AbstractC47232Mef.A00(new ViewOnClickListenerC42241Jzy(4, context, fbUserSession, interfaceC164787ml3, mwf2), interfaceC164787ml3.BK2(context)));
                    }
                    ImmutableList immutableListBuild = builder.build();
                    if (str == null) {
                        str = "";
                    }
                    if (str2 == null) {
                        str2 = "";
                    }
                    K08 k08 = new K08(9, context, fbUserSession, marketplaceThreadBanner);
                    MWF mwf3 = (MWF) c0m4.get();
                    ImmutableList immutableListCopyOf2 = ImmutableList.copyOf((Collection) ((C6WK) mwf3.A0B.get()).A04);
                    C27334Css c27334CssA00 = null;
                    if (immutableListCopyOf2.size() >= 1 && (interfaceC164787ml2 = (InterfaceC164787ml) C18N.A0p(immutableListCopyOf2)) != null) {
                        c27334CssA00 = AbstractC47232Mef.A00(new ViewOnClickListenerC42241Jzy(2, context, fbUserSession, interfaceC164787ml2, mwf3), interfaceC164787ml2.BK2(context));
                    }
                    MWF mwf4 = (MWF) c0m4.get();
                    ImmutableList immutableListCopyOf3 = ImmutableList.copyOf((Collection) ((C6WK) mwf4.A0B.get()).A04);
                    C27334Css c27334CssA002 = null;
                    if (immutableListCopyOf3.size() >= 2 && (interfaceC164787ml = (InterfaceC164787ml) immutableListCopyOf3.get(1)) != null) {
                        c27334CssA002 = AbstractC47232Mef.A00(new ViewOnClickListenerC42241Jzy(3, context, fbUserSession, interfaceC164787ml, mwf4), interfaceC164787ml.BK2(context));
                    }
                    lc1.A01(new C6YA(k08, null, null, null, c27334CssA00, c27334CssA002, immutableListBuild, str3, str2, str, null, null, 0, false));
                    return;
                }
                return;
            case 1:
                InterfaceC50532OXf interfaceC50532OXf2 = (InterfaceC50532OXf) obj;
                if (interfaceC50532OXf2 != null) {
                    marketplaceThreadBanner = (MarketplaceThreadBanner) this.A00;
                    c0m4 = marketplaceThreadBanner.A04;
                    MWF mwf5 = (MWF) c0m4.get();
                    C58462jc c58462jc3 = (C58462jc) interfaceC50532OXf2.BAr();
                    ((C6WK) mwf5.A0B.get()).A01(c58462jc3);
                    ((AbstractC1518678r) mwf5.A0U.get()).CzD(c58462jc3);
                    fbUserSession = marketplaceThreadBanner.A02;
                    Context context2 = (Context) this.A01;
                    C60P c60p2 = (C60P) this.A02;
                    lc1 = (LC1) this.A03;
                    threadSummary = c60p2.A02;
                    if (threadSummary != null) {
                        break;
                    }
                    lc1.A00();
                    return;
                }
                return;
            case 2:
                c41865Jql = (C41865Jql) this.A03;
                effectItem = (EffectItem) ((BaseItem) this.A02);
                compositionInfo = (CompositionInfo) this.A01;
                obj2 = this.A00;
                C24750yX.areEqual(obj, AnonymousClass001.A0K());
                C41865Jql.A01((C39197Iiv) obj2, c41865Jql, compositionInfo, effectItem);
                return;
            case 3:
                c41865Jql = (C41865Jql) this.A03;
                effectItem = (EffectItem) this.A02;
                compositionInfo = (CompositionInfo) this.A01;
                obj2 = (View) this.A00;
                C24750yX.areEqual(obj, AnonymousClass001.A0K());
                C41865Jql.A01((C39197Iiv) obj2, c41865Jql, compositionInfo, effectItem);
                return;
            case 4:
                ImmutableList immutableList = (ImmutableList) obj;
                JQE jqe = (JQE) this.A00;
                CircularArtPickerView circularArtPickerView = (CircularArtPickerView) this.A02;
                ArtPickerCategory artPickerCategory = (ArtPickerCategory) this.A01;
                C37523HsI c37523HsI = circularArtPickerView.A0F;
                if (c37523HsI != null && immutableList != null) {
                    ArtPickerSection artPickerSection = new ArtPickerSection();
                    Preconditions.checkNotNull(artPickerCategory);
                    artPickerSection.A00 = artPickerCategory;
                    artPickerSection.A01 = immutableList;
                    CircularArtPickerView circularArtPickerView2 = jqe.A01;
                    int iA07 = AbstractC36435HSq.A07((((HTD) circularArtPickerView2.A0c.get()).A08() - (circularArtPickerView2.A0X + circularArtPickerView2.A0W)) / (circularArtPickerView2.A0Z + circularArtPickerView2.A0V)) + 1;
                    Preconditions.checkNotNull(c37523HsI.A08);
                    c37523HsI.A0A = artPickerSection;
                    if (c37523HsI.A08.A07) {
                        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                        PlaceholderItem placeholderItem = new PlaceholderItem();
                        int i = 0;
                        while (true) {
                            int i2 = iA07 / 2;
                            if (i < i2) {
                                builderA0x.add((Object) placeholderItem);
                                i++;
                            } else {
                                builderA0x.addAll(c37523HsI.A0A.A01);
                                for (int i3 = 0; i3 < i2; i3++) {
                                    builderA0x.add((Object) placeholderItem);
                                }
                                c37523HsI.A0A.A01 = builderA0x.build();
                            }
                        }
                    }
                    C41690Jlr c41690Jlr = (C41690Jlr) c37523HsI.A04.get();
                    FbUserSession fbUserSession2 = c37523HsI.A01;
                    ImmutableList immutableList2 = artPickerSection.A01;
                    ImmutableList.Builder builder2 = ImmutableList.builder();
                    if (immutableList2 != null) {
                        C4GG it2 = immutableList2.iterator();
                        while (it2.hasNext()) {
                            Object next = it2.next();
                            if (next instanceof EffectItem) {
                                builder2.add(next);
                            }
                        }
                    }
                    ImmutableList immutableListBuild2 = builder2.build();
                    String strBGH = C868642i.A00((C868642i) C273418w.A0D(c41690Jlr.A05)).BGH(C57782iL.A0E);
                    c41690Jlr.A01 = AnonymousClass001.A0w();
                    try {
                        if (!AbstractC29281Ij.A09(strBGH)) {
                            c41690Jlr.A01 = (Map) new Gson().A07(strBGH, new C39340InN().type);
                        }
                    } catch (C79503mi e) {
                        C273418w.A06(c41690Jlr.A04).softReport("MontageEffectBadgeHelper", ECE.A00(307), e);
                    }
                    c41690Jlr.A00 = C273418w.A00(c41690Jlr.A03);
                    if (immutableListBuild2 != null && immutableListBuild2.size() >= 1 && c41690Jlr.A01 != null) {
                        HashMap mapA0w = AnonymousClass001.A0w();
                        c41690Jlr.A02 = AbstractC165607oQ.A1B();
                        C4GG c4ggA0e = C18N.A0e(immutableListBuild2);
                        while (c4ggA0e.hasNext()) {
                            Object next2 = c4ggA0e.next();
                            C24750yX.A0C(next2);
                            EffectItem effectItem2 = (EffectItem) next2;
                            if (effectItem2.A0p) {
                                Set set = c41690Jlr.A02;
                                if (set != null) {
                                    set.add(effectItem2);
                                }
                                long jA01 = effectItem2.A01();
                                Map map2 = c41690Jlr.A01;
                                if (map2 != null) {
                                    Long lValueOf = Long.valueOf(jA01);
                                    if (map2.containsKey(lValueOf)) {
                                        mapA0w.put(lValueOf, map2.get(lValueOf));
                                    }
                                }
                            }
                        }
                        Map map3 = c41690Jlr.A01;
                        if (map3 == null || mapA0w.size() != map3.size()) {
                            c41690Jlr.A01 = mapA0w;
                            C41690Jlr.A00(c41690Jlr, mapA0w);
                        }
                    }
                    Set<BaseItem> set2 = c41690Jlr.A02;
                    if (set2 != null && (map = c41690Jlr.A01) != null) {
                        boolean z = false;
                        for (BaseItem baseItem : set2) {
                            if (map.containsKey(Long.valueOf(baseItem.A01()))) {
                                AnonymousClass001.A1B(Long.valueOf(baseItem.A01()), c41690Jlr.A00, map);
                                z = true;
                            }
                        }
                        if (z) {
                            C41690Jlr.A00(c41690Jlr, map);
                        }
                    }
                    c37523HsI.A07();
                    if (!c37523HsI.A0B) {
                        c37523HsI.A0B = true;
                        ((AbstractC36549HYc) C1C7.A02(AbstractC272018e.A00(), fbUserSession2, 114903)).A03(new C42557KCd(c37523HsI, 2));
                    }
                }
                CircularArtPickerView.A04(circularArtPickerView);
                return;
            case 5:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                if (abstractC1519679d == null || (obj3 = abstractC1519679d.A03) == null || (ht4A0J = C18N.A0J((HT4) obj3, C58462jc.class, 1646153374, 520133772)) == null || (c58462jcA0K = C18N.A0K(ht4A0J, 844338350, 14789492)) == null) {
                    C41800Jnn c41800Jnn = (C41800Jnn) this.A03;
                    Integer num = C0RG.A01;
                    new J04("Server returned empty or invalid response");
                    c41800Jnn.A07(num);
                    return;
                }
                DialogStateData dialogStateData = (DialogStateData) this.A01;
                dialogStateData.A00 = c58462jcA0K;
                ImmutableList immutableListA0c = c58462jcA0K.A0c(373310922, C58462jc.class, -686348469);
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                Iterator<E> it3 = immutableListA0c.iterator();
                while (it3.hasNext()) {
                    HT4 ht4A0V = AbstractC93734aB.A0V(it3);
                    boolean booleanValue = ht4A0V.getBooleanValue(100490491);
                    if (!booleanValue) {
                        Enum enumA0h = ht4A0V.A0h(SXZ.A0N, -501377101);
                        String typeName = ht4A0V.getTypeName();
                        if (T9K.A02.contains(enumA0h) || "NegativeFeedbackRedirectAction".equals(typeName)) {
                        }
                    }
                    HT4 ht4 = (HT4) ht4A0V.A0Q(C58462jc.class, 1172697626);
                    String strA0k = ht4 != null ? ht4.A0k() : "";
                    HT4 ht4A0J4 = C18N.A0J(ht4A0V, C58462jc.class, -2060497896, -1345172701);
                    String strA0k2 = ht4A0J4 != null ? ht4A0J4.A0k() : "";
                    HT4 ht4A0J5 = C18N.A0J(ht4A0V, C58462jc.class, 1232361316, -1323033347);
                    String strA0k3 = ht4A0J5 != null ? ht4A0J5.A0k() : null;
                    HT4 ht4A0J6 = C18N.A0J(ht4A0V, C58462jc.class, -294884468, -1697601926);
                    String strA0k4 = ht4A0J6 != null ? ht4A0J6.A0k() : null;
                    String strA0t = ht4A0V.A0t(-2041518573);
                    String str4 = strA0t != null ? strA0t : "";
                    String strA0m2 = ht4A0V.A0m();
                    String strA0o = ht4A0V.A0o();
                    String typeName2 = ht4A0V.getTypeName();
                    SXZ sxz = (SXZ) ht4A0V.A0h(SXZ.A0N, -501377101);
                    boolean booleanValue2 = ht4A0V.getBooleanValue(-287239388);
                    boolean booleanValue3 = ht4A0V.getBooleanValue(-1175081037);
                    GuidedActionItem guidedActionItem = new GuidedActionItem();
                    guidedActionItem.A01 = C0RG.A00;
                    guidedActionItem.A08 = strA0m2;
                    guidedActionItem.A05 = strA0k;
                    guidedActionItem.A04 = strA0k2;
                    guidedActionItem.A03 = strA0k3;
                    guidedActionItem.A02 = strA0k4;
                    guidedActionItem.A0A = strA0o;
                    guidedActionItem.A09 = typeName2;
                    guidedActionItem.A00 = sxz;
                    guidedActionItem.A0B = booleanValue2;
                    guidedActionItem.A0C = false;
                    if (booleanValue2) {
                        guidedActionItem.A01 = C0RG.A0j;
                    }
                    guidedActionItem.A0E = booleanValue3;
                    guidedActionItem.A0D = booleanValue;
                    guidedActionItem.A06 = str4;
                    arrayListA0t.add(guidedActionItem);
                }
                dialogStateData.A09 = arrayListA0t;
                HT4 ht4A0J7 = C18N.A0J(ht4A0J, C58462jc.class, 947624312, -880149292);
                if (ht4A0J7 != null && (immutableListA0Z = ht4A0J7.A0Z(-311781630)) != null) {
                    dialogStateData.A0K.addAll(immutableListA0Z);
                }
                ((C41800Jnn) this.A03).A02();
                return;
            default:
                HT4 ht42 = (HT4) obj;
                HVS hvs = (HVS) this.A03;
                hvs.A04 = (HVR) this.A01;
                if (ht42 == null || (ht4A0J2 = C18N.A0J(ht42, C58462jc.class, 1199083787, 1828461040)) == null || (ht4A0J3 = C18N.A0J(ht4A0J2, C58462jc.class, 95065661, 1545958925)) == null) {
                    return;
                }
                FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) this.A02;
                String strA0v = ht4A0J3.A0v(GraphQLStringDefUtil.A00(), "GraphQLAutoplaySettingEffective", 573217652);
                boolean booleanValue4 = ht4A0J3.getBooleanValue(-1249853396);
                boolean zAsBoolean = HVV.A00(fbSharedPreferences).asBoolean(false);
                HVR hvrA00 = HXK.A00(strA0v);
                if (!zAsBoolean) {
                    hvs.A04 = hvrA00;
                    HVV.A02(fbSharedPreferences, (HVT) C273418w.A0D(hvs.A03), hvs.A04);
                    boolean z2 = !booleanValue4;
                    synchronized (HVV.class) {
                        C18N.A1I(fbSharedPreferences.edit(), HVU.A08, z2);
                    }
                    return;
                }
                if (hvs.A04 != hvrA00) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("Server outcome did not match the request. Sent ");
                    sbA0k.append(hvs.A04);
                    C273418w.A06(hvs.A00).DBI(HVS.A05, AnonymousClass001.A0Z(hvrA00, " received ", sbA0k));
                    return;
                }
                return;
        }
    }
}
