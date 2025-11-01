package p000X;

import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.bubbles.receiver.BubblesBroadcastReceiver;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.rsys.audio.gen.AudioDeviceApi;
import com.facebook.rsys.audio.gen.AudioOutputRoute;
import com.facebook.rtc.receivers.RtcPictureInPictureReceiver;
import com.facebook.rtc.receivers.RtcShowCallUiReceiver;
import com.facebook.user.model.UserKey;

/* renamed from: X.9Ce, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC193689Ce extends AbstractC88634Bb {
    public final String[] A00;

    public AbstractC193689Ce(String... strArr) {
        this.A00 = strArr;
    }

    @Override // p000X.AbstractC09500La
    public final InterfaceC09450Kv A01(String str) {
        C104894vt c104894vt = (C104894vt) C272118f.A01(49204);
        for (String str2 : this.A00) {
            if (c104894vt.A01(str2).equals(str)) {
                return new C21298AGe(this, str2);
            }
        }
        return null;
    }

    @Override // p000X.AbstractC09500La
    public final Object A02(InterfaceC09450Kv interfaceC09450Kv) {
        return this;
    }

    @Override // p000X.AbstractC09500La
    public final boolean A06(String str) {
        return false;
    }

    public void A07(Context context, Intent intent, C0NL c0nl, String str) {
        String stringExtra;
        C191188zH c191188zH;
        String str2;
        if (this instanceof BubblesBroadcastReceiver) {
            BubblesBroadcastReceiver bubblesBroadcastReceiver = (BubblesBroadcastReceiver) this;
            C24750yX.A0I(context, intent);
            FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
            Parcelable parcelableExtra = intent.getParcelableExtra("EXTRA_THREAD_KEY");
            if (parcelableExtra == null) {
                throw AnonymousClass001.A0R("Object is null!");
            }
            ThreadKey threadKey = (ThreadKey) parcelableExtra;
            threadKey.A0z();
            ((C5RF) C273418w.A0D(bubblesBroadcastReceiver.A00)).A0A(fbUserSessionA08, threadKey);
            return;
        }
        if (!(this instanceof RtcPictureInPictureReceiver)) {
            if (!(this instanceof RtcShowCallUiReceiver)) {
                C24750yX.A0G(intent, 1);
                String stringExtra2 = intent.getStringExtra("feature_limit_name");
                if (stringExtra2 == null || stringExtra2.length() == 0) {
                    return;
                }
                C5TT c5tt = (C5TT) C272118f.A01(67604);
                C28051Cd c28051CdA00 = C5TT.A00(c5tt, stringExtra2);
                C48c c48cA0A = C273418w.A0A(c5tt.A00);
                c48cA0A.Co4(c28051CdA00);
                c48cA0A.commit();
                return;
            }
            C24750yX.A0G(context, 0);
            C18P.A1J(intent, str);
            FbUserSession fbUserSessionA082 = AbstractC93764aE.A08(context);
            C271918d c271918d = new C271918d(context, 67089);
            C8BY c8by = (C8BY) AbstractC29061Hl.A06(fbUserSessionA082, 66419);
            c8by.A0m("RtcShowCallUiReceiver");
            if ("RTC_SHOW_CALL_UI_AND_UNMUTE".equals(str)) {
                ((C8p4) c271918d.get()).A04(fbUserSessionA082, "MUTE_DETECTION_OUT_OF_CALL_NOTIFICATION_UMUTE_ACTION_TAPPED", "OUT_OF_CALL");
                c8by.A07.A02(false);
                Object systemService = context.getSystemService("notification");
                C24750yX.A0K(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
                ((NotificationManager) systemService).cancel(10064);
                return;
            }
            if (!"RTC_SHOW_CALL_UI".equals(str) || (stringExtra = intent.getStringExtra("INCALL_NOTIFICATION_TYPE_KEY")) == null) {
                return;
            }
            C9Z8 c9z8ValueOf = C9Z8.valueOf(stringExtra);
            C8JU c8ju = (C8JU) AbstractC29061Hl.A06(fbUserSessionA082, 66083);
            InterfaceC22288Aj8 interfaceC22288Aj8 = (InterfaceC22288Aj8) AbstractC29061Hl.A06(fbUserSessionA082, 65971);
            if (c9z8ValueOf.ordinal() == 6) {
                ((C8p4) AbstractC93754aD.A0l(67089)).A04(((C191188zH) interfaceC22288Aj8).A01, "SAFETY_WARNING_ELIGIBLE_PARTICIPANT_ADDED_NOTIFICATION_TAPPED", "CALL_UI");
                UserKey userKey = c8ju.A00;
                if (userKey != null) {
                    c8ju.A0E.add(userKey);
                }
                c8ju.A02(true);
                return;
            }
            return;
        }
        AbstractC93754aD.A1L(context, str);
        FbUserSession fbUserSessionA083 = AbstractC93764aE.A08(context);
        C8BY c8by2 = (C8BY) AbstractC29061Hl.A06(fbUserSessionA083, 66419);
        C49W c49wA0w = AbstractC165627oS.A0w(fbUserSessionA083);
        InterfaceC22288Aj8 interfaceC22288Aj82 = (InterfaceC22288Aj8) AbstractC29061Hl.A06(fbUserSessionA083, 65971);
        C174148Bf c174148Bf = (C174148Bf) C272118f.A01(66853);
        C273418w c273418wA00 = C273318u.A00(66510);
        C273418w c273418wA002 = C273318u.A00(66759);
        C8GQ c8gq = (C8GQ) AbstractC29061Hl.A06(fbUserSessionA083, 68174);
        C174278Bu c174278Bu = (C174278Bu) C272118f.A01(66450);
        switch (str.hashCode()) {
            case -1825030163:
                if (str.equals("RTC_PIP_END_CALL_ACTION")) {
                    C40531pn c40531pn = (C40531pn) c49wA0w;
                    if (c40531pn.A0Q) {
                        RtcPictureInPictureReceiver.A00(FOS.A07, EnumC32517FNt.EMPTY_LOBBY_PIP, FOQ.A01, fbUserSessionA083);
                    }
                    c174278Bu.A03("pip_controls", C18O.A1T((c40531pn.A02 > 0L ? 1 : (c40531pn.A02 == 0L ? 0 : -1))), c40531pn.A0V);
                    ((C191188zH) interfaceC22288Aj82).BfP("PIP_END_CALL");
                    c8by2.A0e(1, "Auto end call is true leave call from confirmation dialog");
                    return;
                }
                return;
            case 13545883:
                if (str.equals("RTC_PIP_TOGGLE_SPEAKER_ACTION")) {
                    if (c174148Bf.A01()) {
                        if (InterfaceC186898qn.A00((C9U0) C273418w.A0D(c273418wA002)) == C8C9.A05) {
                            zBWE = true;
                            c191188zH = (C191188zH) interfaceC22288Aj82;
                            str2 = "PIP_SPEAKER_OFF";
                        }
                        c191188zH = (C191188zH) interfaceC22288Aj82;
                        str2 = "PIP_SPEAKER_ON";
                    } else {
                        zBWE = c8by2.A0Y().BWE();
                        if (zBWE) {
                            c191188zH = (C191188zH) interfaceC22288Aj82;
                            str2 = "PIP_SPEAKER_OFF";
                        } else {
                            c191188zH = (C191188zH) interfaceC22288Aj82;
                            str2 = "PIP_SPEAKER_ON";
                        }
                    }
                    c191188zH.BfP(str2);
                    if (!c174148Bf.A01()) {
                        c8by2.A0Y().DFL();
                        return;
                    }
                    AudioDeviceApi audioDeviceApi = (AudioDeviceApi) C273418w.A0D(c273418wA00);
                    if (audioDeviceApi != null) {
                        audioDeviceApi.setAudioOutputRoute(zBWE ? AudioOutputRoute.EARPIECE : AudioOutputRoute.SPEAKER);
                        return;
                    }
                    return;
                }
                return;
            case 1601386191:
                if (str.equals("RTC_PIP_TOGGLE_MUTE_MIC_ACTION")) {
                    C40531pn c40531pn2 = (C40531pn) c49wA0w;
                    boolean z = c40531pn2.A0R;
                    c174278Bu.A04("pip_controls", z, c40531pn2.A0V);
                    ((C191188zH) interfaceC22288Aj82).BfP(z ? "PIP_MIC_ON" : "PIP_MIC_OFF");
                    c8by2.A07.A02(!z);
                    return;
                }
                return;
            case 1791977707:
                if (str.equals("RTC_PIP_TOGGLE_CAMERA_ACTION")) {
                    C40531pn c40531pn3 = (C40531pn) c49wA0w;
                    zBWE = C0RG.A00 == c40531pn3.A09;
                    c174278Bu.A02("pip_controls", !zBWE, c40531pn3.A0V);
                    if (c40531pn3.A0Q) {
                        RtcPictureInPictureReceiver.A00(zBWE ? FOS.A0G : FOS.A0H, EnumC32517FNt.EMPTY_LOBBY_PIP, FOQ.A01, fbUserSessionA083);
                    }
                    ((C191188zH) interfaceC22288Aj82).BfP(zBWE ? "PIP_CAMERA_OFF" : "PIP_CAMERA_ON");
                    c8by2.A0r(zBWE);
                    if (zBWE) {
                        c8gq.A02("RtcPictureInPictureReceiver");
                        return;
                    } else {
                        c8gq.A04("RtcPictureInPictureReceiver", true);
                        return;
                    }
                }
                return;
            default:
                return;
        }
    }
}
