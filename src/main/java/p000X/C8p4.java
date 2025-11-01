package p000X;

import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.rtc.links.api.VideoChatLink;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rtc.interfaces.RtcCallStartParams;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: X.8p4 */
/* loaded from: classes5.dex */
public final class C8p4 {
    public static final C36591i1 A0D = C36591i1.A00("rtc_call", "rtc_call_action");
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C125145uo A09;
    public final C1Ae A0A;
    public final C125175ur A0B;
    public final ExecutorService A0C;

    public C8p4(C1Ae c1Ae) {
        this.A0A = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        this.A00 = C273318u.A03(interfaceC76673fl, 66377);
        this.A02 = C273318u.A03(interfaceC76673fl, 66415);
        this.A03 = C273318u.A03(interfaceC76673fl, 66379);
        this.A01 = C273318u.A03(interfaceC76673fl, 66378);
        this.A05 = C273318u.A03(interfaceC76673fl, 66381);
        this.A04 = C273318u.A03(interfaceC76673fl, 66380);
        this.A06 = C273318u.A03(interfaceC76673fl, 66382);
        this.A08 = C273318u.A03(interfaceC76673fl, 66416);
        this.A07 = C273518x.A00(65723);
        ExecutorService executorService = (ExecutorService) C272118f.A01(16414);
        this.A0C = executorService;
        C125175ur c125175ur = new C125175ur();
        this.A0B = c125175ur;
        C125145uo c125145uo = (C125145uo) C272118f.A01(66729);
        this.A09 = c125145uo;
        if (c125145uo.A01) {
            c125175ur.A01(new CallableC187768sW(this, 7), executorService);
        }
    }

    public static final void A00(FbUserSession fbUserSession, final InterfaceC22022AeK interfaceC22022AeK, final C8p4 c8p4, final String str, final String str2, final boolean z) {
        final C273418w c273418wA01 = AbstractC29061Hl.A01(c8p4.A0A.A00.A00, fbUserSession, 66425);
        Callable callable = new Callable() { // from class: X.8p5
            /* JADX WARN: Removed duplicated region for block: B:101:0x0231  */
            /* JADX WARN: Removed duplicated region for block: B:113:0x0279  */
            /* JADX WARN: Removed duplicated region for block: B:125:0x02c1  */
            /* JADX WARN: Removed duplicated region for block: B:134:0x0306  */
            @Override // java.util.concurrent.Callable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public /* bridge */ /* synthetic */ Object call() {
                String strAXF;
                long jIncrementAndGet;
                C8C9 c8c9A00;
                String strName;
                InterfaceC186898qn interfaceC186898qn;
                InterfaceC186898qn interfaceC186898qn2;
                InterfaceC186898qn interfaceC186898qn3;
                Integer numAdc;
                String str3;
                Integer num;
                String str4;
                Integer num2;
                String str5;
                String str6;
                C8p4 c8p42 = c8p4;
                C35291fi c35291fi = (C35291fi) c8p42.A07.A00.get();
                if (C8QL.A00 == null) {
                    synchronized (C8QL.class) {
                        if (C8QL.A00 == null) {
                            C8QL.A00 = new C8QL(c35291fi);
                        }
                    }
                }
                C63082tI c63082tIA3v = C8QL.A00.A00.A3v(C8p4.A0D);
                if (!c63082tIA3v.A0F()) {
                    return null;
                }
                String str7 = str;
                c63082tIA3v.A0D("action_name", str7);
                String str8 = str2;
                if (str8 != null) {
                    c63082tIA3v.A0D("action_source", str8);
                }
                InterfaceC22022AeK interfaceC22022AeK2 = interfaceC22022AeK;
                if (interfaceC22022AeK2 == null || (strAXF = interfaceC22022AeK2.AXF()) == null) {
                    strAXF = "";
                }
                c63082tIA3v.A0D("action_params", strAXF);
                C8QM c8qm = (C8QM) c8p42.A02.A00.get();
                if (c8qm != null) {
                    boolean z2 = z;
                    c63082tIA3v.A0D("caller_id", "");
                    C0M4 c0m4 = c8qm.A00.A00;
                    c63082tIA3v.A0D("call_type", ((C49W) c0m4.get()).BVJ(false) ? "VIDEO" : "AUDIO");
                    c63082tIA3v.A0D(TraceFieldType.SessionType, "MESSENGER");
                    c63082tIA3v.A0B("outgoing_call_param", Boolean.valueOf(((C40531pn) ((C49W) c0m4.get())).A0S));
                    c63082tIA3v.A0D("conference_name", "");
                    c63082tIA3v.A0D("server_info_data", ((C40531pn) ((C49W) c0m4.get())).A0F);
                    if (((C40531pn) ((C49W) c0m4.get())).A08 == null) {
                        str6 = null;
                    } else {
                        RtcCallStartParams rtcCallStartParams = ((C40531pn) ((C49W) c0m4.get())).A08;
                        C24750yX.A0F(rtcCallStartParams);
                        str6 = rtcCallStartParams.A0F;
                    }
                    c63082tIA3v.A0D("navigation_trigger_param", str6);
                    if (z2) {
                        c63082tIA3v.A0D("peer_user_ids", AbstractC12100Xa.A0b(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, "", "", c8qm.A01(), null, -1));
                    }
                    c63082tIA3v.A0C("seconds_since_call_start", Double.valueOf(C8QM.A00(c8qm) == -1 ? -1.0d : C8QM.A00(c8qm) / TimeUnit.SECONDS.toMillis(1L)));
                }
                if (c8p42.A05.A00.get() != null) {
                    String str9 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                    c63082tIA3v.A0D("device_orientation", OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID);
                    int i = (FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02).getResources().getConfiguration().orientation;
                    switch ((i != 1 ? i != 2 ? C0RG.A00 : C0RG.A0C : C0RG.A01).intValue()) {
                        case 0:
                            break;
                        case 1:
                            str9 = "PORTRAIT";
                            break;
                        default:
                            str9 = "LANDSCAPE";
                            break;
                    }
                    c63082tIA3v.A0D("interface_orientation", str9);
                }
                C8QR c8qr = (C8QR) c8p42.A01.A00.get();
                if (c8qr != null) {
                    C0M4 c0m42 = c8qr.A00.A00;
                    c63082tIA3v.A0C("battery_level", Float.valueOf(((C99234kL) c0m42.get()).A01()));
                    Intent intentA00 = C99234kL.A00((C99234kL) c0m42.get());
                    if (intentA00 == null) {
                        num = C0RG.A00;
                    } else {
                        int intExtra = intentA00.getIntExtra("plugged", 0);
                        num = intExtra != 1 ? intExtra != 2 ? intExtra != 4 ? C0RG.A01 : C0RG.A0Y : C0RG.A0C : C0RG.A0N;
                    }
                    int iIntValue = num.intValue();
                    switch ((iIntValue != 0 ? iIntValue != 1 ? C0RG.A0C : C0RG.A01 : C0RG.A00).intValue()) {
                        case 0:
                            str4 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                            break;
                        case 1:
                            str4 = "UNPLUGGED";
                            break;
                        default:
                            str4 = "PLUGGED";
                            break;
                    }
                    c63082tIA3v.A0D("battery_plugged_state", str4);
                    switch (((C99234kL) c0m42.get()).A02().intValue()) {
                        case 0:
                            num2 = C0RG.A00;
                            break;
                        case 1:
                        case 2:
                            num2 = C0RG.A0C;
                            break;
                        case 3:
                        case 4:
                        case 5:
                        default:
                            num2 = C0RG.A01;
                            break;
                        case 6:
                            num2 = C0RG.A0N;
                            break;
                    }
                    switch (num2.intValue()) {
                        case 0:
                            str5 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                            break;
                        case 1:
                            str5 = "CHARGING";
                            break;
                        case 2:
                            str5 = "NOT_CHARGING";
                            break;
                        default:
                            str5 = "FULL";
                            break;
                    }
                    c63082tIA3v.A0D("battery_charge_state", str5);
                }
                C8QS c8qs = (C8QS) c8p42.A08.A00.get();
                if (c8qs != null) {
                    InterfaceC22250AiV interfaceC22250AiV = ((C8QT) c8qs.A00.A00.get()).A01;
                    if (interfaceC22250AiV == null || (numAdc = interfaceC22250AiV.Adc()) == null) {
                        numAdc = C0RG.A00;
                    }
                    switch (numAdc.intValue()) {
                        case 1:
                            str3 = "FRONT";
                            break;
                        case 2:
                            str3 = "BACK";
                            break;
                        default:
                            str3 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                            break;
                    }
                    c63082tIA3v.A0D("camera_facing", str3);
                }
                C8QU c8qu = (C8QU) c8p42.A00.A00.get();
                if (c8qu != null) {
                    C0M4 c0m43 = c8qu.A00;
                    CallModel callModelA01 = C8QN.A01(((C40561pr) c0m43.get()).A01());
                    boolean z3 = false;
                    if (callModelA01 != null && C8R2.A0F(callModelA01)) {
                        z3 = true;
                    }
                    c63082tIA3v.A0B("is_microphone_muted", Boolean.valueOf(z3));
                    boolean z4 = false;
                    if (C8QV.A00(((C40561pr) c0m43.get()).A01()).callState != 0) {
                        if (((C174148Bf) c8qu.A03.A00.get()).A01()) {
                            C9U0 c9u0 = (C9U0) AbstractC93744aC.A0f(c8qu.A02, 66759);
                            if (c9u0 != null && (interfaceC186898qn3 = c9u0.A02.A00) != null && interfaceC186898qn3.BVh()) {
                                z4 = true;
                            }
                        } else {
                            C8BY c8by = (C8BY) c8qu.A01.get();
                            InterfaceC186898qn interfaceC186898qnA0Y = c8by.A06;
                            if (interfaceC186898qnA0Y == null) {
                                interfaceC186898qnA0Y = c8by.A0Y();
                            }
                            if (interfaceC186898qnA0Y.BVh()) {
                            }
                        }
                    }
                    c63082tIA3v.A0B("is_bluetooth_available", Boolean.valueOf(z4));
                    boolean z5 = false;
                    if (C8QV.A00(((C40561pr) c0m43.get()).A01()).callState != 0) {
                        if (((C174148Bf) c8qu.A03.A00.get()).A01()) {
                            C9U0 c9u02 = (C9U0) AbstractC93744aC.A0f(c8qu.A02, 66759);
                            if (((c9u02 == null || (interfaceC186898qn2 = c9u02.A02.A00) == null) ? null : interfaceC186898qn2.AhZ()) == C8C9.A02) {
                                z5 = true;
                            }
                        } else {
                            C8BY c8by2 = (C8BY) c8qu.A01.get();
                            InterfaceC186898qn interfaceC186898qnA0Y2 = c8by2.A06;
                            if (interfaceC186898qnA0Y2 == null) {
                                interfaceC186898qnA0Y2 = c8by2.A0Y();
                            }
                            if (interfaceC186898qnA0Y2.BWC()) {
                            }
                        }
                    }
                    c63082tIA3v.A0B("is_bluetooth_on", Boolean.valueOf(z5));
                    boolean z6 = false;
                    if (C8QV.A00(((C40561pr) c0m43.get()).A01()).callState != 0) {
                        if (((C174148Bf) c8qu.A03.A00.get()).A01()) {
                            C9U0 c9u03 = (C9U0) AbstractC93744aC.A0f(c8qu.A02, 66759);
                            if (((c9u03 == null || (interfaceC186898qn = c9u03.A02.A00) == null) ? null : interfaceC186898qn.AhZ()) == C8C9.A05) {
                                z6 = true;
                            }
                        } else {
                            C8BY c8by3 = (C8BY) c8qu.A01.get();
                            InterfaceC186898qn interfaceC186898qnA0Y3 = c8by3.A06;
                            if (interfaceC186898qnA0Y3 == null) {
                                interfaceC186898qnA0Y3 = c8by3.A0Y();
                            }
                            if (interfaceC186898qnA0Y3.BWE()) {
                            }
                        }
                    }
                    c63082tIA3v.A0B("is_speakerphone_on", Boolean.valueOf(z6));
                    boolean z7 = false;
                    if (C8QV.A00(((C40561pr) c0m43.get()).A01()).callState != 0) {
                        if (((C174148Bf) c8qu.A03.A00.get()).A01()) {
                            C9U0 c9u04 = (C9U0) AbstractC93744aC.A0f(c8qu.A02, 66759);
                            if (c9u04 != null && c9u04.A02.A00.BY6()) {
                                z7 = true;
                            }
                        } else {
                            C8BY c8by4 = (C8BY) c8qu.A01.get();
                            InterfaceC186898qn interfaceC186898qnA0Y4 = c8by4.A06;
                            if (interfaceC186898qnA0Y4 == null) {
                                interfaceC186898qnA0Y4 = c8by4.A0Y();
                            }
                            if (interfaceC186898qnA0Y4.BY6()) {
                            }
                        }
                    }
                    c63082tIA3v.A0B("is_headset_attached", Boolean.valueOf(z7));
                    int i2 = C8QV.A00(((C40561pr) c0m43.get()).A01()).callState;
                    String strName2 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                    if (i2 != 0) {
                        if (((C174148Bf) c8qu.A03.A00.get()).A01()) {
                            C9U0 c9u05 = (C9U0) AbstractC93744aC.A0f(c8qu.A02, 66759);
                            if (c9u05 != null && (c8c9A00 = InterfaceC186898qn.A00(c9u05)) != null && (strName = c8c9A00.name()) != null) {
                                strName2 = strName;
                            }
                        } else {
                            C8BY c8by5 = (C8BY) c8qu.A01.get();
                            InterfaceC186898qn interfaceC186898qnA0Y5 = c8by5.A06;
                            if (interfaceC186898qnA0Y5 == null) {
                                interfaceC186898qnA0Y5 = c8by5.A0Y();
                            }
                            strName2 = interfaceC186898qnA0Y5.AhZ().name();
                        }
                    }
                    c63082tIA3v.A0D("audio_output_name", strName2);
                }
                C185938p6 c185938p6 = (C185938p6) c273418wA01.A00.get();
                if (c185938p6 != null) {
                    if (c185938p6.A00 == 0) {
                        c185938p6.A00();
                    }
                    c63082tIA3v.A0C("logging_instance_id", Long.valueOf(c185938p6.A00));
                    if (c185938p6.A00 == 0) {
                        c185938p6.A00();
                    }
                    AtomicLong atomicLong = c185938p6.A01;
                    if (atomicLong == null) {
                        C18960nH.A0G("RtcLoggingSession", "Unexpected unset row number");
                        jIncrementAndGet = -1;
                    } else {
                        jIncrementAndGet = atomicLong.incrementAndGet();
                    }
                    c63082tIA3v.A0C("rownum", Long.valueOf(jIncrementAndGet));
                    c63082tIA3v.A0C("logger_schema_version", 1);
                }
                C8QW c8qw = (C8QW) c8p42.A03.A00.get();
                if (c8qw != null) {
                    c63082tIA3v.A0C("ms_steady", Long.valueOf(((C0Js) c8qw.A01.A00.get()).now()));
                    c63082tIA3v.A0C("ms_since_epoch", Long.valueOf(((InterfaceC17960lN) c8qw.A00.A00.get()).now()));
                }
                C8QX c8qx = (C8QX) c8p42.A04.A00.get();
                if (c8qx != null) {
                    c63082tIA3v.A0B("device_locked", Boolean.valueOf(((C8QY) c8qx.A00.A00.get()).A02()));
                }
                C176968Qa c176968Qa = (C176968Qa) c8p42.A06.A00.get();
                if (c176968Qa != null) {
                    C0M4 c0m44 = c176968Qa.A01;
                    c63082tIA3v.A0D("link_url", ((C40611px) c0m44.get()).A09());
                    c63082tIA3v.A0D("rooms_phase", AbstractC176978Qb.A00(((C40611px) c0m44.get()).A07()));
                    VideoChatLink videoChatLink = ((C40611px) c0m44.get()).A01;
                    c63082tIA3v.A0D("rooms_surface", videoChatLink != null ? videoChatLink.A0J : "UNSET_OR_UNRECOGNIZED_ENUM_VALUE");
                    c63082tIA3v.A0B("is_room", Boolean.valueOf(((C40531pn) ((C49W) c176968Qa.A00.get())).A0Q));
                }
                C78343kV.A03.A05("CallActionLogger", "%s: source: %s params: %s", str7, str8, strAXF);
                c63082tIA3v.A09();
                return null;
            }
        };
        if (c8p4.A09.A01) {
            c8p4.A0B.A01(callable, c8p4.A0C);
        } else {
            try {
                callable.call();
            } catch (Exception unused) {
                throw AnonymousClass001.A0T("Logger failed, should not be expected");
            }
        }
    }

    @NeverInline
    public final void A01(FbUserSession fbUserSession, InterfaceC22022AeK interfaceC22022AeK, String str) {
        C24750yX.A0G(str, 1);
        A00(fbUserSession, interfaceC22022AeK, this, str, null, true);
    }

    public final void A02(FbUserSession fbUserSession, InterfaceC22022AeK interfaceC22022AeK, String str, String str2) {
        A00(fbUserSession, interfaceC22022AeK, this, str, str2, true);
    }

    @NeverInline
    public final void A03(FbUserSession fbUserSession, String str) {
        A00(fbUserSession, null, this, str, null, true);
    }

    @NeverInline
    public final void A04(FbUserSession fbUserSession, String str, String str2) {
        A00(fbUserSession, null, this, str, str2, C24750yX.A0V(fbUserSession, str));
    }
}
