package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.netchecker.AndroidNetChecker;
import com.facebook.common.netchecker.NetChecker;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.user.model.User;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.1W8 */
/* loaded from: classes2.dex */
public final class C1W8 {
    public String A00;
    public AtomicReference A01;
    public boolean A02;
    public final C273418w A03;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0C;
    public final Map A0D;
    public final boolean A0E;
    public final Context A0F;
    public final C1Uu A0G;
    public final C273418w A0H = C273518x.A00(16494);
    public final C273418w A0B = C273518x.A00(131091);
    public final C273418w A04 = C273518x.A00(65725);
    public final C273418w A0A = C273518x.A00(66262);

    public C1W8() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A0F = contextA00;
        this.A09 = C273518x.A00(65824);
        this.A05 = C27791Ba.A00(contextA00, 65619);
        this.A01 = new AtomicReference(null);
        this.A07 = C273518x.A00(67666);
        this.A06 = C273518x.A00(16750);
        this.A0C = C273518x.A00(69482);
        this.A03 = C273518x.A00(69483);
        this.A0G = C1Uu.A06.A00(contextA00);
        this.A0E = ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A0B.A00.get())).Ac4(36313287066917866L);
        this.A08 = C273318u.A00(16419);
        this.A00 = "";
        this.A0D = new LinkedHashMap();
    }

    public static final int A00(String str) {
        if (C24750yX.areEqual(str, "MESSENGER_HOME_FRAGMENT")) {
            return 1;
        }
        if (C24750yX.areEqual(str, "THREAD_VIEW")) {
            return 2;
        }
        if (!AbstractC18140lj.A0d(str, "ADVANCED_CRYPTO_ONE_TO_ONE", false) && !AbstractC18140lj.A0d(str, "ADVANCED_CRYPTO_GROUP", false) && !AbstractC18140lj.A0d(str, "ONE_TO_ONE", false) && !AbstractC18140lj.A0d(str, "GROUP", false)) {
            return -1;
        }
        List listA0N = AbstractC18130li.A0N(str, new String[]{":"}, 0);
        listA0N.get(0);
        try {
            return (int) Long.parseLong((String) listA0N.get(1));
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    @NeverInline
    public static final BSh A01(C1W8 c1w8, int i) {
        if (i == -1) {
            return new BSh();
        }
        Map map = c1w8.A0D;
        Integer numValueOf = Integer.valueOf(i);
        if (!map.containsKey(numValueOf)) {
            map.put(numValueOf, new BSh());
        }
        return (BSh) C05A.A02(numValueOf, map);
    }

    public static final QuickPerformanceLogger A02(C1W8 c1w8) {
        return (QuickPerformanceLogger) c1w8.A0H.A00.get();
    }

    public static final void A03(C1W8 c1w8, String str, int i) {
        String str2;
        if (A02(c1w8).isMarkerOn(729362838, i)) {
            QuickPerformanceLogger quickPerformanceLoggerA02 = A02(c1w8);
            String strA0Z = AbstractC10760Rg.A0Z(AbstractC93724aA.A00(1416), str);
            C0M4 c0m4 = c1w8.A09.A00;
            quickPerformanceLoggerA02.markerAnnotate(729362838, i, strA0Z, FbNetworkManager.A07(c0m4) ? "connected" : "disconnected");
            A02(c1w8).markerAnnotate(729362838, i, AbstractC10760Rg.A0Z(AbstractC93724aA.A00(1417), str), ((FbNetworkManager) c0m4.get()).A0H());
            A02(c1w8).markerAnnotate(729362838, i, AbstractC10760Rg.A0Z("airplane_mode_", str), C3DD.A00(c1w8.A0F));
            A02(c1w8).markerAnnotate(729362838, i, AbstractC10760Rg.A0Z("chatd_state_", str), C1SM.A00().A02() ? "connected" : "disconnected");
            QuickPerformanceLogger quickPerformanceLoggerA022 = A02(c1w8);
            String strA0Z2 = AbstractC10760Rg.A0Z("mqtt_state_", str);
            int iOrdinal = ((C27U) C273418w.A0D(c1w8.A06)).A01().ordinal();
            quickPerformanceLoggerA022.markerAnnotate(729362838, i, strA0Z2, iOrdinal != 2 ? iOrdinal != 3 ? "connecting" : "disconnected" : "connected");
            QuickPerformanceLogger quickPerformanceLoggerA023 = A02(c1w8);
            String strA0Z3 = AbstractC10760Rg.A0Z("dgw_state_", str);
            C1SO c1so = (C1SO) C273418w.A0D(c1w8.A07);
            User userAwz = ((C4BJ) C273418w.A0D(c1w8.A0A)).Awz();
            if (userAwz == null || (str2 = userAwz.A17) == null) {
                str2 = "";
            }
            int iA00 = c1so.A00(str2);
            quickPerformanceLoggerA023.markerAnnotate(729362838, i, strA0Z3, iA00 != 1 ? iA00 != 2 ? XplatRemoteAsset.UNKNOWN : "disconnected" : "connected");
            QuickPerformanceLogger quickPerformanceLoggerA024 = A02(c1w8);
            String strA0Z4 = AbstractC10760Rg.A0Z("network_prop_", str);
            C61642qt c61642qt = c1w8.A0G.A04;
            Object obj = c61642qt.A06;
            Boolean boolA0K = AnonymousClass001.A0K();
            String strA0x = AbstractC10760Rg.A0x(C24750yX.areEqual(obj, boolA0K) ? "VPN;" : "NotVPN;", C24750yX.areEqual(c61642qt.A03, boolA0K) ? "Metered;" : "NotMetered;", C24750yX.areEqual(c61642qt.A04, boolA0K) ? "Validated;" : "NotValidated;", C24750yX.areEqual(c61642qt.A02, boolA0K) ? "Captive;" : "NotCaptive;");
            C24750yX.A0C(strA0x);
            quickPerformanceLoggerA024.markerAnnotate(729362838, i, strA0Z4, strA0x);
        }
    }

    public final void A04(final FbUserSession fbUserSession, final String str, final String str2, final String str3, final String str4, final String str5, final String str6, final int i) {
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(str2, 2);
        C24750yX.A0G(str3, 3);
        C24750yX.A0G(str4, 4);
        C24750yX.A0G(str6, 6);
        if (this.A0E) {
            ((Executor) this.A08.A00.get()).execute(new Runnable() { // from class: X.5m7
                public static final String __redex_internal_original_name = "ConnectionBannerLogger$logHideConnectionBanner$1";

                @Override // java.lang.Runnable
                public final void run() {
                    C1W8 c1w8 = this;
                    String str7 = str;
                    String str8 = str2;
                    String str9 = str3;
                    String str10 = str4;
                    String str11 = str5;
                    String str12 = str6;
                    int i2 = i;
                    int iA00 = C1W8.A00(str7);
                    if (C1W8.A02(c1w8).isMarkerOn(729362838, iA00)) {
                        C1W8.A02(c1w8).markerPoint(729362838, iA00, "hide_banner");
                        C1W8.A02(c1w8).markerAnnotate(729362838, iA00, "hide_banner_trigger", str8);
                        C1W8.A02(c1w8).markerAnnotate(729362838, iA00, "hide_banner_connection_state", str9);
                        C1W8.A02(c1w8).markerAnnotate(729362838, iA00, "hide_banner_connection_source", str10);
                        QuickPerformanceLogger quickPerformanceLoggerA02 = C1W8.A02(c1w8);
                        C0M4 c0m4 = c1w8.A04.A00;
                        quickPerformanceLoggerA02.markerAnnotate(729362838, iA00, "hide_banner_is_app_background", ((C1GO) c0m4.get()).A0I());
                        C1W8.A02(c1w8).markerAnnotate(729362838, iA00, "hide_banner_hidden_connection_banner", str11);
                        C1W8.A02(c1w8).markerAnnotate(729362838, iA00, "hide_banner_any_active_banner", str12);
                        C1W8.A02(c1w8).markerAnnotate(729362838, iA00, "hide_banner_notification_queue_size", i2);
                        QuickPerformanceLogger quickPerformanceLoggerA022 = C1W8.A02(c1w8);
                        EnumC82853sp enumC82853sp = ((NetChecker) c1w8.A0C.A00.get()).A0C;
                        quickPerformanceLoggerA022.markerAnnotate(729362838, iA00, "hide_banner_netchecker_state", enumC82853sp != null ? enumC82853sp.name() : null);
                        C1W8.A02(c1w8).markerAnnotate(729362838, iA00, "hide_banner_androidnetchecker_state", ((AndroidNetChecker) c1w8.A03.A00.get()).A01().name());
                        C1W8.A02(c1w8).markerAnnotate(729362838, iA00, "hide_banner_time_elapse_ms_since_app_launch", ((C1GO) c0m4.get()).A09());
                        C1W8.A02(c1w8).markerAnnotate(729362838, iA00, "hide_banner_time_elapse_ms_since_app_foreground", ((C1GO) c0m4.get()).A0B());
                        C1W8.A03(c1w8, "end", iA00);
                        if (C1W8.A02(c1w8).isMarkerOn(729362838, iA00)) {
                            BSh bShA01 = C1W8.A01(c1w8, iA00);
                            C1W8.A02(c1w8).markerAnnotate(729362838, iA00, "connectivity_change_count", bShA01.A00);
                            C1W8.A02(c1w8).markerAnnotate(729362838, iA00, "show_banner_count", bShA01.A02);
                            C1W8.A02(c1w8).markerAnnotate(729362838, iA00, "display_on_screen_count", bShA01.A01);
                        }
                        C1W8.A02(c1w8).markerEnd(729362838, iA00, str8.equals("STOP_DATA_SOURCE") ? (short) 4 : (short) 2);
                        c1w8.A0D.remove(Integer.valueOf(iA00));
                    }
                }
            });
        }
    }

    public final void A05(final FbUserSession fbUserSession, final String str, final String str2, final String str3, final String str4, final String str5, final String str6, final int i) {
        C24750yX.A0H(fbUserSession, 0, str2);
        C18P.A1K(str4, str5);
        C24750yX.A0G(str6, 6);
        if (this.A0E) {
            C273418w.A0E(this.A08).execute(new Runnable() { // from class: X.3aJ
                public static final String __redex_internal_original_name = "ConnectionBannerLogger$logShowConnectionBanner$1";

                @Override // java.lang.Runnable
                public final void run() {
                    C1W8 c1w8 = this;
                    String str7 = str;
                    String str8 = str2;
                    String str9 = str3;
                    String str10 = str4;
                    String str11 = str5;
                    String str12 = str6;
                    int i2 = i;
                    int iA00 = C1W8.A00(str7);
                    BSh bShA01 = C1W8.A01(c1w8, iA00);
                    if (!C1W8.A02(c1w8).isMarkerOn(729362838, iA00)) {
                        bShA01.A00 = 0;
                        bShA01.A02 = 0;
                        bShA01.A01 = 0;
                        C1W8.A02(c1w8).markerStart(729362838, iA00, false);
                        C1W8.A02(c1w8).markerAnnotate(729362838, iA00, "banner_version", 3);
                        C1W8.A02(c1w8).markerPoint(729362838, iA00, "show_banner");
                        C1W8.A02(c1w8).markerAnnotate(729362838, iA00, "banner_location", C24750yX.areEqual(str7, "MESSENGER_HOME_FRAGMENT") ? "thread_list" : C24750yX.areEqual(str7, "THREAD_VIEW") ? "thread_view" : (AbstractC18140lj.A0d(str7, "ADVANCED_CRYPTO_GROUP", false) || AbstractC18140lj.A0d(str7, "ADVANCED_CRYPTO_ONE_TO_ONE", false)) ? "stax_thread_view_e2ee" : (AbstractC18140lj.A0d(str7, "GROUP", false) || AbstractC18140lj.A0d(str7, "ONE_TO_ONE", false)) ? "stax_thread_view_open" : XplatRemoteAsset.UNKNOWN);
                        C1W8.A02(c1w8).markerAnnotate(729362838, iA00, "show_banner_trigger", str8);
                        C1W8.A02(c1w8).markerAnnotate(729362838, iA00, "show_banner_connection_source", str11);
                        C1W8.A02(c1w8).markerAnnotate(729362838, iA00, "show_banner_connection_state", str10);
                        C1W8.A02(c1w8).markerAnnotate(729362838, iA00, "show_banner_display_status", str9);
                        QuickPerformanceLogger quickPerformanceLoggerA02 = C1W8.A02(c1w8);
                        C0M4 c0m4 = c1w8.A04.A00;
                        quickPerformanceLoggerA02.markerAnnotate(729362838, iA00, "show_banner_is_app_background", ((C1GO) c0m4.get()).A0I());
                        C1W8.A02(c1w8).markerAnnotate(729362838, iA00, "show_banner_time_elapse_ms_since_app_launch", ((C1GO) c0m4.get()).A09());
                        C1W8.A02(c1w8).markerAnnotate(729362838, iA00, "show_banner_time_elapse_ms_since_app_foreground", ((C1GO) c0m4.get()).A0B());
                        C1W8.A02(c1w8).markerAnnotate(729362838, iA00, "show_banner_active_banner", str12);
                        C1W8.A02(c1w8).markerAnnotate(729362838, iA00, "show_banner_notification_queue_size", i2);
                        QuickPerformanceLogger quickPerformanceLoggerA022 = C1W8.A02(c1w8);
                        EnumC82853sp enumC82853sp = ((NetChecker) C273418w.A0D(c1w8.A0C)).A0C;
                        quickPerformanceLoggerA022.markerAnnotate(729362838, iA00, "show_banner_netchecker_state", enumC82853sp != null ? enumC82853sp.name() : null);
                        C1W8.A02(c1w8).markerAnnotate(729362838, iA00, "show_banner_androidnetchecker_state", ((AndroidNetChecker) C273418w.A0D(c1w8.A03)).A01().name());
                        C1W8.A02(c1w8).markerAnnotate(729362838, iA00, "is_page", C18P.A1O());
                        C1W8.A03(c1w8, "start", iA00);
                    } else if (bShA01.A02 <= 5) {
                        C1W8.A02(c1w8).markerAnnotate(729362838, iA00, AbstractC10760Rg.A0V("show_banner_connection_state_", bShA01.A02), str10);
                        C1W8.A02(c1w8).markerAnnotate(729362838, iA00, AbstractC10760Rg.A0V("show_banner_display_status_", bShA01.A02), str9);
                        QuickPerformanceLogger quickPerformanceLoggerA023 = C1W8.A02(c1w8);
                        String strA0V = AbstractC10760Rg.A0V("show_banner_netchecker_state_", bShA01.A02);
                        EnumC82853sp enumC82853sp2 = ((NetChecker) C273418w.A0D(c1w8.A0C)).A0C;
                        quickPerformanceLoggerA023.markerAnnotate(729362838, iA00, strA0V, enumC82853sp2 != null ? enumC82853sp2.name() : null);
                        C1W8.A02(c1w8).markerAnnotate(729362838, iA00, AbstractC10760Rg.A0V("show_banner_androidnetchecker_state_", bShA01.A02), ((AndroidNetChecker) C273418w.A0D(c1w8.A03)).A01().name());
                    }
                    bShA01.A02++;
                    if (C1W8.A02(c1w8).isMarkerOn(729362838, 1)) {
                        Iterator itA0v = C18O.A0v(c1w8.A0D);
                        while (itA0v.hasNext()) {
                            int iA08 = C18P.A08(itA0v);
                            if (C1W8.A02(c1w8).isMarkerOn(729362838, iA08)) {
                                C1W8.A02(c1w8).markerAnnotate(729362838, iA08, "is_thread_list_banner_active", true);
                            }
                        }
                    }
                }
            });
        }
    }
}
