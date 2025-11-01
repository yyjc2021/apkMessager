package p000X;

import android.content.Context;
import com.facebook.endtoend.EndToEnd;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.perf.background.BackgroundStartupDetector;
import com.facebook.perf.startupstatemachine.StartupStateMachine;
import com.facebook.presence.DefaultPresenceManager;
import com.facebook.privacy.e2ee.E2eeLoggingConstants;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.quicklog.MarkerEditor;
import java.util.ListIterator;
import java.util.concurrent.TimeUnit;

/* renamed from: X.1Xh */
/* loaded from: classes2.dex */
public final class C31941Xh {
    public C1YN A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public final C273418w A0B = C273518x.A00(68423);
    public final C273418w A0C = C273518x.A00(131128);
    public final C273418w A0A = C273518x.A00(65608);
    public final C273418w A09 = C273518x.A00(68262);

    public static final LightweightQuickPerformanceLogger A00(C31941Xh c31941Xh) {
        return (LightweightQuickPerformanceLogger) c31941Xh.A0C.A00.get();
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r5v0 X.1Xh) */
    public static final synchronized void A01(C31941Xh c31941Xh, String str, String str2) {
        synchronized (c31941Xh) {
            if (A00(c31941Xh).isMarkerOn(91358261, true)) {
                MarkerEditor markerEditorWithMarker = A00(c31941Xh).withMarker(91358261);
                markerEditorWithMarker.annotate(str, true);
                markerEditorWithMarker.annotate("qe_of_active_now_has_page", ((MobileConfigUnsafeContext) C31991Xn.A01((C31991Xn) c31941Xh.A09.A00.get())).Ac4(72340009620606855L));
                markerEditorWithMarker.point(str2);
                markerEditorWithMarker.markerEditingCompleted();
            }
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r8v0 X.1Xh) */
    /* JADX WARN: Removed duplicated region for block: B:93:0x007a A[Catch: all -> 0x00ad, TryCatch #0 {, blocks: (B:63:0x0001, B:65:0x000f, B:67:0x0014, B:69:0x001d, B:71:0x0027, B:73:0x002b, B:75:0x002f, B:76:0x0039, B:78:0x003d, B:80:0x0043, B:82:0x004d, B:88:0x005d, B:90:0x0065, B:85:0x0056, B:91:0x006b, B:93:0x007a, B:95:0x0080, B:97:0x008b, B:99:0x008f, B:101:0x0095, B:103:0x009b, B:105:0x00a1, B:106:0x00a8), top: B:112:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0080 A[Catch: all -> 0x00ad, TryCatch #0 {, blocks: (B:63:0x0001, B:65:0x000f, B:67:0x0014, B:69:0x001d, B:71:0x0027, B:73:0x002b, B:75:0x002f, B:76:0x0039, B:78:0x003d, B:80:0x0043, B:82:0x004d, B:88:0x005d, B:90:0x0065, B:85:0x0056, B:91:0x006b, B:93:0x007a, B:95:0x0080, B:97:0x008b, B:99:0x008f, B:101:0x0095, B:103:0x009b, B:105:0x00a1, B:106:0x00a8), top: B:112:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final synchronized void A02(C31941Xh c31941Xh, String str, String[] strArr, int i) {
        String strA0b;
        String str2;
        synchronized (c31941Xh) {
            if (A00(c31941Xh).isMarkerOn(91358261, true)) {
                C1YN c1yn = c31941Xh.A00;
                if (c1yn != null) {
                    strA0b = str;
                    if (!C1YN.A03.contains(str)) {
                        Integer numA00 = c1yn.A00();
                        int iIntValue = numA00.intValue();
                        if (iIntValue != 0) {
                            Integer num = c1yn.A00;
                            if (num != numA00 && num != C0RG.A0C) {
                                c1yn.A00 = numA00;
                                c1yn.A01 = C1YN.A04.listIterator();
                            }
                            ListIterator listIterator = c1yn.A01;
                            if (listIterator != null) {
                                if (listIterator.hasNext() && C24750yX.areEqual(listIterator.next(), str)) {
                                    switch (iIntValue) {
                                        case 0:
                                            str2 = "";
                                            break;
                                        case 1:
                                            str2 = E2eeLoggingConstants.PARTIAL_FAIL;
                                            break;
                                        default:
                                            str2 = "full";
                                            break;
                                    }
                                    if (str2.equalsIgnoreCase(E2eeLoggingConstants.PARTIAL_FAIL)) {
                                        strA0b = AbstractC10760Rg.A0b(str2, str, '_');
                                    }
                                } else {
                                    listIterator.previous();
                                }
                            }
                        }
                    }
                    ((C21G) c31941Xh.A0B.A00.get()).A01();
                    String strValueOf = i >= 0 ? String.valueOf(i) : null;
                    if (strA0b != null) {
                        A00(c31941Xh).markerPoint(91358261, strA0b, strValueOf);
                        for (String str3 : strArr) {
                            if (str3 != null && str3.length() != 0 && !str3.equalsIgnoreCase(str) && !str3.equalsIgnoreCase(strA0b)) {
                                A00(c31941Xh).markerPoint(91358261, str3, strValueOf);
                            }
                        }
                    }
                }
                strA0b = null;
                ((C21G) c31941Xh.A0B.A00.get()).A01();
                if (i >= 0) {
                }
                if (strA0b != null) {
                }
            }
        }
    }

    public final synchronized void A03() {
        try {
            if (A00(this).isMarkerOn(91358261, true)) {
                A00(this).markerAnnotate(91358261, "fail_reason", "contacts_loader_error");
                A00(this).markerEnd(91358261, (short) 3);
            }
        } finally {
        }
    }

    public final synchronized void A04(int i) {
        A02(this, "load_active_users_end", new String[0], i);
        if (((C21G) this.A0B.A00.get()).A02() && this.A03 && !this.A08 && i != 0) {
            this.A08 = true;
            A01(this, "msys_contact_loading_end", "msys_contact_loading_end");
        }
    }

    public final synchronized void A05(Context context, Long l) {
        String str;
        if (((C31951Xi) C272118f.A01(83206)).A07()) {
            if (!BackgroundStartupDetector.Companion.A07() || EndToEnd.A05() || EndToEnd.A04() || EndToEnd.isRunningEndToEndTest()) {
                if (A00(this).isMarkerOn(91358261, true)) {
                    A00(this).markerAnnotate(91358261, "cancel_reason", "new_start_while_already_logging");
                    A00(this).markerEnd(91358261, (short) 4);
                }
                A00(this).markerStart(91358261, 0, l != null ? l.longValue() : 0L, TimeUnit.MILLISECONDS);
                MarkerEditor markerEditorWithMarker = A00(this).withMarker(91358261);
                markerEditorWithMarker.annotate("app_mode", AbstractC31971Xk.A00(context) ? "chat_heads" : "activity");
                StartupStateMachine startupStateMachine = (StartupStateMachine) C272118f.A01(16604);
                markerEditorWithMarker.annotate("startup_type", startupStateMachine.A03() ? "cold_start" : startupStateMachine.A05() ? "warm_start" : startupStateMachine.A04() ? "lukewarm_start" : "hot_start");
                markerEditorWithMarker.annotate("mqtt_connection_state", ((DefaultPresenceManager) ((C46M) this.A0A.A00.get())).A00 == EnumC32091Xz.A03 ? "disconnected" : "connected");
                C1YN c1yn = this.A00;
                if (c1yn != null) {
                    switch (c1yn.A00().intValue()) {
                        case 0:
                            str = "none";
                            break;
                        case 1:
                            str = E2eeLoggingConstants.PARTIAL_FAIL;
                            break;
                        default:
                            str = "full";
                            break;
                    }
                } else {
                    str = "none";
                }
                markerEditorWithMarker.annotate("presence_download_state", str);
                markerEditorWithMarker.markerEditingCompleted();
            }
            this.A00 = (C1YN) AbstractC272018e.A05(67405);
            this.A01 = false;
            this.A02 = false;
            this.A05 = false;
            this.A04 = false;
            this.A03 = false;
            this.A08 = false;
            this.A06 = false;
            this.A07 = false;
        }
    }

    public final synchronized void A06(String str, int i) {
        A02(this, str, new String[0], i);
    }
}
