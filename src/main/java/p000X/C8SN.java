package p000X;

import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.telecom.CallAudioState;
import android.telecom.CallEndpoint;
import android.telecom.Connection;
import android.telecom.DisconnectCause;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.rsys.audio.gen.AudioApi;
import com.facebook.rsys.audio.gen.EnableAudioParameters;
import com.facebook.rsys.audio.gen.PlaybackVolumeParametersDeprecated;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.call.gen.CallParticipant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: X.8SN, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8SN extends Connection {
    public List A00 = new ArrayList();
    public final C8CK A01;
    public final String A02;

    public C8SN(C8CK c8ck, String str) {
        this.A01 = c8ck;
        this.A02 = str;
    }

    public static void A00(InterfaceC186928qq interfaceC186928qq) {
        InterfaceC881448s interfaceC881448s = AudioApi.CONVERTER;
        C24750yX.A0D(interfaceC881448s);
        AudioApi audioApi = (AudioApi) interfaceC186928qq.AZE(interfaceC881448s);
        if (audioApi != null) {
            audioApi.enableAudio(AbstractC16250gj.A1D(new EnableAudioParameters(null, 1, true)));
        }
    }

    public final void A01(int i) {
        setDisconnected(new DisconnectCause(i));
        destroy();
        C0SJ c0sj = this.A01.A01;
        synchronized (c0sj) {
            c0sj.remove(this.A02);
        }
        C78333kU.A00.A04("RtcSelfManagedConnectionManager", "Call connection removed", null);
    }

    @Override // android.telecom.Connection
    public void onAbort() {
        C78333kU.A01("RtcSelfManagedConnection", "onAbort");
        super.onAbort();
    }

    @Override // android.telecom.Connection
    public void onAnswer(int i) {
        C78333kU.A01("RtcSelfManagedConnection", "onAnswer");
        setActive();
        this.A01.A07(this.A02, 0);
        setAudioModeIsVoip(true);
    }

    @Override // android.telecom.Connection
    public void onAvailableCallEndpointsChanged(List list) {
        C24750yX.A0G(list, 0);
        StringBuilder sb = new StringBuilder();
        sb.append("onAvailableCallEndpointsChanged: ");
        sb.append(list);
        C78333kU.A01("RtcSelfManagedConnection", sb.toString());
        this.A00 = list;
    }

    @Override // android.telecom.Connection
    public void onCallAudioStateChanged(CallAudioState callAudioState) {
        C24750yX.A0G(callAudioState, 0);
        StringBuilder sb = new StringBuilder();
        sb.append("onCallAudioStateChanged: ");
        sb.append(callAudioState);
        C78333kU.A01("RtcSelfManagedConnection", sb.toString());
        Iterator it = this.A01.A02.iterator();
        while (it.hasNext()) {
            Iterator it2 = ((C174218Bn) it.next()).A0E.iterator();
            while (it2.hasNext()) {
                ((C8CL) it2.next()).A08();
            }
        }
    }

    @Override // android.telecom.Connection
    public void onCallEndpointChanged(CallEndpoint callEndpoint) {
        C24750yX.A0G(callEndpoint, 0);
        StringBuilder sb = new StringBuilder();
        sb.append("onCallEndpointChanged: ");
        sb.append(callEndpoint);
        C78333kU.A01("RtcSelfManagedConnection", sb.toString());
        this.A01.A05(callEndpoint);
    }

    @Override // android.telecom.Connection
    public void onDisconnect() {
        C78333kU.A01("RtcSelfManagedConnection", "onDisconnect");
        this.A01.A07(this.A02, 3);
        A01(2);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x017c  */
    @Override // android.telecom.Connection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onExtrasChanged(Bundle bundle) {
        String string;
        AbstractC186988qx abstractC186988qxAZP;
        CallModel callModelA01;
        ArrayList arrayList;
        String str;
        C78333kU c78333kU;
        Throwable th;
        C8CK c8ck;
        String str2;
        int i;
        C78333kU c78333kU2;
        Throwable th2;
        C8CK c8ck2;
        String str3;
        int i2;
        C8SN c8snA00;
        Bundle bundleA0G;
        super.onExtrasChanged(bundle);
        if (bundle == null || (string = bundle.getString("CALLING_EXTRAS")) == null) {
            return;
        }
        switch (string.hashCode()) {
            case -1923555302:
                if (string.equals("SYNC_PLAYBACK_VOLUME")) {
                    C78333kU c78333kU3 = C78333kU.A00;
                    C78333kU.A01("RtcSelfManagedConnection", "Sync Playback Volume");
                    Bundle bundle2 = bundle.getBundle("PARAMETER");
                    if (bundle2 != null) {
                        float f = bundle2.getFloat("PLAYBACK_VOLUME");
                        C8CK c8ck3 = this.A01;
                        String str4 = this.A02;
                        C24750yX.A0G(str4, 0);
                        for (C174218Bn c174218Bn : c8ck3.A02) {
                            String str5 = c174218Bn.A07;
                            if (str5 != null && str5.equals(str4)) {
                                c78333kU3.A03("ConnectionServiceCoordinatorImpl", "onPlaybackVolumeChanged");
                                Object obj = c174218Bn.A0D.get(str4);
                                if (obj == null) {
                                    throw AnonymousClass001.A0O();
                                }
                                InterfaceC186928qq interfaceC186928qqA0U = AbstractC165617oR.A0U(obj);
                                if (interfaceC186928qqA0U != null && (abstractC186988qxAZP = interfaceC186928qqA0U.AZP()) != null && (callModelA01 = C8QN.A01(abstractC186988qxAZP)) != null && (arrayList = callModelA01.remoteParticipants) != null) {
                                    ArrayList arrayListA1S = AnonymousClass177.A1S(arrayList);
                                    Iterator it = arrayList.iterator();
                                    while (it.hasNext()) {
                                        arrayListA1S.add(((CallParticipant) it.next()).userId);
                                    }
                                    Set setA0x = AbstractC12100Xa.A0x(arrayListA1S);
                                    AudioApi audioApi = (AudioApi) InterfaceC186928qq.A00(AudioApi.CONVERTER, interfaceC186928qqA0U);
                                    if (audioApi != null) {
                                        ArrayList arrayListA1S2 = AnonymousClass177.A1S(setA0x);
                                        Iterator it2 = setA0x.iterator();
                                        while (it2.hasNext()) {
                                            arrayListA1S2.add(new PlaybackVolumeParametersDeprecated(AnonymousClass001.A0h(it2), 1, f));
                                        }
                                        audioApi.setPlaybackVolumeDeprecated(AnonymousClass001.A0v(arrayListA1S2));
                                    }
                                    C8CK c8ck4 = c174218Bn.A03;
                                    if (c8ck4 == null) {
                                        str = "selfManagedConnectionManager";
                                        C24750yX.A0O(str);
                                        throw C0RU.createAndThrow();
                                    }
                                    C8SN c8snA002 = C8CK.A00(c8ck4, str4);
                                    if (c8snA002 != null) {
                                        Bundle bundleA0G2 = C18N.A0G();
                                        bundleA0G2.putFloat("PLAYBACK_VOLUME", f);
                                        c8snA002.sendConnectionEvent("CALL_PLAYBACK_VOLUME_CHANGED", bundleA0G2);
                                    }
                                }
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            case -1775433892:
                if (string.equals("SHARED_AUDIO")) {
                    c78333kU = C78333kU.A00;
                    th = null;
                    C78333kU.A01("RtcSelfManagedConnection", "Switch to App Audio");
                    c8ck = this.A01;
                    str2 = this.A02;
                    i = 14;
                    C24750yX.A0G(str2, 0);
                    for (C174218Bn c174218Bn2 : c8ck.A02) {
                        String str6 = c174218Bn2.A07;
                        if (str6 != null && str6.equals(str2)) {
                            c78333kU.A04("ConnectionServiceCoordinatorImpl", AbstractC10760Rg.A0V("onAudioChannelChanged to ", i), th);
                            Object obj2 = c174218Bn2.A0D.get(str2);
                            if (obj2 == null) {
                                throw AnonymousClass001.A0O();
                            }
                            str = "selfManagedConnectionManager";
                            InterfaceC186928qq interfaceC186928qqA0U2 = AbstractC165617oR.A0U(obj2);
                            switch (i) {
                                case 12:
                                    if (interfaceC186928qqA0U2 != null) {
                                        c78333kU.A04("ConnectionServiceCoordinatorImpl", "onAudioChannelChanged: switch to in app audio", th);
                                        C9U2 c9u2Aa7 = interfaceC186928qqA0U2.Aa7();
                                        C24750yX.A0K(c9u2Aa7, "null cannot be cast to non-null type com.facebook.rsys.audio.proxyimpl.AndroidAudioProxy");
                                        ((C9U0) c9u2Aa7).A00(false);
                                        AudioApi audioApi2 = (AudioApi) InterfaceC186928qq.A00(AudioApi.CONVERTER, interfaceC186928qqA0U2);
                                        if (audioApi2 != null) {
                                            AbstractC165637oT.A1L(audioApi2, 1, false);
                                        }
                                        C8CK c8ck5 = c174218Bn2.A03;
                                        if (c8ck5 == null) {
                                            C24750yX.A0O(str);
                                            throw C0RU.createAndThrow();
                                        }
                                        c8ck5.A08(str2, 0);
                                        break;
                                    } else {
                                        continue;
                                    }
                                case 13:
                                    if (interfaceC186928qqA0U2 != null) {
                                        c78333kU.A04("ConnectionServiceCoordinatorImpl", "onAudioChannelChanged: switch to in call audio", th);
                                        C9U2 c9u2Aa72 = interfaceC186928qqA0U2.Aa7();
                                        C24750yX.A0K(c9u2Aa72, "null cannot be cast to non-null type com.facebook.rsys.audio.proxyimpl.AndroidAudioProxy");
                                        ((C9U0) c9u2Aa72).A00(true);
                                        A00(interfaceC186928qqA0U2);
                                        C8CK c8ck6 = c174218Bn2.A03;
                                        if (c8ck6 == null) {
                                            C24750yX.A0O(str);
                                            throw C0RU.createAndThrow();
                                        }
                                        c8ck6.A08(str2, 1);
                                        break;
                                    } else {
                                        continue;
                                    }
                                default:
                                    if (interfaceC186928qqA0U2 != null) {
                                        c78333kU.A04("ConnectionServiceCoordinatorImpl", "onAudioChannelChanged: switch to in shared audio", th);
                                        C9U2 c9u2Aa73 = interfaceC186928qqA0U2.Aa7();
                                        C24750yX.A0K(c9u2Aa73, "null cannot be cast to non-null type com.facebook.rsys.audio.proxyimpl.AndroidAudioProxy");
                                        ((C9U0) c9u2Aa73).A00(true);
                                        AudioApi audioApi3 = (AudioApi) InterfaceC186928qq.A00(AudioApi.CONVERTER, interfaceC186928qqA0U2);
                                        if (audioApi3 != null) {
                                            AbstractC165637oT.A1L(audioApi3, 8, true);
                                        }
                                        A00(interfaceC186928qqA0U2);
                                        C8CK c8ck7 = c174218Bn2.A03;
                                        if (c8ck7 == null) {
                                            C24750yX.A0O(str);
                                            throw C0RU.createAndThrow();
                                        }
                                        c8ck7.A08(str2, 2);
                                        break;
                                    } else {
                                        continue;
                                    }
                            }
                        }
                    }
                    return;
                }
                return;
            case -979125611:
                if (string.equals("CALL_AUDIO")) {
                    c78333kU = C78333kU.A00;
                    th = null;
                    C78333kU.A01("RtcSelfManagedConnection", "Switch to App Audio");
                    c8ck = this.A01;
                    str2 = this.A02;
                    i = 13;
                    C24750yX.A0G(str2, 0);
                    while (r11.hasNext()) {
                    }
                    return;
                }
                return;
            case -813869517:
                if (string.equals("UNMUTE_CALL_MIC")) {
                    c78333kU2 = C78333kU.A00;
                    th2 = null;
                    C78333kU.A01("RtcSelfManagedConnection", "Unmute Call");
                    c8ck2 = this.A01;
                    str3 = this.A02;
                    i2 = 11;
                    C24750yX.A0G(str3, 0);
                    for (C174218Bn c174218Bn3 : c8ck2.A02) {
                        String str7 = c174218Bn3.A07;
                        if (str7 != null && str7.equals(str3)) {
                            c78333kU2.A04("ConnectionServiceCoordinatorImpl", AbstractC10760Rg.A0V("onCallMicStateChanged to ", i2), th2);
                            Object obj3 = c174218Bn3.A0D.get(str3);
                            if (obj3 == null) {
                                throw AnonymousClass001.A0O();
                            }
                            str = "selfManagedConnectionManager";
                            InterfaceC186928qq interfaceC186928qqA0U3 = AbstractC165617oR.A0U(obj3);
                            if (i2 != 10) {
                                if (interfaceC186928qqA0U3 != null) {
                                    A00(interfaceC186928qqA0U3);
                                    C8CK c8ck8 = c174218Bn3.A03;
                                    if (c8ck8 == null) {
                                        C24750yX.A0O(str);
                                        throw C0RU.createAndThrow();
                                    }
                                    c8snA00 = C8CK.A00(c8ck8, str3);
                                    if (c8snA00 != null) {
                                        bundleA0G = C18N.A0G();
                                        bundleA0G.putBoolean("IS_MIC_MUTED", false);
                                        c8snA00.sendConnectionEvent("CALL_MIC_STATE_CHANGED", bundleA0G);
                                    }
                                } else {
                                    continue;
                                }
                            } else if (interfaceC186928qqA0U3 == null) {
                                continue;
                            } else {
                                AudioApi audioApi4 = (AudioApi) InterfaceC186928qq.A00(AudioApi.CONVERTER, interfaceC186928qqA0U3);
                                if (audioApi4 != null) {
                                    AbstractC165637oT.A1L(audioApi4, 1, false);
                                }
                                C8CK c8ck9 = c174218Bn3.A03;
                                if (c8ck9 == null) {
                                    C24750yX.A0O(str);
                                    throw C0RU.createAndThrow();
                                }
                                c8snA00 = C8CK.A00(c8ck9, str3);
                                if (c8snA00 != null) {
                                    bundleA0G = C18N.A0G();
                                    bundleA0G.putBoolean("IS_MIC_MUTED", true);
                                    c8snA00.sendConnectionEvent("CALL_MIC_STATE_CHANGED", bundleA0G);
                                }
                            }
                        }
                    }
                    return;
                }
                return;
            case -560722592:
                if (string.equals("SET_FOREGROUND")) {
                    C78333kU.A01("RtcSelfManagedConnection", "Set Call UI Foreground");
                    for (C174218Bn c174218Bn4 : this.A01.A02) {
                        Uri.Builder builderAppendPath = new Uri.Builder().encodedPath("").appendPath("active_call");
                        Intent intent = new Intent();
                        intent.setComponent(new ComponentName("com.oculus.socialplatform", "com.oculus.panelapp.people.BlendedPeopleActivity"));
                        intent.putExtra(TraceFieldType.Uri, builderAppendPath.toString());
                        intent.setFlags(268435456);
                        c174218Bn4.A0A.startActivity(intent);
                    }
                    return;
                }
                return;
            case 672112684:
                if (string.equals("MUTE_CALL_MIC")) {
                    c78333kU2 = C78333kU.A00;
                    th2 = null;
                    C78333kU.A01("RtcSelfManagedConnection", "Mute Call");
                    c8ck2 = this.A01;
                    str3 = this.A02;
                    i2 = 10;
                    C24750yX.A0G(str3, 0);
                    while (r2.hasNext()) {
                    }
                    return;
                }
                return;
            case 1233698808:
                if (string.equals("APP_AUDIO")) {
                    c78333kU = C78333kU.A00;
                    th = null;
                    C78333kU.A01("RtcSelfManagedConnection", "Switch to App Audio");
                    c8ck = this.A01;
                    str2 = this.A02;
                    i = 12;
                    C24750yX.A0G(str2, 0);
                    while (r11.hasNext()) {
                    }
                    return;
                }
                return;
            case 1250289843:
                if (string.equals("APP_STATE")) {
                    C78333kU.A01("RtcSelfManagedConnection", "App State");
                    Bundle bundle3 = bundle.getBundle("PARAMETER");
                    if (bundle3 != null) {
                        int i3 = bundle3.getInt("CALL_BAR_VERSION");
                        Bundle bundleA0G3 = C18N.A0G();
                        bundleA0G3.putInt("CALL_BAR_VERSION", i3);
                        sendConnectionEvent("APP_STATE", bundleA0G3);
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override // android.telecom.Connection
    public void onReject() {
        C78333kU.A01("RtcSelfManagedConnection", "onReject");
        this.A01.A07(this.A02, 2);
        A01(6);
    }

    @Override // android.telecom.Connection
    public void onShowIncomingCallUi() {
        C78333kU c78333kU = C78333kU.A00;
        C78333kU.A01("RtcSelfManagedConnection", "onShowIncomingCallUi");
        C8CK c8ck = this.A01;
        String str = this.A02;
        C24750yX.A0G(str, 0);
        for (C174218Bn c174218Bn : c8ck.A02) {
            c78333kU.A04("ConnectionServiceCoordinatorImpl", "onShowIncomingCallUi", null);
            if (c174218Bn.A0D.get(str) != null) {
                c174218Bn.A09 = true;
            } else {
                c78333kU.A04("ConnectionServiceCoordinatorImpl", AbstractC10760Rg.A0Z("onShowIncomingCallUi: No matching local call ID for call ID ", str), null);
            }
        }
    }

    @Override // android.telecom.Connection
    public void onStateChanged(int i) {
        C78333kU.A01("RtcSelfManagedConnection", AbstractC10760Rg.A0Z("onStateChanged:  ", Connection.stateToString(i)));
        super.onStateChanged(i);
    }

    @Override // android.telecom.Connection
    public void onAnswer() {
        onAnswer(0);
    }
}
