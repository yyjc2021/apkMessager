package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.Random;

/* renamed from: X.3xV */
/* loaded from: classes3.dex */
public final class C85123xV implements InterfaceC93444Ze {
    public final C85113xU A00;
    public final InterfaceC88924Cq A01;
    public final InterfaceC12750aj A02;
    public final C49082Ek A03;
    public final C32061Xv A04;

    public C85123xV(C49082Ek c49082Ek, C85113xU c85113xU, InterfaceC88924Cq interfaceC88924Cq, C32061Xv c32061Xv, InterfaceC12750aj interfaceC12750aj) {
        C24750yX.A0G(c49082Ek, 1);
        C24750yX.A0G(interfaceC88924Cq, 2);
        C24750yX.A0G(interfaceC12750aj, 3);
        C24750yX.A0G(c85113xU, 4);
        C24750yX.A0G(c32061Xv, 5);
        this.A03 = c49082Ek;
        this.A01 = interfaceC88924Cq;
        this.A02 = interfaceC12750aj;
        this.A00 = c85113xU;
        this.A04 = c32061Xv;
    }

    private final C49202Ew A00(final String str, long j) {
        C49082Ek c49082Ek = this.A03;
        C49202Ew c49202EwA00 = C49082Ek.A00(c49082Ek.A00.A00(j), new InterfaceC162097iB() { // from class: X.5Eo
            @Override // p000X.InterfaceC162097iB
            public final C49182Eu AgY(String str2) {
                if (str2 == null || !str2.equalsIgnoreCase("configID")) {
                    return null;
                }
                return new C49182Eu(str);
            }
        }, c49082Ek);
        C24750yX.A0C(c49202EwA00);
        return c49202EwA00;
    }

    private final String A01() {
        String strBGD = ((MobileConfigUnsafeContext) this.A01).BGD(36879462536578001L);
        C24750yX.A0C(strBGD);
        String strReplace = strBGD.replace(';', ' ');
        C24750yX.A0C(strReplace);
        return strReplace.length() > 0 ? AbstractC10760Rg.A0k("www.facebook.com www.prod.facebook.com www.intern.facebook.com www.workplace.com", " ", strReplace) : "www.facebook.com www.prod.facebook.com www.intern.facebook.com www.workplace.com";
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.InterfaceC93444Ze
    public boolean Ac3(String str, String str2, boolean z) {
        InterfaceC88924Cq interfaceC88924Cq;
        long j;
        boolean zA0V = C24750yX.A0V(str, str2);
        if (!str2.equals("isLiveQueryEnabled")) {
            return str2.equals("isInitialThroughWWW") ? A00(str, 36873350798180400L).A03("client_initials_enabled", zA0V) : z;
        }
        switch (str.hashCode()) {
            case -1914647593:
                if (str.equals("aloha_live_query_group")) {
                    interfaceC88924Cq = this.A01;
                    j = 2342155789471323880L;
                    break;
                }
                return A00(str, 36873350798180400L).A03("live_query_enabled", z);
            case -1325624750:
                if (str.equals("aloha_blacklisted_apks_live_config")) {
                    interfaceC88924Cq = this.A01;
                    j = 36312780257498854L;
                    break;
                }
                return A00(str, 36873350798180400L).A03("live_query_enabled", z);
            case -494094016:
                if (str.equals("aloha_android_living_room_for_thread")) {
                    interfaceC88924Cq = this.A01;
                    j = 36312780257433317L;
                    break;
                }
                return A00(str, 36873350798180400L).A03("live_query_enabled", z);
            case -253273610:
                if (str.equals("aloha_ambient")) {
                    interfaceC88924Cq = this.A01;
                    j = 2342155789470996195L;
                    break;
                }
                return A00(str, 36873350798180400L).A03("live_query_enabled", z);
            case 915767494:
                if (str.equals("portal_calendar_fetch_item")) {
                    interfaceC88924Cq = this.A01;
                    j = 36312780257367780L;
                    break;
                }
                return A00(str, 36873350798180400L).A03("live_query_enabled", z);
            case 1303597276:
                if (str.equals("aloha_template")) {
                    interfaceC88924Cq = this.A01;
                    j = 36312780257564391L;
                    break;
                }
                return A00(str, 36873350798180400L).A03("live_query_enabled", z);
            default:
                return A00(str, 36873350798180400L).A03("live_query_enabled", z);
        }
        if (C18N.A1X(interfaceC88924Cq, j)) {
            return zA0V;
        }
        return A00(str, 36873350798180400L).A03("live_query_enabled", z);
    }

    @Override // p000X.InterfaceC93444Ze
    public double AkP(String str, String str2, double d) {
        C24750yX.A0I(str, str2);
        if (!"liveQueryLoggingSamplingRate".equals(str2)) {
            return d;
        }
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) this.A01;
        if (!mobileConfigUnsafeContext.Ac4(2342155437283284142L)) {
            return d;
        }
        if (mobileConfigUnsafeContext.Ac4(36312428069328045L)) {
            return 1.0d;
        }
        return A00(str, 36875378022875667L).A01("sampling_rate", d);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.InterfaceC93444Ze
    public boolean AqI(String str, boolean z) {
        InterfaceC88924Cq interfaceC88924Cq;
        long j;
        C24750yX.A0G(str, 0);
        switch (str.hashCode()) {
            case -2126914005:
                if (str.equals("includeConfigIDInMethod")) {
                    interfaceC88924Cq = this.A01;
                    j = 2342153410058912042L;
                    break;
                }
                return z;
            case -321287432:
                if (str.equals("isPaused")) {
                    if (C1XO.A01()) {
                        return false;
                    }
                    Object obj = this.A02.get();
                    C24750yX.A0F(obj);
                    return AnonymousClass001.A1U(obj);
                }
                return z;
            case 722959859:
                if (str.equals("usePigeonCountersXPlat")) {
                    return false;
                }
                return z;
            case 1872883723:
                if (str.equals("deduplicateResponse")) {
                    interfaceC88924Cq = this.A01;
                    j = 2342153410058846505L;
                    break;
                }
                return z;
            case 2107847360:
                if (str.equals("isIndefinitelyRetryableErrorsEnabled")) {
                    interfaceC88924Cq = this.A01;
                    j = 2342155231124591222L;
                    break;
                }
                return z;
            default:
                return z;
        }
        return C18N.A1X(interfaceC88924Cq, j);
    }

    @Override // p000X.InterfaceC93444Ze
    public int AqJ(String str, int i) {
        C24750yX.A0G(str, 0);
        return str.equals("asyncQueryInitialDataTimeoutInMs") ? (int) ((MobileConfigUnsafeContext) this.A01).AxI(36605160157093401L) : i;
    }

    @Override // p000X.InterfaceC93444Ze
    public String AqK(String str, String str2) {
        C24750yX.A0G(str, 0);
        C24750yX.A0G(str2, 1);
        if (str.equals("liveQuerySandboxOverride")) {
            String strBGH = ((FbSharedPreferences) this.A00.A00.A00.get()).BGH(C1E9.A0e);
            if (strBGH != null && strBGH.length() != 0 && !strBGH.equals("facebook.com")) {
                if (!strBGH.startsWith("www.")) {
                    strBGH = AbstractC10760Rg.A0Z("www.", strBGH);
                }
                String strA0k = AbstractC10760Rg.A0k(" ", A01(), " ");
                C24750yX.A0C(strA0k);
                String strA0k2 = AbstractC10760Rg.A0k(" ", strBGH, " ");
                C24750yX.A0C(strA0k2);
                if (!AbstractC18130li.A0V(strA0k, strA0k2, false) && strBGH != null) {
                    return strBGH;
                }
            }
        } else if (str.equals("javascriptSandboxBlocklist")) {
            return A01();
        }
        return str2;
    }

    @Override // p000X.InterfaceC93444Ze
    public int Att(String str, String str2, int i) {
        C24750yX.A0I(str, str2);
        if (!str2.equals("pollingInterval")) {
            return i;
        }
        if (C18N.A1X(this.A01, 36310400844824872L)) {
            return -1;
        }
        return (int) A00(str, 36873350798180400L).A02("polling_interval_sec", 5L);
    }

    @Override // p000X.InterfaceC93444Ze
    public String BGN(String str, String str2, String str3) {
        C24750yX.A0I(str, str2);
        C24750yX.A0G(str3, 2);
        if (str2.equals("liveQueryForceLogContext")) {
            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) this.A01;
            if (mobileConfigUnsafeContext.Ac4(2342155437283284142L)) {
                C49202Ew c49202EwA00 = A00(str, 36875378022875667L);
                if (mobileConfigUnsafeContext.Ac4(36312428069328045L) || new Random().nextDouble() < c49202EwA00.A01("sampling_rate", 0.0d)) {
                    C49182Eu c49182EuA00 = C49202Ew.A00(c49202EwA00, "force_log_context");
                    String string = c49182EuA00 != null ? c49182EuA00.toString() : "";
                    C24750yX.A0C(string);
                    return string;
                }
            }
        }
        return str3;
    }
}
