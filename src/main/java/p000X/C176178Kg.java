package p000X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.litho.LithoView;
import com.facebook.messaging.rtc.incall.impl.dialog.RtcAudioSelectorDialog;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.rsys.audio.gen.AudioDeviceApi;
import com.facebook.rsys.audio.gen.AudioOutputRoute;
import com.facebook.rsys.call.gen.CallModel;
import com.google.common.base.Optional;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.8Kg */
/* loaded from: classes5.dex */
public final class C176178Kg extends AbstractC191338zW {
    public Function0 A00;
    public final Context A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final C273418w A0H;
    public final C273418w A0I;
    public final C273418w A0J;
    public final C273418w A0K;
    public final C273418w A0L;
    public final C273418w A0M;
    public final C273418w A0N;
    public final C273418w A0O;
    public final C273418w A0P;
    public final C4BO A0Q;
    public final InterfaceC22214Ahr A0R;
    public final C1916691h A0S;
    public final AbstractC200789fr A0T;
    public final InterfaceC21965AdO A0U;
    public final AbstractC89654Ge A0V;
    public final C4JB A0W;
    public final InterfaceC22017AeF A0X;
    public final AbstractC191298zS A0Y;
    public final C4I1 A0Z;
    public final C0K4 A0a;
    public final C0K4 A0b;
    public final C0K4 A0c;
    public final C0K4 A0d;
    public final C0K4 A0e;
    public final C0K4 A0f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C176178Kg(Context context, FbUserSession fbUserSession, String str) {
        super(str);
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(context, 2);
        this.A02 = fbUserSession;
        this.A01 = context;
        Integer num = C0RG.A0C;
        this.A0a = AnonymousClass016.A00(num, new C186548qD(this, 6));
        this.A07 = AbstractC29061Hl.A00(context, fbUserSession, 66419);
        this.A0F = AbstractC29061Hl.A00(context, fbUserSession, 100379);
        this.A0K = C273318u.A01(context, 68156);
        this.A09 = AbstractC29061Hl.A00(context, fbUserSession, 65713);
        this.A0D = C273318u.A01(context, 66204);
        this.A05 = AbstractC29061Hl.A00(context, fbUserSession, 68177);
        this.A08 = C273318u.A01(context, 66427);
        this.A03 = AbstractC29061Hl.A00(context, fbUserSession, 66071);
        this.A06 = AbstractC29061Hl.A00(context, fbUserSession, 66475);
        this.A0A = AbstractC29061Hl.A00(context, fbUserSession, 66073);
        this.A0N = AbstractC29061Hl.A00(context, fbUserSession, 66479);
        this.A0L = AbstractC29061Hl.A00(context, fbUserSession, 65971);
        this.A0O = AbstractC29061Hl.A00(context, fbUserSession, 68187);
        this.A0J = AbstractC29061Hl.A00(context, fbUserSession, 66503);
        this.A04 = AbstractC29061Hl.A00(context, fbUserSession, 68165);
        this.A0b = AnonymousClass016.A00(num, new C186548qD(this, 7));
        this.A0c = AnonymousClass016.A01(new C92H(this));
        this.A0H = AbstractC29061Hl.A00(context, fbUserSession, 68132);
        this.A0E = C273318u.A01(context, 67016);
        this.A0M = C273518x.A00(66853);
        this.A0I = AbstractC29061Hl.A00(context, fbUserSession, 69439);
        this.A0B = AbstractC29061Hl.A00(context, fbUserSession, 68174);
        this.A0G = C273518x.A00(83171);
        this.A0C = C273518x.A00(66450);
        this.A0P = C273518x.A00(68241);
        this.A0R = new C1916791i(this, 3);
        this.A0S = new C1916691h(this, 2);
        this.A0Q = new C188478uY(this, 5);
        this.A0d = AnonymousClass016.A01(new C186828qg(str, this, 1));
        this.A0Y = new C191408zd(this, 3);
        this.A0U = new InterfaceC21965AdO() { // from class: X.92I
            @Override // p000X.InterfaceC21965AdO
            public void Bsm() {
                C176178Kg.A01(this.A00);
            }
        };
        this.A0X = new C191288zR(this, 0);
        this.A0T = new C90S(this, 1);
        this.A0V = new C191448zo(this, 1);
        this.A0Z = new C191368zZ(this, 2);
        this.A0W = new C188508ub(this, 3);
        this.A0e = AnonymousClass016.A00(num, new C186548qD(this, 8));
        this.A0f = AnonymousClass016.A00(num, new C186548qD(this, 9));
    }

    public static void A00(C176178Kg c176178Kg) {
        Context contextA00;
        AbstractC165627oS.A0m(c176178Kg.A0L).BfP("AUDIO_OUTPUT");
        ((InterfaceC22322Ajj) C8r3.A0N(c176178Kg)).BPb();
        if (!AbstractC165607oQ.A0j(c176178Kg.A0a).A03(AbstractC165637oT.A0i(((AbstractC191338zW) c176178Kg).A00))) {
            if (!C8r3.A0S(c176178Kg) || (contextA00 = AnonymousClass039.A00(((View) ((InterfaceC22322Ajj) C8r3.A0N(c176178Kg))).getContext(), Activity.class)) == null) {
                return;
            }
            C206049pz c206049pz = (C206049pz) C273418w.A0D(c176178Kg.A0K);
            Activity activityA00 = AbstractC460220k.A00(contextA00);
            C24750yX.A0K(activityA00, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            RtcAudioSelectorDialog rtcAudioSelectorDialog = new RtcAudioSelectorDialog();
            rtcAudioSelectorDialog.A0x(((FragmentActivity) activityA00).BH4(), null);
            c206049pz.A00 = rtcAudioSelectorDialog;
            return;
        }
        if (!C174148Bf.A00(c176178Kg.A0M)) {
            C0M4 c0m4 = c176178Kg.A07.A00;
            ((C8BY) c0m4.get()).A0Y().D4q(!(((C8BY) c0m4.get()).A0Y().AhZ() == C8C9.A05));
            return;
        }
        Context context = c176178Kg.A01;
        C9U0 c9u0 = (C9U0) C273318u.A05(context, 66759);
        boolean z = (c9u0 != null ? InterfaceC186898qn.A00(c9u0) : null) == C8C9.A05;
        AudioDeviceApi audioDeviceApi = (AudioDeviceApi) C273318u.A05(context, 66510);
        if (audioDeviceApi != null) {
            audioDeviceApi.setAudioOutputRoute(z ? AudioOutputRoute.EARPIECE : AudioOutputRoute.SPEAKER);
        }
    }

    public static final void A01(C176178Kg c176178Kg) {
        View view;
        int i;
        if (((C40601pw) c176178Kg.A0H.A00.get()).A05()) {
            return;
        }
        InterfaceC22125Ag9 interfaceC22125Ag9A00 = ((C189978xB) c176178Kg.A0c.getValue()).A00();
        C8KR c8krBN7 = A03(c176178Kg) ? interfaceC22125Ag9A00.BN7() : interfaceC22125Ag9A00.AZw();
        C0M4 c0m4 = c176178Kg.A03.A00;
        c8krBN7.A00 = ((C8J7) c0m4.get()).A06.bottom;
        if (Optional.fromNullable(((C8r3) c176178Kg).A00).isPresent()) {
            C0M4 c0m42 = c176178Kg.A04.A00;
            if (((InterfaceC22289Aj9) c0m42.get()).AXR() == 0 || AbstractC165627oS.A0e(c0m42).A02 != 2) {
                view = (View) ((InterfaceC22322Ajj) Optional.fromNullable(((C8r3) c176178Kg).A00).get());
                i = 0;
            } else {
                view = (View) ((InterfaceC22322Ajj) C8r3.A0N(c176178Kg));
                i = 4;
            }
            view.setImportantForAccessibility(i);
        }
        c176178Kg.A0a(new C92Y(c8krBN7, ((C8J7) c0m4.get()).A06(), c8krBN7.A03));
    }

    public static final void A02(C176178Kg c176178Kg, Runnable runnable) {
        if (C8r3.A0S(c176178Kg)) {
            ((View) ((InterfaceC22322Ajj) C8r3.A0N(c176178Kg))).post(runnable);
        }
    }

    public static final boolean A03(C176178Kg c176178Kg) {
        return C8R2.A0K((CallModel) ((C80023nd) ((AbstractC191338zW) c176178Kg).A00.AqB().invoke()).A00(CallModel.class));
    }

    public void A0d(AGS ags) {
        InterfaceC22289Aj9 interfaceC22289Aj9A0d;
        int i;
        C0K4 c0k4 = this.A0a;
        if (AbstractC165617oR.A1a(ags, AbstractC165607oQ.A0j(c0k4).A08) || AbstractC165617oR.A1a(ags, AbstractC165607oQ.A0j(c0k4).A09) || AbstractC165617oR.A1a(ags, AbstractC165607oQ.A0j(c0k4).A0B) || AbstractC165617oR.A1a(ags, AbstractC165607oQ.A0j(c0k4).A0C)) {
            A00(this);
            return;
        }
        if (AbstractC165617oR.A1a(ags, AbstractC165607oQ.A0j(c0k4).A0H)) {
            ((InterfaceC22322Ajj) C8r3.A0N(this)).BPb();
            AbstractC165627oS.A0v(this.A07).A0Z();
            AbstractC165627oS.A0m(this.A0L).BfP("SWITCH_CAMERA");
            return;
        }
        if (ags.equals(AbstractC165607oQ.A0j(c0k4).B56())) {
            interfaceC22289Aj9A0d = AbstractC165627oS.A0d(this.A04);
            i = 2;
        } else {
            if (!ags.equals(AbstractC165607oQ.A0j(c0k4).AXk())) {
                if (ags.equals(AbstractC165607oQ.A0j(c0k4).Aqp())) {
                    C0M4 c0m4 = this.A08.A00;
                    if (((C8QY) c0m4.get()).A00 == null) {
                        C24750yX.A0O("callActivity");
                        throw C0RU.createAndThrow();
                    }
                    if (((C8QY) c0m4.get()).A02()) {
                        ((C8QY) c0m4.get()).A01(new AG9(this));
                        return;
                    } else {
                        AbstractC165627oS.A0d(this.A04).Cfm(false);
                        AbstractC165627oS.A0l(this.A0L).BfQ("HALO_TAP", AbstractC185028n2.A00("action_type", "halo_sheet"));
                        return;
                    }
                }
                if (ags.equals(AbstractC165607oQ.A0j(c0k4).BNf())) {
                    ((InterfaceC22322Ajj) C8r3.A0N(this)).BPb();
                    A0e(!(AbstractC186988qx.A00(this.A05.A00) != null ? C8R2.A0H(r0) : true));
                    return;
                }
                if (ags.equals(AbstractC165607oQ.A0j(c0k4).B8b())) {
                    ((InterfaceC22322Ajj) C8r3.A0N(this)).BPb();
                    AbstractC165617oR.A0N(this.A03).A0A(C0RG.A0C);
                    return;
                }
                if (ags.equals(AbstractC165607oQ.A0j(c0k4).Am8())) {
                    if (C8r3.A0S(this)) {
                        ((InterfaceC22322Ajj) C8r3.A0N(this)).BPb();
                    }
                    ((C174278Bu) C273418w.A0D(this.A0C)).A03("call_controls", C8R2.A0B(AbstractC165637oT.A0i(((AbstractC191338zW) this).A00)), A03(this));
                    ((C200909g3) C273418w.A0D(this.A0E)).A00(this.A02, ((AbstractC191338zW) this).A01, "User clicked end call");
                    return;
                }
                if (ags.equals(AbstractC165607oQ.A0j(c0k4).B1S())) {
                    Integer numB1Q = ((C189658wZ) this.A0b.getValue()).B1Q();
                    Integer num = C0RG.A00;
                    boolean zA1W = C18O.A1W(numB1Q, num);
                    boolean z = !zA1W;
                    ((C174278Bu) C273418w.A0D(this.A0C)).A04("call_controls", z, A03(this));
                    ((InterfaceC22322Ajj) C8r3.A0N(this)).BPb();
                    AbstractC165627oS.A0v(this.A07).A07.A02(zA1W);
                    ((C191188zH) AbstractC165627oS.A0m(this.A0L)).BhY("TOGGLE_MUTE", null, zA1W);
                    C8JM c8jm = (C8JM) C273418w.A0D(this.A0O);
                    String str = zA1W ? "self_mute" : "self_unmute";
                    Boolean boolValueOf = Boolean.valueOf(zA1W);
                    String strA00 = ECE.A00(444);
                    String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("Event: %s. Surface: %s. Muted: %b", "mute_tap", strA00, boolValueOf);
                    C24750yX.A0C(strLocaleSafe);
                    C8JM.A0A(c8jm, strA00, str, null, strLocaleSafe);
                    if (!C8r3.A0S(this) || C8r3.A0N(this) == null) {
                        return;
                    }
                    Ff4 ff4 = (Ff4) C273418w.A0D(this.A0F);
                    Object objA0N = C8r3.A0N(this);
                    C24750yX.A0K(objA0N, "null cannot be cast to non-null type android.view.View");
                    ff4.A00((Activity) AnonymousClass039.A00(((View) ((InterfaceC22322Ajj) C8r3.A0N(this))).getContext(), Activity.class), (View) objA0N, num, z);
                    return;
                }
                if (!ags.equals(AbstractC165607oQ.A0j(c0k4).Ak0())) {
                    throw C18P.A0d(ags, "Button click not handled: ", AnonymousClass001.A0k());
                }
                ((InterfaceC22322Ajj) C8r3.A0N(this)).BPb();
                C0M4 c0m42 = this.A03.A00;
                boolean z2 = ((C8J7) c0m42.get()).A08;
                ((C8J7) c0m42.get()).A08 = !z2;
                C207429sv c207429sv = (C207429sv) this.A0d.getValue();
                if (z2) {
                    if (c207429sv != null) {
                        C43961wV c43961wV = c207429sv.A01;
                        LithoView lithoView = (LithoView) c43961wV.A01();
                        MigColorScheme migColorScheme = c207429sv.A00;
                        C9KQ c9kq = new C9KQ();
                        c9kq.A01 = migColorScheme;
                        c9kq.A02 = false;
                        c9kq.A00 = c207429sv;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        lithoView.A10(c9kq);
                        c43961wV.A03();
                        QuickPerformanceLogger quickPerformanceLogger = AbstractC204719nZ.A00;
                        if (quickPerformanceLogger.isMarkerOn(696387499)) {
                            quickPerformanceLogger.markerPoint(696387499, "DIALPAD_UI_CLOSED");
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (c207429sv != null) {
                    C43961wV c43961wV2 = c207429sv.A01;
                    c43961wV2.A04();
                    QuickPerformanceLogger quickPerformanceLogger2 = AbstractC204719nZ.A00;
                    if (quickPerformanceLogger2.isMarkerOn(696387499)) {
                        quickPerformanceLogger2.markerPoint(696387499, "DIALPAD_UI_OPENED");
                    }
                    LithoView lithoView2 = (LithoView) c43961wV2.A01();
                    MigColorScheme migColorScheme2 = c207429sv.A00;
                    C9KQ c9kq2 = new C9KQ();
                    c9kq2.A01 = migColorScheme2;
                    c9kq2.A02 = true;
                    c9kq2.A00 = c207429sv;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    lithoView2.A10(c9kq2);
                    c43961wV2.A01().requestFocus();
                    return;
                }
                return;
            }
            if (AbstractC165627oS.A0j(this.A0N).A0E()) {
                AbstractC272018e.A05(147940);
                new GL0(this.A02, this.A01).A01((View) ((InterfaceC22322Ajj) C8r3.A0N(this)));
                return;
            } else {
                interfaceC22289Aj9A0d = AbstractC165627oS.A0d(this.A04);
                i = 1;
            }
        }
        interfaceC22289Aj9A0d.DAQ(i);
    }

    public void A0e(boolean z) {
        if (C8r3.A0S(this)) {
            ((C174278Bu) C273418w.A0D(this.A0C)).A02("call_controls", z, A03(this));
            AbstractC165627oS.A0v(this.A07).A0r(!z);
            C8GQ c8gq = (C8GQ) C273418w.A0D(this.A0B);
            if (z) {
                Activity activity = (Activity) AnonymousClass039.A00(((View) ((InterfaceC22322Ajj) C8r3.A0N(this))).getContext(), Activity.class);
                AOG aog = new AOG(this, z);
                C175548Hi c175548Hi = (C175548Hi) C273418w.A0D(this.A0G);
                if (((C95584dk) C273418w.A0D(c175548Hi.A00)).A00()) {
                    C273418w.A0G(c175548Hi.A01);
                }
                c8gq.A03(activity, aog, "CallControlsPresenter_toggle", false, true);
            } else {
                c8gq.A02("CallControlsPresenter_toggle");
            }
            C0M4 c0m4 = this.A0L.A00;
            ((C191188zH) ((InterfaceC22288Aj8) c0m4.get())).BhY("TOGGLE_VIDEO", null, z);
            if (z) {
                c0m4.get();
            }
        }
    }
}
