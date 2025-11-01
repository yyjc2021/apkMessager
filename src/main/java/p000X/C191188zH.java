package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rsys.crypto.gen.CryptoE2eeModel;
import com.google.common.collect.ImmutableMap;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: X.8zH */
/* loaded from: classes5.dex */
public final class C191188zH implements InterfaceC22288Aj8 {
    public ScheduledFuture A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final Runnable A07;

    public C191188zH(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = fbUserSession;
        this.A02 = AbstractC165607oQ.A0T(fbUserSession);
        this.A03 = AbstractC165607oQ.A0S(fbUserSession);
        this.A05 = AbstractC29061Hl.A02(fbUserSession, 66423);
        this.A06 = C273518x.A00(16431);
        this.A04 = C273318u.A00(16396);
        this.A07 = new Runnable() { // from class: X.93b
            public static final String __redex_internal_original_name = "RtcInCallActionLogger$heartBeatRunnable$1";

            @Override // java.lang.Runnable
            public final void run() {
                C191188zH c191188zH = this.A00;
                if (AbstractC165637oT.A0m(c191188zH.A03).A00 != 0) {
                    AbstractC165637oT.A0n().A03(c191188zH.A01, "__HEARTBEAT__");
                    return;
                }
                ScheduledFuture scheduledFuture = c191188zH.A00;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                    c191188zH.A00 = null;
                }
            }
        };
    }

    public static final ImmutableMap A00(Integer num, String str, boolean z, boolean z2) {
        String str2;
        switch (num.intValue()) {
            case 1:
                str2 = "GROUP_CALL_START";
                break;
            case 2:
                str2 = "GROUP_CALL_JOIN";
                break;
            case 3:
                str2 = "LINK_JOIN";
                break;
            default:
                str2 = "REGULAR";
                break;
        }
        ImmutableMap immutableMapM427of = ImmutableMap.m427of((Object) "type", (Object) str2, (Object) "trigger", (Object) str, (Object) "cb_active", (Object) String.valueOf(z), (Object) "cb_copresent", (Object) String.valueOf(z2));
        C24750yX.A0C(immutableMapM427of);
        return immutableMapM427of;
    }

    public static final void A01(final C191188zH c191188zH) {
        C0M4 c0m4 = c191188zH.A05.A00;
        C185938p6 c185938p6 = (C185938p6) c0m4.get();
        if (c185938p6.A00 == 0) {
            c185938p6.A00();
        }
        if (c185938p6.A00 == 0) {
            c191188zH.ARU("NEW_CALL_START");
            ((C185938p6) c0m4.get()).A00();
            AbstractC165637oT.A0n().A04(c191188zH.A01, "START_LOGGING_SESSION", "LOGGING");
        } else if (c191188zH.A00 != null) {
            return;
        }
        c191188zH.A00 = AbstractC93754aD.A0z(c191188zH.A06).scheduleWithFixedDelay(new Runnable() { // from class: X.8p7
            public static final String __redex_internal_original_name = "RtcInCallActionLogger$startHeartbeat$1";

            @Override // java.lang.Runnable
            public final void run() {
                C191188zH c191188zH2 = this.A00;
                AbstractC93754aD.A0I(c191188zH2.A04).post(c191188zH2.A07);
            }
        }, 30L, 30L, TimeUnit.MINUTES);
    }

    public static final void A02(C191188zH c191188zH, String str, String str2, String str3, Map map) {
        String str4;
        if (str2 != null) {
            map.put("gesture", str2);
            str4 = "CALL_UI";
        } else {
            str4 = "ENGINE";
        }
        if (str3 != null) {
            map.put("gesture_start_state", str3);
        }
        A03(c191188zH, str4, str, map);
    }

    public static final void A03(C191188zH c191188zH, String str, String str2, Map map) {
        ((C8p4) AbstractC165607oQ.A13(C18P.A0H(), 67089)).A02(c191188zH.A01, new C191248zN(map, 1), str2, str);
    }

    public static final boolean A04(C191188zH c191188zH) {
        CryptoE2eeModel cryptoE2eeModel = (CryptoE2eeModel) AbstractC186988qx.A04(CryptoE2eeModel.CONVERTER, AbstractC165637oT.A0k(c191188zH.A02));
        return (cryptoE2eeModel == null || cryptoE2eeModel.mode != 2 || C18N.A1X(C1CO.A08(), 36316577007938790L)) ? false : true;
    }

    @Override // p000X.InterfaceC22288Aj8
    public void ARU(String str) {
        C0M4 c0m4 = this.A05.A00;
        C185938p6 c185938p6 = (C185938p6) c0m4.get();
        if (c185938p6.A00 == 0) {
            c185938p6.A00();
        }
        if (c185938p6.A00 == 0 || AbstractC165637oT.A0m(this.A03).A00 != 0) {
            return;
        }
        AbstractC165637oT.A0n().A02(this.A01, new AGH(str), "END_LOGGING_SESSION", "LOGGING");
        C185938p6 c185938p62 = (C185938p6) c0m4.get();
        c185938p62.A00 = 0L;
        c185938p62.A01 = null;
        ScheduledFuture scheduledFuture = this.A00;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
            this.A00 = null;
        }
    }

    @Override // p000X.InterfaceC22288Aj8
    public void BfH(String str) {
        AbstractC165637oT.A0n().A02(this.A01, new AGJ(ImmutableMap.m424of((Object) "plugin_name", (Object) str), str), "SETTINGS_ITEM_TAP", "CALL_SETTINGS");
    }

    @Override // p000X.InterfaceC22288Aj8
    public void BfP(String str) {
        AbstractC165637oT.A0n().A04(this.A01, AbstractC10760Rg.A0Z("BUTTON_", str), "CALL_UI");
    }

    @Override // p000X.InterfaceC22288Aj8
    public void BfQ(String str, Map map) {
        AbstractC165637oT.A0n().A01(this.A01, new AGJ(map, "BUTTON_"), AbstractC10760Rg.A0Z("BUTTON_", str));
    }

    @Override // p000X.InterfaceC22288Aj8
    public void Bgi(boolean z) {
        AbstractC165637oT.A0n().A04(this.A01, z ? "RAISE_HAND" : "LOWER_HAND", "CALL_UI");
    }

    @Override // p000X.InterfaceC22288Aj8
    public void BhU(String... strArr) {
        AbstractC165637oT.A0n().A01(this.A01, new C191248zN(strArr, 2), "__TAG__");
    }

    @Override // p000X.InterfaceC22288Aj8
    public void BhY(String str, Map map, boolean z) {
        HashMap mapA00 = AbstractC185028n2.A00("state", z ? "on" : "off");
        if (map != null) {
            mapA00.putAll(map);
        }
        AbstractC165637oT.A0n().A01(this.A01, new AGJ(mapA00, "BUTTON_"), AbstractC10760Rg.A0Z("BUTTON_", str));
    }
}
