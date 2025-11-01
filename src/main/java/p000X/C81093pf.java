package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.quicklog.QuickPerformanceLogger;
import dalvik.annotation.optimization.NeverInline;
import java.util.Map;

/* renamed from: X.3pf */
/* loaded from: classes3.dex */
public final class C81093pf {
    public TriState A00;
    public String A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public final C81113ph A08;
    public final FbUserSession A09;
    public final C273418w A0A;

    public C81093pf(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A09 = fbUserSession;
        this.A00 = TriState.UNSET;
        this.A0A = C273518x.A00(16494);
        QuickPerformanceLogger quickPerformanceLoggerA00 = A00(this);
        Map map = C08O.A03;
        String strA01 = AbstractC069208n.A01(C81103pg.class);
        this.A08 = new C81113ph(quickPerformanceLoggerA00, null, strA01 == null ? "MsgrAiStudioConsumption" : strA01, 283780938);
    }

    public static final QuickPerformanceLogger A00(C81093pf c81093pf) {
        return (QuickPerformanceLogger) c81093pf.A0A.A00.get();
    }

    public static final void A01(C81093pf c81093pf) {
        TriState triState = c81093pf.A00;
        if (triState.isSet() && c81093pf.A03 && c81093pf.A04 && c81093pf.A07) {
            if ((!triState.asBoolean() || (c81093pf.A05 && c81093pf.A02)) && !c81093pf.A06) {
                c81093pf.A06 = true;
                A02(c81093pf, C0RG.A00, 283779575);
            }
        }
    }

    @NeverInline
    public static final void A02(C81093pf c81093pf, Integer num, int i) {
        short s;
        QuickPerformanceLogger quickPerformanceLoggerA00 = A00(c81093pf);
        switch (num.intValue()) {
            case 0:
                s = 2;
                break;
            case 1:
                s = 3;
                break;
            default:
                s = 4;
                break;
        }
        quickPerformanceLoggerA00.markerEnd(i, s);
    }

    public static void A03(C81093pf c81093pf, String str) {
        C24750yX.A0G(str, 0);
        c81093pf.A03 = false;
        c81093pf.A05 = false;
        c81093pf.A02 = false;
        c81093pf.A04 = false;
        c81093pf.A07 = false;
        c81093pf.A00 = TriState.UNSET;
        c81093pf.A06 = false;
        A00(c81093pf).markerStart(283779575, true);
        c81093pf.A0G("single_bot_thread_source", str);
    }

    public static final void A04(C81093pf c81093pf, String str) {
        if (A00(c81093pf).isMarkerOn(283782661, false)) {
            A02(c81093pf, !C24750yX.areEqual(c81093pf.A01, str) ? C0RG.A00 : C0RG.A0C, 283782661);
        }
    }

    public static final void A05(C81093pf c81093pf, String str) {
        if (A00(c81093pf).isMarkerOn(283782661, false)) {
            return;
        }
        A00(c81093pf).markerStart(283782661, true);
        A06(c81093pf, "tab_bar_source", str, 283782661);
    }

    public static final void A06(C81093pf c81093pf, String str, String str2, int i) {
        A00(c81093pf).markerAnnotate(i, str, str2);
    }

    public final void A07() {
        A00(this).markerPoint(283782262, AbstractC22351AkC.A00(151));
        A02(this, C0RG.A01, 283782262);
    }

    public final void A08() {
        if (this.A05) {
            return;
        }
        this.A05 = true;
        A0D("thread_creation_succeeded");
        A01(this);
    }

    public final void A09(Integer num) {
        C24750yX.A0G(num, 0);
        A02(this, num, 283774581);
    }

    public final void A0A(Integer num) {
        C24750yX.A0G(num, 0);
        if ((num == C0RG.A01 || num == C0RG.A0C) && !this.A06) {
            this.A06 = true;
            A02(this, num, 283779575);
        }
    }

    @NeverInline
    public final void A0B(Integer num, Integer num2) {
        C24750yX.A0G(num, 0);
        A06(this, "final_immersive_mode", AbstractC27678Czn.A00(num), 283784433);
        Integer num3 = C0RG.A0C;
        if (num2 == num3) {
            A02(this, num3, 283784433);
        }
        A02(this, C0RG.A01, 283784433);
    }

    public final void A0C(String str) {
        A00(this).markerPoint(283774581, str);
    }

    public final void A0D(String str) {
        A00(this).markerPoint(283779575, str);
    }

    public final void A0E(String str, String str2) {
        A06(this, str, str2, 283774581);
    }

    public final void A0F(String str, String str2) {
        C18O.A1K(str, 0, str2);
        if (A00(this).isMarkerOn(283782661, false)) {
            return;
        }
        A05(this, str);
        A06(this, "start_scroll_ai_bot_id", str2, 283782661);
        this.A01 = str2;
    }

    public final void A0G(String str, String str2) {
        A06(this, str, str2, 283779575);
    }

    @NeverInline
    public final void A0H(String str, String str2, boolean z) {
        A03(this, str);
        A0G("is_voice_enabled", String.valueOf(z));
        A0G(AbstractC22351AkC.A00(48), str2);
    }

    @NeverInline
    public final void A0I(String str, String str2, boolean z, boolean z2) {
        A03(this, str);
        A0G("initial_mode", z2 ? "voice" : "text");
        A0G("is_voice_enabled", String.valueOf(z));
        A0G("bot_id", str2);
    }

    public final void A0J(String str, boolean z) {
        C24750yX.A0G(str, 0);
        A00(this).markerStart(283782262, true);
        A06(this, "tab_bar_source", str, 283782262);
        A06(this, "is_voice_enabled", String.valueOf(z), 283782262);
    }

    public final void A0K(boolean z) {
        if (this.A00.isSet()) {
            return;
        }
        TriState triStateValueOf = TriState.valueOf(z);
        this.A00 = triStateValueOf;
        A0G("is_newly_created_thread", String.valueOf(triStateValueOf.asBoolean()));
    }
}
