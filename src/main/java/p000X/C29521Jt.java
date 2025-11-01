package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* renamed from: X.1Jt */
/* loaded from: classes2.dex */
public final class C29521Jt extends C4I6 implements InterfaceC09520Lc, C4GU {
    public static final C28051Cd A05;
    public static final C28051Cd A06;
    public static final C28051Cd A07;
    public static final C28051Cd A08 = (C28051Cd) AbstractC28041Cc.A05.A06("qpl/overlay/filter");
    public static final C28051Cd A09;
    public C0M4 A00;
    public final C0M4 A01;
    public final C0M4 A02;
    public final C0M4 A03;
    public volatile boolean A04 = false;

    static {
        C28051Cd c28051Cd = AbstractC28041Cc.A04;
        A06 = (C28051Cd) c28051Cd.A06("debugoverlay/QPL");
        A05 = (C28051Cd) c28051Cd.A06("debugoverlay/enable_modern_ui_preference");
        A09 = (C28051Cd) c28051Cd.A06("debugoverlay/modern_ui_pill_auto_dismiss_delay");
        A07 = (C28051Cd) c28051Cd.A06("debugoverlay/show_failure_cancel_only");
    }

    public C29521Jt() {
        C271818c c271818c = new C271818c(65663);
        this.A01 = c271818c;
        this.A02 = new C271918d(115358);
        this.A03 = new C271918d(115393);
        this.A00 = new C056602h(new C63462u4(this, 0));
        ((FbSharedPreferences) c271818c.get()).CmV(new Runnable() { // from class: X.1Ju
            public static final String __redex_internal_original_name = "QPLOverlay$$ExternalSyntheticLambda1";

            public /* synthetic */ RunnableC29531Ju() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                C29521Jt.A00(this.A00, true);
            }
        });
        ((FbSharedPreferences) c271818c.get()).CmX(this, A06);
        ((FbSharedPreferences) c271818c.get()).CmX(this, A05);
        ((FbSharedPreferences) c271818c.get()).CmX(this, A09);
        ((FbSharedPreferences) c271818c.get()).CmX(this, A07);
        ((FbSharedPreferences) c271818c.get()).CmX(this, A08);
    }

    public static void A00(C29521Jt c29521Jt, boolean z) {
        C0M4 c0m4 = c29521Jt.A01;
        boolean zAc7 = ((FbSharedPreferences) c0m4.get()).Ac7(A06, false);
        if (!z || zAc7) {
            c29521Jt.A00 = new C056602h(new C63462u4(c29521Jt, 1));
            boolean zAc72 = C18N.A0Q(c0m4).Ac7(A07, false);
            FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(c0m4);
            C28051Cd c28051Cd = A08;
            Pattern patternCompile = null;
            C24750yX.A0G(c28051Cd, 1);
            String strBGH = ((C19F) fbSharedPreferencesA0Q).BGH(c28051Cd);
            if (strBGH != null && !strBGH.equals("")) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                String[] strArrSplit = strBGH.split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                int i = 0;
                while (true) {
                    int length = strArrSplit.length;
                    if (i >= length) {
                        break;
                    }
                    String strTrim = strArrSplit[i].trim();
                    if (!strTrim.isEmpty()) {
                        sbA0k.append(".*");
                        sbA0k.append(strTrim);
                        sbA0k.append(".*");
                        if (i < length - 1) {
                            sbA0k.append("|");
                        }
                    }
                    i++;
                }
                if (!sbA0k.toString().isEmpty()) {
                    try {
                        patternCompile = Pattern.compile(sbA0k.toString(), 2);
                    } catch (PatternSyntaxException e) {
                        C18960nH.A0H("QPLOverlay", "Failed to parse QPL filter pattern", e);
                    }
                }
            }
            if (zAc7 != c29521Jt.A04) {
                c29521Jt.A04 = zAc7;
                ((InterfaceC76533fV) c29521Jt.A00.get()).setEnabled(zAc7);
            }
            ((InterfaceC76533fV) c29521Jt.A00.get()).D0b(zAc72 ? C0RG.A01 : C0RG.A00);
            ((InterfaceC76533fV) c29521Jt.A00.get()).D2c(patternCompile);
        }
    }

    @Override // p000X.C4I6, p000X.InterfaceC09520Lc
    public AnonymousClass058 getListenerFlags() {
        return null;
    }

    @Override // p000X.InterfaceC09520Lc
    public AnonymousClass055 getListenerMarkers() {
        return this.A04 ? AnonymousClass055.A01 : AnonymousClass055.A03;
    }

    @Override // p000X.InterfaceC09520Lc
    public String getName() {
        return "qpl_overlay";
    }

    @Override // p000X.C4I6, p000X.InterfaceC09520Lc
    public void onMarkerAnnotate(InterfaceC09780Mr interfaceC09780Mr) {
        if (this.A04) {
            interfaceC09780Mr.AvM();
            interfaceC09780Mr.AvN();
            ((InterfaceC76533fV) this.A00.get()).CDk(interfaceC09780Mr);
        }
    }

    @Override // p000X.C4I6, p000X.InterfaceC09520Lc
    public void onMarkerDrop(InterfaceC09780Mr interfaceC09780Mr) {
        if (this.A04) {
            ((InterfaceC76533fV) this.A00.get()).onMarkerDrop(interfaceC09780Mr);
        }
    }

    @Override // p000X.C4I6, p000X.InterfaceC09520Lc
    public void onMarkerPoint(InterfaceC09780Mr interfaceC09780Mr, String str, C06S c06s, long j, long j2, boolean z, int i) {
        if (this.A04) {
            ((InterfaceC76533fV) this.A00.get()).CDm(c06s, interfaceC09780Mr, str, j);
        }
    }

    @Override // p000X.C4I6, p000X.InterfaceC09520Lc
    public void onMarkerRestart(InterfaceC09780Mr interfaceC09780Mr) {
        if (this.A04) {
            ((InterfaceC76533fV) this.A00.get()).onMarkerRestart(interfaceC09780Mr);
        }
    }

    @Override // p000X.C4I6, p000X.InterfaceC09520Lc
    public void onMarkerStart(InterfaceC09780Mr interfaceC09780Mr) {
        if (this.A04) {
            ((InterfaceC76533fV) this.A00.get()).onMarkerStart(interfaceC09780Mr);
        }
    }

    @Override // p000X.InterfaceC09520Lc
    public void onMarkerStop(InterfaceC09780Mr interfaceC09780Mr) {
        if (this.A04) {
            ((InterfaceC76533fV) this.A00.get()).onMarkerStop(interfaceC09780Mr);
        }
    }

    @Override // p000X.C4GU
    public void onSharedPreferenceChanged(FbSharedPreferences fbSharedPreferences, C28051Cd c28051Cd) {
        A00(this, false);
    }
}
