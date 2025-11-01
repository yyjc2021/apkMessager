package p000X;

import android.os.SystemClock;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.endtoend.EndToEnd;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.perf.background.BackgroundStartupDetector;
import com.facebook.perf.startupstatemachine.StartupStateMachine;
import com.facebook.quicklog.MarkerEditor;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.user.model.User;
import com.messagingclient.componentslogger.components_loggerMCFBridgejniDispatcher;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* renamed from: X.1RX */
/* loaded from: classes2.dex */
public final class C1RX extends AbstractC63092tJ {
    public int A00;
    public int A01;
    public int A02;
    public String A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public long A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D = C273318u.A00(66265);
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final C273418w A0H;
    public final C273418w A0I;
    public final C273418w A0J;
    public final C273418w A0K;
    public final C4A3 A0L;
    public final C49m A0M;
    public final Map A0N;
    public final Set A0O;

    public C1RX() {
        C273418w c273418wA00 = C273518x.A00(67424);
        this.A0H = c273418wA00;
        this.A0K = C273318u.A00(67523);
        this.A0J = C273518x.A00(16604);
        this.A0F = C273518x.A00(65750);
        c273418wA00.A00.get();
        this.A0B = C273518x.A00(67665);
        this.A0E = C273518x.A00(67819);
        this.A0G = C273518x.A00(67821);
        this.A0A = C273518x.A00(67769);
        this.A09 = C273518x.A00(67767);
        this.A0C = C273518x.A00(67031);
        this.A0N = new LinkedHashMap();
        this.A0O = new LinkedHashSet();
        this.A03 = "";
        this.A0I = C273518x.A00(131141);
        this.A0M = new C62462sG(this, 2);
        this.A0L = new C63112tL(this, 1);
    }

    public static final void A00(FbUserSession fbUserSession, final C1RX c1rx, long j) {
        A01(fbUserSession, c1rx, "on_cold_start", 544413960, j);
        BackgroundStartupDetector.Companion.A04(new C1VW(new InterfaceC75763da() { // from class: X.1Xf
            public C31921Xf() {
            }

            @Override // p000X.InterfaceC75763da
            public final void Bw8(int i, boolean z, boolean z2) {
                C1RX c1rx2 = this.A00;
                c1rx2.A0P("bsdColdStartMode", i);
                c1rx2.A0X("bsdIsBackground", BackgroundStartupDetector.Companion.A07());
                c1rx2.A0X("bsd_fg_cold_start", z);
                if (z || z2) {
                    return;
                }
                c1rx2.A0F("Background Cold Start");
            }
        }));
        if (EndToEnd.A05() || EndToEnd.A04() || EndToEnd.isRunningEndToEndTest()) {
            AbstractC17680kp.A00(new InterfaceC21510rm() { // from class: X.3Tl
                @Override // p000X.InterfaceC21510rm
                public void C7s(Throwable th) {
                }

                @Override // p000X.InterfaceC21510rm
                public void C7t() {
                }

                @Override // p000X.InterfaceC21510rm
                public void CCA(Throwable th, boolean z) {
                }

                @Override // p000X.InterfaceC21510rm
                public void CCB(String str, int i) {
                }

                @Override // p000X.InterfaceC21510rm
                public void CCV(Throwable th, boolean z) {
                }

                @Override // p000X.InterfaceC21510rm
                public void CCW(String str, String str2, int i) {
                    if (str2 != null) {
                        C1RX c1rx2 = this.A00;
                        Set set = c1rx2.A0O;
                        if (set.contains(str2)) {
                            return;
                        }
                        set.add(str2);
                        c1rx2.A0I(AbstractC10760Rg.A0Z("native_lib_load/", str2));
                    }
                }

                @Override // p000X.InterfaceC21510rm
                public void COY(Throwable th) {
                }

                @Override // p000X.InterfaceC21510rm
                public void COZ() {
                }

                @Override // p000X.InterfaceC21510rm
                public void CV1(Throwable th) {
                }

                @Override // p000X.InterfaceC21510rm
                public void CV2() {
                }

                @Override // p000X.InterfaceC21510rm
                public void CV3(Throwable th) {
                }

                @Override // p000X.InterfaceC21510rm
                public void CV4(C15G c15g) {
                }
            });
        }
    }

    public static final void A01(FbUserSession fbUserSession, C1RX c1rx, String str, int i, long j) {
        c1rx.A08 = ((C0Js) c1rx.A0F.A00.get()).now();
        C1CO.A08();
        c1rx.A07 = ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341920872996777L);
        c1rx.A02 = 0;
        c1rx.A05 = false;
        c1rx.A01 = 0;
        c1rx.A00 = 0;
        c1rx.A0N.clear();
        c1rx.A04 = false;
        c1rx.A06 = false;
        c1rx.A03 = "";
        c1rx.A0O.clear();
        c1rx.A09(i);
        ((C1VI) c1rx.A0E.A00.get()).A00(c1rx.A0L);
        c1rx.A0E(new C63142tO(fbUserSession, c1rx, 0), j);
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323805437907660L)) {
            components_loggerMCFBridgejniDispatcher.MCIComponentAttributionLoggerStartNative(i, 0, 32832, "MCIQPLTTR");
        }
        ((C29321Iv) c1rx.A0C.A00.get()).A04(i);
        MarkerEditor markerEditorWithMarker = AbstractC63092tJ.A04(c1rx).withMarker(i);
        boolean zA0F = ((C30341Nf) c1rx.A0K.A00.get()).A0F(fbUserSession);
        markerEditorWithMarker.point(str);
        markerEditorWithMarker.annotate("dolphin_enabled", true);
        markerEditorWithMarker.annotate("armadillo_enabled", zA0F);
        markerEditorWithMarker.annotate("applock_enabled", ((C1UO) c1rx.A0B.A00.get()).A01());
        markerEditorWithMarker.annotate("armadillo_expectation_mpl", true);
        markerEditorWithMarker.annotate("bsdIsBackground", BackgroundStartupDetector.Companion.A07());
        markerEditorWithMarker.markerEditingCompleted();
        if (zA0F) {
            c1rx.A0Q("thread_list", HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS, 1L);
        }
        c1rx.A0Q("thread_list", 1, System.currentTimeMillis() - SystemClock.elapsedRealtime());
        if (c1rx.A0I.A00.get() == C02P.A0Q) {
            c1rx.A06();
            c1rx.A0M("thread_list");
        }
        ((C1SK) c1rx.A09.A00.get()).A00(c1rx.A0M);
    }

    public static final void A02(C1RX c1rx) {
        C24750yX.A0C(String.format(Locale.US, "%,d", Arrays.copyOf(new Object[]{Long.valueOf(((C0Js) c1rx.A0F.A00.get()).now() - c1rx.A08)}, 1)));
    }

    public static final boolean A03(C1RX c1rx) {
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323702358430271L) ? ((C1R1) c1rx.A0G.A00.get()).A00 == C0RG.A01 : ((StartupStateMachine) C273418w.A0D(c1rx.A0J)).A03();
    }

    public final void A0d() {
        if (!A0b() || this.A04) {
            return;
        }
        this.A04 = true;
        User user = (User) this.A0D.A00.get();
        if (user != null) {
            A0P("logged_in_user_friends_count", user.A0H);
        }
        A0I("inbox_tray/visible");
        if ((EndToEnd.A05() || EndToEnd.A04() || EndToEnd.isRunningEndToEndTest()) && C18N.A1X(C1CO.A03(), 72341920873127850L)) {
            return;
        }
        A0a(true, "inbox_tray/complete");
    }

    public final void A0e(String str, int i, int i2) {
        StringBuilder sb = new StringBuilder();
        sb.append("inbox_tray/render/");
        sb.append(this.A01 + 1);
        sb.append('/');
        sb.append(str);
        A0I(sb.toString());
        if (!this.A05 && !this.A06) {
            A0V("inbox_tray_render_data_type", str);
            A0P("inbox_tray_render_item_count", i);
            A0P("inbox_tray_render_notes_count", i2);
            User user = (User) C273418w.A0D(this.A0D);
            if (user != null) {
                A0P("logged_in_user_friends_count", user.A0H);
            }
            A02(this);
            A0N("inbox_tray/complete");
        }
        if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322993689743018L)) {
            A0K("thread_list");
        }
        if (this.A01 == 0) {
            super.A00 = C273418w.A01(this.A0F);
        }
        this.A05 = true;
        this.A01++;
    }
}
