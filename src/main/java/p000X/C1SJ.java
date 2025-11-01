package p000X;

import android.app.Activity;
import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.time.RealtimeSinceBootClock;
import com.facebook.device.resourcemonitor.DataUsageBytes;
import com.facebook.inject.FbInjector;
import com.facebook.memory.fbmemorymanager.FBMemoryManager;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicksilver.QuicksilverActivity;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.google.common.base.Optional;
import com.meta.analytics.dsp.correlation.p126fb.impl.FbDspCorrelationManagerImpl;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.Stack;

@Deprecated
/* renamed from: X.1SJ */
/* loaded from: classes2.dex */
public final class C1SJ {
    public long A00;
    public C1SW A01;
    public C1SW A02;
    public C1SW A03;
    public int A04;
    public C55692eI A05;
    public C55692eI A06;
    public C1SW A07;
    public C1SW A08;
    public C1SW A09;
    public C1SW A0A;
    public C1SW A0B;
    public C1SW A0C;
    public C1SW A0D;
    public DataUsageBytes A0E;
    public final C0M4 A0N;
    public final Map A0P;
    public final Map A0Q;
    public final C0M4 A0R;
    public final C0M4 A0S;
    public final C0M4 A0T;
    public final C0M4 A0U;
    public final C0M4 A0c;
    public final List A0g;
    public final Set A0h;
    public final C0M4 A0Y = new C271818c(16812);
    public final C0M4 A0M = new C271818c(49154);
    public final C0M4 A0Z = new C271818c(16813);
    public final C0M4 A0L = new C271818c(49564);
    public final C0M4 A0K = new C271818c(16620);
    public final C0M4 A0F = new C271818c(131160);
    public final C0M4 A0b = new C271918d(16425);
    public final C0M4 A0f = new C271818c(16424);
    public final C0M4 A0J = new C271818c(16721);
    public final C0M4 A0G = new C271818c(16795);
    public final C0M4 A0e = new C271918d(131137);
    public final C0M4 A0W = new C271818c(67713);
    public final C0M4 A0O = new C271818c(65723);
    public final C0M4 A0I = new C271818c(49576);
    public final C0M4 A0V = new C271818c(16814);
    public final C0M4 A0a = new C271818c(16816);
    public final C0M4 A0d = new C271818c(65865);
    public final C0M4 A0X = new C271818c(65864);
    public final C0M4 A0H = new C271818c(131140);

    public C1SJ() {
        C271818c c271818c = new C271818c(67292);
        this.A0N = c271818c;
        this.A0c = new C271918d(65923);
        this.A0R = new C271818c(66150);
        this.A0S = new C271818c(66151);
        this.A0T = new C271818c(66005);
        this.A0U = new C271818c(67636);
        HashSet hashSet = new HashSet();
        this.A0h = hashSet;
        this.A0Q = new HashMap();
        this.A0g = new ArrayList();
        this.A01 = new C1SW(null);
        this.A09 = new C1SW(null);
        this.A07 = new C1SW(null);
        this.A08 = new C1SW(null);
        this.A0B = new C1SW(null);
        this.A0C = new C1SW(null);
        this.A0A = new C1SW(null);
        this.A0D = new C1SW(null);
        this.A02 = new C1SW(null);
        this.A03 = new C1SW(null);
        this.A0P = Collections.synchronizedMap(new HashMap());
        this.A04 = 0;
        if (((C1SY) c271818c.get()).A05) {
            return;
        }
        Set setA02 = C272118f.A02(123);
        Set setA0A = AbstractC272018e.A0A(85);
        hashSet.addAll(setA02);
        hashSet.addAll(setA0A);
    }

    private C140036gw A00() {
        C140036gw c140036gw = new C140036gw();
        c140036gw.A00 = ((InterfaceC17960lN) this.A0F.get()).now();
        C19510oB.A02();
        return c140036gw;
    }

    public static Object A01(C55642eD c55642eD, Object obj) {
        Fragment fragment;
        if (c55642eD.A00 == obj) {
            return c55642eD.A01;
        }
        Object obj2 = obj;
        while ((obj2 instanceof InterfaceC55672eG) && (fragment = ((QuicksilverActivity) ((InterfaceC55672eG) obj2)).A01) != null) {
            obj2 = fragment;
        }
        c55642eD.A00 = obj;
        c55642eD.A01 = obj2;
        return obj2;
    }

    public static String A02(Object obj) {
        String strA00;
        if (obj != null) {
            if (obj instanceof InterfaceC48512Bs) {
                InterfaceC48512Bs interfaceC48512Bs = (InterfaceC48512Bs) obj;
                if (!TextUtils.isEmpty(interfaceC48512Bs.B0w())) {
                    return interfaceC48512Bs.B0w();
                }
            }
            strA00 = C03T.A00(obj.getClass());
        } else {
            strA00 = null;
        }
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        if (strA00 == null) {
            return strA00;
        }
        if (!strA00.equals("InboxActivity") && !strA00.equals("MsysThreadViewActivity") && !strA00.equals(C34251de.__redex_internal_original_name) && !strA00.equals("thread_act")) {
            return strA00;
        }
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
        return (mobileConfigUnsafeContext.Ac4(36315906993367435L) || mobileConfigUnsafeContext.Ac4(36319261363354755L)) ? XplatRemoteAsset.UNKNOWN : strA00;
    }

    /* JADX WARN: Code restructure failed: missing block: B:167:0x0119, code lost:
    
        if (r11 != false) goto L168;
     */
    /* JADX WARN: Removed duplicated region for block: B:151:0x00e8 A[Catch: all -> 0x01a2, TryCatch #0 {all -> 0x01a2, blocks: (B:103:0x0011, B:105:0x0019, B:107:0x0021, B:109:0x0029, B:128:0x0088, B:111:0x0031, B:113:0x004d, B:115:0x0059, B:117:0x0061, B:119:0x0069, B:121:0x006f, B:123:0x0075, B:125:0x007b, B:169:0x0120, B:171:0x0126, B:173:0x012e, B:175:0x0136, B:177:0x013c, B:179:0x0142, B:181:0x0148, B:183:0x0157, B:184:0x015b, B:185:0x0172, B:187:0x0181, B:168:0x011b, B:129:0x0098, B:131:0x00a8, B:136:0x00b9, B:138:0x00c1, B:140:0x00c7, B:145:0x00d4, B:147:0x00da, B:148:0x00df, B:151:0x00e8, B:153:0x00f0, B:155:0x00f6, B:157:0x00fc, B:162:0x010e, B:159:0x0102, B:189:0x0188), top: B:195:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x011b A[Catch: all -> 0x01a2, TryCatch #0 {all -> 0x01a2, blocks: (B:103:0x0011, B:105:0x0019, B:107:0x0021, B:109:0x0029, B:128:0x0088, B:111:0x0031, B:113:0x004d, B:115:0x0059, B:117:0x0061, B:119:0x0069, B:121:0x006f, B:123:0x0075, B:125:0x007b, B:169:0x0120, B:171:0x0126, B:173:0x012e, B:175:0x0136, B:177:0x013c, B:179:0x0142, B:181:0x0148, B:183:0x0157, B:184:0x015b, B:185:0x0172, B:187:0x0181, B:168:0x011b, B:129:0x0098, B:131:0x00a8, B:136:0x00b9, B:138:0x00c1, B:140:0x00c7, B:145:0x00d4, B:147:0x00da, B:148:0x00df, B:151:0x00e8, B:153:0x00f0, B:155:0x00f6, B:157:0x00fc, B:162:0x010e, B:159:0x0102, B:189:0x0188), top: B:195:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0172 A[Catch: all -> 0x01a2, TryCatch #0 {all -> 0x01a2, blocks: (B:103:0x0011, B:105:0x0019, B:107:0x0021, B:109:0x0029, B:128:0x0088, B:111:0x0031, B:113:0x004d, B:115:0x0059, B:117:0x0061, B:119:0x0069, B:121:0x006f, B:123:0x0075, B:125:0x007b, B:169:0x0120, B:171:0x0126, B:173:0x012e, B:175:0x0136, B:177:0x013c, B:179:0x0142, B:181:0x0148, B:183:0x0157, B:184:0x015b, B:185:0x0172, B:187:0x0181, B:168:0x011b, B:129:0x0098, B:131:0x00a8, B:136:0x00b9, B:138:0x00c1, B:140:0x00c7, B:145:0x00d4, B:147:0x00da, B:148:0x00df, B:151:0x00e8, B:153:0x00f0, B:155:0x00f6, B:157:0x00fc, B:162:0x010e, B:159:0x0102, B:189:0x0188), top: B:195:0x0011 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A03(final Context context, final C55642eD c55642eD, final InterfaceC83863v3 interfaceC83863v3, final FbUserSession fbUserSession, final String str, final String str2, final String str3, final Map map) {
        final C140036gw c140036gwA00;
        C02M.A05("NavigationLogger.reportNavigationEventMaybeAsync", -1011389340);
        boolean zAc4 = false;
        if (str != null && str2 != null) {
            try {
                if ((str2.startsWith("thread_act") || str2.startsWith("thread_open")) && (str.equals("tab_INBOX") || str.equals("thread_list"))) {
                    zAc4 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342160419452039679L);
                }
            } catch (Throwable th) {
                C02M.A00(442974702);
                throw th;
            }
        }
        if (((C1CI) this.A0f.get()).A0A()) {
            InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
            if (str2 == null || !(str2.equals("live_video_composer") || str2.equals("mib_thread_view_inbox") || ((str2.equals("unified_video_player") || str2.equals("reels_tab") || str2.equals("warion_vdd_feed")) && C18N.A1X(interfaceC90164IoA08, 36318745972193503L)))) {
                HashMap map2 = new HashMap();
                map2.putAll(map);
                if (!map2.containsKey("tab_dest_name") || !map2.get("tab_dest_name").equals("Notifications")) {
                    if (interfaceC83863v3 != null && (str2 == null || XplatRemoteAsset.UNKNOWN.equals(str2))) {
                        String strAYw = interfaceC83863v3.AYw();
                        if (strAYw == null || !strAYw.equals("mib_inbox_INBOX")) {
                            if (strAYw == null) {
                                if ("fb_shorts_viewer_activity".equals(strAYw) || ((("unified_video_player".equals(strAYw) || "reels_tab".equals(strAYw) || "warion_vdd_feed".equals(strAYw)) && C18N.A1X(interfaceC90164IoA08, 36318745972193503L)) || "fb_stories".equals(strAYw))) {
                                }
                                c140036gwA00 = A00();
                                ((C4C8) this.A0b.get()).Chn(new Runnable() { // from class: X.6jE
                                    public static final String __redex_internal_original_name = "NavigationLogger$3";

                                    @Override // java.lang.Runnable
                                    public void run() {
                                        C1SJ c1sj = this;
                                        FbUserSession fbUserSession2 = fbUserSession;
                                        InterfaceC83863v3 interfaceC83863v32 = interfaceC83863v3;
                                        Context context2 = context;
                                        String str4 = str;
                                        String str5 = str2;
                                        String str6 = str3;
                                        Map map3 = map;
                                        c1sj.A0B(context2, c55642eD, c140036gwA00, interfaceC83863v32, fbUserSession2, str4, str5, str6, map3, true);
                                    }
                                });
                            } else {
                                if ("fb_stories".equals(strAYw)) {
                                    this.A0H.get();
                                }
                                if ("reels_creation".equals(strAYw)) {
                                }
                            }
                        }
                    }
                }
                if (!zAc4) {
                    c140036gwA00 = A00();
                } else if (interfaceC83863v3 != null) {
                    String strAYw2 = interfaceC83863v3.AYw();
                    c140036gwA00 = ((str2 == null || XplatRemoteAsset.UNKNOWN.equals(str2)) && ("fb_shorts_viewer_activity".equals(strAYw2) || (("unified_video_player".equals(strAYw2) || "reels_tab".equals(strAYw2) || "warion_vdd_feed".equals(strAYw2)) && C18N.A1X(C1CO.A08(), 36318745972193503L)))) ? A00() : C18N.A1X(C1CO.A08(), 36313536172006690L) ? A00() : null;
                }
                ((C4C8) this.A0b.get()).Chn(new Runnable() { // from class: X.6jE
                    public static final String __redex_internal_original_name = "NavigationLogger$3";

                    @Override // java.lang.Runnable
                    public void run() {
                        C1SJ c1sj = this;
                        FbUserSession fbUserSession2 = fbUserSession;
                        InterfaceC83863v3 interfaceC83863v32 = interfaceC83863v3;
                        Context context2 = context;
                        String str4 = str;
                        String str5 = str2;
                        String str6 = str3;
                        Map map3 = map;
                        c1sj.A0B(context2, c55642eD, c140036gwA00, interfaceC83863v32, fbUserSession2, str4, str5, str6, map3, true);
                    }
                });
            } else {
                if (!zAc4) {
                }
                ((C4C8) this.A0b.get()).Chn(new Runnable() { // from class: X.6jE
                    public static final String __redex_internal_original_name = "NavigationLogger$3";

                    @Override // java.lang.Runnable
                    public void run() {
                        C1SJ c1sj = this;
                        FbUserSession fbUserSession2 = fbUserSession;
                        InterfaceC83863v3 interfaceC83863v32 = interfaceC83863v3;
                        Context context2 = context;
                        String str4 = str;
                        String str5 = str2;
                        String str6 = str3;
                        Map map3 = map;
                        c1sj.A0B(context2, c55642eD, c140036gwA00, interfaceC83863v32, fbUserSession2, str4, str5, str6, map3, true);
                    }
                });
            }
        } else {
            A0B(context, c55642eD, null, interfaceC83863v3, fbUserSession, str, str2, str3, map, true);
        }
        C02M.A00(1964874651);
    }

    public static void A04(C140036gw c140036gw, C1SJ c1sj, FbUserSession fbUserSession, String str, String str2, Map map) {
        C02M.A05("NavigationLogger.reportNavigationEvent", 1106982289);
        try {
            c1sj.A0B(null, new C55642eD(), c140036gw, null, fbUserSession, str, str2, null, map, false);
            C02M.A00(-171587719);
        } catch (Throwable th) {
            C02M.A00(-617293160);
            throw th;
        }
    }

    public String A05() {
        String str;
        if (((C1SY) this.A0N.get()).A05) {
            return null;
        }
        C55582e5 c55582e5 = (C55582e5) this.A0Z.get();
        synchronized (AbstractC55552e2.A00) {
            str = (String) c55582e5.A00.A00();
        }
        return str;
    }

    public void A06(Activity activity, FbUserSession fbUserSession) {
        C02M.A05("NavigationLogger.reportActivityPaused", -762550296);
        try {
            ((C31331Si) this.A0K.get()).A03(activity, fbUserSession);
            C02M.A00(529948228);
        } catch (Throwable th) {
            C02M.A00(-401128065);
            throw th;
        }
    }

    public void A07(Activity activity, FbUserSession fbUserSession) {
        C02M.A05("NavigationLogger.reportActivityResumed", 965646789);
        try {
            ((C31331Si) this.A0K.get()).A02(activity, fbUserSession);
            if (!(activity instanceof InterfaceC55632eC) && (!(activity instanceof InterfaceC55562e3) || !((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36316559827807459L))) {
                C02M.A05("NavigationLogger.reportNavigationEvent", -397745382);
                try {
                    A08(activity, fbUserSession, null, null, null, null);
                    C02M.A00(-1176854149);
                } catch (Throwable th) {
                    C02M.A00(1769191962);
                    throw th;
                }
            }
            C02M.A00(1485312350);
        } catch (Throwable th2) {
            C02M.A00(-1912241675);
            throw th2;
        }
    }

    public void A08(Activity activity, FbUserSession fbUserSession, String str, String str2, String str3, Map map) {
        Context context = activity;
        if (((C1SY) this.A0N.get()).A05) {
            return;
        }
        HashMap map2 = new HashMap();
        if (map != null) {
            map2.putAll(map);
        }
        C55642eD c55642eD = new C55642eD();
        if (activity != null && !(activity instanceof InterfaceC83863v3)) {
            Object objA01 = A01(c55642eD, activity);
            if (objA01 != null) {
                map2.put("dest_module_class", A02(objA01));
            }
            map2.put("dest_fragment_hash", Integer.valueOf(activity.hashCode()));
            context = null;
        }
        A03(context, c55642eD, context, fbUserSession, str, str2, str3, map2);
    }

    public void A09(Context context, Fragment fragment, FbUserSession fbUserSession) {
        A0A(context, fragment, fbUserSession, null, null, null);
    }

    public void A0A(Context context, Fragment fragment, FbUserSession fbUserSession, String str, String str2, Map map) {
        Object obj = fragment;
        if (((C1SY) this.A0N.get()).A05) {
            return;
        }
        HashMap map2 = new HashMap();
        if (map != null) {
            map2.putAll(map);
        }
        C55642eD c55642eD = new C55642eD();
        if (fragment != null && !(fragment instanceof InterfaceC83863v3)) {
            Object objA01 = A01(c55642eD, fragment);
            if (objA01 != null) {
                map2.put("dest_module_class", A02(objA01));
            }
            map2.put("dest_fragment_hash", C18O.A0Y(fragment));
            obj = null;
        }
        A03(context, c55642eD, (InterfaceC83863v3) obj, fbUserSession, null, str, str2, map2);
    }

    /* JADX WARN: Removed duplicated region for block: B:1024:0x0551 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1032:0x0519 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1067:0x05e8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:577:0x0122 A[PHI: r4 r25
      0x0122: PHI (r4v4 java.lang.String) = (r4v0 java.lang.String), (r4v6 java.lang.String) binds: [B:571:0x0109, B:585:0x014a] A[DONT_GENERATE, DONT_INLINE]
      0x0122: PHI (r25v4 java.lang.String) = (r25v1 java.lang.String), (r25v5 java.lang.String) binds: [B:571:0x0109, B:585:0x014a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:607:0x01cf A[Catch: all -> 0x0aa0, DONT_GENERATE, TryCatch #2 {all -> 0x0aa0, blocks: (B:560:0x0037, B:566:0x00e7, B:594:0x0182, B:597:0x019e, B:600:0x01a8, B:602:0x01ae, B:605:0x01c5, B:607:0x01cf, B:609:0x01d2, B:619:0x020a, B:692:0x037d, B:700:0x03a4, B:707:0x03e5, B:709:0x03fd, B:714:0x0447, B:722:0x048b, B:727:0x04b6, B:744:0x050a, B:749:0x0531, B:756:0x0571, B:764:0x05d4, B:816:0x06d9, B:846:0x0773, B:859:0x0808, B:886:0x0884, B:888:0x089d, B:889:0x08a3, B:1010:0x0a9c, B:1011:0x0a9f), top: B:1023:0x0037 }] */
    /* JADX WARN: Removed duplicated region for block: B:609:0x01d2 A[Catch: all -> 0x0aa0, TRY_LEAVE, TryCatch #2 {all -> 0x0aa0, blocks: (B:560:0x0037, B:566:0x00e7, B:594:0x0182, B:597:0x019e, B:600:0x01a8, B:602:0x01ae, B:605:0x01c5, B:607:0x01cf, B:609:0x01d2, B:619:0x020a, B:692:0x037d, B:700:0x03a4, B:707:0x03e5, B:709:0x03fd, B:714:0x0447, B:722:0x048b, B:727:0x04b6, B:744:0x050a, B:749:0x0531, B:756:0x0571, B:764:0x05d4, B:816:0x06d9, B:846:0x0773, B:859:0x0808, B:886:0x0884, B:888:0x089d, B:889:0x08a3, B:1010:0x0a9c, B:1011:0x0a9f), top: B:1023:0x0037 }] */
    /* JADX WARN: Removed duplicated region for block: B:636:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:672:0x0303 A[Catch: all -> 0x0360, TryCatch #1 {, blocks: (B:644:0x0276, B:646:0x027e, B:648:0x0286, B:650:0x028a, B:652:0x02a4, B:653:0x02a6, B:655:0x02aa, B:657:0x02b0, B:658:0x02c2, B:659:0x02c5, B:661:0x02c9, B:663:0x02d3, B:665:0x02d7, B:668:0x02e5, B:670:0x02e9, B:672:0x0303, B:673:0x0305, B:675:0x0310, B:677:0x0316), top: B:1022:0x0276, outer: #22 }] */
    /* JADX WARN: Removed duplicated region for block: B:690:0x036f A[Catch: all -> 0x0a89, TryCatch #22 {all -> 0x0a89, blocks: (B:622:0x0219, B:624:0x021f, B:628:0x022d, B:629:0x0231, B:634:0x024c, B:637:0x0259, B:642:0x0265, B:643:0x0275, B:678:0x0328, B:679:0x0329, B:681:0x0334, B:683:0x033a, B:684:0x033f, B:687:0x0362, B:688:0x0363, B:690:0x036f, B:644:0x0276, B:646:0x027e, B:648:0x0286, B:650:0x028a, B:652:0x02a4, B:653:0x02a6, B:655:0x02aa, B:657:0x02b0, B:658:0x02c2, B:659:0x02c5, B:661:0x02c9, B:663:0x02d3, B:665:0x02d7, B:668:0x02e5, B:670:0x02e9, B:672:0x0303, B:673:0x0305, B:675:0x0310, B:677:0x0316), top: B:1057:0x0219, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:695:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:698:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:703:0x03c0 A[Catch: all -> 0x0a7f, TryCatch #18 {all -> 0x0a7f, blocks: (B:701:0x03af, B:703:0x03c0, B:704:0x03c6), top: B:1051:0x03af }] */
    /* JADX WARN: Removed duplicated region for block: B:705:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:712:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:717:0x045e A[Catch: all -> 0x0a70, TryCatch #11 {all -> 0x0a70, blocks: (B:715:0x0452, B:717:0x045e, B:720:0x0477, B:718:0x0473), top: B:1038:0x0452 }] */
    /* JADX WARN: Removed duplicated region for block: B:718:0x0473 A[Catch: all -> 0x0a70, TryCatch #11 {all -> 0x0a70, blocks: (B:715:0x0452, B:717:0x045e, B:720:0x0477, B:718:0x0473), top: B:1038:0x0452 }] */
    /* JADX WARN: Removed duplicated region for block: B:720:0x0477 A[Catch: all -> 0x0a70, TryCatch #11 {all -> 0x0a70, blocks: (B:715:0x0452, B:717:0x045e, B:720:0x0477, B:718:0x0473), top: B:1038:0x0452 }] */
    /* JADX WARN: Removed duplicated region for block: B:725:0x04a7 A[Catch: all -> 0x0a6b, TryCatch #8 {all -> 0x0a6b, blocks: (B:723:0x049a, B:725:0x04a7), top: B:1034:0x049a }] */
    /* JADX WARN: Removed duplicated region for block: B:730:0x04d1 A[Catch: all -> 0x0a66, TryCatch #6 {all -> 0x0a66, blocks: (B:728:0x04c1, B:730:0x04d1, B:731:0x04d5, B:733:0x04db, B:735:0x04e7, B:738:0x04f3, B:740:0x04f7, B:741:0x0500), top: B:1030:0x04c1 }] */
    /* JADX WARN: Removed duplicated region for block: B:754:0x056a A[Catch: all -> 0x0a61, TryCatch #3 {all -> 0x0a61, blocks: (B:751:0x0551, B:752:0x0556, B:754:0x056a), top: B:1024:0x0551 }] */
    /* JADX WARN: Removed duplicated region for block: B:759:0x0585 A[Catch: all -> 0x0a5c, TryCatch #31 {all -> 0x0a5c, blocks: (B:757:0x0581, B:759:0x0585, B:760:0x05af, B:762:0x05bf), top: B:1070:0x0581 }] */
    /* JADX WARN: Removed duplicated region for block: B:762:0x05bf A[Catch: all -> 0x0a5c, TryCatch #31 {all -> 0x0a5c, blocks: (B:757:0x0581, B:759:0x0585, B:760:0x05af, B:762:0x05bf), top: B:1070:0x0581 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0B(Context context, C55642eD c55642eD, C140036gw c140036gw, InterfaceC83863v3 interfaceC83863v3, FbUserSession fbUserSession, String str, String str2, String str3, Map map, boolean z) {
        int i;
        String strA02;
        Integer numValueOf;
        String str4;
        Integer num;
        MobileConfigUnsafeContext mobileConfigUnsafeContext;
        boolean z2;
        Boolean boolValueOf;
        boolean z3;
        C1PG c1pg;
        boolean zAcD;
        MobileConfigUnsafeContext mobileConfigUnsafeContext2;
        Set<AbstractC88684Bk> set;
        C55872ea c55872ea;
        boolean z4;
        boolean zAcD2;
        C56032eq c56032eq;
        int i2;
        C2TX c2tx;
        String str5;
        String str6;
        Map map2;
        int i3;
        int i4;
        InterfaceC883149n interfaceC883149n;
        AbstractC38141kx abstractC38141kxA0G;
        String strA0K;
        AbstractC38141kx abstractC38141kxA0G2;
        String str7;
        C32I c32i;
        boolean z5;
        Map mapAYu;
        String str8 = str;
        String strAYw = str2;
        C02M.A05("NavigationLogger.reportNavigationEvent", 717658800);
        try {
            C0M4 c0m4 = this.A0N;
            if (((C1SY) c0m4.get()).A05) {
                i4 = 1126689661;
            } else {
                C55592e6 c55592e6 = (C55592e6) C1C7.A04(fbUserSession, 65831);
                Object obj = AbstractC55552e2.A00;
                synchronized (obj) {
                    try {
                        C02M.A05("reportNavigationEvent.getEventFields", -648516641);
                        try {
                            Long l = (Long) this.A01.A00();
                            C0M4 c0m42 = this.A0Z;
                            String str9 = (String) ((C55582e5) c0m42.get()).A00.A00();
                            C1SW c1sw = this.A0D;
                            Boolean bool = (Boolean) c1sw.A00();
                            C1SW c1sw2 = this.A09;
                            String str10 = (String) c1sw2.A00();
                            Boolean bool2 = (Boolean) this.A02.A00();
                            String str11 = (String) this.A03.A00();
                            C1SW c1sw3 = this.A07;
                            Integer num2 = (Integer) c1sw3.A00();
                            C1SW c1sw4 = this.A08;
                            String str12 = (String) c1sw4.A00();
                            C1SW c1sw5 = this.A0B;
                            EnumC55652eE enumC55652eE = (EnumC55652eE) c1sw5.A00();
                            C1SW c1sw6 = this.A0C;
                            EnumC55662eF enumC55662eF = (EnumC55662eF) c1sw6.A00();
                            C1SW c1sw7 = this.A0A;
                            Long l2 = (Long) c1sw7.A00();
                            HashMap map3 = new HashMap(this.A0Q);
                            map3.putAll(map);
                            long jNow = c140036gw != null ? c140036gw.A00 : ((InterfaceC17960lN) this.A0F.get()).now();
                            C02M.A00(576339365);
                            C02M.A05("reportNavigationEvent.sourceAndDestination", -896514138);
                            try {
                                if (interfaceC83863v3 != null) {
                                    if (str2 == null || XplatRemoteAsset.UNKNOWN.equals(strAYw)) {
                                        strAYw = interfaceC83863v3.AYw();
                                    }
                                    Object objA01 = A01(c55642eD, interfaceC83863v3);
                                    if (objA01 != null) {
                                        map3.put("dest_module_class", A02(objA01));
                                    }
                                    Object objA012 = A01(c55642eD, interfaceC83863v3);
                                    strA02 = A02(objA012);
                                    numValueOf = objA012 != null ? Integer.valueOf(objA012.hashCode()) : null;
                                    C0M4 c0m43 = this.A0G;
                                    Optional optionalA01 = ((C2TX) c0m43.get()).A01();
                                    if (str == null || !optionalA01.isPresent()) {
                                        str4 = null;
                                        num = null;
                                    } else {
                                        C56022ep c56022ep = (C56022ep) optionalA01.get();
                                        str8 = c56022ep.A02;
                                        str4 = c56022ep.A01;
                                        num = c56022ep.A00;
                                    }
                                    C02M.A00(1437314387);
                                    Long lValueOf = Long.valueOf(jNow);
                                    mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                                    z2 = false;
                                    if (!mobileConfigUnsafeContext.Ac4(36316323605785619L) && strAYw != null && strAYw.equals("group_contextual_profile") && str8 != null && str8.equals("group_contextual_profile") && lValueOf.longValue() - this.A00 < mobileConfigUnsafeContext.AxI(36597798582554733L)) {
                                        z2 = true;
                                    }
                                    if (Boolean.valueOf(z2).booleanValue()) {
                                        this.A00 = jNow;
                                        C02M.A05("reportNavigationEvent.scenarioSpecificExtraData", -1971265859);
                                        try {
                                            Object objA00 = this.A01.A00();
                                            if (objA00 != null) {
                                                map3.put("bookmark_id", objA00);
                                                this.A01 = new C1SW(null);
                                            }
                                            this.A0c.get();
                                            if ((interfaceC83863v3 instanceof InterfaceC83873v4) && (mapAYu = ((InterfaceC83873v4) interfaceC83863v3).AYu()) != null) {
                                                map3.putAll(mapAYu);
                                            }
                                            C02M.A00(-1426088255);
                                            C02M.A05("reportNavigationEvent.hierarchicalSessionManager", -737884073);
                                            if (bool2 == null || str9 == null) {
                                                boolValueOf = null;
                                            } else {
                                                try {
                                                    if (!bool2.booleanValue()) {
                                                        z5 = false;
                                                        if (str9.equals("foreground")) {
                                                        }
                                                        boolValueOf = Boolean.valueOf(z5);
                                                    }
                                                    z5 = true;
                                                    boolValueOf = Boolean.valueOf(z5);
                                                } catch (Throwable th) {
                                                    th = th;
                                                    i = 1399972143;
                                                    C02M.A00(i);
                                                    throw th;
                                                }
                                            }
                                            boolean zContains = C2e8.A00.contains(str9);
                                            MobileConfigUnsafeContext mobileConfigUnsafeContext3 = (MobileConfigUnsafeContext) C1CO.A08();
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                if (mobileConfigUnsafeContext3.Ac4(36314008617295881L)) {
                                                                                    z3 = true;
                                                                                    if (!zContains) {
                                                                                    }
                                                                                    if (mobileConfigUnsafeContext3.Ac4(36314498244616698L)) {
                                                                                        if (bool != null) {
                                                                                            z3 = true;
                                                                                            if (bool.booleanValue()) {
                                                                                            }
                                                                                        }
                                                                                        z3 = false;
                                                                                    }
                                                                                    if (l == null && !z3) {
                                                                                        C0M4 c0m44 = this.A0W;
                                                                                        C1PD c1pd = (C1PD) c0m44.get();
                                                                                        String strValueOf = String.valueOf(l);
                                                                                        Map map4 = this.A0P;
                                                                                        synchronized (c1pd) {
                                                                                            LinkedList linkedList = c1pd.A09;
                                                                                            if (!linkedList.isEmpty() && (c32i = (C32I) linkedList.getFirst()) != null) {
                                                                                                C32H c32h = c32i.A05;
                                                                                                if (c32h == null) {
                                                                                                    c32i.A0B = strValueOf;
                                                                                                    c32i.A0I = str11;
                                                                                                    c32i.A0A = str10;
                                                                                                    c32i.A07 = num2;
                                                                                                    c32i.A09 = str12;
                                                                                                    c32i.A03 = enumC55652eE;
                                                                                                    c32i.A04 = enumC55662eF;
                                                                                                    c32i.A08 = l2;
                                                                                                    if (c32i.A0F == null) {
                                                                                                        c32i.A0F = str9;
                                                                                                    }
                                                                                                    c32i.A0E = str9;
                                                                                                    if (boolValueOf != null && boolValueOf.booleanValue()) {
                                                                                                        c32i.A01++;
                                                                                                        c32i.A0H = AbstractC55732eM.A00(c32i.A02.now());
                                                                                                    }
                                                                                                    c32i.A0L = map4;
                                                                                                } else {
                                                                                                    while (c32h.A07 == null && !InterfaceC75313cq.class.isAssignableFrom(c32h.A0G)) {
                                                                                                        Integer num3 = c32h.A0H;
                                                                                                        if (num3 != null) {
                                                                                                            Map map5 = c32i.A0J;
                                                                                                            C24750yX.A0F(map5);
                                                                                                            c32h = (C32H) map5.get(num3);
                                                                                                            if (c32h != null) {
                                                                                                            }
                                                                                                        }
                                                                                                        c32h = c32i.A05;
                                                                                                        if (c32h != null) {
                                                                                                            c32h.A07 = strValueOf;
                                                                                                            c32h.A0D = str11;
                                                                                                            c32h.A06 = str10;
                                                                                                            c32h.A03 = num2;
                                                                                                            c32h.A05 = str12;
                                                                                                            c32h.A01 = enumC55652eE;
                                                                                                            c32h.A02 = enumC55662eF;
                                                                                                            c32h.A04 = l2;
                                                                                                            if (c32h.A0A == null) {
                                                                                                                c32h.A0A = str9;
                                                                                                            }
                                                                                                            c32h.A09 = str9;
                                                                                                            c32h.A0E = new HashMap(map4);
                                                                                                            if (boolValueOf != null && boolValueOf.booleanValue()) {
                                                                                                                c32h.A00++;
                                                                                                                c32h.A0C = AbstractC55732eM.A00(c32i.A02.now());
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                    c32h.A07 = strValueOf;
                                                                                                    c32h.A0D = str11;
                                                                                                    c32h.A06 = str10;
                                                                                                    c32h.A03 = num2;
                                                                                                    c32h.A05 = str12;
                                                                                                    c32h.A01 = enumC55652eE;
                                                                                                    c32h.A02 = enumC55662eF;
                                                                                                    c32h.A04 = l2;
                                                                                                    if (c32h.A0A == null) {
                                                                                                    }
                                                                                                    c32h.A09 = str9;
                                                                                                    c32h.A0E = new HashMap(map4);
                                                                                                    if (boolValueOf != null) {
                                                                                                        c32h.A00++;
                                                                                                        c32h.A0C = AbstractC55732eM.A00(c32i.A02.now());
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        ((C1PD) c0m44.get()).A06();
                                                                                        if (bool2 != null && bool2.booleanValue()) {
                                                                                            this.A02.A01 = null;
                                                                                        }
                                                                                        c1sw2.A01 = null;
                                                                                        c1sw3.A01 = null;
                                                                                        c1sw4.A01 = null;
                                                                                        c1sw5.A01 = null;
                                                                                        c1sw6.A01 = null;
                                                                                        c1sw7.A01 = null;
                                                                                        map4.clear();
                                                                                        c1sw.A01 = null;
                                                                                    } else if (((C55582e5) c0m42.get()).A00.A01 != null) {
                                                                                        ((C1PD) this.A0W.get()).A06();
                                                                                    }
                                                                                    C02M.A00(466564077);
                                                                                    C02M.A05("reportNavigationEvent.attributionIdManager", 1400108047);
                                                                                    String str13 = XplatRemoteAsset.UNKNOWN;
                                                                                    if (XplatRemoteAsset.UNKNOWN.equals(str8)) {
                                                                                        str8 = null;
                                                                                    }
                                                                                    if (XplatRemoteAsset.UNKNOWN.equals(strAYw)) {
                                                                                        strAYw = null;
                                                                                    }
                                                                                    C55692eI c55692eI = this.A05;
                                                                                    C55692eI c55692eI2 = new C55692eI();
                                                                                    C02M.A00(-1713538416);
                                                                                    C02M.A05("reportNavigationEvent.attributionIdV2Manager", -1360509988);
                                                                                    c55592e6.A0C(null, num, numValueOf, l, str9, str4, str8, strA02, strAYw, str10, !((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72339288058364446L) ? AbstractC55702eJ.A00.A00(map3) : null);
                                                                                    C02M.A00(1281019970);
                                                                                    C02M.A05("reportNavigationEvent.currentModule", 2142996073);
                                                                                    this.A0Y.get();
                                                                                    RealtimeSinceBootClock.A00.now();
                                                                                    C02M.A00(700680162);
                                                                                    C02M.A05("reportNavigationEvent.createEvent.new", 2020833799);
                                                                                    C2R7 c2r7 = new C2R7("navigation");
                                                                                    if (str8 != null) {
                                                                                        str13 = str8;
                                                                                    }
                                                                                    c2r7.A0E("pigeon_reserved_keyword_module", str13);
                                                                                    c2r7.A0E("source_module", str8);
                                                                                    c2r7.A0E("source_module_class", str4);
                                                                                    c2r7.A0E("dest_module", strAYw);
                                                                                    c2r7.A0C("seq", this.A04);
                                                                                    c2r7.A0E("visitation_id", ((C1PD) this.A0W.get()).A03());
                                                                                    C02M.A00(-422512847);
                                                                                    C02M.A05("reportNavigationEvent.createEvent.correlation", -62548423);
                                                                                    c1pg = (C1PG) this.A0R.get();
                                                                                    if (c1pg.A09) {
                                                                                        zAcD = ((MobileConfigUnsafeContext) c1pg.A0C).AcD(C1DO.A09, 36319119628450748L);
                                                                                        c1pg.A08 = zAcD;
                                                                                        c1pg.A09 = true;
                                                                                    } else {
                                                                                        zAcD = c1pg.A08;
                                                                                    }
                                                                                    if (zAcD) {
                                                                                        c2r7.A0E("correlation_id", ((FbDspCorrelationManagerImpl) this.A0S.get()).Agm());
                                                                                    }
                                                                                    C02M.A00(-1746690849);
                                                                                    C02M.A05("reportNavigationEvent.createEvent.attributionSurfaceScopes", 680366341);
                                                                                    mobileConfigUnsafeContext2 = (MobileConfigUnsafeContext) C1CO.A08();
                                                                                    if (mobileConfigUnsafeContext2.Ac4(2342157017831317514L)) {
                                                                                        c55592e6.A0A();
                                                                                        c2r7.A0E("nav_attribution_id_v2", c55592e6.A0A());
                                                                                    }
                                                                                    C02M.A00(1530861152);
                                                                                    C02M.A05("reportNavigationEvent.createEvent.featureStatus", 1000329419);
                                                                                    set = ((C55842eX) this.A0V.get()).A00;
                                                                                    if (!set.isEmpty()) {
                                                                                        for (AbstractC88684Bk abstractC88684Bk : set) {
                                                                                            if (abstractC88684Bk.BXT()) {
                                                                                                String str14 = abstractC88684Bk.A00().intValue() != 0 ? "ZR" : "DT";
                                                                                                C77173i9 c77173i9 = c2r7.A02;
                                                                                                if (c77173i9 == null) {
                                                                                                    c77173i9 = new C77173i9(C38941mF.A00);
                                                                                                    c2r7.A02 = c77173i9;
                                                                                                }
                                                                                                c77173i9.A0i(str14);
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    C02M.A00(1260804556);
                                                                                    C02M.A05("reportNavigationEvent.createEvent.impressionId", 305526402);
                                                                                    if (context != null) {
                                                                                        try {
                                                                                            c2r7.A0E("pigeon_reserved_keyword_uuid", ((C24S) this.A0J.get()).A00(context));
                                                                                        } catch (Throwable th2) {
                                                                                            th = th2;
                                                                                            i = 95851810;
                                                                                            C02M.A00(i);
                                                                                            throw th;
                                                                                        }
                                                                                    }
                                                                                    C02M.A00(-688904662);
                                                                                    C02M.A05("reportNavigationEvent.createEvent.activityFields", 1084388890);
                                                                                    C02M.A00(-405312457);
                                                                                    C02M.A05("reportNavigationEvent.createEvent.extraData", 178958237);
                                                                                    if (str3 != null) {
                                                                                        try {
                                                                                            c2r7.A0E("pigeon_reserved_keyword_src_interface", str3);
                                                                                        } catch (Throwable th3) {
                                                                                            th = th3;
                                                                                            i = -1065374686;
                                                                                            C02M.A00(i);
                                                                                            throw th;
                                                                                        }
                                                                                    }
                                                                                    map3.put("click_point", A05());
                                                                                    map3.put("last_tracking_code", null);
                                                                                    if (!map3.isEmpty()) {
                                                                                        C2R7.A03(c2r7, map3, false);
                                                                                    }
                                                                                    C02M.A00(-1633899082);
                                                                                    map3.get("dest_module_class");
                                                                                    C02M.A05("reportNavigationEvent.createEvent.dataUsageBytes", 1721583063);
                                                                                    if (this.A0E != null) {
                                                                                        DataUsageBytes dataUsageBytesA02 = ((C96864gE) this.A0I.get()).A02(Process.myUid());
                                                                                        c2r7.A0D("bytes_rx", dataUsageBytesA02.A00 - this.A0E.A00);
                                                                                        c2r7.A0D("bytes_tx", dataUsageBytesA02.A01 - this.A0E.A01);
                                                                                        this.A0E = null;
                                                                                    }
                                                                                    if (((Random) this.A0e.get()).nextInt() % SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE == 0) {
                                                                                        this.A0E = ((C96864gE) this.A0I.get()).A02(Process.myUid());
                                                                                    }
                                                                                    C02M.A00(159579958);
                                                                                    C02M.A05("reportNavigationEvent.createEvent.hasAdsData", 1389198260);
                                                                                    c55872ea = (C55872ea) this.A0a.get();
                                                                                    synchronized (c55872ea) {
                                                                                        if (c55872ea.A00 != null) {
                                                                                            C1BN.A0E(FbInjector.A00());
                                                                                            String str15 = c2r7.A04;
                                                                                            if (C24750yX.areEqual(str15, "media_metrics_open_application") || C24750yX.areEqual(str15, "navigation")) {
                                                                                                if (!C24750yX.areEqual(str15, "media_metrics_open_application")) {
                                                                                                    String strA08 = c2r7.A08("source_module");
                                                                                                    String strA082 = c2r7.A08("dest_module");
                                                                                                    String strA083 = c2r7.A08("source_module_class");
                                                                                                    String strA084 = c2r7.A08("dest_module_class");
                                                                                                    String strA085 = c2r7.A08("dest_type");
                                                                                                    if (strA082 != null) {
                                                                                                        boolean zEquals = strA082.equals("webview");
                                                                                                        String strA086 = c2r7.A08("dest_module_uri");
                                                                                                        if ((!zEquals || strA086 == null || (!strA086.equals(AbstractC44809L6o.A00(9)) && !strA086.equals(AbstractC44809L6o.A00(54)))) && C3D2.A00(strA08, strA082, strA083, strA084, strA085)) {
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                if (C55872ea.A09(c55872ea)) {
                                                                                                    HandlerC55882eb handlerC55882eb = c55872ea.A04;
                                                                                                    handlerC55882eb.removeCallbacks(c55872ea.A0C);
                                                                                                    handlerC55882eb.removeCallbacks(c55872ea.A0E);
                                                                                                    if (C55872ea.A09(c55872ea)) {
                                                                                                        String strA00 = C55872ea.A00();
                                                                                                        c55872ea.A00.A0D = strA00;
                                                                                                        if (c2r7.A08("dest_module_uri") == null && (str7 = c55872ea.A00.A0K) != null) {
                                                                                                            c2r7.A0E("dest_module_uri", str7);
                                                                                                        }
                                                                                                        C672332t c672332t = c55872ea.A00;
                                                                                                        AbstractC38141kx abstractC38141kx = c672332t != null ? c672332t.A00 : null;
                                                                                                        C55872ea.A03(c55872ea);
                                                                                                        C2L6 c2l6 = new C2L6(C38941mF.A00);
                                                                                                        c2l6.A0r("event_trace_id", strA00);
                                                                                                        c2r7.A09(abstractC38141kx, "tracking");
                                                                                                        c2r7.A09(c2l6, "last_event_context");
                                                                                                        if (c55872ea.A00 == null) {
                                                                                                            c2r7.A0G("null_batch_event", true);
                                                                                                        }
                                                                                                        c55872ea.A00 = null;
                                                                                                        c55872ea.A02 = null;
                                                                                                        z4 = true;
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            AbstractC38141kx abstractC38141kxA00 = C2R7.A00(c2r7, "dest_module");
                                                                                            if (abstractC38141kxA00 != null) {
                                                                                                abstractC38141kxA00.toString();
                                                                                            }
                                                                                            AbstractC38141kx abstractC38141kxA002 = C2R7.A00(c2r7, "source_module");
                                                                                            if (abstractC38141kxA002 != null) {
                                                                                                abstractC38141kxA002.toString();
                                                                                            }
                                                                                        }
                                                                                        z4 = false;
                                                                                    }
                                                                                    C02M.A00(-1073141482);
                                                                                    C02M.A05("reportNavigationEvent.createEvent.navigationEnrichment", -413654098);
                                                                                    try {
                                                                                        if (mobileConfigUnsafeContext2.Ac4(2342157400083341711L)) {
                                                                                            synchronized (((C55922ef) this.A0d.get())) {
                                                                                                try {
                                                                                                    C24750yX.A0G(fbUserSession, 0);
                                                                                                } finally {
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        C55942eh c55942eh = (C55942eh) this.A0X.get();
                                                                                        synchronized (c55942eh) {
                                                                                            try {
                                                                                                C24750yX.A0G(fbUserSession, 0);
                                                                                                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342157400083866005L)) {
                                                                                                    c2r7.A0E("most_recent_module", c55942eh.A01);
                                                                                                    c55942eh.A01 = c2r7.A08("dest_module");
                                                                                                }
                                                                                                if (c55942eh.A00 != null) {
                                                                                                    c55942eh.A02.removeCallbacks(c55942eh.A04);
                                                                                                    C3An c3An = c55942eh.A00;
                                                                                                    C24750yX.A0F(c3An);
                                                                                                    String str16 = c3An.A01;
                                                                                                    String strA087 = c2r7.A08("dest_module_uri");
                                                                                                    if (str16 != null && strA087 != null && (str16.equals(strA087) || strA087.equals(C55942eh.A00(c55942eh, str16)))) {
                                                                                                        C3An c3An2 = c55942eh.A00;
                                                                                                        C24750yX.A0F(c3An2);
                                                                                                        c2r7.A0E("last_mm_open_app_trace_id", c3An2.A00);
                                                                                                    }
                                                                                                    if (c55942eh.A00 != null) {
                                                                                                        c55942eh.A00 = null;
                                                                                                    }
                                                                                                }
                                                                                            } catch (Throwable th4) {
                                                                                                throw th4;
                                                                                            }
                                                                                        }
                                                                                        C02M.A00(1396205735);
                                                                                        C02M.A05("reportNavigationEvent.logAdsData", 1640471420);
                                                                                        try {
                                                                                            c2r7.A01 = jNow;
                                                                                            C1PN c1pn = (C1PN) this.A0T.get();
                                                                                            if (c1pn.A09) {
                                                                                                zAcD2 = c1pn.A08;
                                                                                            } else {
                                                                                                zAcD2 = ((MobileConfigUnsafeContext) c1pn.A0A).AcD(C1DO.A09, 36318462498649998L);
                                                                                                c1pn.A08 = zAcD2;
                                                                                                c1pn.A09 = true;
                                                                                            }
                                                                                            if (zAcD2) {
                                                                                                C0M4 c0m45 = this.A0U;
                                                                                                String strA002 = ((C1PO) c0m45.get()).A00(C0RG.A0Y);
                                                                                                ((C1PO) c0m45.get()).A01(null, strA002);
                                                                                                c2r7.A0E("trigger_id", strA002);
                                                                                            }
                                                                                            if (z4) {
                                                                                                C55992em.A00((C35291fi) this.A0O.get()).A00.Bgj(c2r7);
                                                                                            } else {
                                                                                                C63082tI c63082tIA3w = C55992em.A00((C35291fi) this.A0O.get()).A00.A3w("navigation");
                                                                                                if (c63082tIA3w.A0F()) {
                                                                                                    C2R7.A02(c2r7);
                                                                                                    AbstractC56002en.A02(c63082tIA3w.A07(), c2r7.A03);
                                                                                                    c63082tIA3w.A0A(jNow);
                                                                                                    c63082tIA3w.A09();
                                                                                                }
                                                                                            }
                                                                                            C02M.A00(931436448);
                                                                                            C02M.A05("reportNavigationEvent.updateModuleStack", 1090141325);
                                                                                        } catch (Throwable th5) {
                                                                                            th = th5;
                                                                                            i = 438717440;
                                                                                        }
                                                                                    } catch (Throwable th6) {
                                                                                        th = th6;
                                                                                        i = 1302626061;
                                                                                    }
                                                                                    try {
                                                                                        C2R7.A02(c2r7);
                                                                                        C2L6 c2l62 = c2r7.A03;
                                                                                        if (c2l62 != null && (abstractC38141kxA0G2 = c2l62.A0G("last_event_context")) != null) {
                                                                                            map3.put("last_event_context", abstractC38141kxA0G2);
                                                                                        }
                                                                                        if (!map3.containsKey("dest_module_uri")) {
                                                                                            C2R7.A02(c2r7);
                                                                                            C2L6 c2l63 = c2r7.A03;
                                                                                            if (c2l63 != null && (abstractC38141kxA0G = c2l63.A0G("dest_module_uri")) != null && (strA0K = abstractC38141kxA0G.A0K()) != null) {
                                                                                                map3.put("dest_module_uri", strA0K);
                                                                                            }
                                                                                        }
                                                                                        map3.put("source_module_class", str4);
                                                                                        if (z) {
                                                                                            C2TX c2tx2 = (C2TX) c0m43.get();
                                                                                            synchronized (c2tx2.A05) {
                                                                                                c2tx2.A02.clear();
                                                                                                c2tx2.A02.push(new C56022ep(numValueOf, strAYw, (String) map3.get("dest_module_class"), map3));
                                                                                            }
                                                                                            c56032eq = new C56032eq(c2tx2, str8, strAYw, map3);
                                                                                        } else {
                                                                                            c56032eq = new C56032eq((C2TX) c0m43.get(), str8, strAYw, map3);
                                                                                        }
                                                                                        C02M.A00(-843181194);
                                                                                        C02M.A05("reportNavigationEvent.updateTapState", -29574754);
                                                                                    } catch (Throwable th7) {
                                                                                        th = th7;
                                                                                        i = 1825590860;
                                                                                        C02M.A00(i);
                                                                                        throw th;
                                                                                    }
                                                                                    try {
                                                                                        A0C(fbUserSession, null);
                                                                                        c0m4.get();
                                                                                        this.A04++;
                                                                                        C02M.A00(-106667439);
                                                                                        C02M.A05("reportNavigationEvent.notifyModuleChanged", 86063612);
                                                                                        try {
                                                                                            c2tx = c56032eq.A03;
                                                                                            str5 = c56032eq.A01;
                                                                                            str6 = c56032eq.A00;
                                                                                            map2 = c56032eq.A02;
                                                                                            C02M.A05("CurrentModuleHolder.onNavigationEvent", 1207845234);
                                                                                        } catch (Throwable th8) {
                                                                                            th = th8;
                                                                                            i2 = 1156971755;
                                                                                        }
                                                                                        try {
                                                                                            C02M.A05("CurrentModuleHolder.getNavigationEventListeners", -1144527460);
                                                                                            try {
                                                                                                if (c2tx.A03 == null) {
                                                                                                    Set setA02 = C272118f.A02(33);
                                                                                                    Set setA0A = AbstractC272018e.A0A(112);
                                                                                                    c2tx.A03 = new InterfaceC883149n[setA02.size() + setA0A.size()];
                                                                                                    Iterator it = setA02.iterator();
                                                                                                    int i5 = 0;
                                                                                                    while (it.hasNext()) {
                                                                                                        c2tx.A03[i5] = (InterfaceC883149n) it.next();
                                                                                                        i5++;
                                                                                                    }
                                                                                                    Iterator it2 = setA0A.iterator();
                                                                                                    while (it2.hasNext()) {
                                                                                                        c2tx.A03[i5] = (InterfaceC883149n) it2.next();
                                                                                                        i5++;
                                                                                                    }
                                                                                                }
                                                                                                C02M.A00(-880029046);
                                                                                                InterfaceC883149n[] interfaceC883149nArr = c2tx.A03;
                                                                                                for (int i6 = 0; i6 < interfaceC883149nArr.length; i6++) {
                                                                                                    InterfaceC883149n interfaceC883149n2 = interfaceC883149nArr[i6];
                                                                                                    if (interfaceC883149n2 != null && ((!(interfaceC883149n2 instanceof InterfaceC89954Hn) || !((C1SY) c2tx.A04.get()).A04) && (interfaceC883149n = interfaceC883149nArr[i6]) != null)) {
                                                                                                        C02M.A07("onNavigationEvent.%s", interfaceC883149n.AwP(), -858886729);
                                                                                                        try {
                                                                                                            interfaceC883149nArr[i6].CGr(str5, str6, map2);
                                                                                                            C02M.A00(-499895952);
                                                                                                        } catch (Throwable th9) {
                                                                                                            th = th9;
                                                                                                            i3 = -346709595;
                                                                                                            C02M.A00(i3);
                                                                                                            throw th;
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                C02M.A00(-1860643411);
                                                                                                C02M.A00(-1519532225);
                                                                                                C02M.A05("reportNavigationEvent.reportNavigation", -867313473);
                                                                                                try {
                                                                                                    map3.get("dest_module_class");
                                                                                                    for (C31281Sc c31281Sc : this.A0h) {
                                                                                                        if (!(c31281Sc instanceof InterfaceC89954Hn) || !((C1SY) c0m4.get()).A04) {
                                                                                                            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
                                                                                                            FbUserSession fbUserSession2 = C19p.A07;
                                                                                                            C1BN.A06(interfaceC90234Iy);
                                                                                                            c31281Sc.A01.get();
                                                                                                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36312720127497794L) && strAYw != null) {
                                                                                                                ((FBMemoryManager) c31281Sc.A00.get()).A01();
                                                                                                                C106724zn c106724znA05 = FBMemoryManager.A0K.A05();
                                                                                                                if (c106724znA05 != null) {
                                                                                                                    C3AI c3ai = new C3AI();
                                                                                                                    c3ai.A00 = strAYw;
                                                                                                                    c106724znA05.A00(4, c3ai);
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                    C02M.A00(402237408);
                                                                                                    C02M.A05("reportNavigationEvent.endOfNavigationCallbacks", -1782481444);
                                                                                                    try {
                                                                                                        synchronized (obj) {
                                                                                                            List list = this.A0g;
                                                                                                            Iterator it3 = list.iterator();
                                                                                                            if (it3.hasNext()) {
                                                                                                                it3.next();
                                                                                                                throw AnonymousClass001.A0R("satisfiesPredicate");
                                                                                                            }
                                                                                                            list.clear();
                                                                                                            this.A06 = c55692eI;
                                                                                                            this.A05 = c55692eI2;
                                                                                                        }
                                                                                                        C02M.A00(411041789);
                                                                                                        i4 = 958948618;
                                                                                                    } catch (Throwable th10) {
                                                                                                        th = th10;
                                                                                                        i2 = 1953349774;
                                                                                                        C02M.A00(i2);
                                                                                                        throw th;
                                                                                                    }
                                                                                                } catch (Throwable th11) {
                                                                                                    C02M.A00(459341420);
                                                                                                    throw th11;
                                                                                                }
                                                                                            } catch (Throwable th12) {
                                                                                                th = th12;
                                                                                                i3 = 661841601;
                                                                                            }
                                                                                        } catch (Throwable th13) {
                                                                                            C02M.A00(-728556996);
                                                                                            throw th13;
                                                                                        }
                                                                                    } catch (Throwable th14) {
                                                                                        th = th14;
                                                                                        i = -1064766969;
                                                                                        C02M.A00(i);
                                                                                        throw th;
                                                                                    }
                                                                                }
                                                                                c55872ea = (C55872ea) this.A0a.get();
                                                                                synchronized (c55872ea) {
                                                                                }
                                                                            } catch (Throwable th15) {
                                                                                th = th15;
                                                                                i = 1880804059;
                                                                            }
                                                                            if (this.A0E != null) {
                                                                            }
                                                                            if (((Random) this.A0e.get()).nextInt() % SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE == 0) {
                                                                            }
                                                                            C02M.A00(159579958);
                                                                            C02M.A05("reportNavigationEvent.createEvent.hasAdsData", 1389198260);
                                                                        } catch (Throwable th16) {
                                                                            th = th16;
                                                                            i = 343066304;
                                                                        }
                                                                        set = ((C55842eX) this.A0V.get()).A00;
                                                                        if (!set.isEmpty()) {
                                                                        }
                                                                        C02M.A00(1260804556);
                                                                        C02M.A05("reportNavigationEvent.createEvent.impressionId", 305526402);
                                                                        if (context != null) {
                                                                        }
                                                                        C02M.A00(-688904662);
                                                                        C02M.A05("reportNavigationEvent.createEvent.activityFields", 1084388890);
                                                                        C02M.A00(-405312457);
                                                                        C02M.A05("reportNavigationEvent.createEvent.extraData", 178958237);
                                                                        if (str3 != null) {
                                                                        }
                                                                        map3.put("click_point", A05());
                                                                        map3.put("last_tracking_code", null);
                                                                        if (!map3.isEmpty()) {
                                                                        }
                                                                        C02M.A00(-1633899082);
                                                                        map3.get("dest_module_class");
                                                                        C02M.A05("reportNavigationEvent.createEvent.dataUsageBytes", 1721583063);
                                                                    } catch (Throwable th17) {
                                                                        th = th17;
                                                                        i = 643008369;
                                                                    }
                                                                    mobileConfigUnsafeContext2 = (MobileConfigUnsafeContext) C1CO.A08();
                                                                    if (mobileConfigUnsafeContext2.Ac4(2342157017831317514L)) {
                                                                    }
                                                                    C02M.A00(1530861152);
                                                                    C02M.A05("reportNavigationEvent.createEvent.featureStatus", 1000329419);
                                                                } catch (Throwable th18) {
                                                                    th = th18;
                                                                    i = -439060241;
                                                                }
                                                                c1pg = (C1PG) this.A0R.get();
                                                                if (c1pg.A09) {
                                                                }
                                                                if (zAcD) {
                                                                }
                                                                C02M.A00(-1746690849);
                                                                C02M.A05("reportNavigationEvent.createEvent.attributionSurfaceScopes", 680366341);
                                                            } catch (Throwable th19) {
                                                                th = th19;
                                                                i = 858414854;
                                                            }
                                                            C2R7 c2r72 = new C2R7("navigation");
                                                            if (str8 != null) {
                                                            }
                                                            c2r72.A0E("pigeon_reserved_keyword_module", str13);
                                                            c2r72.A0E("source_module", str8);
                                                            c2r72.A0E("source_module_class", str4);
                                                            c2r72.A0E("dest_module", strAYw);
                                                            c2r72.A0C("seq", this.A04);
                                                            c2r72.A0E("visitation_id", ((C1PD) this.A0W.get()).A03());
                                                            C02M.A00(-422512847);
                                                            C02M.A05("reportNavigationEvent.createEvent.correlation", -62548423);
                                                        } catch (Throwable th20) {
                                                            th = th20;
                                                            i = 419248930;
                                                        }
                                                        this.A0Y.get();
                                                        RealtimeSinceBootClock.A00.now();
                                                        C02M.A00(700680162);
                                                        C02M.A05("reportNavigationEvent.createEvent.new", 2020833799);
                                                    } catch (Throwable th21) {
                                                        th = th21;
                                                        i = 1353330386;
                                                    }
                                                    c55592e6.A0C(null, num, numValueOf, l, str9, str4, str8, strA02, strAYw, str10, !((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72339288058364446L) ? AbstractC55702eJ.A00.A00(map3) : null);
                                                    C02M.A00(1281019970);
                                                    C02M.A05("reportNavigationEvent.currentModule", 2142996073);
                                                } catch (Throwable th22) {
                                                    th = th22;
                                                    i = 74074772;
                                                }
                                                String str132 = XplatRemoteAsset.UNKNOWN;
                                                if (XplatRemoteAsset.UNKNOWN.equals(str8)) {
                                                }
                                                if (XplatRemoteAsset.UNKNOWN.equals(strAYw)) {
                                                }
                                                C55692eI c55692eI3 = this.A05;
                                                C55692eI c55692eI22 = new C55692eI();
                                                C02M.A00(-1713538416);
                                                C02M.A05("reportNavigationEvent.attributionIdV2Manager", -1360509988);
                                            } catch (Throwable th23) {
                                                th = th23;
                                                i = 2015858774;
                                            }
                                            z3 = false;
                                            if (mobileConfigUnsafeContext3.Ac4(36314498244616698L)) {
                                            }
                                            if (l == null) {
                                            }
                                            if (((C55582e5) c0m42.get()).A00.A01 != null) {
                                            }
                                            C02M.A00(466564077);
                                            C02M.A05("reportNavigationEvent.attributionIdManager", 1400108047);
                                        } catch (Throwable th24) {
                                            th = th24;
                                            i = -1952096856;
                                        }
                                    } else {
                                        i4 = -494374503;
                                    }
                                } else {
                                    strA02 = (String) map3.get("dest_module_class");
                                    if (map3.containsKey("dest_fragment_hash")) {
                                        Object obj2 = map3.get("dest_fragment_hash");
                                        numValueOf = obj2 instanceof Integer ? (Integer) obj2 : null;
                                        map3.remove("dest_fragment_hash");
                                    }
                                    C0M4 c0m432 = this.A0G;
                                    Optional optionalA012 = ((C2TX) c0m432.get()).A01();
                                    if (str == null) {
                                    }
                                    str4 = null;
                                    num = null;
                                    C02M.A00(1437314387);
                                    Long lValueOf2 = Long.valueOf(jNow);
                                    mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                                    z2 = false;
                                    if (!mobileConfigUnsafeContext.Ac4(36316323605785619L)) {
                                        z2 = true;
                                    }
                                    if (Boolean.valueOf(z2).booleanValue()) {
                                    }
                                }
                            } catch (Throwable th25) {
                                th = th25;
                                i = 288242164;
                            }
                        } catch (Throwable th26) {
                            th = th26;
                            i = 102397840;
                        }
                    } finally {
                    }
                }
            }
            C02M.A00(i4);
        } catch (Throwable th27) {
            C02M.A00(-310103224);
            throw th27;
        }
    }

    public void A0C(FbUserSession fbUserSession, String str) {
        int i;
        C02M.A05("NavigationLogger.setLastNavigationTapPoint", 1397023704);
        try {
            if (((C1SY) this.A0N.get()).A05) {
                i = -1342042485;
            } else {
                ((C55582e5) this.A0Z.get()).A00(fbUserSession, str);
                i = -823508780;
            }
            C02M.A00(i);
        } catch (Throwable th) {
            C02M.A00(-80465855);
            throw th;
        }
    }

    public void A0D(String str, String str2, String str3) {
        C2R7 c2r7 = new C2R7("click");
        if (str != null) {
            c2r7.A0E("pigeon_reserved_keyword_module", str);
        }
        c2r7.A0E("pigeon_reserved_keyword_obj_type", str2);
        if (str3 != null) {
            c2r7.A0E("pigeon_reserved_keyword_obj_id", str3);
        }
        C55992em.A00((C35291fi) this.A0O.get()).A02(c2r7);
    }

    public void A0E(String str, String str2, String str3, Map map) {
        C2R7 c2r7 = new C2R7("click");
        c2r7.A0E("pigeon_reserved_keyword_module", str);
        c2r7.A0E("pigeon_reserved_keyword_obj_type", str2);
        if (str3 != null) {
            c2r7.A0E("pigeon_reserved_keyword_obj_id", str3);
        }
        if (map != null) {
            C2R7.A03(c2r7, map, false);
        }
        C55992em.A00((C35291fi) this.A0O.get()).A03(c2r7);
    }

    @Deprecated
    public void A0F(final String str, final Map map) {
        if (((C1SY) this.A0N.get()).A05) {
            return;
        }
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        final FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        final C140036gw c140036gwA00 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313536172006690L) ? A00() : null;
        ((C4C8) this.A0b.get()).Chn(new Runnable() { // from class: X.5GS
            public static final String __redex_internal_original_name = "NavigationLogger$2";

            @Override // java.lang.Runnable
            public void run() {
                String str2;
                Stack stack;
                C1SJ c1sj = this;
                FbUserSession fbUserSession2 = fbUserSessionA06;
                String str3 = str;
                Map map2 = map;
                C140036gw c140036gw = c140036gwA00;
                C0M4 c0m4 = c1sj.A0G;
                C2TX c2tx = (C2TX) c0m4.get();
                synchronized (c2tx.A05) {
                    if (!c2tx.A02.empty() && str3 != null && ((C56022ep) c2tx.A02.peek()).A02 != null && ((C56022ep) c2tx.A02.peek()).A02.equals(str3)) {
                        c2tx.A02.pop();
                    }
                    if (!c2tx.A02.isEmpty()) {
                        c2tx.A02.peek();
                    }
                }
                HashMap map3 = new HashMap();
                Optional optionalA01 = ((C2TX) c0m4.get()).A01();
                if (optionalA01.isPresent()) {
                    str2 = ((C56022ep) optionalA01.get()).A02;
                    map3.put("dest_module_class", ((C56022ep) optionalA01.get()).A01);
                    map3.put("dest_fragment_hash", ((C56022ep) optionalA01.get()).A00);
                    optionalA01.get();
                    map3.putAll(((C56022ep) optionalA01.get()).A03);
                } else {
                    str2 = null;
                }
                if (map2 != null) {
                    map3.putAll(map2);
                }
                C2TX c2tx2 = (C2TX) c0m4.get();
                synchronized (c2tx2.A05) {
                    stack = (Stack) c2tx2.A02.clone();
                }
                C1SJ.A04(c140036gw, c1sj, fbUserSession2, str3, str2, map3);
                C2TX c2tx3 = (C2TX) c0m4.get();
                synchronized (c2tx3.A05) {
                    c2tx3.A02 = stack;
                }
            }
        });
    }

    @Deprecated
    public void A0G(final String str, final Map map, final boolean z) {
        if (((C1SY) this.A0N.get()).A05) {
            return;
        }
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        final FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        final C140036gw c140036gwA00 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313536172006690L) ? A00() : null;
        ((C4C8) this.A0b.get()).Chn(new Runnable() { // from class: X.5Ea
            public static final String __redex_internal_original_name = "NavigationLogger$1";

            @Override // java.lang.Runnable
            public void run() {
                String str2;
                String str3;
                Stack stack;
                C1SJ c1sj = this;
                FbUserSession fbUserSession2 = fbUserSessionA06;
                String str4 = str;
                boolean z2 = z;
                Map map2 = map;
                C140036gw c140036gw = c140036gwA00;
                C0M4 c0m4 = c1sj.A0G;
                Optional optionalA01 = ((C2TX) c0m4.get()).A01();
                Integer num = null;
                if (optionalA01.isPresent()) {
                    str3 = ((C56022ep) optionalA01.get()).A02;
                    str2 = ((C56022ep) optionalA01.get()).A01;
                } else {
                    str2 = null;
                    str3 = null;
                }
                HashMap map3 = new HashMap();
                map3.put("is_modal", Boolean.valueOf(z2));
                map3.put("source_module_class", str2);
                if (map2 != null) {
                    map3.putAll(map2);
                }
                if (map3.containsKey("dest_fragment_hash") && (map3.get("dest_fragment_hash") instanceof Integer)) {
                    num = (Integer) map3.get("dest_fragment_hash");
                }
                C2TX c2tx = (C2TX) c0m4.get();
                synchronized (c2tx.A05) {
                    stack = (Stack) c2tx.A02.clone();
                }
                C1SJ.A04(c140036gw, c1sj, fbUserSession2, str3, str4, map3);
                C2TX c2tx2 = (C2TX) c0m4.get();
                synchronized (c2tx2.A05) {
                    c2tx2.A02 = stack;
                }
                C2TX c2tx3 = (C2TX) c0m4.get();
                synchronized (c2tx3.A05) {
                    if (!c2tx3.A02.isEmpty()) {
                        c2tx3.A02.peek();
                    }
                    c2tx3.A02.push(new C56022ep(num, str4, map2 != null ? (String) map2.get("dest_module_class") : null, map2));
                }
            }
        });
    }
}
