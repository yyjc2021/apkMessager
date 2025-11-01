package p000X;

import android.content.Context;
import android.net.NetworkInfo;
import android.util.ArrayMap;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.fury.context.ReqContext;
import com.facebook.inject.FbInjector;
import com.facebook.messenger.plugins.channelhealthapphttpproberplugin.ChannelHealthAppHttpProberPluginPostmailbox;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.common.collect.ImmutableMap;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.io.IOException;
import java.lang.ref.Reference;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

/* renamed from: X.5Jo */
/* loaded from: classes4.dex */
public final class C111265Jo implements InterfaceC90424Jx {
    public long A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public long A06;
    public long A07;
    public List A08;
    public Map A09;
    public final C35291fi A0A;
    public final C99284kQ A0B;
    public final FbNetworkManager A0C;
    public final C0Js A0D;
    public final C111285Jq A0E;
    public final C60292oP A0F;
    public final C273418w A0G;
    public final C111275Jp A0H;
    public final C111275Jp A0I;
    public final C111205Ji A0J;
    public final C111255Jn A0K;
    public final C111195Jh A0L;
    public final C52R A0M;
    public final C111215Jj A0N;
    public final InterfaceC51007OiR A0O;
    public final ExecutorService A0P;
    public final boolean A0Q;
    public final boolean A0R;
    public final boolean A0S;
    public final C476427v A0T;
    public final InterfaceC90164Io A0U;

    public C111265Jo(C35291fi c35291fi, C99284kQ c99284kQ, FbNetworkManager fbNetworkManager, C0Js c0Js, C476427v c476427v, C111225Jk c111225Jk, C57662i9 c57662i9, C111205Ji c111205Ji, C111255Jn c111255Jn, C111195Jh c111195Jh, C52R c52r, C111215Jj c111215Jj, InterfaceC51007OiR interfaceC51007OiR, ExecutorService executorService) {
        Class<C111265Jo> cls;
        String str;
        C24750yX.A0G(c111195Jh, 1);
        C24750yX.A0G(c35291fi, 2);
        C24750yX.A0G(c111205Ji, 3);
        C24750yX.A0G(fbNetworkManager, 4);
        C24750yX.A0G(c57662i9, 5);
        C24750yX.A0G(c99284kQ, 8);
        C24750yX.A0G(c0Js, 9);
        C24750yX.A0G(c52r, 10);
        C24750yX.A0G(interfaceC51007OiR, 11);
        C24750yX.A0G(c111215Jj, 12);
        C24750yX.A0G(c111225Jk, 14);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A0G = C273318u.A01(contextA00, 65552);
        this.A0L = c111195Jh;
        this.A0A = c35291fi;
        this.A0J = c111205Ji;
        this.A0C = fbNetworkManager;
        this.A0F = new C60292oP(c0Js, c57662i9);
        this.A0B = c99284kQ;
        this.A0K = c111255Jn;
        this.A0D = c0Js;
        this.A0M = c52r;
        this.A0O = interfaceC51007OiR;
        this.A0N = c111215Jj;
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        this.A0U = interfaceC90164IoA08;
        this.A0H = new C111275Jp();
        this.A0I = new C111275Jp();
        this.A0T = c476427v;
        this.A08 = new ArrayList();
        if (c476427v != null) {
            c476427v.A01(this);
            cls = C111265Jo.class;
            str = "creating VideoPerformanceTracking with event bus";
        } else {
            cls = C111265Jo.class;
            str = "creating VideoPerformanceTracking without event bus";
        }
        C18960nH.A03(cls, str);
        this.A0E = new C111285Jq();
        this.A0P = executorService;
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
        this.A0S = mobileConfigUnsafeContext.Ac4(36310894795556512L);
        this.A0Q = mobileConfigUnsafeContext.Ac4(36316675792842047L);
        this.A0R = mobileConfigUnsafeContext.Ac4(36316675792907584L);
    }

    public static final void A00(C111265Jo c111265Jo) {
        final C111255Jn c111255Jn = c111265Jo.A0K;
        final C142046ki c142046ki = new C142046ki(c111265Jo);
        if (!c111255Jn.A04.get()) {
            throw AnonymousClass001.A0P("Calling write without having read info first!");
        }
        if (c111255Jn.A03.getAndSet(true)) {
            return;
        }
        c111255Jn.A02.schedule(new Runnable() { // from class: X.6kj
            public static final String __redex_internal_original_name = "TimedMicroStorage$maybeWrite$1";

            @Override // java.lang.Runnable
            public final void run() {
                C111255Jn c111255Jn2 = c111255Jn;
                c111255Jn2.A01.execute(new OCM(c111255Jn2, c142046ki));
            }
        }, LocationComponentOptions.STALE_STATE_DELAY_MS, TimeUnit.MILLISECONDS);
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r2v0 X.5Jo) */
    public static final synchronized void A01(C111265Jo c111265Jo) {
        synchronized (c111265Jo) {
            c111265Jo.A00 = 0L;
            c111265Jo.A02 = 0L;
            c111265Jo.A01 = 0L;
            c111265Jo.A03 = 0L;
            c111265Jo.A05 = 0L;
            c111265Jo.A04 = 0L;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:152:0x00ca. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x00bb A[PHI: r5
      0x00bb: PHI (r5v2 boolean) = (r5v1 boolean), (r5v1 boolean), (r5v1 boolean), (r5v5 boolean) binds: [B:145:0x00b3, B:146:0x00b5, B:147:0x00b7, B:143:0x00b0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x01b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A02(final String str, final Map map) {
        String str2;
        boolean z;
        String str3;
        String str4;
        String str5;
        String str6;
        String strA18;
        EnumC132956Mw enumC132956MwValueOf;
        String str7;
        List listA0t;
        String string;
        C24750yX.A0G(map, 1);
        C52R c52r = this.A0M;
        if (c52r.A0H) {
            C1BN.A09();
            int iHashCode = str.hashCode();
            switch (iHashCode) {
                case -1923880266:
                    str2 = "vod_vps_first_data_segment_cache_check_start";
                    if (str.equals(str2)) {
                        Object obj = map.get(TraceFieldType.VideoId);
                        if (obj != null) {
                            String string2 = obj.toString();
                            boolean zA0V = AbstractC18130li.A0V(str, "cache", false);
                            boolean zEquals = "true".equals(C18O.A0m("is_prefetch", map));
                            Object obj2 = map.get("bytes_length");
                            Object obj3 = map.get("req_length");
                            Object obj4 = map.get("seq_num");
                            if (obj2 == null || obj3 == null) {
                                z = false;
                                if (obj4 == null) {
                                    boolean z2 = true;
                                    if (!ConstantsKt.CAMERA_ID_BACK.equals(obj4.toString())) {
                                        z2 = false;
                                        if (z || zEquals || zA0V) {
                                            StringBuilder sbA0k = AnonymousClass001.A0k();
                                            String strA0m = map.get(TraceFieldType.StreamType) == null ? OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID : C18O.A0m(TraceFieldType.StreamType, map);
                                            switch (iHashCode) {
                                                case -1923880266:
                                                    str6 = "vod_vps_first_data_segment_cache_check_start";
                                                    if (str.equals(str6)) {
                                                        strA18 = AbstractC93734aB.A18(str, AbstractC18130li.A08(str, "first", 0, false));
                                                        sbA0k.append(strA18);
                                                        break;
                                                    }
                                                    break;
                                                case -1634459000:
                                                    str5 = "vod_vps_http_transfer";
                                                    if (str.equals(str5) && z) {
                                                        strA18 = "transfer_end";
                                                        sbA0k.append(strA18);
                                                        break;
                                                    }
                                                    break;
                                                case -1234615317:
                                                    str3 = "vod_vps_http_transfer_start";
                                                    if (str.equals(str3) && z2) {
                                                        sbA0k.append("transfer_start");
                                                        InterfaceC51007OiR interfaceC51007OiR = (InterfaceC51007OiR) C273418w.A0D(c52r.A0D);
                                                        try {
                                                            enumC132956MwValueOf = EnumC132956Mw.valueOf(strA0m);
                                                        } catch (IllegalArgumentException e) {
                                                            AbstractC19000nL.A03("Util", "Failed to parse StreamType from name: %s", e, strA0m);
                                                            enumC132956MwValueOf = EnumC132956Mw.UNKNOWN;
                                                        }
                                                        switch (enumC132956MwValueOf.ordinal()) {
                                                            case 1:
                                                            case 2:
                                                            case 3:
                                                            case 4:
                                                                str7 = "dash";
                                                                break;
                                                            case 5:
                                                                str7 = "progressive";
                                                                break;
                                                            case 6:
                                                            case 7:
                                                            case 8:
                                                            case 9:
                                                            case 10:
                                                                str7 = "live";
                                                                break;
                                                            default:
                                                                str7 = XplatRemoteAsset.UNKNOWN;
                                                                break;
                                                        }
                                                        interfaceC51007OiR.BiC(string2, "stream_format", str7);
                                                        break;
                                                    }
                                                    break;
                                                case -1083299209:
                                                    str4 = "vod_vps_http_transfer_requested";
                                                    if (str.equals(str4) && z2) {
                                                        strA18 = "transfer_requested";
                                                        sbA0k.append(strA18);
                                                        break;
                                                    }
                                                    break;
                                                case -574082001:
                                                    str6 = "vod_vps_first_data_segment_cache_check_end";
                                                    if (str.equals(str6)) {
                                                    }
                                                    break;
                                                case 406187260:
                                                    str5 = "vps_http_transfer";
                                                    if (str.equals(str5)) {
                                                        strA18 = "transfer_end";
                                                        sbA0k.append(strA18);
                                                        break;
                                                    }
                                                    break;
                                                case 1350333419:
                                                    str4 = "vps_http_transfer_requested";
                                                    if (str.equals(str4)) {
                                                        strA18 = "transfer_requested";
                                                        sbA0k.append(strA18);
                                                        break;
                                                    }
                                                    break;
                                                case 1449027423:
                                                    str3 = "vps_http_transfer_start";
                                                    if (str.equals(str3)) {
                                                        sbA0k.append("transfer_start");
                                                        InterfaceC51007OiR interfaceC51007OiR2 = (InterfaceC51007OiR) C273418w.A0D(c52r.A0D);
                                                        enumC132956MwValueOf = EnumC132956Mw.valueOf(strA0m);
                                                        switch (enumC132956MwValueOf.ordinal()) {
                                                        }
                                                        interfaceC51007OiR2.BiC(string2, "stream_format", str7);
                                                        break;
                                                    }
                                                    break;
                                            }
                                            if (sbA0k.length() != 0) {
                                                List listA0x = AbstractC93744aC.A0x(strA0m, "_", 0);
                                                if (listA0x.isEmpty()) {
                                                    listA0t = C17700kr.A00;
                                                    String[] strArrA1b = C18N.A1b(listA0t, 0);
                                                    sbA0k.insert(0, AbstractC10760Rg.A0M(strArrA1b[strArrA1b.length - 1], '_'));
                                                    if (zEquals) {
                                                    }
                                                    string = sbA0k.toString();
                                                    if (string != null) {
                                                    }
                                                } else {
                                                    ListIterator listIteratorA0z = AbstractC93744aC.A0z(listA0x);
                                                    while (listIteratorA0z.hasPrevious()) {
                                                        if (C18P.A09(listIteratorA0z) != 0) {
                                                            listA0t = C18P.A0t(listA0x, listIteratorA0z);
                                                            String[] strArrA1b2 = C18N.A1b(listA0t, 0);
                                                            sbA0k.insert(0, AbstractC10760Rg.A0M(strArrA1b2[strArrA1b2.length - 1], '_'));
                                                            if (zEquals) {
                                                                sbA0k.insert(0, "prefetch_");
                                                            }
                                                            string = sbA0k.toString();
                                                            if (string != null) {
                                                                ((InterfaceC51007OiR) C273418w.A0D(c52r.A0D)).BiR(obj.toString(), C24750yX.A04(string));
                                                                break;
                                                            }
                                                        }
                                                    }
                                                    listA0t = C17700kr.A00;
                                                    String[] strArrA1b22 = C18N.A1b(listA0t, 0);
                                                    sbA0k.insert(0, AbstractC10760Rg.A0M(strArrA1b22[strArrA1b22.length - 1], '_'));
                                                    if (zEquals) {
                                                    }
                                                    string = sbA0k.toString();
                                                    if (string != null) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                z = true;
                                if (!C24750yX.areEqual(obj2.toString(), obj3.toString())) {
                                }
                                if (obj4 == null) {
                                }
                            }
                        }
                    }
                    break;
                case -1634459000:
                    if (str.equals("vod_vps_http_transfer")) {
                    }
                    break;
                case -1234615317:
                    str2 = "vod_vps_http_transfer_start";
                    if (str.equals(str2)) {
                    }
                    break;
                case -1083299209:
                    str2 = "vod_vps_http_transfer_requested";
                    if (str.equals(str2)) {
                    }
                    break;
                case -574082001:
                    str2 = "vod_vps_first_data_segment_cache_check_end";
                    if (str.equals(str2)) {
                    }
                    break;
                case 406187260:
                    str2 = "vps_http_transfer";
                    if (str.equals(str2)) {
                    }
                    break;
                case 1350333419:
                    str2 = "vps_http_transfer_requested";
                    if (str.equals(str2)) {
                    }
                    break;
                case 1449027423:
                    str2 = "vps_http_transfer_start";
                    if (str.equals(str2)) {
                    }
                    break;
            }
        }
        FbUserSession fbUserSession = C19p.A07;
        final FbUserSession fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) this.A0G.A00.get());
        ReqContext reqContextA04 = C03H.A04("VideoPerformanceTracking", 0);
        try {
            ExecutorService executorService = this.A0P;
            if (executorService != null && !executorService.isShutdown()) {
                executorService.execute(new Runnable() { // from class: X.6gG
                    public static final String __redex_internal_original_name = "VideoPerformanceTracking$logEventAsync$1$delayedCallback$1";

                    public static final int A00(String str8, Map map2) {
                        Number numberA0m = C18N.A0m(str8, map2);
                        if (numberA0m != null) {
                            return numberA0m.intValue();
                        }
                        return -1;
                    }

                    public static final long A01(Map map2, String str8, long j) {
                        Number numberA0m = C18N.A0m(str8, map2);
                        return numberA0m != null ? numberA0m.longValue() : j;
                    }

                    public static final Pf2 A02(Pf2 pf2, Integer num) {
                        int iIntValue = num.intValue();
                        return (Pf2) (iIntValue != 2 ? iIntValue != 1 ? Pf2.A02 : Pf2.A01 : Pf2.A00).get(pf2);
                    }

                    public static final C2L6 A03(Map map2) {
                        C24750yX.A0G(map2, 1);
                        C47P c47p = new C47P();
                        C2L6 c2l6A0H = c47p.A0H();
                        Iterator itA12 = AnonymousClass001.A12(map2);
                        while (itA12.hasNext()) {
                            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                            String strA0j = AnonymousClass001.A0j(entryA13);
                            Object value = entryA13.getValue();
                            if (value instanceof Integer) {
                                c2l6A0H.A0n(strA0j, AnonymousClass001.A01(value));
                            } else if (value instanceof String) {
                                c2l6A0H.A0r(strA0j, (String) value);
                            } else {
                                try {
                                    c2l6A0H.A0r(strA0j, c47p.A0T(value));
                                } catch (AbstractC79203mA unused) {
                                    c2l6A0H.A0r(strA0j, String.valueOf(value));
                                }
                            }
                        }
                        C24750yX.A0F(c2l6A0H);
                        return c2l6A0H;
                    }

                    public static final Integer A04(String str8) {
                        int i;
                        Integer numA0e = AbstractC18180ln.A0e(str8);
                        if (numA0e != null) {
                            int iIntValue = numA0e.intValue();
                            for (Integer num : C0RG.A00(10)) {
                                switch (num.intValue()) {
                                    case 1:
                                        i = 2;
                                        break;
                                    case 2:
                                        i = 1;
                                        break;
                                    case 3:
                                        i = 3;
                                        break;
                                    case 4:
                                        i = 0;
                                        break;
                                    case 5:
                                        i = 10;
                                        break;
                                    case 6:
                                        i = 11;
                                        break;
                                    case 7:
                                        i = 12;
                                        break;
                                    case 8:
                                        i = 13;
                                        break;
                                    case 9:
                                        i = 14;
                                        break;
                                    default:
                                        i = -1;
                                        break;
                                }
                                if (i == iIntValue) {
                                    return num;
                                }
                            }
                        }
                        return C0RG.A00;
                    }

                    public static String A05(Integer num) {
                        switch (num.intValue()) {
                            case 1:
                                return "DASH_VIDEO";
                            case 2:
                                return "DASH_AUDIO";
                            case 3:
                                return "DASH_TEXT";
                            case 4:
                                return "DASH_UNKNOWN";
                            case 5:
                                return "PROGRESSIVE";
                            case 6:
                                return "LIVE_VIDEO";
                            case 7:
                                return "LIVE_AUDIO";
                            case 8:
                                return "LIVE_MANIFEST";
                            case 9:
                                return "LIVE_TEXT";
                            default:
                                return OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                        }
                    }

                    public static String A06(Integer num) {
                        switch (num.intValue()) {
                            case 0:
                                return "ZERO_SIZE";
                            case 1:
                                return "CACHED";
                            case 2:
                                return "PARTIALLY_CACHED";
                            case 3:
                                return "NOT_CACHED";
                            default:
                                return OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                        }
                    }

                    public static void A07(C62112rg c62112rg, String str8, Map map2) {
                        Boolean bool = (Boolean) map2.get(str8);
                        c62112rg.A5N(str8, Boolean.valueOf(bool != null ? bool.booleanValue() : false));
                    }

                    public static void A08(C62112rg c62112rg, String str8, Map map2) {
                        c62112rg.A6X(str8, Long.valueOf(A00(str8, map2)));
                    }

                    public static void A09(C62112rg c62112rg, String str8, Map map2) {
                        c62112rg.A7f(str8, String.valueOf(map2.get(str8)));
                    }

                    public static void A0A(C62112rg c62112rg, String str8, Map map2) {
                        String str9 = (String) map2.get(str8);
                        if (str9 != null) {
                            c62112rg.A7f(str8, str9);
                        }
                    }

                    public static void A0B(C62112rg c62112rg, String str8, Map map2, long j) {
                        c62112rg.A6X(str8, Long.valueOf(A01(map2, str8, j)));
                    }

                    public static void A0C(Object obj5, AbstractMap abstractMap, Map map2) {
                        Object obj6 = map2.get(obj5);
                        if (obj6 != null) {
                            abstractMap.put(obj5, obj6);
                        }
                    }

                    public static void A0D(Object obj5, AbstractMap abstractMap, Map map2) {
                        abstractMap.put(obj5, String.valueOf(map2.get(obj5)));
                    }

                    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
                    java.lang.NullPointerException
                     */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:188:0x0713  */
                    /* JADX WARN: Removed duplicated region for block: B:259:0x0a98  */
                    /* JADX WARN: Removed duplicated region for block: B:30:0x0297  */
                    /* JADX WARN: Removed duplicated region for block: B:32:0x02a0  */
                    /* JADX WARN: Removed duplicated region for block: B:347:0x0c64  */
                    /* JADX WARN: Removed duplicated region for block: B:350:0x0c77  */
                    /* JADX WARN: Removed duplicated region for block: B:35:0x02c4  */
                    /* JADX WARN: Removed duplicated region for block: B:367:0x0cd0 A[Catch: IndexOutOfBoundsException | NumberFormatException -> 0x0d8c, IndexOutOfBoundsException | NumberFormatException -> 0x0d8c, TRY_ENTER, TryCatch #6 {IndexOutOfBoundsException | NumberFormatException -> 0x0d8c, blocks: (B:364:0x0cc1, B:367:0x0cd0, B:367:0x0cd0, B:369:0x0cde, B:369:0x0cde, B:370:0x0ce2, B:370:0x0ce2, B:372:0x0ce8, B:372:0x0ce8, B:374:0x0cee, B:374:0x0cee, B:375:0x0cf2, B:375:0x0cf2, B:376:0x0cfc, B:376:0x0cfc, B:379:0x0d04, B:379:0x0d04, B:381:0x0d0d, B:381:0x0d0d, B:400:0x0d63, B:400:0x0d63, B:382:0x0d10, B:382:0x0d10, B:384:0x0d19, B:384:0x0d19, B:385:0x0d1c, B:385:0x0d1c, B:387:0x0d25, B:387:0x0d25, B:388:0x0d28, B:388:0x0d28, B:390:0x0d31, B:390:0x0d31, B:391:0x0d34, B:391:0x0d34, B:393:0x0d3d, B:393:0x0d3d, B:394:0x0d44, B:394:0x0d44, B:396:0x0d4d, B:396:0x0d4d, B:397:0x0d54, B:397:0x0d54, B:399:0x0d5d, B:399:0x0d5d, B:378:0x0d01, B:378:0x0d01, B:401:0x0d67, B:401:0x0d67), top: B:439:0x0cc1 }] */
                    /* JADX WARN: Removed duplicated region for block: B:379:0x0d04 A[Catch: IndexOutOfBoundsException | NumberFormatException -> 0x0d8c, IndexOutOfBoundsException | NumberFormatException -> 0x0d8c, TryCatch #6 {IndexOutOfBoundsException | NumberFormatException -> 0x0d8c, blocks: (B:364:0x0cc1, B:367:0x0cd0, B:367:0x0cd0, B:369:0x0cde, B:369:0x0cde, B:370:0x0ce2, B:370:0x0ce2, B:372:0x0ce8, B:372:0x0ce8, B:374:0x0cee, B:374:0x0cee, B:375:0x0cf2, B:375:0x0cf2, B:376:0x0cfc, B:376:0x0cfc, B:379:0x0d04, B:379:0x0d04, B:381:0x0d0d, B:381:0x0d0d, B:400:0x0d63, B:400:0x0d63, B:382:0x0d10, B:382:0x0d10, B:384:0x0d19, B:384:0x0d19, B:385:0x0d1c, B:385:0x0d1c, B:387:0x0d25, B:387:0x0d25, B:388:0x0d28, B:388:0x0d28, B:390:0x0d31, B:390:0x0d31, B:391:0x0d34, B:391:0x0d34, B:393:0x0d3d, B:393:0x0d3d, B:394:0x0d44, B:394:0x0d44, B:396:0x0d4d, B:396:0x0d4d, B:397:0x0d54, B:397:0x0d54, B:399:0x0d5d, B:399:0x0d5d, B:378:0x0d01, B:378:0x0d01, B:401:0x0d67, B:401:0x0d67), top: B:439:0x0cc1 }] */
                    /* JADX WARN: Removed duplicated region for block: B:382:0x0d10 A[Catch: IndexOutOfBoundsException | NumberFormatException -> 0x0d8c, IndexOutOfBoundsException | NumberFormatException -> 0x0d8c, TryCatch #6 {IndexOutOfBoundsException | NumberFormatException -> 0x0d8c, blocks: (B:364:0x0cc1, B:367:0x0cd0, B:367:0x0cd0, B:369:0x0cde, B:369:0x0cde, B:370:0x0ce2, B:370:0x0ce2, B:372:0x0ce8, B:372:0x0ce8, B:374:0x0cee, B:374:0x0cee, B:375:0x0cf2, B:375:0x0cf2, B:376:0x0cfc, B:376:0x0cfc, B:379:0x0d04, B:379:0x0d04, B:381:0x0d0d, B:381:0x0d0d, B:400:0x0d63, B:400:0x0d63, B:382:0x0d10, B:382:0x0d10, B:384:0x0d19, B:384:0x0d19, B:385:0x0d1c, B:385:0x0d1c, B:387:0x0d25, B:387:0x0d25, B:388:0x0d28, B:388:0x0d28, B:390:0x0d31, B:390:0x0d31, B:391:0x0d34, B:391:0x0d34, B:393:0x0d3d, B:393:0x0d3d, B:394:0x0d44, B:394:0x0d44, B:396:0x0d4d, B:396:0x0d4d, B:397:0x0d54, B:397:0x0d54, B:399:0x0d5d, B:399:0x0d5d, B:378:0x0d01, B:378:0x0d01, B:401:0x0d67, B:401:0x0d67), top: B:439:0x0cc1 }] */
                    /* JADX WARN: Removed duplicated region for block: B:385:0x0d1c A[Catch: IndexOutOfBoundsException | NumberFormatException -> 0x0d8c, IndexOutOfBoundsException | NumberFormatException -> 0x0d8c, TryCatch #6 {IndexOutOfBoundsException | NumberFormatException -> 0x0d8c, blocks: (B:364:0x0cc1, B:367:0x0cd0, B:367:0x0cd0, B:369:0x0cde, B:369:0x0cde, B:370:0x0ce2, B:370:0x0ce2, B:372:0x0ce8, B:372:0x0ce8, B:374:0x0cee, B:374:0x0cee, B:375:0x0cf2, B:375:0x0cf2, B:376:0x0cfc, B:376:0x0cfc, B:379:0x0d04, B:379:0x0d04, B:381:0x0d0d, B:381:0x0d0d, B:400:0x0d63, B:400:0x0d63, B:382:0x0d10, B:382:0x0d10, B:384:0x0d19, B:384:0x0d19, B:385:0x0d1c, B:385:0x0d1c, B:387:0x0d25, B:387:0x0d25, B:388:0x0d28, B:388:0x0d28, B:390:0x0d31, B:390:0x0d31, B:391:0x0d34, B:391:0x0d34, B:393:0x0d3d, B:393:0x0d3d, B:394:0x0d44, B:394:0x0d44, B:396:0x0d4d, B:396:0x0d4d, B:397:0x0d54, B:397:0x0d54, B:399:0x0d5d, B:399:0x0d5d, B:378:0x0d01, B:378:0x0d01, B:401:0x0d67, B:401:0x0d67), top: B:439:0x0cc1 }] */
                    /* JADX WARN: Removed duplicated region for block: B:388:0x0d28 A[Catch: IndexOutOfBoundsException | NumberFormatException -> 0x0d8c, IndexOutOfBoundsException | NumberFormatException -> 0x0d8c, TryCatch #6 {IndexOutOfBoundsException | NumberFormatException -> 0x0d8c, blocks: (B:364:0x0cc1, B:367:0x0cd0, B:367:0x0cd0, B:369:0x0cde, B:369:0x0cde, B:370:0x0ce2, B:370:0x0ce2, B:372:0x0ce8, B:372:0x0ce8, B:374:0x0cee, B:374:0x0cee, B:375:0x0cf2, B:375:0x0cf2, B:376:0x0cfc, B:376:0x0cfc, B:379:0x0d04, B:379:0x0d04, B:381:0x0d0d, B:381:0x0d0d, B:400:0x0d63, B:400:0x0d63, B:382:0x0d10, B:382:0x0d10, B:384:0x0d19, B:384:0x0d19, B:385:0x0d1c, B:385:0x0d1c, B:387:0x0d25, B:387:0x0d25, B:388:0x0d28, B:388:0x0d28, B:390:0x0d31, B:390:0x0d31, B:391:0x0d34, B:391:0x0d34, B:393:0x0d3d, B:393:0x0d3d, B:394:0x0d44, B:394:0x0d44, B:396:0x0d4d, B:396:0x0d4d, B:397:0x0d54, B:397:0x0d54, B:399:0x0d5d, B:399:0x0d5d, B:378:0x0d01, B:378:0x0d01, B:401:0x0d67, B:401:0x0d67), top: B:439:0x0cc1 }] */
                    /* JADX WARN: Removed duplicated region for block: B:391:0x0d34 A[Catch: IndexOutOfBoundsException | NumberFormatException -> 0x0d8c, IndexOutOfBoundsException | NumberFormatException -> 0x0d8c, TryCatch #6 {IndexOutOfBoundsException | NumberFormatException -> 0x0d8c, blocks: (B:364:0x0cc1, B:367:0x0cd0, B:367:0x0cd0, B:369:0x0cde, B:369:0x0cde, B:370:0x0ce2, B:370:0x0ce2, B:372:0x0ce8, B:372:0x0ce8, B:374:0x0cee, B:374:0x0cee, B:375:0x0cf2, B:375:0x0cf2, B:376:0x0cfc, B:376:0x0cfc, B:379:0x0d04, B:379:0x0d04, B:381:0x0d0d, B:381:0x0d0d, B:400:0x0d63, B:400:0x0d63, B:382:0x0d10, B:382:0x0d10, B:384:0x0d19, B:384:0x0d19, B:385:0x0d1c, B:385:0x0d1c, B:387:0x0d25, B:387:0x0d25, B:388:0x0d28, B:388:0x0d28, B:390:0x0d31, B:390:0x0d31, B:391:0x0d34, B:391:0x0d34, B:393:0x0d3d, B:393:0x0d3d, B:394:0x0d44, B:394:0x0d44, B:396:0x0d4d, B:396:0x0d4d, B:397:0x0d54, B:397:0x0d54, B:399:0x0d5d, B:399:0x0d5d, B:378:0x0d01, B:378:0x0d01, B:401:0x0d67, B:401:0x0d67), top: B:439:0x0cc1 }] */
                    /* JADX WARN: Removed duplicated region for block: B:394:0x0d44 A[Catch: IndexOutOfBoundsException | NumberFormatException -> 0x0d8c, IndexOutOfBoundsException | NumberFormatException -> 0x0d8c, TryCatch #6 {IndexOutOfBoundsException | NumberFormatException -> 0x0d8c, blocks: (B:364:0x0cc1, B:367:0x0cd0, B:367:0x0cd0, B:369:0x0cde, B:369:0x0cde, B:370:0x0ce2, B:370:0x0ce2, B:372:0x0ce8, B:372:0x0ce8, B:374:0x0cee, B:374:0x0cee, B:375:0x0cf2, B:375:0x0cf2, B:376:0x0cfc, B:376:0x0cfc, B:379:0x0d04, B:379:0x0d04, B:381:0x0d0d, B:381:0x0d0d, B:400:0x0d63, B:400:0x0d63, B:382:0x0d10, B:382:0x0d10, B:384:0x0d19, B:384:0x0d19, B:385:0x0d1c, B:385:0x0d1c, B:387:0x0d25, B:387:0x0d25, B:388:0x0d28, B:388:0x0d28, B:390:0x0d31, B:390:0x0d31, B:391:0x0d34, B:391:0x0d34, B:393:0x0d3d, B:393:0x0d3d, B:394:0x0d44, B:394:0x0d44, B:396:0x0d4d, B:396:0x0d4d, B:397:0x0d54, B:397:0x0d54, B:399:0x0d5d, B:399:0x0d5d, B:378:0x0d01, B:378:0x0d01, B:401:0x0d67, B:401:0x0d67), top: B:439:0x0cc1 }] */
                    /* JADX WARN: Removed duplicated region for block: B:397:0x0d54 A[Catch: IndexOutOfBoundsException | NumberFormatException -> 0x0d8c, IndexOutOfBoundsException | NumberFormatException -> 0x0d8c, TryCatch #6 {IndexOutOfBoundsException | NumberFormatException -> 0x0d8c, blocks: (B:364:0x0cc1, B:367:0x0cd0, B:367:0x0cd0, B:369:0x0cde, B:369:0x0cde, B:370:0x0ce2, B:370:0x0ce2, B:372:0x0ce8, B:372:0x0ce8, B:374:0x0cee, B:374:0x0cee, B:375:0x0cf2, B:375:0x0cf2, B:376:0x0cfc, B:376:0x0cfc, B:379:0x0d04, B:379:0x0d04, B:381:0x0d0d, B:381:0x0d0d, B:400:0x0d63, B:400:0x0d63, B:382:0x0d10, B:382:0x0d10, B:384:0x0d19, B:384:0x0d19, B:385:0x0d1c, B:385:0x0d1c, B:387:0x0d25, B:387:0x0d25, B:388:0x0d28, B:388:0x0d28, B:390:0x0d31, B:390:0x0d31, B:391:0x0d34, B:391:0x0d34, B:393:0x0d3d, B:393:0x0d3d, B:394:0x0d44, B:394:0x0d44, B:396:0x0d4d, B:396:0x0d4d, B:397:0x0d54, B:397:0x0d54, B:399:0x0d5d, B:399:0x0d5d, B:378:0x0d01, B:378:0x0d01, B:401:0x0d67, B:401:0x0d67), top: B:439:0x0cc1 }] */
                    /* JADX WARN: Removed duplicated region for block: B:413:0x0dc9  */
                    /* JADX WARN: Removed duplicated region for block: B:416:0x0dd6  */
                    /* JADX WARN: Removed duplicated region for block: B:449:0x0d67 A[SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:450:0x0cff A[SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:537:? A[RETURN, SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:548:? A[RETURN, SYNTHETIC] */
                    /* JADX WARN: Type inference failed for: r6v14 */
                    /* JADX WARN: Type inference failed for: r6v15, types: [X.5Ji] */
                    /* JADX WARN: Type inference failed for: r6v21 */
                    /* JADX WARN: Type inference failed for: r6v22 */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void run() throws NumberFormatException {
                        Object obj5;
                        NetworkInfo networkInfoA0A;
                        String typeName;
                        String str8;
                        String string3;
                        String strValueOf;
                        long jA01;
                        Integer numA04;
                        Pf2 pf2;
                        String strA0m2;
                        Map mapA0E;
                        String strA0m3;
                        String typeName2;
                        List listA0t2;
                        int length;
                        int i;
                        List listA0t3;
                        String str9;
                        String str10;
                        boolean zIsEmpty;
                        Runnable runnableC50191OFz;
                        String strA0m4;
                        Pf2 pf2A02;
                        C2R7 c2r7;
                        C111205Ji c111205Ji = this;
                        C52R c52r2 = c111205Ji.A0M;
                        String str11 = str;
                        Map map2 = map;
                        C62112rg c62112rgA0A = null;
                        C24750yX.A0G(str11, 0);
                        String str12 = "vod_vps_http_transfer";
                        if (str11.equals("vod_vps_http_transfer") || str11.equals("vps_http_transfer")) {
                            String str13 = (String) map2.get(TraceFieldType.StreamType);
                            if (str13 != null) {
                                EnumC132956Mw.valueOf(str13);
                            }
                            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
                            FbUserSession fbUserSession2 = C19p.A07;
                            C1BN.A06(interfaceC90234Iy);
                            if (C52R.A06(c52r2) && (obj5 = map2.get(TraceFieldType.VideoId)) != null) {
                                int iHashCode2 = obj5.hashCode();
                                QuickPerformanceLogger quickPerformanceLogger = c52r2.A0F;
                                quickPerformanceLogger.markerStart(1900576, iHashCode2);
                                String string4 = obj5.toString();
                                HashMap mapA0w = AnonymousClass001.A0w();
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                if (Long.valueOf(jCurrentTimeMillis) != null) {
                                    mapA0w.put("time_ms", Long.toString(jCurrentTimeMillis));
                                }
                                mapA0w.put(TraceFieldType.VideoId, string4);
                                A0D("player_id", mapA0w, map2);
                                A0D("vp_session_id", mapA0w, map2);
                                A0D("request_queue_time_ms", mapA0w, map2);
                                A0D("transfer_start", mapA0w, map2);
                                A0D("transfer_end", mapA0w, map2);
                                A0D("buffer_duration_ms", mapA0w, map2);
                                A0D("transfer_bytes", mapA0w, map2);
                                A0D("req_length", mapA0w, map2);
                                A0D("is_prefetch", mapA0w, map2);
                                A0D("prefetch_source", mapA0w, map2);
                                A0D(TraceFieldType.StreamType, mapA0w, map2);
                                A0D("seq", mapA0w, map2);
                                A0D("start_bandwidth", mapA0w, map2);
                                A0D("start_video_ttfb", mapA0w, map2);
                                A0D("is_cached", mapA0w, map2);
                                A0D(TraceFieldType.Bitrate, mapA0w, map2);
                                A0D("segment_start_ms", mapA0w, map2);
                                A0D("is_skip_ahead_chunk", mapA0w, map2);
                                A0D("in_rewound_state", mapA0w, map2);
                                A0D("num_segments_to_end_of_manifest", mapA0w, map2);
                                A0D("segment_duration_ms", mapA0w, map2);
                                A0D("data_source_factory", mapA0w, map2);
                                A0D("cache_type", mapA0w, map2);
                                A0D("url", mapA0w, map2);
                                A0D("error", mapA0w, map2);
                                A0D("first_time_play", mapA0w, map2);
                                A0D("is_in_warmup", mapA0w, map2);
                                A0D("play_origin", mapA0w, map2);
                                A0D("offset", mapA0w, map2);
                                A0D("uses_proxy", mapA0w, map2);
                                A0D("connection_quality", mapA0w, map2);
                                A0D("network_priority", mapA0w, map2);
                                A0D("is_lowest_bitrate", mapA0w, map2);
                                A0D("is_spherical", mapA0w, map2);
                                A0D(TraceFieldType.isSponsored, mapA0w, map2);
                                mapA0w.put("liger_vp_bw", C18O.A0m("video_process_bandwidth", map2));
                                mapA0w.put("liger_main_bw", C18O.A0m("main_process_bandwidth", map2));
                                A0D("upstream_ttfb", mapA0w, map2);
                                A0D("is_templated_manifest", mapA0w, map2);
                                A0D("is_fbms", mapA0w, map2);
                                A0D("is_manifest_dynamic", mapA0w, map2);
                                A0D("is_fb_predictive_dash", mapA0w, map2);
                                A0D("manifest_first_segment_start", mapA0w, map2);
                                A0D("manifest_last_segment_end", mapA0w, map2);
                                A0D("manifest_num_segments", mapA0w, map2);
                                A0D("cancelled", mapA0w, map2);
                                A0D("buffer_duration_at_data_spec_creation", mapA0w, map2);
                                A0D("data_spec_creation_time_ms", mapA0w, map2);
                                A0D("is_live", mapA0w, map2);
                                A0D("chunked_transfer", mapA0w, map2);
                                A0D("predicted_url", mapA0w, map2);
                                A0D("expected_pred_num", mapA0w, map2);
                                A0D("pred_num_map", mapA0w, map2);
                                A0D("confidence_based_bitrate_estimate", mapA0w, map2);
                                A0D("confidence_pct_for_bitrate_estimate", mapA0w, map2);
                                A0D("minimum_load_position_ms", mapA0w, map2);
                                A0C("exception", mapA0w, map2);
                                A0C("quality_label", mapA0w, map2);
                                A0C("tigon_session_id", mapA0w, map2);
                                A0C("tigon_transaction_id", mapA0w, map2);
                                A0C("app_net_session_id", mapA0w, map2);
                                A0C("play_sub_origin", mapA0w, map2);
                                A0C("edge_hit", mapA0w, map2);
                                A0C("origin_hit", mapA0w, map2);
                                A0C("format_codec", mapA0w, map2);
                                A0D("cdn_time", mapA0w, map2);
                                A0D(TraceFieldType.ContentType, mapA0w, map2);
                                A0D("latest_segment_id", mapA0w, map2);
                                A0C("one_req_wave", mapA0w, map2);
                                A0C("one_res_wave", mapA0w, map2);
                                A0C("one_observed", mapA0w, map2);
                                A0C("one_variant", mapA0w, map2);
                                A0C("x-fb-psid", mapA0w, map2);
                                A0C("x-fb-product-log", mapA0w, map2);
                                Object obj6 = map2.get("video_absolute_position_ms");
                                if (obj6 != null) {
                                    AbstractC93744aC.A1M(obj6, "video_absolute_position_ms", mapA0w);
                                }
                                if (map2.containsKey("vp_session_id")) {
                                    mapA0w.put("vp_session_id", map2.get("vp_session_id"));
                                }
                                Object obj7 = map2.get(TraceFieldType.ContentLength);
                                if (obj7 != null) {
                                    AbstractC93744aC.A1M(obj7, TraceFieldType.ContentLength, mapA0w);
                                }
                                mapA0w.put("request_type", map2.get("request_type"));
                                C52R.A02(c52r2, mapA0w, 1900576, iHashCode2);
                                quickPerformanceLogger.markerEnd(1900576, iHashCode2, (short) 2);
                            }
                        }
                        switch (str11.hashCode()) {
                            case -1923880266:
                                str8 = "vod_vps_first_data_segment_cache_check_start";
                                if (str11.equals(str8)) {
                                    return;
                                }
                                c2r7 = new C2R7(str11);
                                C2R7.A03(c2r7, map2, true);
                                c2r7.A0E("pigeon_reserved_keyword_module", "video");
                                if ("live_video_segment_download".equals(str11) || "live_video_frame_displayed".equals(str11)) {
                                    Object obj8 = map2.get("metadata");
                                    C24750yX.A0K(obj8, AbstractC36434HSp.A00(373));
                                    c2r7.A09(A03((Map) obj8), "metadata");
                                }
                                c111205Ji.A0B.A03(c2r7);
                                C35291fi c35291fi = c111205Ji.A0A;
                                if (C152657Cb.A00 == null) {
                                    synchronized (C152657Cb.class) {
                                        if (C152657Cb.A00 == null) {
                                            C152657Cb.A00 = new C152657Cb(c35291fi);
                                        }
                                    }
                                }
                                C152657Cb.A00.A00.Bf6(c2r7);
                                return;
                            case -1782941215:
                                if (str11.equals("prefetch_canceled")) {
                                    if (c111205Ji.A0S && map2.containsKey(TraceFieldType.VideoId) && map2.containsKey("is_followup_prefetch") && map2.containsKey("prefetch_cancel_reason")) {
                                        Object obj9 = map2.get(TraceFieldType.VideoId);
                                        Object obj10 = map2.get("is_followup_prefetch");
                                        Object obj11 = map2.get("prefetch_cancel_reason");
                                        if (obj9 != null) {
                                            String string5 = obj9.toString();
                                            String strValueOf2 = String.valueOf(obj10);
                                            String strValueOf3 = String.valueOf(obj11);
                                            C139426fs c139426fs = C139426fs.A07;
                                            C24750yX.A0H(strValueOf2, 1, strValueOf3);
                                            if (C139426fs.A08) {
                                                long jA012 = C273418w.A01(C139426fs.A01);
                                                ArrayMap arrayMap = new ArrayMap();
                                                if (strValueOf3.length() > 0) {
                                                    arrayMap.put("CANCEL_REASON", strValueOf3);
                                                }
                                                if (!arrayMap.isEmpty()) {
                                                    c139426fs.A01(arrayMap, string5, strValueOf2);
                                                }
                                                FbUserSession fbUserSession3 = C19p.A07;
                                                AbstractC93754aD.A1E(C139426fs.A05);
                                                C139446fu c139446fu = C139426fs.A06;
                                                C139446fu.A02(c139446fu, new RunnableC54968RUy(c139446fu, AbstractC157597aI.A00(string5, strValueOf2), jA012, (short) 4));
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                c2r7 = new C2R7(str11);
                                C2R7.A03(c2r7, map2, true);
                                c2r7.A0E("pigeon_reserved_keyword_module", "video");
                                if ("live_video_segment_download".equals(str11)) {
                                    Object obj82 = map2.get("metadata");
                                    C24750yX.A0K(obj82, AbstractC36434HSp.A00(373));
                                    c2r7.A09(A03((Map) obj82), "metadata");
                                    break;
                                }
                                c111205Ji.A0B.A03(c2r7);
                                C35291fi c35291fi2 = c111205Ji.A0A;
                                if (C152657Cb.A00 == null) {
                                }
                                C152657Cb.A00.A00.Bf6(c2r7);
                                return;
                            case -1634459000:
                                if (str11.equals(str12)) {
                                    C111205Ji c111205Ji2 = c111205Ji.A0J;
                                    C62112rg c62112rgA00 = C1NF.A00((C1NF) ((InterfaceC12540aG) c111205Ji2.A01.A00.get()), C1OD.A02, "vps_http_transfer");
                                    if (!c62112rgA00.isSampled() || (strA0m3 = C18O.A0m(TraceFieldType.VideoId, map2)) == null) {
                                        return;
                                    }
                                    c62112rgA00.A7f(TraceFieldType.VideoId, strA0m3);
                                    A0B(c62112rgA00, TraceFieldType.Bitrate, map2, -1L);
                                    A08(c62112rgA00, "buffer_duration_at_data_spec_creation", map2);
                                    A08(c62112rgA00, "buffer_duration_ms", map2);
                                    A08(c62112rgA00, "buffered_duration_ms", map2);
                                    A08(c62112rgA00, "bytes_length", map2);
                                    A09(c62112rgA00, "cache_type", map2);
                                    A09(c62112rgA00, "cancelled", map2);
                                    NetworkInfo networkInfoA0A2 = ((FbNetworkManager) C273418w.A0D(c111205Ji2.A00)).A0A();
                                    if (networkInfoA0A2 == null) {
                                        typeName2 = "not_available";
                                    } else {
                                        typeName2 = networkInfoA0A2.getTypeName();
                                        C24750yX.A0C(typeName2);
                                    }
                                    c62112rgA00.A7f("connection", typeName2);
                                    A09(c62112rgA00, "data_source_factory", map2);
                                    A0B(c62112rgA00, "data_spec_creation_time_ms", map2, -1L);
                                    A09(c62112rgA00, "error", map2);
                                    A07(c62112rgA00, "first_time_play", map2);
                                    A07(c62112rgA00, "in_rewound_state", map2);
                                    A07(c62112rgA00, "is_cached", map2);
                                    A07(c62112rgA00, "is_fb_predictive_dash", map2);
                                    A07(c62112rgA00, "is_fbms", map2);
                                    A07(c62112rgA00, "is_lowest_bitrate", map2);
                                    A07(c62112rgA00, "is_manifest_dynamic", map2);
                                    A07(c62112rgA00, "is_prefetch", map2);
                                    A07(c62112rgA00, "is_skip_ahead_chunk", map2);
                                    A07(c62112rgA00, "is_spherical", map2);
                                    A07(c62112rgA00, TraceFieldType.isSponsored, map2);
                                    A07(c62112rgA00, "is_templated_manifest", map2);
                                    A0B(c62112rgA00, "main_process_bandwidth", map2, -1L);
                                    A0B(c62112rgA00, "manifest_first_segment_start", map2, -1L);
                                    A0B(c62112rgA00, "manifest_last_segment_end", map2, -1L);
                                    A0B(c62112rgA00, "manifest_num_segments", map2, -1L);
                                    A08(c62112rgA00, "network_priority", map2);
                                    A0B(c62112rgA00, "offset", map2, -1L);
                                    A09(c62112rgA00, "play_origin", map2);
                                    A0B(c62112rgA00, "player_id", map2, -1L);
                                    A09(c62112rgA00, "prefetch_source", map2);
                                    A0B(c62112rgA00, "req_length", map2, -1L);
                                    A0B(c62112rgA00, "request_queue_time_ms", map2, -1L);
                                    A08(c62112rgA00, "segment_duration_ms", map2);
                                    A0B(c62112rgA00, "segment_start_ms", map2, -1L);
                                    A08(c62112rgA00, "seq", map2);
                                    A08(c62112rgA00, "seq_num", map2);
                                    A0B(c62112rgA00, "start_bandwidth", map2, -1L);
                                    A0B(c62112rgA00, "start_video_bw", map2, -1L);
                                    A09(c62112rgA00, TraceFieldType.StreamType, map2);
                                    A0B(c62112rgA00, "time_ms", map2, -1L);
                                    A08(c62112rgA00, "transfer_bytes", map2);
                                    A0B(c62112rgA00, "transfer_end", map2, -1L);
                                    A0B(c62112rgA00, "transfer_end_duration_ms", map2, -1L);
                                    A0B(c62112rgA00, "transfer_start", map2, -1L);
                                    A0B(c62112rgA00, "transfer_start_duration_ms", map2, -1L);
                                    A0B(c62112rgA00, "upstream_ttfb", map2, -1L);
                                    A09(c62112rgA00, "url", map2);
                                    A09(c62112rgA00, "video_bandwidth_estimate_str", map2);
                                    A0B(c62112rgA00, "video_process_bandwidth", map2, -1L);
                                    A07(c62112rgA00, "chunked_transfer", map2);
                                    A07(c62112rgA00, "is_live", map2);
                                    A07(c62112rgA00, "predicted_url", map2);
                                    c62112rgA00.A6X("confidence_based_bitrate_estimate", C18O.A0c(C18O.A0m("confidence_based_bitrate_estimate", map2)));
                                    c62112rgA00.A6X("confidence_pct_for_bitrate_estimate", C18O.A0c(C18O.A0m("confidence_pct_for_bitrate_estimate", map2)));
                                    A0A(c62112rgA00, "exception", map2);
                                    A0B(c62112rgA00, "cdn_time", map2, -1L);
                                    A0B(c62112rgA00, "num_segments_to_end_of_manifest", map2, 1L);
                                    A08(c62112rgA00, "minimum_load_position_ms", map2);
                                    A08(c62112rgA00, "expected_pred_num", map2);
                                    A08(c62112rgA00, "pred_num_map", map2);
                                    A0B(c62112rgA00, "start_video_ttfb", map2, -1L);
                                    A09(c62112rgA00, "bandwidth", map2);
                                    A07(c62112rgA00, "is_in_warmup", map2);
                                    c62112rgA00.A7f("player_format", C18O.A0m("player_type", map2));
                                    A08(c62112rgA00, "position_in_unit", map2);
                                    A09(c62112rgA00, "edge_hit", map2);
                                    A09(c62112rgA00, "origin_hit", map2);
                                    A09(c62112rgA00, "connection_quality", map2);
                                    A09(c62112rgA00, "format_codec", map2);
                                    A0A(c62112rgA00, "quality_label", map2);
                                    A0A(c62112rgA00, "play_sub_origin", map2);
                                    A0A(c62112rgA00, "one_req_wave", map2);
                                    A0A(c62112rgA00, "one_res_wave", map2);
                                    A0A(c62112rgA00, "one_observed", map2);
                                    A0A(c62112rgA00, "one_variant", map2);
                                    String strA0c = AnonymousClass001.A0c("app_net_session_id", map2);
                                    if (strA0c != null) {
                                        List listA0x2 = AbstractC93744aC.A0x(strA0c, ";", 0);
                                        if (listA0x2.isEmpty()) {
                                            listA0t2 = C17700kr.A00;
                                            String[] strArrA1b3 = C18N.A1b(listA0t2, 0);
                                            length = strArrA1b3.length;
                                            String str14 = "";
                                            long j = -1;
                                            long j2 = -1;
                                            long j3 = -1;
                                            String str15 = "";
                                            String str16 = "";
                                            String str17 = "";
                                            i = 0;
                                            while (true) {
                                                if (i < length) {
                                                }
                                                i++;
                                            }
                                        } else {
                                            ListIterator listIteratorA0z2 = AbstractC93744aC.A0z(listA0x2);
                                            try {
                                                while (listIteratorA0z2.hasPrevious()) {
                                                    if (C18P.A09(listIteratorA0z2) != 0) {
                                                        listA0t2 = C18P.A0t(listA0x2, listIteratorA0z2);
                                                        String[] strArrA1b32 = C18N.A1b(listA0t2, 0);
                                                        length = strArrA1b32.length;
                                                        String str142 = "";
                                                        long j4 = -1;
                                                        long j22 = -1;
                                                        long j32 = -1;
                                                        String str152 = "";
                                                        String str162 = "";
                                                        String str172 = "";
                                                        i = 0;
                                                        while (true) {
                                                            if (i < length) {
                                                                List listA0x3 = AbstractC93744aC.A0x(strArrA1b32[i], InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR, 0);
                                                                if (listA0x3.isEmpty()) {
                                                                    listA0t3 = C17700kr.A00;
                                                                    String[] strArrA1b4 = C18N.A1b(listA0t3, 0);
                                                                    str9 = strArrA1b4[0];
                                                                    switch (str9.hashCode()) {
                                                                        case 3137:
                                                                            break;
                                                                        case 3261:
                                                                            break;
                                                                        case 3509:
                                                                            break;
                                                                        case 98494:
                                                                            break;
                                                                        case 109065:
                                                                            break;
                                                                        case 114831:
                                                                            break;
                                                                        case 115792:
                                                                            break;
                                                                    }
                                                                    i++;
                                                                } else {
                                                                    ListIterator listIteratorA0z3 = AbstractC93744aC.A0z(listA0x3);
                                                                    while (listIteratorA0z3.hasPrevious()) {
                                                                        if (C18P.A09(listIteratorA0z3) != 0) {
                                                                            listA0t3 = C18P.A0t(listA0x3, listIteratorA0z3);
                                                                            String[] strArrA1b42 = C18N.A1b(listA0t3, 0);
                                                                            str9 = strArrA1b42[0];
                                                                            switch (str9.hashCode()) {
                                                                                case 3137:
                                                                                    if (!str9.equals("bc")) {
                                                                                        break;
                                                                                    } else {
                                                                                        j32 = Long.parseLong(strArrA1b42[1]);
                                                                                        break;
                                                                                    }
                                                                                case 3261:
                                                                                    if (!str9.equals("fc")) {
                                                                                        break;
                                                                                    } else {
                                                                                        j22 = Long.parseLong(strArrA1b42[1]);
                                                                                        break;
                                                                                    }
                                                                                case 3509:
                                                                                    if (!str9.equals("nc")) {
                                                                                        break;
                                                                                    } else {
                                                                                        j4 = Long.parseLong(strArrA1b42[1]);
                                                                                        break;
                                                                                    }
                                                                                case 98494:
                                                                                    if (!str9.equals("cid")) {
                                                                                        break;
                                                                                    } else {
                                                                                        str162 = strArrA1b42[1];
                                                                                        break;
                                                                                    }
                                                                                case 109065:
                                                                                    if (!str9.equals("nid")) {
                                                                                        break;
                                                                                    } else {
                                                                                        str142 = strArrA1b42[1];
                                                                                        break;
                                                                                    }
                                                                                case 114831:
                                                                                    if (!str9.equals("tid")) {
                                                                                        break;
                                                                                    } else {
                                                                                        str172 = strArrA1b42[1];
                                                                                        break;
                                                                                    }
                                                                                case 115792:
                                                                                    if (!str9.equals("uid")) {
                                                                                        break;
                                                                                    } else {
                                                                                        str152 = strArrA1b42[1];
                                                                                        break;
                                                                                    }
                                                                            }
                                                                            i++;
                                                                        }
                                                                    }
                                                                    listA0t3 = C17700kr.A00;
                                                                    String[] strArrA1b422 = C18N.A1b(listA0t3, 0);
                                                                    str9 = strArrA1b422[0];
                                                                    switch (str9.hashCode()) {
                                                                        case 3137:
                                                                            break;
                                                                        case 3261:
                                                                            break;
                                                                        case 3509:
                                                                            break;
                                                                        case 98494:
                                                                            break;
                                                                        case 109065:
                                                                            break;
                                                                        case 114831:
                                                                            break;
                                                                        case 115792:
                                                                            break;
                                                                    }
                                                                    i++;
                                                                }
                                                            } else {
                                                                C127125yt c127125yt = new C127125yt(str142, str152, str162, str172, j4, j22, j32);
                                                                c62112rgA00.A7f("app_net_session_transaction_id", c127125yt.A06);
                                                                c62112rgA00.A7f("app_net_session_connection_id", c127125yt.A03);
                                                                c62112rgA00.A7f("app_net_session_user_session_id", c127125yt.A07);
                                                                c62112rgA00.A7f("app_net_session_network_logging_id", c127125yt.A05);
                                                            }
                                                        }
                                                    }
                                                }
                                                length = strArrA1b32.length;
                                                String str1422 = "";
                                                long j42 = -1;
                                                long j222 = -1;
                                                long j322 = -1;
                                                String str1522 = "";
                                                String str1622 = "";
                                                String str1722 = "";
                                                i = 0;
                                                while (true) {
                                                    if (i < length) {
                                                    }
                                                    i++;
                                                }
                                            } catch (IndexOutOfBoundsException | NumberFormatException unused) {
                                            }
                                            listA0t2 = C17700kr.A00;
                                            String[] strArrA1b322 = C18N.A1b(listA0t2, 0);
                                        }
                                    }
                                    String strA0c2 = AnonymousClass001.A0c("vp_session_id", map2);
                                    if (strA0c2 != null) {
                                        c62112rgA00.A7f("video_player_session_id", strA0c2);
                                    }
                                    c62112rgA00.Beo();
                                    return;
                                }
                                c2r7 = new C2R7(str11);
                                C2R7.A03(c2r7, map2, true);
                                c2r7.A0E("pigeon_reserved_keyword_module", "video");
                                if ("live_video_segment_download".equals(str11)) {
                                }
                                c111205Ji.A0B.A03(c2r7);
                                C35291fi c35291fi22 = c111205Ji.A0A;
                                if (C152657Cb.A00 == null) {
                                }
                                C152657Cb.A00.A00.Bf6(c2r7);
                                return;
                            case -1494913127:
                                if (str11.equals("prefetch_task_cache_check")) {
                                    if (c111205Ji.A0S && map2.containsKey(TraceFieldType.VideoId) && map2.containsKey("is_followup_prefetch") && map2.containsKey(TraceFieldType.StreamType)) {
                                        Object obj12 = map2.get(TraceFieldType.VideoId);
                                        Object obj13 = map2.get("is_followup_prefetch");
                                        Object obj14 = map2.get(TraceFieldType.StreamType);
                                        if (obj12 == null || obj14 == null) {
                                            return;
                                        }
                                        string3 = obj12.toString();
                                        strValueOf = String.valueOf(obj13);
                                        String string6 = obj14.toString();
                                        boolean z3 = C139426fs.A08;
                                        C24750yX.A0H(strValueOf, 1, string6);
                                        if (C139426fs.A08) {
                                            jA01 = C273418w.A01(C139426fs.A01);
                                            numA04 = A04(string6);
                                            pf2 = Pf2.A0K;
                                            pf2A02 = A02(pf2, numA04);
                                            FbUserSession fbUserSession4 = C19p.A07;
                                            AbstractC93754aD.A1E(C139426fs.A05);
                                            if (pf2A02 == null) {
                                                C139446fu c139446fu2 = C139426fs.A06;
                                                C139446fu.A02(c139446fu2, new RunnableC50179OFn(c139446fu2, pf2A02, string3, strValueOf, A05(numA04), jA01));
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                c2r7 = new C2R7(str11);
                                C2R7.A03(c2r7, map2, true);
                                c2r7.A0E("pigeon_reserved_keyword_module", "video");
                                if ("live_video_segment_download".equals(str11)) {
                                }
                                c111205Ji.A0B.A03(c2r7);
                                C35291fi c35291fi222 = c111205Ji.A0A;
                                if (C152657Cb.A00 == null) {
                                }
                                C152657Cb.A00.A00.Bf6(c2r7);
                                return;
                            case -1234615317:
                                str8 = "vod_vps_http_transfer_start";
                                if (str11.equals(str8)) {
                                }
                                c2r7 = new C2R7(str11);
                                C2R7.A03(c2r7, map2, true);
                                c2r7.A0E("pigeon_reserved_keyword_module", "video");
                                if ("live_video_segment_download".equals(str11)) {
                                }
                                c111205Ji.A0B.A03(c2r7);
                                C35291fi c35291fi2222 = c111205Ji.A0A;
                                if (C152657Cb.A00 == null) {
                                }
                                C152657Cb.A00.A00.Bf6(c2r7);
                                return;
                            case -1083299209:
                                str8 = "vod_vps_http_transfer_requested";
                                if (str11.equals(str8)) {
                                }
                                c2r7 = new C2R7(str11);
                                C2R7.A03(c2r7, map2, true);
                                c2r7.A0E("pigeon_reserved_keyword_module", "video");
                                if ("live_video_segment_download".equals(str11)) {
                                }
                                c111205Ji.A0B.A03(c2r7);
                                C35291fi c35291fi22222 = c111205Ji.A0A;
                                if (C152657Cb.A00 == null) {
                                }
                                C152657Cb.A00.A00.Bf6(c2r7);
                                return;
                            case -987503080:
                                if (str11.equals("fbvp_playback_debug")) {
                                    C111205Ji c111205Ji3 = c111205Ji.A0J;
                                    C24750yX.A0G(fbUserSessionA06, 0);
                                    C62112rg c62112rgA0A2 = C18O.A0A(C273418w.A03(c111205Ji3.A01), "fbvp_playback_debug");
                                    if (c62112rgA0A2.isSampled()) {
                                        HashMap map3 = new HashMap(map2);
                                        map3.remove("asset_id");
                                        map3.remove("component");
                                        map3.remove("component_event");
                                        map3.remove("session_id");
                                        A09(c62112rgA0A2, "asset_id", map2);
                                        A09(c62112rgA0A2, "component", map2);
                                        A09(c62112rgA0A2, "component_event", map2);
                                        c62112rgA0A2.A7f("extra_json", A03(map3).toString());
                                        A09(c62112rgA0A2, "session_id", map2);
                                        c62112rgA0A2.Beo();
                                        return;
                                    }
                                    return;
                                }
                                c2r7 = new C2R7(str11);
                                C2R7.A03(c2r7, map2, true);
                                c2r7.A0E("pigeon_reserved_keyword_module", "video");
                                if ("live_video_segment_download".equals(str11)) {
                                }
                                c111205Ji.A0B.A03(c2r7);
                                C35291fi c35291fi222222 = c111205Ji.A0A;
                                if (C152657Cb.A00 == null) {
                                }
                                C152657Cb.A00.A00.Bf6(c2r7);
                                return;
                            case -972300246:
                                str8 = "fbvp_playback_tslog";
                                if (str11.equals(str8)) {
                                }
                                c2r7 = new C2R7(str11);
                                C2R7.A03(c2r7, map2, true);
                                c2r7.A0E("pigeon_reserved_keyword_module", "video");
                                if ("live_video_segment_download".equals(str11)) {
                                }
                                c111205Ji.A0B.A03(c2r7);
                                C35291fi c35291fi2222222 = c111205Ji.A0A;
                                if (C152657Cb.A00 == null) {
                                }
                                C152657Cb.A00.A00.Bf6(c2r7);
                                return;
                            case -787853250:
                                if (str11.equals("prefetch_task_queue_exit")) {
                                    if (!c111205Ji.A0S || !map2.containsKey(TraceFieldType.VideoId) || !map2.containsKey("is_followup_prefetch") || !map2.containsKey(TraceFieldType.StreamType)) {
                                        return;
                                    }
                                    Object obj15 = map2.get(TraceFieldType.VideoId);
                                    Object obj16 = map2.get("is_followup_prefetch");
                                    Object obj17 = map2.get(TraceFieldType.StreamType);
                                    if (obj15 == null || obj17 == null) {
                                        return;
                                    }
                                    string3 = obj15.toString();
                                    strValueOf = String.valueOf(obj16);
                                    String string7 = obj17.toString();
                                    boolean z4 = C139426fs.A08;
                                    C24750yX.A0H(strValueOf, 1, string7);
                                    if (!C139426fs.A08) {
                                        return;
                                    }
                                    jA01 = C273418w.A01(C139426fs.A01);
                                    numA04 = A04(string7);
                                    pf2 = Pf2.A0E;
                                    pf2A02 = A02(pf2, numA04);
                                    FbUserSession fbUserSession42 = C19p.A07;
                                    AbstractC93754aD.A1E(C139426fs.A05);
                                    if (pf2A02 == null) {
                                    }
                                }
                                c2r7 = new C2R7(str11);
                                C2R7.A03(c2r7, map2, true);
                                c2r7.A0E("pigeon_reserved_keyword_module", "video");
                                if ("live_video_segment_download".equals(str11)) {
                                }
                                c111205Ji.A0B.A03(c2r7);
                                C35291fi c35291fi22222222 = c111205Ji.A0A;
                                if (C152657Cb.A00 == null) {
                                }
                                C152657Cb.A00.A00.Bf6(c2r7);
                                return;
                            case -574082001:
                                str8 = "vod_vps_first_data_segment_cache_check_end";
                                if (str11.equals(str8)) {
                                }
                                c2r7 = new C2R7(str11);
                                C2R7.A03(c2r7, map2, true);
                                c2r7.A0E("pigeon_reserved_keyword_module", "video");
                                if ("live_video_segment_download".equals(str11)) {
                                }
                                c111205Ji.A0B.A03(c2r7);
                                C35291fi c35291fi222222222 = c111205Ji.A0A;
                                if (C152657Cb.A00 == null) {
                                }
                                C152657Cb.A00.A00.Bf6(c2r7);
                                return;
                            case -377944174:
                                str8 = "video_player_service_reconnected";
                                if (str11.equals(str8)) {
                                }
                                c2r7 = new C2R7(str11);
                                C2R7.A03(c2r7, map2, true);
                                c2r7.A0E("pigeon_reserved_keyword_module", "video");
                                if ("live_video_segment_download".equals(str11)) {
                                }
                                c111205Ji.A0B.A03(c2r7);
                                C35291fi c35291fi2222222222 = c111205Ji.A0A;
                                if (C152657Cb.A00 == null) {
                                }
                                C152657Cb.A00.A00.Bf6(c2r7);
                                return;
                            case 29309017:
                                if (str11.equals("prefetch_task_queue_complete")) {
                                    if (c111205Ji.A0S && map2.containsKey(TraceFieldType.VideoId) && map2.containsKey("is_followup_prefetch") && map2.containsKey(TraceFieldType.StreamType) && map2.containsKey("action_id") && map2.containsKey("quality_label") && map2.containsKey("prefetched_bytes") && map2.containsKey("format_codec") && map2.containsKey("container_mime_type") && map2.containsKey(Property.ICON_TEXT_FIT_HEIGHT) && map2.containsKey(Property.ICON_TEXT_FIT_WIDTH) && map2.containsKey("frame_rate") && map2.containsKey("average_bit_rate") && map2.containsKey("peak_bit_rate") && map2.containsKey("encoding_tag")) {
                                        Object obj18 = map2.get(TraceFieldType.VideoId);
                                        Object obj19 = map2.get("is_followup_prefetch");
                                        Object obj20 = map2.get(TraceFieldType.StreamType);
                                        Object obj21 = map2.get("action_id");
                                        Object obj22 = map2.get("quality_label");
                                        Object obj23 = map2.get("prefetched_bytes");
                                        Object obj24 = map2.get("format_codec");
                                        Object obj25 = map2.get("container_mime_type");
                                        Object obj26 = map2.get(Property.ICON_TEXT_FIT_HEIGHT);
                                        Object obj27 = map2.get(Property.ICON_TEXT_FIT_WIDTH);
                                        Object obj28 = map2.get("frame_rate");
                                        Object obj29 = map2.get("average_bit_rate");
                                        Object obj30 = map2.get("peak_bit_rate");
                                        Object obj31 = map2.get("encoding_tag");
                                        if (obj18 == null || obj19 == null || obj20 == null || obj21 == null) {
                                            return;
                                        }
                                        String string8 = obj18.toString();
                                        String string9 = obj19.toString();
                                        String string10 = obj20.toString();
                                        String string11 = obj21.toString();
                                        String strValueOf4 = String.valueOf(obj22);
                                        String strValueOf5 = String.valueOf(obj23);
                                        String strValueOf6 = String.valueOf(obj24);
                                        String strValueOf7 = String.valueOf(obj25);
                                        String strValueOf8 = String.valueOf(obj26);
                                        String strValueOf9 = String.valueOf(obj27);
                                        String strValueOf10 = String.valueOf(obj28);
                                        String strValueOf11 = String.valueOf(obj29);
                                        String strValueOf12 = String.valueOf(obj30);
                                        String strValueOf13 = String.valueOf(obj31);
                                        boolean z5 = C139426fs.A08;
                                        C18Q.A0J(1, string9, string10, string11, strValueOf4);
                                        AbstractC93764aE.A14(strValueOf5, strValueOf6, strValueOf7);
                                        C18O.A1Q(strValueOf8, 8, strValueOf9);
                                        AbstractC93764aE.A15(strValueOf10, strValueOf11, strValueOf12);
                                        C24750yX.A0G(strValueOf13, 13);
                                        if (C139426fs.A08) {
                                            long jA013 = C273418w.A01(C139426fs.A01);
                                            Integer numA042 = A04(string10);
                                            EnumMap enumMap = Pf2.A01;
                                            Pf2 pf2A022 = A02(string11.equals("SUCCESS") ? Pf2.A0S : Pf2.A0N, numA042);
                                            int iA00 = AbstractC157597aI.A00(string8, string9);
                                            FbUserSession fbUserSession5 = C19p.A07;
                                            FbUserSession fbUserSessionA04 = C273418w.A04(C139426fs.A05);
                                            if (pf2A022 != null) {
                                                C139446fu c139446fu3 = C139426fs.A06;
                                                C139446fu.A02(c139446fu3, new RunnableC50179OFn(c139446fu3, pf2A022, string8, string9, A05(numA042), jA013));
                                            }
                                            C139446fu c139446fu4 = C139426fs.A06;
                                            C139446fu.A02(c139446fu4, new OEG(new C54519R9g(fbUserSessionA04, string8, string9, strValueOf4, strValueOf5, strValueOf6, strValueOf7, strValueOf8, strValueOf9, strValueOf10, strValueOf11, strValueOf12, strValueOf13, iA00, jA013), c139446fu4, iA00));
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                c2r7 = new C2R7(str11);
                                C2R7.A03(c2r7, map2, true);
                                c2r7.A0E("pigeon_reserved_keyword_module", "video");
                                if ("live_video_segment_download".equals(str11)) {
                                }
                                c111205Ji.A0B.A03(c2r7);
                                C35291fi c35291fi22222222222 = c111205Ji.A0A;
                                if (C152657Cb.A00 == null) {
                                }
                                C152657Cb.A00.A00.Bf6(c2r7);
                                return;
                            case 224969043:
                                if (str11.equals("prefetch_task_data_fetch_issued")) {
                                    if (!c111205Ji.A0S || !map2.containsKey(TraceFieldType.VideoId) || !map2.containsKey("is_followup_prefetch") || !map2.containsKey(TraceFieldType.StreamType)) {
                                        return;
                                    }
                                    Object obj32 = map2.get(TraceFieldType.VideoId);
                                    Object obj33 = map2.get("is_followup_prefetch");
                                    Object obj34 = map2.get(TraceFieldType.StreamType);
                                    if (obj32 == null || obj34 == null || obj33 == null) {
                                        return;
                                    }
                                    string3 = obj32.toString();
                                    strValueOf = obj33.toString();
                                    String string12 = obj34.toString();
                                    boolean z6 = C139426fs.A08;
                                    C24750yX.A0H(strValueOf, 1, string12);
                                    if (!C139426fs.A08) {
                                        return;
                                    }
                                    jA01 = C273418w.A01(C139426fs.A01);
                                    numA04 = A04(string12);
                                    pf2 = Pf2.A08;
                                    pf2A02 = A02(pf2, numA04);
                                    FbUserSession fbUserSession422 = C19p.A07;
                                    AbstractC93754aD.A1E(C139426fs.A05);
                                    if (pf2A02 == null) {
                                    }
                                }
                                c2r7 = new C2R7(str11);
                                C2R7.A03(c2r7, map2, true);
                                c2r7.A0E("pigeon_reserved_keyword_module", "video");
                                if ("live_video_segment_download".equals(str11)) {
                                }
                                c111205Ji.A0B.A03(c2r7);
                                C35291fi c35291fi222222222222 = c111205Ji.A0A;
                                if (C152657Cb.A00 == null) {
                                }
                                C152657Cb.A00.A00.Bf6(c2r7);
                                return;
                            case 251272203:
                                if (str11.equals("live_video_segment_download")) {
                                    c111205Ji = c111205Ji.A0J;
                                    c62112rgA0A = C18O.A0A(C273418w.A03(c111205Ji.A01), "live_video_segment_download");
                                    if (!c62112rgA0A.isSampled() || (strA0m4 = C18O.A0m(TraceFieldType.VideoId, map2)) == null) {
                                        return;
                                    }
                                    c62112rgA0A.A7f(TraceFieldType.VideoId, strA0m4);
                                    A09(c62112rgA0A, "stream_id", map2);
                                    A09(c62112rgA0A, "trace_id", map2);
                                    A09(c62112rgA0A, TraceFieldType.StreamType, map2);
                                    A09(c62112rgA0A, Property.SYMBOL_Z_ORDER_SOURCE, map2);
                                    A09(c62112rgA0A, "parent_source", map2);
                                    A09(c62112rgA0A, "event_severity", map2);
                                    A09(c62112rgA0A, TraceFieldType.AdhocEventName, map2);
                                    A09(c62112rgA0A, "event_creation_time", map2);
                                    A0B(c62112rgA0A, "event_id", map2, -1L);
                                    Object obj35 = map2.get("metadata");
                                    if (obj35 != null) {
                                        c62112rgA0A.A6Z("metadata", (Map) obj35);
                                        c111205Ji = c111205Ji;
                                    }
                                    networkInfoA0A = ((FbNetworkManager) C273418w.A0D(c111205Ji.A00)).A0A();
                                    if (networkInfoA0A != null) {
                                        typeName = "not_available";
                                    } else {
                                        typeName = networkInfoA0A.getTypeName();
                                        C24750yX.A0C(typeName);
                                    }
                                    c62112rgA0A.A7f("connection", typeName);
                                    c62112rgA0A.Beo();
                                    return;
                                }
                                c2r7 = new C2R7(str11);
                                C2R7.A03(c2r7, map2, true);
                                c2r7.A0E("pigeon_reserved_keyword_module", "video");
                                if ("live_video_segment_download".equals(str11)) {
                                }
                                c111205Ji.A0B.A03(c2r7);
                                C35291fi c35291fi2222222222222 = c111205Ji.A0A;
                                if (C152657Cb.A00 == null) {
                                }
                                C152657Cb.A00.A00.Bf6(c2r7);
                                return;
                            case 315704995:
                                if (str11.equals("prefetch_task_data_fetch_completed")) {
                                    if (c111205Ji.A0S && map2.containsKey(TraceFieldType.VideoId) && map2.containsKey("is_followup_prefetch") && map2.containsKey(TraceFieldType.StreamType) && map2.containsKey("total_bytes_prefetched") && map2.containsKey("network_bytes_prefetched") && map2.containsKey("duration_prefetched_ms") && map2.containsKey("bytes_calculation_origin")) {
                                        Object obj36 = map2.get(TraceFieldType.VideoId);
                                        Object obj37 = map2.get("is_followup_prefetch");
                                        Object obj38 = map2.get(TraceFieldType.StreamType);
                                        Object obj39 = map2.get("total_bytes_prefetched");
                                        Object obj40 = map2.get("network_bytes_prefetched");
                                        Object obj41 = map2.get("duration_prefetched_ms");
                                        Object obj42 = map2.get("bytes_calculation_origin");
                                        if (obj36 == null || obj38 == null || obj37 == null || obj39 == null || obj40 == null) {
                                            return;
                                        }
                                        String string13 = obj36.toString();
                                        String string14 = obj37.toString();
                                        String string15 = obj38.toString();
                                        String string16 = obj39.toString();
                                        String string17 = obj40.toString();
                                        String strValueOf14 = String.valueOf(obj41);
                                        String strValueOf15 = String.valueOf(obj42);
                                        boolean z7 = C139426fs.A08;
                                        C18Q.A0J(1, string14, string15, string16, string17);
                                        AbstractC93754aD.A1M(strValueOf14, strValueOf15);
                                        if (C139426fs.A08) {
                                            long jA014 = C273418w.A01(C139426fs.A01);
                                            Integer numA043 = A04(string15);
                                            Pf2 pf2A023 = A02(Pf2.A05, numA043);
                                            FbUserSession fbUserSession6 = C19p.A07;
                                            FbUserSession fbUserSessionA042 = C273418w.A04(C139426fs.A05);
                                            if (pf2A023 != null) {
                                                ArrayMap arrayMap2 = new ArrayMap();
                                                Object objInvoke = -1L;
                                                Object objInvoke2 = objInvoke;
                                                try {
                                                    objInvoke2 = C160297fH.A00.invoke(string16);
                                                } catch (NumberFormatException | IllegalArgumentException unused2) {
                                                }
                                                long jA07 = AnonymousClass001.A07(objInvoke2);
                                                Object objInvoke3 = objInvoke;
                                                try {
                                                    objInvoke3 = C160287fG.A00.invoke(string17);
                                                } catch (NumberFormatException | IllegalArgumentException unused3) {
                                                }
                                                long jA072 = AnonymousClass001.A07(objInvoke3);
                                                try {
                                                    objInvoke = C160277fF.A00.invoke(strValueOf14);
                                                } catch (NumberFormatException | IllegalArgumentException unused4) {
                                                }
                                                long jA073 = AnonymousClass001.A07(objInvoke);
                                                Q83 q83 = Q83.$redex_init_class;
                                                int iOrdinal = pf2A023.ordinal();
                                                if (iOrdinal != 16) {
                                                    if (iOrdinal == 17) {
                                                        arrayMap2.put("VIDEO_CACHE_STATE", A06(C139426fs.A00(jA07, jA072)));
                                                        Long lValueOf = Long.valueOf(jA07);
                                                        if (jA07 != -1 && lValueOf != null) {
                                                            arrayMap2.put("TOTAL_PREFETCH_BYTES_VIDEO", lValueOf);
                                                        }
                                                        Long lValueOf2 = Long.valueOf(jA072);
                                                        if (jA072 != -1 && lValueOf2 != null) {
                                                            arrayMap2.put("NETWORK_PREFETCH_BYTES_VIDEO", lValueOf2);
                                                        }
                                                        Long lValueOf3 = Long.valueOf(jA073);
                                                        if (jA073 != -1 && lValueOf3 != null) {
                                                            arrayMap2.put("DURATION_PREFETCHED_MS_VIDEO", lValueOf3);
                                                        }
                                                        str10 = "BYTES_CALCULATION_ORIGIN_VIDEO";
                                                    }
                                                    zIsEmpty = arrayMap2.isEmpty();
                                                    C139446fu c139446fu5 = C139426fs.A06;
                                                    String strA05 = A05(numA043);
                                                    if (zIsEmpty) {
                                                        C24750yX.A0G(fbUserSessionA042, 0);
                                                        runnableC50191OFz = new RunnableC50191OFz(arrayMap2, c139446fu5, pf2A023, string13, string14, strA05, jA014);
                                                    } else {
                                                        runnableC50191OFz = new RunnableC50179OFn(c139446fu5, pf2A023, string13, string14, strA05, jA014);
                                                    }
                                                    C139446fu.A02(c139446fu5, runnableC50191OFz);
                                                    return;
                                                }
                                                arrayMap2.put("AUDIO_CACHE_STATE", A06(C139426fs.A00(jA07, jA072)));
                                                Long lValueOf4 = Long.valueOf(jA07);
                                                if (jA07 != -1 && lValueOf4 != null) {
                                                    arrayMap2.put("TOTAL_PREFETCH_BYTES_AUDIO", lValueOf4);
                                                }
                                                Long lValueOf5 = Long.valueOf(jA072);
                                                if (jA072 != -1 && lValueOf5 != null) {
                                                    arrayMap2.put("NETWORK_PREFETCH_BYTES_AUDIO", lValueOf5);
                                                }
                                                Long lValueOf6 = Long.valueOf(jA073);
                                                if (jA073 != -1 && lValueOf6 != null) {
                                                    arrayMap2.put("DURATION_PREFETCHED_MS_AUDIO", lValueOf6);
                                                }
                                                str10 = "BYTES_CALCULATION_ORIGIN_AUDIO";
                                                arrayMap2.put(str10, strValueOf15);
                                                zIsEmpty = arrayMap2.isEmpty();
                                                C139446fu c139446fu52 = C139426fs.A06;
                                                String strA052 = A05(numA043);
                                                if (zIsEmpty) {
                                                }
                                                C139446fu.A02(c139446fu52, runnableC50191OFz);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                c2r7 = new C2R7(str11);
                                C2R7.A03(c2r7, map2, true);
                                c2r7.A0E("pigeon_reserved_keyword_module", "video");
                                if ("live_video_segment_download".equals(str11)) {
                                }
                                c111205Ji.A0B.A03(c2r7);
                                C35291fi c35291fi22222222222222 = c111205Ji.A0A;
                                if (C152657Cb.A00 == null) {
                                }
                                C152657Cb.A00.A00.Bf6(c2r7);
                                return;
                            case 406187260:
                                str12 = "vps_http_transfer";
                                if (str11.equals(str12)) {
                                }
                                c2r7 = new C2R7(str11);
                                C2R7.A03(c2r7, map2, true);
                                c2r7.A0E("pigeon_reserved_keyword_module", "video");
                                if ("live_video_segment_download".equals(str11)) {
                                }
                                c111205Ji.A0B.A03(c2r7);
                                C35291fi c35291fi222222222222222 = c111205Ji.A0A;
                                if (C152657Cb.A00 == null) {
                                }
                                C152657Cb.A00.A00.Bf6(c2r7);
                                return;
                            case 556803916:
                                if (str11.equals("player_info")) {
                                    Object obj43 = map2.get(TraceFieldType.VideoId);
                                    String str18 = obj43 instanceof String ? (String) obj43 : null;
                                    Object obj44 = map2.get("annotations");
                                    if (!(obj44 instanceof Map) || (mapA0E = (Map) obj44) == null) {
                                        mapA0E = C05A.A0E();
                                    }
                                    if (str18 == null || mapA0E.isEmpty()) {
                                        return;
                                    }
                                    if (c111205Ji.A0Q) {
                                        c111205Ji.A0O.BiB(str18, mapA0E);
                                    }
                                    if (c111205Ji.A0R) {
                                        C1BN.A09();
                                        if (C52R.A06(c52r2) || AbstractC131976Ja.A00()) {
                                            int iHashCode3 = str18.hashCode();
                                            QuickPerformanceLogger quickPerformanceLogger2 = c52r2.A0F;
                                            quickPerformanceLogger2.markerStart(1900578, iHashCode3);
                                            C52R.A02(c52r2, mapA0E, 1900578, iHashCode3);
                                            quickPerformanceLogger2.markerEnd(1900578, iHashCode3, (short) 2);
                                            C52R.A03(c52r2, (short) 2);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                c2r7 = new C2R7(str11);
                                C2R7.A03(c2r7, map2, true);
                                c2r7.A0E("pigeon_reserved_keyword_module", "video");
                                if ("live_video_segment_download".equals(str11)) {
                                }
                                c111205Ji.A0B.A03(c2r7);
                                C35291fi c35291fi2222222222222222 = c111205Ji.A0A;
                                if (C152657Cb.A00 == null) {
                                }
                                C152657Cb.A00.A00.Bf6(c2r7);
                                return;
                            case 954583480:
                                if (str11.equals("live_video_frame_displayed")) {
                                    c111205Ji = c111205Ji.A0J;
                                    c62112rgA0A = C18O.A0A(C273418w.A03(c111205Ji.A01), "live_video_frame_displayed");
                                    if (!c62112rgA0A.isSampled() || (strA0m2 = C18O.A0m(TraceFieldType.VideoId, map2)) == null) {
                                        return;
                                    }
                                    c62112rgA0A.A7f(TraceFieldType.VideoId, strA0m2);
                                    A09(c62112rgA0A, "stream_id", map2);
                                    A0B(c62112rgA0A, "trace_id", map2, -1L);
                                    C62112rg.A07(c62112rgA0A, TraceFieldType.StreamType, A00(TraceFieldType.StreamType, map2));
                                    A09(c62112rgA0A, Property.SYMBOL_Z_ORDER_SOURCE, map2);
                                    A09(c62112rgA0A, "parent_source", map2);
                                    A09(c62112rgA0A, "event_severity", map2);
                                    A09(c62112rgA0A, TraceFieldType.AdhocEventName, map2);
                                    A0B(c62112rgA0A, "event_creation_time", map2, -1L);
                                    A0B(c62112rgA0A, "event_id", map2, -1L);
                                    Object obj45 = map2.get("metadata");
                                    if (obj45 != null) {
                                        c62112rgA0A.A6Z("metadata", (Map) obj45);
                                        c111205Ji = c111205Ji;
                                    }
                                    networkInfoA0A = ((FbNetworkManager) C273418w.A0D(c111205Ji.A00)).A0A();
                                    if (networkInfoA0A != null) {
                                    }
                                    c62112rgA0A.A7f("connection", typeName);
                                    c62112rgA0A.Beo();
                                    return;
                                }
                                c2r7 = new C2R7(str11);
                                C2R7.A03(c2r7, map2, true);
                                c2r7.A0E("pigeon_reserved_keyword_module", "video");
                                if ("live_video_segment_download".equals(str11)) {
                                }
                                c111205Ji.A0B.A03(c2r7);
                                C35291fi c35291fi22222222222222222 = c111205Ji.A0A;
                                if (C152657Cb.A00 == null) {
                                }
                                C152657Cb.A00.A00.Bf6(c2r7);
                                return;
                            case 1170541624:
                                if (str11.equals("prefetch_task_queue_inserted")) {
                                    if (!c111205Ji.A0S || !map2.containsKey(TraceFieldType.VideoId) || !map2.containsKey("is_followup_prefetch") || !map2.containsKey(TraceFieldType.StreamType)) {
                                        return;
                                    }
                                    Object obj46 = map2.get(TraceFieldType.VideoId);
                                    Object obj47 = map2.get("is_followup_prefetch");
                                    Object obj48 = map2.get(TraceFieldType.StreamType);
                                    if (obj46 == null || obj48 == null) {
                                        return;
                                    }
                                    string3 = obj46.toString();
                                    strValueOf = String.valueOf(obj47);
                                    String string18 = obj48.toString();
                                    boolean z8 = C139426fs.A08;
                                    C24750yX.A0H(strValueOf, 1, string18);
                                    if (!C139426fs.A08) {
                                        return;
                                    }
                                    jA01 = C273418w.A01(C139426fs.A01);
                                    numA04 = A04(string18);
                                    pf2 = Pf2.A0H;
                                    pf2A02 = A02(pf2, numA04);
                                    FbUserSession fbUserSession4222 = C19p.A07;
                                    AbstractC93754aD.A1E(C139426fs.A05);
                                    if (pf2A02 == null) {
                                    }
                                }
                                c2r7 = new C2R7(str11);
                                C2R7.A03(c2r7, map2, true);
                                c2r7.A0E("pigeon_reserved_keyword_module", "video");
                                if ("live_video_segment_download".equals(str11)) {
                                }
                                c111205Ji.A0B.A03(c2r7);
                                C35291fi c35291fi222222222222222222 = c111205Ji.A0A;
                                if (C152657Cb.A00 == null) {
                                }
                                C152657Cb.A00.A00.Bf6(c2r7);
                                return;
                            case 1304925245:
                                str8 = "manifest_misaligned";
                                if (str11.equals(str8)) {
                                }
                                c2r7 = new C2R7(str11);
                                C2R7.A03(c2r7, map2, true);
                                c2r7.A0E("pigeon_reserved_keyword_module", "video");
                                if ("live_video_segment_download".equals(str11)) {
                                }
                                c111205Ji.A0B.A03(c2r7);
                                C35291fi c35291fi2222222222222222222 = c111205Ji.A0A;
                                if (C152657Cb.A00 == null) {
                                }
                                C152657Cb.A00.A00.Bf6(c2r7);
                                return;
                            case 1350333419:
                                str8 = "vps_http_transfer_requested";
                                if (str11.equals(str8)) {
                                }
                                c2r7 = new C2R7(str11);
                                C2R7.A03(c2r7, map2, true);
                                c2r7.A0E("pigeon_reserved_keyword_module", "video");
                                if ("live_video_segment_download".equals(str11)) {
                                }
                                c111205Ji.A0B.A03(c2r7);
                                C35291fi c35291fi22222222222222222222 = c111205Ji.A0A;
                                if (C152657Cb.A00 == null) {
                                }
                                C152657Cb.A00.A00.Bf6(c2r7);
                                return;
                            case 1359155522:
                                if (str11.equals("prefetch_task_queue_start")) {
                                    if (c111205Ji.A0S && map2.containsKey(TraceFieldType.VideoId) && map2.containsKey("is_followup_prefetch") && map2.containsKey(TraceFieldType.StreamType) && map2.containsKey("prefetch_queue_size")) {
                                        Object obj49 = map2.get(TraceFieldType.VideoId);
                                        Object obj50 = map2.get("is_followup_prefetch");
                                        Object obj51 = map2.get(TraceFieldType.StreamType);
                                        Object obj52 = map2.get("prefetch_queue_size");
                                        if (obj49 == null || obj51 == null || obj52 == null) {
                                            return;
                                        }
                                        String string19 = obj49.toString();
                                        String strValueOf16 = String.valueOf(obj50);
                                        String string20 = obj51.toString();
                                        String string21 = obj52.toString();
                                        boolean z9 = C139426fs.A08;
                                        AbstractC93764aE.A0j(1, strValueOf16, string20, string21);
                                        if (C139426fs.A08) {
                                            long jA015 = C273418w.A01(C139426fs.A01);
                                            Integer numA044 = A04(string20);
                                            Pf2 pf2A024 = A02(Pf2.A0B, numA044);
                                            FbUserSession fbUserSession7 = C19p.A07;
                                            FbUserSession fbUserSessionA043 = C273418w.A04(C139426fs.A05);
                                            if (pf2A024 != null) {
                                                C139446fu c139446fu6 = C139426fs.A06;
                                                String strA053 = A05(numA044);
                                                ArrayMap arrayMap3 = new ArrayMap();
                                                Object objInvoke4 = -1;
                                                try {
                                                    objInvoke4 = C160307fI.A00.invoke(string21);
                                                } catch (NumberFormatException | IllegalArgumentException unused5) {
                                                }
                                                arrayMap3.put("PREFETCH_TASK_QUEUE_SIZE_ON_ENQUEUE", Integer.valueOf(AnonymousClass001.A01(objInvoke4)));
                                                C24750yX.A0G(fbUserSessionA043, 0);
                                                C139446fu.A02(c139446fu6, new RunnableC50191OFz(arrayMap3, c139446fu6, pf2A024, string19, strValueOf16, strA053, jA015));
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                c2r7 = new C2R7(str11);
                                C2R7.A03(c2r7, map2, true);
                                c2r7.A0E("pigeon_reserved_keyword_module", "video");
                                if ("live_video_segment_download".equals(str11)) {
                                }
                                c111205Ji.A0B.A03(c2r7);
                                C35291fi c35291fi222222222222222222222 = c111205Ji.A0A;
                                if (C152657Cb.A00 == null) {
                                }
                                C152657Cb.A00.A00.Bf6(c2r7);
                                return;
                            case 1449027423:
                                str8 = "vps_http_transfer_start";
                                if (str11.equals(str8)) {
                                }
                                c2r7 = new C2R7(str11);
                                C2R7.A03(c2r7, map2, true);
                                c2r7.A0E("pigeon_reserved_keyword_module", "video");
                                if ("live_video_segment_download".equals(str11)) {
                                }
                                c111205Ji.A0B.A03(c2r7);
                                C35291fi c35291fi2222222222222222222222 = c111205Ji.A0A;
                                if (C152657Cb.A00 == null) {
                                }
                                C152657Cb.A00.A00.Bf6(c2r7);
                                return;
                            case 2014421094:
                                str8 = "quality_summary";
                                if (str11.equals(str8)) {
                                }
                                c2r7 = new C2R7(str11);
                                C2R7.A03(c2r7, map2, true);
                                c2r7.A0E("pigeon_reserved_keyword_module", "video");
                                if ("live_video_segment_download".equals(str11)) {
                                }
                                c111205Ji.A0B.A03(c2r7);
                                C35291fi c35291fi22222222222222222222222 = c111205Ji.A0A;
                                if (C152657Cb.A00 == null) {
                                }
                                C152657Cb.A00.A00.Bf6(c2r7);
                                return;
                            default:
                                c2r7 = new C2R7(str11);
                                C2R7.A03(c2r7, map2, true);
                                c2r7.A0E("pigeon_reserved_keyword_module", "video");
                                if ("live_video_segment_download".equals(str11)) {
                                }
                                c111205Ji.A0B.A03(c2r7);
                                C35291fi c35291fi222222222222222222222222 = c111205Ji.A0A;
                                if (C152657Cb.A00 == null) {
                                }
                                C152657Cb.A00.A00.Bf6(c2r7);
                                return;
                        }
                    }
                });
            }
            if (reqContextA04 != null) {
                reqContextA04.close();
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                C0GM.A00(reqContextA04, th);
                throw th2;
            }
        }
    }

    @Override // p000X.InterfaceC90424Jx
    public void AVq(C476527w c476527w) {
        C24750yX.A0G(c476527w, 0);
        c476527w.A00(62);
        c476527w.A00(63);
        c476527w.A00(51);
        c476527w.A00(56);
        c476527w.A00(60);
        c476527w.A00(61);
        c476527w.A00(52);
        c476527w.A00(53);
    }

    /* JADX WARN: Removed duplicated region for block: B:222:0x0097  */
    @Override // p000X.InterfaceC90424Jx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void AVr(C4GI c4gi) {
        int i;
        ExecutorService executorService;
        Runnable runnableC21600ASy;
        int i2;
        final boolean z;
        C24750yX.A0G(c4gi, 0);
        FbUserSession fbUserSession = C19p.A07;
        C0M4 c0m4 = this.A0G.A00;
        FbUserSession fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) c0m4.get());
        int iAVp = c4gi.AVp();
        if (iAVp == 62) {
            C139676gH c139676gH = (C139676gH) c4gi;
            C24750yX.A0G(c139676gH, 0);
            final C139656gF c139656gF = c139676gH.A00;
            ExecutorService executorService2 = this.A0P;
            if (executorService2 != null) {
                executorService2.execute(new Runnable() { // from class: X.6gI
                    public static final String __redex_internal_original_name = "VideoPerformanceTracking$logVpsHttpTransferEvent$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        String str;
                        Map map;
                        List list;
                        C111265Jo c111265Jo = this.A00;
                        Map map2 = c111265Jo.A09;
                        if (map2 == null || map2.size() <= 0) {
                            return;
                        }
                        C139656gF c139656gF2 = c139656gF;
                        if (c139656gF2.isPrefetch || (str = c139656gF2.videoId) == null || (map = c111265Jo.A09) == null || !map.containsKey(str) || (list = (List) map.get(c139656gF2.videoId)) == null) {
                            return;
                        }
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            InterfaceC164327ly interfaceC164327ly = (InterfaceC164327ly) ((Reference) it.next()).get();
                            if (interfaceC164327ly != null) {
                                interfaceC164327ly.CjF(c139656gF2);
                            }
                        }
                    }
                });
            }
            if (c139656gF.url == null || (i2 = c139656gF.readBytesLength) <= 0 || c139656gF.cacheType != EnumC139586g8.NOT_CACHED) {
                return;
            }
            long j = c139656gF.transferEndDurationMs - c139656gF.transferStartDurationMs;
            if (!c139656gF.isChunkedTransfer) {
                if (j > 0) {
                    this.A0E.A00.A02((i2 * ChannelHealthAppHttpProberPluginPostmailbox.PROBE_TIMEOUT_MS) / j, this.A0D.now(), (int) Math.sqrt(i2));
                }
                if (!"LocalSocketProxyDataSource".equals(c139656gF.dataSourceFactory)) {
                    this.A0F.A00(c139656gF.readBytesLength, j);
                }
            }
            FbNetworkManager fbNetworkManager = this.A0C;
            NetworkInfo networkInfoA0A = fbNetworkManager.A0A();
            String str = c139656gF.exceptionMessage;
            if (str == null || str.length() == 0) {
                final long j2 = c139656gF.readBytesLength;
                if (networkInfoA0A != null) {
                    z = networkInfoA0A.getType() == 1;
                }
                final boolean zA0Q = fbNetworkManager.A0Q();
                C111195Jh c111195Jh = this.A0L;
                c111195Jh.A06("downloaded", j2);
                c111195Jh.A06("served", j2);
                Runnable runnable = new Runnable() { // from class: X.6kh
                    public static final String __redex_internal_original_name = "VideoPerformanceTracking$accumulateBytes$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C111265Jo c111265Jo = this.A01;
                        long j3 = c111265Jo.A00;
                        long j4 = j2;
                        c111265Jo.A00 = j3 + j4;
                        if (!z) {
                            c111265Jo.A02 += j4;
                        } else if (zA0Q) {
                            c111265Jo.A01 += j4;
                        }
                        C111265Jo.A00(c111265Jo);
                    }
                };
                synchronized (this) {
                    List list = this.A08;
                    if (list != null) {
                        list.add(runnable);
                    } else {
                        runnable.run();
                    }
                }
                return;
            }
            return;
        }
        if (iAVp == 63) {
            throw AnonymousClass001.A0R("mVideoPlayerWarningEvent");
        }
        if (iAVp == 51) {
            C158547c8 c158547c8 = (C158547c8) c4gi;
            C24750yX.A0G(c158547c8, 0);
            P5M p5m = c158547c8.A00;
            C52R c52r = this.A0M;
            C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A05(65552));
            if (C52R.A06(c52r) && (!p5m.isAudioAbrDecision || !C24750yX.areEqual(p5m.decisionReasons, EnumC52239Phj.A09.shortName))) {
                int iHashCode = p5m.videoId.hashCode();
                QuickPerformanceLogger quickPerformanceLogger = c52r.A0F;
                quickPerformanceLogger.markerStart(1900580, iHashCode);
                ImmutableMap.Builder builderA0O = C18O.A0O();
                builderA0O.put("time_ms", String.valueOf(p5m.timeMs));
                builderA0O.put(TraceFieldType.VideoId, p5m.videoId);
                builderA0O.put("player_id", String.valueOf(p5m.playerId));
                builderA0O.put("is_live", String.valueOf(p5m.isLive));
                builderA0O.put("video_position_ms", String.valueOf(p5m.videoPositionMs));
                builderA0O.put("buffer_duration_ms", String.valueOf(p5m.bufferDurationMs));
                builderA0O.put("segment_start_ms", String.valueOf(p5m.segmentStartMs));
                builderA0O.put("segment_duration_ms", String.valueOf(p5m.segmentDurationMs));
                builderA0O.put("bandwidth_estimate", String.valueOf(p5m.bandwidthEstimate));
                builderA0O.put("current_bitrate", String.valueOf(p5m.currentBitrate));
                builderA0O.put("next_bitrate", String.valueOf(p5m.nextBitrate));
                builderA0O.put("constraint_bitrate", String.valueOf(p5m.constraintFormatBitrate));
                builderA0O.put("decision_reasons", p5m.decisionReasons);
                builderA0O.put("constraint_width", String.valueOf(p5m.constraintWidth));
                builderA0O.put("constraint_reasons", p5m.constraintReasons);
                builderA0O.put("format_bandwidth_estimates", p5m.formatBandwidthEstimates);
                builderA0O.put("is_prefetch", String.valueOf(p5m.isPrefetch));
                builderA0O.put("is_buffer_falling", String.valueOf(p5m.isBufferFalling));
                builderA0O.put("bandwidth_confidence_pct", String.valueOf(p5m.bandwidthConfidencePct));
                builderA0O.put("bandwidth_estimate_confidence_based", String.valueOf(p5m.bandwidthEstimateConfBased));
                builderA0O.put("min_viewport_dimension", String.valueOf(p5m.minViewportDimension));
                builderA0O.put("format_mos", String.valueOf(p5m.formatMos));
                builderA0O.put("is_audio", String.valueOf(p5m.isAudioAbrDecision));
                builderA0O.put("is_wifi", String.valueOf(p5m.isWifi));
                builderA0O.put("is_latency_sensitive_broadcast", String.valueOf(p5m.isLatencySensitiveBroadcast));
                builderA0O.put("max_next_bitrate", String.valueOf(p5m.maxNextBitrate));
                builderA0O.put("next_effective_bitrate", String.valueOf(p5m.nextEffectiveBitrate));
                builderA0O.put("playback_speed", String.valueOf(p5m.playbackSpeed));
                String str2 = p5m.playerOrigin;
                if (str2 != null) {
                    builderA0O.put("player_origin", str2);
                }
                String str3 = p5m.currentQualityLabel;
                if (str3 != null) {
                    builderA0O.put("current_quality_label", str3);
                }
                String str4 = p5m.nextQualityLabel;
                if (str4 != null) {
                    builderA0O.put("next_quality_label", str4);
                }
                String str5 = p5m.highestFormatQualityLabelFromManifest;
                if (str5 != null) {
                    builderA0O.put("highest_quality_label_from_manifest", str5);
                }
                String str6 = p5m.constraintFormatQualityLabel;
                if (str6 != null) {
                    builderA0O.put("constraint_quality_label", str6);
                }
                String str7 = p5m.dataConnectionQuality;
                if (str7 != null) {
                    builderA0O.put("data_connection_quality", str7);
                }
                String str8 = p5m.fbEncodingTag;
                if (str8 != null) {
                    builderA0O.put("encoding_tag", str8);
                }
                String str9 = p5m.fbTagsetUsed;
                if (str9 != null) {
                    builderA0O.put("tagset", str9);
                }
                String str10 = p5m.fbManifestExperiment;
                if (str10 != null) {
                    builderA0O.put("manifest_exp", str10);
                }
                String str11 = p5m.fbManifestTimestamp;
                if (str11 != null) {
                    builderA0O.put("manifest_time", str11);
                }
                String str12 = p5m.decisionReasonDetails;
                if (str12 != null) {
                    builderA0O.put("decision_reason_details", str12);
                }
                C127125yt c127125yt = (C127125yt) ((C60252oL) C273418w.A0D(((C157027Xn) C273418w.A0D(c52r.A0E)).A00)).mAppNetSessionIdInfo.get();
                if (c127125yt != null) {
                    builderA0O.put("app_net_session_transaction_id", c127125yt.A06);
                    builderA0O.put("app_net_session_connection_id", c127125yt.A03);
                    builderA0O.put("app_net_session_user_session_id", c127125yt.A07);
                    builderA0O.put("app_net_session_network_logging_id", c127125yt.A05);
                }
                String str13 = p5m.vpSessionId;
                if (str13 != null) {
                    builderA0O.put("vp_session_id", str13);
                }
                C52R.A02(c52r, AbstractC93744aC.A0R(builderA0O), 1900580, iHashCode);
                quickPerformanceLogger.markerEnd(1900580, iHashCode, (short) 2);
                if (!C24750yX.areEqual(p5m.videoId, c52r.A0N)) {
                    c52r.A0N = p5m.videoId;
                    c52r.A0P = false;
                    c52r.A0O = false;
                }
                if ((!p5m.isAudioAbrDecision && !c52r.A0P) || (p5m.isAudioAbrDecision && !c52r.A0O)) {
                    C09U c09uA00 = C09T.A00(p5m.formats);
                    while (c09uA00.hasNext()) {
                        C6PD c6pd = (C6PD) c09uA00.next();
                        int iHashCode2 = AbstractC10760Rg.A0Z(p5m.videoId, c6pd.f385id).hashCode();
                        quickPerformanceLogger.markerStart(1900582, iHashCode2);
                        String str14 = c6pd.f385id;
                        String str15 = p5m.videoId;
                        int i3 = c6pd.bitrate;
                        int i4 = c6pd.width;
                        int i5 = c6pd.height;
                        boolean z2 = c6pd.fbIsHvqLandscape;
                        boolean z3 = c6pd.fbIsHvqPortrait;
                        boolean z4 = c6pd.fbAvoidOnCellularForUnintentionalView;
                        boolean z5 = c6pd.fbAvoidOnCellularForIntentionalView;
                        boolean z6 = c6pd.fbAvoidOnCellularDataSaverForUnintentionalView;
                        boolean z7 = c6pd.fbAvoidOnCellularDataSaverForIntentionalView;
                        boolean z8 = c6pd.fbAvoidOnABRForUnintentionalView;
                        boolean z9 = c6pd.fbAvoidOnABRForIntentionalView;
                        String str16 = c6pd.fbQualityLabel;
                        String str17 = c6pd.fbPlaybackResolutionMos;
                        String str18 = c6pd.fbPlaybackResolutionMosConfidence;
                        String str19 = c6pd.fbPlaybackResolutionCsvqm;
                        String str20 = c6pd.fbUnifiedUploadResolutionMos;
                        long j3 = p5m.playerId;
                        String str21 = p5m.vpSessionId;
                        boolean z10 = p5m.isAudioAbrDecision;
                        boolean zEndsWith = c6pd.fbIsDefaultFormat;
                        int i6 = c6pd.fbMaxBandwidth;
                        HashMap mapA0w = AnonymousClass001.A0w();
                        if (!z10) {
                            zEndsWith = str14.endsWith("vd");
                        }
                        AbstractC93734aB.A1V("is_audio", mapA0w, z10);
                        mapA0w.put("time_ms", Long.toString(System.currentTimeMillis()));
                        mapA0w.put(TraceFieldType.VideoId, str15);
                        mapA0w.put("format_id", str14);
                        AbstractC93744aC.A1O(TraceFieldType.Bitrate, mapA0w, i3);
                        AbstractC93744aC.A1O(Property.ICON_TEXT_FIT_WIDTH, mapA0w, i4);
                        AbstractC93744aC.A1O(Property.ICON_TEXT_FIT_HEIGHT, mapA0w, i5);
                        AbstractC93734aB.A1V("default", mapA0w, zEndsWith);
                        AbstractC93744aC.A1O("fb_max_bandwidth", mapA0w, i6);
                        AbstractC93734aB.A1V("hvq_landscape", mapA0w, z2);
                        AbstractC93734aB.A1V("hvq_portrait", mapA0w, z3);
                        AbstractC93734aB.A1V("avoid_on_cell", mapA0w, z4);
                        AbstractC93734aB.A1V("avoid_on_cell_intentional", mapA0w, z5);
                        AbstractC93734aB.A1V("avoid_on_cell_datasaver", mapA0w, z6);
                        AbstractC93734aB.A1V("avoid_on_cell_datasaver_intentional", mapA0w, z7);
                        AbstractC93734aB.A1V("avoid_on_abr", mapA0w, z8);
                        AbstractC93734aB.A1V("avoid_on_abr_intentional", mapA0w, z9);
                        if (str16 != null) {
                            mapA0w.put("quality_label", str16);
                        }
                        if (str17 != null) {
                            mapA0w.put("mos", str17.replaceAll(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, ";"));
                        }
                        if (str18 != null) {
                            mapA0w.put("mos_confidence", str18);
                        }
                        if (str19 != null) {
                            mapA0w.put("mos_csvqm", str19.replaceAll(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, ";"));
                        }
                        if (str20 != null) {
                            mapA0w.put("upload_mos", str20.replaceAll(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, ";"));
                        }
                        mapA0w.put("player_id", Long.toString(j3));
                        mapA0w.put("vp_session_id", str21);
                        C52R.A02(c52r, mapA0w, 1900582, iHashCode2);
                        quickPerformanceLogger.markerEnd(1900582, iHashCode2, (short) 2);
                    }
                    if (p5m.isAudioAbrDecision) {
                        c52r.A0O = true;
                    } else {
                        c52r.A0P = true;
                    }
                }
            }
            executorService = this.A0P;
            if (executorService == null) {
                return;
            } else {
                runnableC21600ASy = new RunnableC21600ASy(this, p5m);
            }
        } else {
            if (iAVp != 56) {
                if (iAVp == 60) {
                    C6PQ c6pq = (C6PQ) c4gi;
                    C24750yX.A0G(c6pq, 0);
                    C6PP c6pp = c6pq.A00;
                    FbUserSession fbUserSessionA062 = C1BN.A06((InterfaceC90234Iy) c0m4.get());
                    C52R c52r2 = this.A0M;
                    C24750yX.A0G(fbUserSessionA062, 0);
                    if (C52R.A06(c52r2) && c52r2.A0J) {
                        C52T c52t = c52r2.A0G;
                        int i7 = c6pp.codecInstanceId;
                        C6PN c6pn = c6pp.action;
                        switch (c6pn.ordinal()) {
                            case 0:
                            case 2:
                                c52t.A00.markerStart(1909004, i7, c6pp.timeMs, TimeUnit.MILLISECONDS);
                                C52T.A01(c52t, C52T.A00(c6pp), i7);
                                return;
                            case 1:
                            case 4:
                                c52t.A00.markerPoint(1909004, i7, c6pn.name(), c6pp.timeMs, TimeUnit.MILLISECONDS);
                                return;
                            case 3:
                            case 5:
                                C52T.A01(c52t, C52T.A00(c6pp), i7);
                                c52t.A00.markerEnd(1909004, i7, (short) 2, c6pp.timeMs, TimeUnit.MILLISECONDS);
                                return;
                            default:
                                throw AnonymousClass002.A05(c6pn, "Unsupported action: ", AnonymousClass001.A0k());
                        }
                    }
                    return;
                }
                if (iAVp == 61) {
                    C24750yX.A0G(null, 0);
                    throw C0RU.createAndThrow();
                }
                if (iAVp == 52) {
                    C158557c9 c158557c9 = (C158557c9) c4gi;
                    C24750yX.A0G(c158557c9, 0);
                    try {
                        C47P c47p = new C47P();
                        P5J p5j = c158557c9.A00;
                        Object objA0N = c47p.A0N(new AbstractC64452vz<Map<String, ? extends Object>>() { // from class: X.7MI
                        }, p5j.extraData);
                        C24750yX.A0C(objA0N);
                        String str22 = p5j.eventName;
                        C24750yX.A0B(str22);
                        A02(str22, (Map) objA0N);
                        return;
                    } catch (IOException unused) {
                        return;
                    }
                }
                if (iAVp == 53) {
                    C158567cA c158567cA = (C158567cA) c4gi;
                    C18O.A1K(fbUserSessionA06, 0, c158567cA);
                    C111215Jj c111215Jj = this.A0N;
                    P5H p5h = c158567cA.A00;
                    C02M.A05("CacheInstrumentationEventHandler.handleEventBatch", -1461729379);
                    try {
                        if (c111215Jj.A07.get()) {
                            ((ExecutorService) C273418w.A0D(c111215Jj.A05)).execute(new RunnableC54926RTf(fbUserSessionA06, c111215Jj, p5h));
                            i = 2051986568;
                        } else {
                            i = 1148859614;
                        }
                        C02M.A00(i);
                        return;
                    } catch (Throwable th) {
                        C02M.A00(-1471536275);
                        throw th;
                    }
                }
                return;
            }
            C132216Jz c132216Jz = (C132216Jz) c4gi;
            C24750yX.A0G(c132216Jz, 0);
            final C132196Jx c132196Jx = c132216Jz.A00;
            executorService = this.A0P;
            if (executorService == null) {
                return;
            } else {
                runnableC21600ASy = new Runnable() { // from class: X.6K0
                    public static final String __redex_internal_original_name = "VideoPerformanceTracking$logLatencyDecisionEvent$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C132196Jx c132196Jx2;
                        String str23;
                        Map map;
                        List list2;
                        C111265Jo c111265Jo = this.A00;
                        Map map2 = c111265Jo.A09;
                        if (map2 == null || map2.size() <= 0 || (str23 = (c132196Jx2 = c132196Jx).videoId) == null || (map = c111265Jo.A09) == null || !map.containsKey(str23) || (list2 = (List) map.get(c132196Jx2.videoId)) == null) {
                            return;
                        }
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            InterfaceC164327ly interfaceC164327ly = (InterfaceC164327ly) ((Reference) it.next()).get();
                            if (interfaceC164327ly != null) {
                                interfaceC164327ly.CjI(c132196Jx2);
                            }
                        }
                    }
                };
            }
        }
        executorService.execute(runnableC21600ASy);
    }
}
