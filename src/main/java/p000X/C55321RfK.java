package p000X;

import android.content.Context;
import android.graphics.RectF;
import android.view.OrientationEventListener;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelStoreOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.browser.lite.tabs.viewmodel.RecentTabsDataProvider;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.textureloader.SimpleTextureLoader;
import com.facebook.cameracore.mediapipeline.dataproviders.framebrightness.interfaces.FrameBrightnessDataProviderConfig;
import com.facebook.darts.EventId;
import com.facebook.darts.SignalConfig;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.RfK */
/* loaded from: classes10.dex */
public final class C55321RfK extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f3248$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C55321RfK(Object obj, int i) {
        super(0);
        this.f3248$t = i;
        this.A00 = obj;
    }

    public static SignalConfig A00(EventId eventId, long j) {
        C47R[] c47rArr = SignalConfig.A09;
        C17700kr c17700kr = C17700kr.A00;
        C24750yX.A0G(c17700kr, 9);
        SignalConfig signalConfig = new SignalConfig();
        signalConfig.A04 = eventId;
        signalConfig.A03 = j;
        signalConfig.A07 = "count";
        signalConfig.A05 = null;
        signalConfig.A01 = 0;
        signalConfig.A02 = 0;
        signalConfig.A00 = 0;
        signalConfig.A06 = null;
        signalConfig.A08 = c17700kr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return signalConfig;
    }

    /* JADX WARN: Code restructure failed: missing block: B:284:0x0306, code lost:
    
        if (r0 == null) goto L285;
     */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0302 A[PHI: r0
      0x0302: PHI (r0v128 java.util.LinkedHashMap) = (r0v115 java.util.LinkedHashMap), (r0v125 java.util.LinkedHashMap), (r0v134 java.util.LinkedHashMap) binds: [B:282:0x0300, B:275:0x02be, B:270:0x029d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        Object objA00;
        LinkedHashMap linkedHashMapA00;
        ImmutableMap.Builder builderA15;
        List listA0t;
        QuickPerformanceLogger quickPerformanceLoggerA0C;
        String str;
        int i;
        int i2;
        switch (this.f3248$t) {
            case 0:
                C36651i7 c36651i7 = (C36651i7) C272118f.A01(65991);
                ImmutableList immutableListM411of = ImmutableList.m411of(C272118f.A01(132766));
                C24750yX.A0C(immutableListM411of);
                FbUserSession fbUserSession = ((MQ4) this.A00).A00.A00;
                C24750yX.A0G(fbUserSession, 2);
                return c36651i7.A02(fbUserSession, null, immutableListM411of, 988118045);
            case 1:
                C36651i7 c36651i72 = (C36651i7) C272118f.A01(65991);
                ImmutableList immutableListM411of2 = ImmutableList.m411of(C272118f.A01(132766));
                C24750yX.A0C(immutableListM411of2);
                FbUserSession fbUserSession2 = ((C48699NLj) this.A00).A03.A00;
                C24750yX.A0G(fbUserSession2, 2);
                return c36651i72.A02(fbUserSession2, null, immutableListM411of2, 988118045);
            case 2:
                return ((RecentTabsDataProvider) this.A00).A04.BHl();
            case 3:
                return ((RecentTabsDataProvider) this.A00).A04.AYN();
            case 4:
                return ((RecentTabsDataProvider) this.A00).A04.BHj(true);
            case 5:
                return ((RecentTabsDataProvider) this.A00).A04.AYM();
            case 6:
                File file = (File) this.A00;
                if (file.exists()) {
                    try {
                        file.delete();
                    } catch (Exception e) {
                        C18960nH.A0O(AbstractC44809L6o.A00(207), "Failed to temp delete file %s", file.getName(), e);
                    }
                }
                return C0Es.A00;
            case 7:
                ((View) this.A00).postInvalidate();
                return C0Es.A00;
            case 8:
                IP1 ip1 = (IP1) this.A00;
                long j = IP1.A03;
                return Boolean.valueOf(ip1.A01.contains(ip1.A00));
            case 9:
                return ((Fragment) this.A00).requireParentFragment();
            case 10:
                C22G c22gA0G = AbstractC22357AkI.A0G(((C37755Hwv) this.A00).A03);
                C24750yX.A0G(c22gA0G, 1);
                C48898Ncu c48898Ncu = new C48898Ncu();
                c48898Ncu.A00 = c22gA0G;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c48898Ncu;
            case 11:
                return ((Function0) this.A00).invoke();
            case 12:
                return ((ViewModelStoreOwner) ((C0K4) this.A00).getValue()).getViewModelStore();
            case 13:
                IRD ird = (IRD) this.A00;
                RectF rectF = IRD.A08;
                String str2 = ird.A03;
                return Integer.valueOf(str2 != null ? str2.length() : 0);
            case 14:
                P2S p2s = (P2S) this.A00;
                Context context = ((P38) p2s).A00.getContext();
                C24750yX.A0C(context);
                String str3 = (String) p2s.A0E(QWL.A02);
                NjK njKAlC = p2s.Anp().AlC();
                C24750yX.A0C(njKAlC);
                C24750yX.A0G(str3, 2);
                C52679PrX c52679PrX = new C52679PrX();
                c52679PrX.A00 = context;
                c52679PrX.A06 = str3;
                c52679PrX.A01 = njKAlC;
                c52679PrX.A02 = C18N.A0L();
                c52679PrX.A04 = C273518x.A00(65786);
                c52679PrX.A03 = C273318u.A00(148443);
                c52679PrX.A05 = new P1v(c52679PrX, 0);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c52679PrX;
            case 15:
                Context context2 = (Context) this.A00;
                C24750yX.A0G(context2, 0);
                C174838Ec c174838Ec = (C174838Ec) C272118f.A01(66471);
                C8Ea c8Ea = (C8Ea) AbstractC272018e.A05(67667);
                C0NH c0nhA0O = C18P.A0O();
                C8ER c8er = (C8ER) AbstractC272018e.A07(context2, 66331);
                C8EV c8ev = (C8EV) AbstractC272018e.A05(68403);
                C174888Ek c174888Ek = new C174888Ek(C8EV.A00(), C8EV.A01(c8ev, 0, false, false), new FrameBrightnessDataProviderConfig(0, 0, 0, 7, null), c174838Ec, c8Ea, c0nhA0O, "memu_onboarding", null);
                FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context2);
                C8ES c8es = new C8ES(c8er);
                c8es.A01 = fbUserSessionA08;
                c8es.A01(c174888Ek, c8ev.A02());
                return C24750yX.A07(c8es.A00());
            case 16:
                return ((SimpleTextureLoader) this.A00).createTextureLoaderNative();
            case 17:
                C0K4 c0k4 = ((P2U) this.A00).A06;
                if (((OrientationEventListener) c0k4.getValue()).canDetectOrientation()) {
                    ((OrientationEventListener) c0k4.getValue()).enable();
                }
                return C0Es.A00;
            case 18:
                C0K4 c0k42 = ((P2U) this.A00).A06;
                if (((OrientationEventListener) c0k42.getValue()).canDetectOrientation()) {
                    ((OrientationEventListener) c0k42.getValue()).disable();
                }
                return C0Es.A00;
            case 19:
                return new C54453R6m(this.A00, 2);
            case 20:
                P2U p2u = (P2U) this.A00;
                WeakReference weakReferenceA1C = AbstractC93734aB.A1C(p2u);
                C51373Ort c51373Ort = new C51373Ort(AbstractC22353AkE.A08(p2u.A03));
                c51373Ort.A00 = weakReferenceA1C;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c51373Ort;
            case 21:
                K4F k4f = (K4F) this.A00;
                return new C51698OyQ(k4f, (QN8) k4f.A02.getValue());
            case 22:
                return ((QIh) this.A00).A00.getDeviceConfigurationInfo();
            case 23:
                Map map = AbstractC53350QDg.A00;
                throw AnonymousClass001.A0R("cacheBytes");
            case 24:
                C5I4 c5i4 = NFW.A0E;
                String strA0k = C18O.A0k(C1CO.A08(), 36883267878978986L);
                if (strA0k.length() == 0 || (objA00 = AbstractC47132Mcs.A00(strA0k)) == null) {
                    return C05A.A0E();
                }
                return objA00;
            case 25:
                C5I4 c5i42 = NFW.A0E;
                if (C18N.A1X(C1CO.A08(), 36324342309475841L)) {
                    linkedHashMapA00 = AbstractC47132Mcs.A00(C18O.A0k(C1CO.A08(), 36887292262811359L));
                    if (linkedHashMapA00 != null) {
                        objA00 = ImmutableMap.copyOf((Map) linkedHashMapA00);
                        break;
                    }
                    ImmutableMap immutableMap = RegularImmutableMap.A03;
                    C24750yX.A0C(immutableMap);
                    return immutableMap;
                }
                LinkedHashMap linkedHashMapA10 = C18N.A10();
                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                if (mobileConfigUnsafeContext.Ac4(36324342309213696L)) {
                    linkedHashMapA10.put("reels_hp2_ad_view", A00(EventId.A0z, mobileConfigUnsafeContext.AxI(36605817285975801L)));
                }
                if (mobileConfigUnsafeContext.Ac4(36324342308623870L)) {
                    linkedHashMapA10.put("reels_organic_view", A00(EventId.A1C, mobileConfigUnsafeContext.AxI(36605817285517046L)));
                }
                ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf((Map) linkedHashMapA10);
                C24750yX.A0C(immutableMapCopyOf);
                return immutableMapCopyOf;
            case 26:
                C5I4 c5i43 = NFW.A0E;
                builderA15 = ECF.A15();
                LinkedHashMap linkedHashMapA002 = AbstractC47132Mcs.A00(C18O.A0k(C1CO.A08(), 36883267880420781L));
                if (linkedHashMapA002 != null) {
                    builderA15.putAll(linkedHashMapA002);
                }
                ImmutableMap immutableMapBuild = builderA15.build();
                C24750yX.A0C(immutableMapBuild);
                return immutableMapBuild;
            case 27:
                NFW nfw = (NFW) this.A00;
                return AbstractC16250gj.A1H((Map) nfw.A05.getValue(), (Map) nfw.A01.getValue());
            case 28:
                C5I4 c5i44 = NFW.A0E;
                linkedHashMapA00 = AbstractC47132Mcs.A00(C18O.A0k(C1CO.A08(), 36883267880682926L));
                if (linkedHashMapA00 != null) {
                }
                ImmutableMap immutableMap2 = RegularImmutableMap.A03;
                C24750yX.A0C(immutableMap2);
                return immutableMap2;
            case 29:
                return NFW.A00((NFW) this.A00, "mobile_feed_ac");
            case 30:
                C5I4 c5i45 = NFW.A0E;
                linkedHashMapA00 = AbstractC47132Mcs.A00(C18O.A0k(C1CO.A08(), 36873947811348740L));
                if (linkedHashMapA00 != null) {
                }
                ImmutableMap immutableMap22 = RegularImmutableMap.A03;
                C24750yX.A0C(immutableMap22);
                return immutableMap22;
            case 31:
                C5I4 c5i46 = NFW.A0E;
                LinkedHashMap linkedHashMapA003 = AbstractC47132Mcs.A00(C18O.A0k(C1CO.A08(), 36883267882321327L));
                if (linkedHashMapA003 == null || (objA00 = ImmutableMap.copyOf((Map) linkedHashMapA003)) == null) {
                    return RegularImmutableMap.A03;
                }
                return objA00;
            case 32:
                return NFW.A00((NFW) this.A00, "mobile_feed_head");
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return NFW.A00((NFW) this.A00, "mobile_feed_tail");
            case 34:
                NFW nfw2 = (NFW) this.A00;
                C5I4 c5i47 = NFW.A0E;
                builderA15 = ECF.A15();
                Iterator itA12 = AnonymousClass001.A12((Map) nfw2.A03.getValue());
                while (itA12.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                    Object key = entryA13.getKey();
                    SignalConfig signalConfig = (SignalConfig) entryA13.getValue();
                    if (signalConfig.A08.contains("reels_head")) {
                        builderA15.put(key, signalConfig);
                    }
                }
                ImmutableMap immutableMapBuild2 = builderA15.build();
                C24750yX.A0C(immutableMapBuild2);
                return immutableMapBuild2;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                NFW nfw3 = (NFW) this.A00;
                C5I4 c5i48 = NFW.A0E;
                builderA15 = ECF.A15();
                Iterator itA122 = AnonymousClass001.A12((Map) nfw3.A03.getValue());
                while (itA122.hasNext()) {
                    Map.Entry entryA132 = AnonymousClass001.A13(itA122);
                    Object key2 = entryA132.getKey();
                    SignalConfig signalConfig2 = (SignalConfig) entryA132.getValue();
                    if (signalConfig2.A08.contains("reels_intent")) {
                        builderA15.put(key2, signalConfig2);
                    }
                }
                ImmutableMap immutableMapBuild22 = builderA15.build();
                C24750yX.A0C(immutableMapBuild22);
                return immutableMapBuild22;
            case 36:
                NFW nfw4 = (NFW) this.A00;
                C5I4 c5i49 = NFW.A0E;
                builderA15 = ECF.A15();
                Iterator itA123 = AnonymousClass001.A12((Map) nfw4.A03.getValue());
                while (itA123.hasNext()) {
                    Map.Entry entryA133 = AnonymousClass001.A13(itA123);
                    Object key3 = entryA133.getKey();
                    SignalConfig signalConfig3 = (SignalConfig) entryA133.getValue();
                    if (signalConfig3.A08.contains("reels_tail")) {
                        builderA15.put(key3, signalConfig3);
                    }
                }
                ImmutableMap immutableMapBuild222 = builderA15.build();
                C24750yX.A0C(immutableMapBuild222);
                return immutableMapBuild222;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                ((C2JG) this.A00).A03(null);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                ((IPP) this.A00).A00.cancel();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return ((K4Z) C272118f.A01(115091)).A02(AbstractC480329m.A00((C479229a) this.A00), SY2.A6a);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                String strBGH = ((C21062A0q) this.A00).A00.BGH(AbstractC205139oF.A00);
                if (strBGH == null) {
                    strBGH = "";
                }
                ArrayList arrayListA0u = AnonymousClass001.A0u(3);
                List listA04 = AbstractC22352AkD.A0y(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1).A04(strBGH, 0);
                if (listA04.isEmpty()) {
                    listA0t = C17700kr.A00;
                } else {
                    ListIterator listIteratorA0z = AbstractC93744aC.A0z(listA04);
                    while (listIteratorA0z.hasPrevious()) {
                        if (C18P.A09(listIteratorA0z) != 0) {
                            listA0t = C18P.A0t(listA04, listIteratorA0z);
                        }
                    }
                    listA0t = C17700kr.A00;
                }
                String[] strArrA1b = C18N.A1b(listA0t, 0);
                arrayListA0u.addAll(AbstractC50864Ofz.A1H(strArrA1b, strArrA1b.length));
                return arrayListA0u;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return Boolean.valueOf(AnonymousClass001.A1S(((C03G) this.A00).element));
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return Integer.valueOf(((ILU) this.A00).A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return C53699QXz.A00.A00(AbstractC22353AkE.A08(((R4G) this.A00).A01), C53879Qhq.A00(null, InterfaceC56097Rvm.A00), new R7I(), new C51252OoZ(null, 1), new R7H());
            case 44:
                return ((Callable) this.A00).call();
            case 45:
                quickPerformanceLoggerA0C = C273418w.A0C(((C47711Mmw) this.A00).A00);
                str = "camera_turned_off";
                i = 7;
                i2 = 803405826;
                quickPerformanceLoggerA0C.markEvent(i2, str, i);
                return C0Es.A00;
            case 46:
                quickPerformanceLoggerA0C = C273418w.A0C(((C47711Mmw) this.A00).A00);
                str = "camera_turned_on";
                i = 7;
                i2 = 803405825;
                quickPerformanceLoggerA0C.markEvent(i2, str, i);
                return C0Es.A00;
            case 47:
                return C41753Jmy.A00((C41753Jmy) this.A00).A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                ((InterfaceC44420KwO) this.A00).C4B();
                return C0Es.A00;
            default:
                Serializable serializable = ((Fragment) this.A00).requireArguments().getSerializable(AbstractC36434HSp.A00(276));
                C24750yX.A0K(serializable, "null cannot be cast to non-null type com.facebook.expression.effect.flm.domain.FlmConsentSource");
                return serializable;
        }
    }
}
