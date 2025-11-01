package p000X;

import android.content.Context;
import android.os.Handler;
import android.util.Base64;
import android.view.WindowManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.rsys.audio.gen.AudioApi;
import com.facebook.rsys.audio.gen.AudioDeviceApi;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.callmanager.gen.CallApi;
import com.facebook.rsys.datachannel.gen.DataChannelConfig;
import com.facebook.rsys.datachannel.gen.DataChannelMessageParams;
import com.facebook.rsys.datachannel.gen.DataTransport;
import com.facebook.rsys.datachannel.gen.DataTransportListener;
import com.facebook.rsys.hdvideo.gen.HdVideoApi;
import com.facebook.rsys.mosaicgrid.gen.MosaicGridApi;
import com.facebook.rsys.videosubscriptions.gen.VideoSubscriptions;
import com.facebook.rsys.videosubscriptions.gen.VideoSubscriptionsApi;
import com.facebook.rtc.interfaces.CallSurfaceLoggingParams;
import com.facebook.rtc.interfaces.RtcCallStartParams;
import com.facebook.rtc.plugins.calllifecycle.afterhours.AfterHoursCallLifecycle;
import com.facebook.rtc.plugins.calllifecycle.callaudio.CallAudioCallLifecycle;
import com.facebook.rtc.plugins.calllifecycle.callprefs.CallPrefsCallLifecycle;
import com.facebook.rtc.plugins.calllifecycle.logging.LoggingCallLifecycle;
import com.facebook.rtc.plugins.calllifecycle.missedcall.MissedCallLifecycle;
import com.facebook.rtc.plugins.calllifecycle.ondatamessage.OnDataMessageCallLifecycle;
import com.facebook.rtc.plugins.calllifecycle.voicemail.VoicemailCallLifecycle;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.webrtc.models.FbWebrtcDataMessage;
import com.facebook.webrtc.models.FbWebrtcDataMessageHeader;
import com.facebook.webrtc.models.FbWebrtcGenericDataMessage;
import com.google.common.base.Optional;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.8NR, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8NR {
    public final Handler A01;
    public final FbUserSession A02;
    public final C273418w A06;
    public final InterfaceC22301AjO A08;
    public final Context A0B;
    public final C0K4 A09 = AnonymousClass016.A00(C0RG.A01, new C186548qD(this, 49));
    public final C273418w A04 = C273318u.A00(66856);
    public final C273418w A07 = C273518x.A00(67696);
    public final C273418w A05 = C273518x.A00(16423);
    public final Map A0D = new HashMap();
    public final Map A0C = new HashMap();
    public final C273418w A03 = C273518x.A00(131160);
    public long A00 = -1;
    public final C0K4 A0A = AnonymousClass016.A00(C0RG.A0C, new C186638qM(this, 0));

    public C8NR(Context context, Handler handler, FbUserSession fbUserSession, InterfaceC22301AjO interfaceC22301AjO) {
        this.A02 = fbUserSession;
        this.A0B = context;
        this.A08 = interfaceC22301AjO;
        this.A01 = handler;
        this.A06 = C273318u.A01(context, 67035);
    }

    public static final void A00(C8NR c8nr) {
        Integer numAha;
        if (!(((Boolean) c8nr.A09.getValue()).booleanValue() && (numAha = c8nr.A08.Aha()) != null && numAha.intValue() == 0) && c8nr.A07()) {
            c8nr.A06("co_watch_end", 1);
            c8nr.A06("cowatch_start", 1);
            c8nr.A06("cw_exist", 1);
            c8nr.A06("rtc-activities", 0);
            c8nr.A06("available_interactive_effects", 1);
            c8nr.A06("rtc_capture_notification", 0);
            c8nr.A06("device_orientation_updated", 0);
            c8nr.A06("rtc_effect_changed", 0);
            c8nr.A06("rtc_effect_download_start", 0);
            c8nr.A06("rtc_effect_download_complete", 0);
            c8nr.A06("codec_avatar_streaming_start", 0);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x005d, code lost:
    
        if (r4 != 0) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(C8NR c8nr, FbWebrtcDataMessage fbWebrtcDataMessage, boolean z) {
        Integer numAha;
        if (!(C18P.A1Z(c8nr.A09) && (numAha = c8nr.A08.Aha()) != null && numAha.intValue() == 0) && c8nr.A07()) {
            FbWebrtcGenericDataMessage fbWebrtcGenericDataMessage = fbWebrtcDataMessage.A01;
            String str = fbWebrtcGenericDataMessage.A00;
            C8N6 c8n6 = (C8N6) c8nr.A0D.get(str);
            int i = 0;
            if (c8n6 == null) {
                C24750yX.A0F(str);
                c8nr.A06(str, !z ? 1 : 0);
                return;
            }
            FbWebrtcDataMessageHeader fbWebrtcDataMessageHeader = fbWebrtcDataMessage.A00;
            if (fbWebrtcDataMessageHeader != null) {
                Collection collection = fbWebrtcDataMessageHeader.A01;
                if (collection != null && collection.contains(EnumC198179Xx.COMPOSITING_SERVICE)) {
                    i = 1;
                }
                Collection collection2 = fbWebrtcDataMessageHeader.A02;
                ArrayList arrayListA0v = collection2 != null ? AnonymousClass001.A0v(collection2) : null;
                c8n6.A01.sendDataWithParams(new DataChannelMessageParams(arrayListA0v, i, null), fbWebrtcGenericDataMessage.A01);
                return;
            }
            c8n6.A01.sendData(fbWebrtcGenericDataMessage.A01);
        }
    }

    public static final void A02(C8NR c8nr, Optional optional, String str) {
        Integer numAha;
        if (!(C18P.A1Z(c8nr.A09) && (numAha = c8nr.A08.Aha()) != null && numAha.intValue() == 0) && c8nr.A07()) {
            Map map = c8nr.A0D;
            if (!map.containsKey(str)) {
                c8nr.A05(optional, str, false);
                return;
            }
            if (!optional.isPresent()) {
                C78343kV.A03.A06("OrcaRsysCallUtils", "%s topic is already initialized", str);
                return;
            }
            C8N6 c8n6 = (C8N6) map.get(str);
            if (c8n6 == null || c8n6.A00.transportType != 2) {
                return;
            }
            c8n6.A01.sendData(Base64.decode((String) optional.get(), 0));
        }
    }

    public static final void A03(C8NR c8nr, String str) {
        if (c8nr.A07()) {
            Map map = c8nr.A0D;
            C8N6 c8n6 = (C8N6) map.get(str);
            if (c8n6 == null || c8n6.A00.transportType != 2) {
                return;
            }
            CallApi callApiAdE = c8nr.A08.AdE();
            if (callApiAdE == null) {
                throw C18N.A0j();
            }
            callApiAdE.getDataApi().removeTransport(str, c8n6.A01);
            map.remove(str);
        }
    }

    private final void A04(final DataChannelConfig dataChannelConfig, final String str) {
        CallApi callApiAdE = this.A08.AdE();
        if (callApiAdE == null) {
            throw C18N.A0j();
        }
        DataTransport dataTransportCreateTransport = callApiAdE.getDataApi().createTransport(str, dataChannelConfig);
        C24750yX.A0C(dataTransportCreateTransport);
        this.A0D.put(str, new C8N6(dataChannelConfig, dataTransportCreateTransport));
        dataTransportCreateTransport.setListener(new DataTransportListener(this) { // from class: X.8N7
            public final /* synthetic */ C8NR A00;

            {
                this.A00 = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:47:0x0117 A[Catch: all -> 0x0179, TRY_LEAVE, TryCatch #3 {all -> 0x0179, blocks: (B:19:0x00a2, B:21:0x00a6, B:33:0x00ee, B:44:0x010e, B:41:0x0102, B:64:0x0171, B:65:0x0174, B:45:0x0111, B:47:0x0117, B:57:0x015f, B:61:0x0166, B:22:0x00b0, B:24:0x00b8, B:32:0x00d2, B:34:0x00f1, B:36:0x00f8, B:35:0x00f6, B:25:0x00bd, B:27:0x00c3, B:29:0x00c7, B:30:0x00cc, B:38:0x00fc, B:39:0x0100, B:48:0x011f, B:50:0x0129, B:52:0x0131, B:53:0x013f, B:54:0x014f, B:56:0x0155, B:59:0x0164), top: B:100:0x00a2, inners: #0, #1 }] */
            @Override // com.facebook.rsys.datachannel.gen.DataTransportListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void onMessage(byte[] bArr, String str2, Long l) {
                long j;
                int i;
                boolean zA00;
                Boolean bool;
                Object obj;
                C0M4 c0m4;
                Object[] objArr;
                String str3;
                C24750yX.A0G(bArr, 0);
                int i2 = dataChannelConfig.transportType;
                C8MY c8myAwN = this.A00.A08.AwN();
                if (i2 == 2) {
                    if (c8myAwN != null) {
                        String str4 = str;
                        C24750yX.A0G(str4, 0);
                        C8BY c8by = c8myAwN.A00.A0L;
                        String strAwk = c8myAwN.A01.A02.Awk();
                        C24750yX.A0G(strAwk, 0);
                        C78353kW c78353kW = C78343kV.A03;
                        c78353kW.A05("MessengerWebrtcUiHandler", "onStateSyncNotify", new Object[0]);
                        C201009gD c201009gD = (C201009gD) c8by.A0a.get();
                        EnumC175938Jd[] enumC175938JdArrValues = EnumC175938Jd.values();
                        int length = enumC175938JdArrValues.length;
                        EnumC175938Jd enumC175938Jd = null;
                        int i3 = 0;
                        EnumC175938Jd enumC175938Jd2 = null;
                        boolean z = false;
                        while (true) {
                            if (i3 < length) {
                                EnumC175938Jd enumC175938Jd3 = enumC175938JdArrValues[i3];
                                if (C24750yX.areEqual(enumC175938Jd3.topicName, str4)) {
                                    if (z) {
                                        break;
                                    }
                                    z = true;
                                    enumC175938Jd2 = enumC175938Jd3;
                                }
                                i3++;
                            } else if (z) {
                                enumC175938Jd = enumC175938Jd2;
                            }
                        }
                        if (enumC175938Jd == null) {
                            objArr = new Object[]{str4};
                            str3 = "Attempt to notify for invalid state sync topic: %s";
                        } else {
                            C207759tW c207759tW = (C207759tW) C273418w.A0D(c201009gD.A00);
                            int iOrdinal = enumC175938Jd.ordinal();
                            if (iOrdinal == 0) {
                                c0m4 = c207759tW.A00;
                            } else if (iOrdinal == 9) {
                                c0m4 = c207759tW.A02;
                            } else if (iOrdinal != 12) {
                                if (iOrdinal == 20) {
                                    c0m4 = c207759tW.A01;
                                }
                                objArr = new Object[]{str4};
                                str3 = "No handler found for state sync topic: %s";
                            } else {
                                c0m4 = c207759tW.A03;
                            }
                            InterfaceC22023AeL interfaceC22023AeL = (InterfaceC22023AeL) c0m4.get();
                            if (interfaceC22023AeL != null) {
                                interfaceC22023AeL.Bld(strAwk, bArr);
                                return;
                            }
                            objArr = new Object[]{str4};
                            str3 = "No handler found for state sync topic: %s";
                        }
                        c78353kW.A06("StateSyncManager", str3, objArr);
                        return;
                    }
                    return;
                }
                if (c8myAwN != null) {
                    String str5 = str;
                    if (str2 == null) {
                        throw AnonymousClass001.A0P("senderId not set");
                    }
                    C24750yX.A0G(str5, 0);
                    C8BY c8by2 = c8myAwN.A00.A0L;
                    C78343kV.A03.A05("MessengerWebrtcUiHandler", "onDataMessage: [%s]", str5);
                    if (str5.equals("device_orientation_request")) {
                        C8BY.A0L(c8by2, ((WindowManager) C273418w.A0D(c8by2.A1Q)).getDefaultDisplay().getRotation());
                    }
                    C8Le c8Le = C8BY.A03(c8by2).A00.A00;
                    AtomicInteger atomicIntegerA15 = C18N.A15();
                    C1YE c1ye = c8Le.A0c;
                    c1ye.A05("rtc.calllifecycle.CallLifecyclePluginInterfaceSpec", "onDataMessageReceived");
                    try {
                        if (c8Le.A0O != null) {
                            if (c8Le.A0O != C1Y5.A03) {
                            }
                            return;
                        }
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A02("rtc.calllifecycle.ondatamessage.OnDataMessageCallLifecycle");
                        try {
                            try {
                                Boolean boolBZU = c8Le.A0b.BZU("com.facebook.rtc.plugins.calllifecycle.CalllifecycleKillSwitch");
                                if (boolBZU != null) {
                                    zA00 = boolBZU.booleanValue();
                                } else {
                                    int i4 = C1Y5.A00;
                                    zA00 = (C8Lg.A00 != i4 || (bool = C8Lg.A01) == null) ? C8Lg.A00(c1ye, atomicIntegerA15, i4) : bool.booleanValue();
                                }
                                if (zA00) {
                                    FbUserSession fbUserSession = c8Le.A0a;
                                    C24750yX.A0G(fbUserSession, 2);
                                    OnDataMessageCallLifecycle onDataMessageCallLifecycle = new OnDataMessageCallLifecycle();
                                    onDataMessageCallLifecycle.A01 = AbstractC29061Hl.A02(fbUserSession, 65628);
                                    onDataMessageCallLifecycle.A00 = AbstractC29061Hl.A02(fbUserSession, 67079);
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    c8Le.A0D = onDataMessageCallLifecycle;
                                    obj = C1Y5.A02;
                                } else {
                                    obj = C1Y5.A03;
                                }
                                c8Le.A0O = obj;
                                C18P.A17(c1ye);
                                if (c8Le.A0O != C1Y5.A03) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("rtc.calllifecycle.ondatamessage.OnDataMessageCallLifecycle", "onDataMessageReceived");
                                    try {
                                        try {
                                            OnDataMessageCallLifecycle onDataMessageCallLifecycle2 = c8Le.A0D;
                                            if (!str5.equals("RTC_REMOTE_COMMAND")) {
                                                if (str5.equals("rtc-activities")) {
                                                    ((AGZ) C273418w.A0D(onDataMessageCallLifecycle2.A00)).A05.onRawDataReceived(bArr);
                                                } else {
                                                    C4GG c4ggA0e = C18N.A0e(((C40591pv) C273418w.A0D(onDataMessageCallLifecycle2.A01)).A00());
                                                    while (c4ggA0e.hasNext()) {
                                                        ((C4I1) c4ggA0e.next()).A0B(str5, bArr);
                                                    }
                                                }
                                            }
                                            C18P.A18(c1ye);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        j = c1ye.A00;
                                        if (!Systrace.A0F(j)) {
                                            throw th;
                                        }
                                        i = 820237276;
                                    }
                                }
                                return;
                            } catch (Exception e2) {
                                c8Le.A0O = C1Y5.A03;
                                throw e2;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            j = c1ye.A00;
                            if (!Systrace.A0F(j)) {
                                throw th;
                            }
                            i = -1763805368;
                        }
                        C0CT.A00(j, i);
                        throw th;
                    } finally {
                        c1ye.A00();
                    }
                }
            }

            @Override // com.facebook.rsys.datachannel.gen.DataTransportListener
            public void onReady() {
            }
        });
    }

    private final void A05(Optional optional, String str, boolean z) {
        A04(new DataChannelConfig(false, null, null, 2, optional.isPresent() ? Base64.decode((String) optional.get(), 0) : null, z, false, 0), str);
    }

    private final void A06(String str, int i) {
        A04(new DataChannelConfig(false, null, null, i, null, false, false, 0), str);
    }

    private final boolean A07() {
        InterfaceC22301AjO interfaceC22301AjO;
        Integer numAha;
        int iIntValue;
        if (!((Boolean) this.A0A.getValue()).booleanValue() || ((numAha = (interfaceC22301AjO = this.A08).Aha()) != null && ((iIntValue = numAha.intValue()) == 1 || iIntValue == 2))) {
            return true;
        }
        AbstractC78323kT.A01("updateStateSyncTopic_ignored", interfaceC22301AjO.Awk(), null, C17700kr.A00, C18O.A0x("call_state", String.valueOf(numAha)), true);
        return false;
    }

    public final Map A08(C8O2 c8o2) {
        String string;
        Object objA04;
        C24750yX.A0G(c8o2, 0);
        AbstractC186988qx abstractC186988qx = AbstractC165607oQ.A0u(c8o2.A05).A00;
        if (abstractC186988qx == null || (objA04 = AbstractC186988qx.A04(CallModel.CONVERTER, abstractC186988qx)) == null || (string = objA04.toString()) == null) {
            string = "";
        }
        return AbstractC93754aD.A0y("last_sent_to_rsys_frame_timestamp", String.valueOf(this.A00), C18N.A17("CallModel", string));
    }

    public final void A09() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        MosaicGridApi mosaicGridApiB18 = this.A08.B18();
        if (mosaicGridApiB18 != null) {
            C24750yX.A0F(contextA00);
            mosaicGridApiB18.sendCurrentVideoSize(AbstractC203159kI.A00(contextA00));
        }
    }

    public final void A0A(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        C8NV c8nv = (C8NV) C273418w.A0D(this.A06);
        FbUserSession fbUserSession2 = C19p.A07;
        ((C40561pr) AbstractC165617oR.A0m(c8nv.A03, C273418w.A04(c8nv.A05), 68177)).A02(c8nv.A06);
        ((C185708oI) C273418w.A0D(this.A07)).A00 = null;
    }

    public final void A0B(FbUserSession fbUserSession, VideoSubscriptionsApi videoSubscriptionsApi) {
        C24750yX.A0G(fbUserSession, 0);
        C185708oI c185708oI = (C185708oI) this.A07.A00.get();
        C0M4 c0m4 = this.A06.A00;
        c185708oI.A00 = (C8NV) c0m4.get();
        C8NV c8nv = (C8NV) c0m4.get();
        FbUserSession fbUserSession2 = C19p.A07;
        ((C40561pr) AbstractC29061Hl.A05(c8nv.A03.A00.A00, C1BN.A06((InterfaceC90234Iy) c8nv.A05.A00.get()), 68177)).A03(c8nv.A06, C18170lm.A00);
        final C8BY c8by = (C8BY) AbstractC29061Hl.A04(this.A0B, fbUserSession, 66419);
        final String strAwk = this.A08.Awk();
        C24750yX.A0G(strAwk, 0);
        ((C1CI) C272118f.A01(16424)).A06(new Runnable() { // from class: X.8oJ
            public static final String __redex_internal_original_name = "MessengerWebrtcUiHandler$onRsysCallActive$1";

            /* JADX WARN: Removed duplicated region for block: B:112:0x0260 A[Catch: all -> 0x047a, TRY_LEAVE, TryCatch #7 {all -> 0x047a, blocks: (B:3:0x001b, B:5:0x0021, B:16:0x009e, B:18:0x00a6, B:193:0x0467, B:196:0x0472, B:197:0x0475, B:19:0x00ac, B:21:0x00b0, B:43:0x0101, B:45:0x0109, B:40:0x00f7, B:46:0x010f, B:48:0x0115, B:55:0x0147, B:57:0x014f, B:58:0x0155, B:60:0x015b, B:68:0x0195, B:70:0x019d, B:71:0x01a3, B:73:0x01a9, B:75:0x01d0, B:77:0x01d8, B:78:0x01de, B:80:0x01e4, B:83:0x01fc, B:85:0x0200, B:107:0x024e, B:109:0x0256, B:104:0x0244, B:110:0x025c, B:112:0x0260, B:120:0x02b7, B:122:0x02bf, B:123:0x02c5, B:125:0x02cb, B:140:0x0335, B:142:0x033d, B:143:0x0343, B:145:0x0347, B:167:0x0398, B:169:0x03a0, B:164:0x038b, B:170:0x03a6, B:172:0x03aa, B:187:0x0455, B:189:0x045d, B:86:0x020a, B:88:0x0212, B:98:0x022f, B:99:0x023c, B:89:0x0217, B:91:0x021d, B:93:0x0221, B:94:0x0226, B:101:0x0240, B:102:0x0242, B:22:0x00ba, B:24:0x00c2, B:34:0x00e0, B:35:0x00ed, B:33:0x00dd, B:25:0x00c7, B:27:0x00cd, B:29:0x00d1, B:30:0x00d6, B:37:0x00f1, B:38:0x00f5, B:6:0x0029, B:8:0x003b, B:10:0x0047, B:11:0x0060, B:13:0x0078, B:15:0x009b, B:191:0x0465, B:49:0x011d, B:51:0x0129, B:52:0x0134, B:54:0x0138, B:61:0x0163, B:63:0x0169, B:65:0x016d, B:67:0x017d, B:74:0x01b1, B:81:0x01ec, B:82:0x01fb, B:113:0x0268, B:115:0x027f, B:117:0x02a7, B:119:0x02b4, B:126:0x02d3, B:128:0x02fe, B:130:0x0302, B:133:0x030a, B:135:0x030e, B:137:0x031e, B:139:0x0326, B:173:0x03b2, B:175:0x03db, B:177:0x03f2, B:179:0x03fc, B:181:0x0400, B:183:0x0406, B:185:0x0419, B:186:0x0448, B:146:0x0351, B:148:0x0359, B:158:0x0376, B:159:0x0383, B:149:0x035e, B:151:0x0364, B:153:0x0368, B:154:0x036d, B:161:0x0387, B:162:0x0389), top: B:212:0x001b, inners: #2, #3, #4, #5 }] */
            /* JADX WARN: Removed duplicated region for block: B:125:0x02cb A[Catch: all -> 0x047a, TRY_LEAVE, TryCatch #7 {all -> 0x047a, blocks: (B:3:0x001b, B:5:0x0021, B:16:0x009e, B:18:0x00a6, B:193:0x0467, B:196:0x0472, B:197:0x0475, B:19:0x00ac, B:21:0x00b0, B:43:0x0101, B:45:0x0109, B:40:0x00f7, B:46:0x010f, B:48:0x0115, B:55:0x0147, B:57:0x014f, B:58:0x0155, B:60:0x015b, B:68:0x0195, B:70:0x019d, B:71:0x01a3, B:73:0x01a9, B:75:0x01d0, B:77:0x01d8, B:78:0x01de, B:80:0x01e4, B:83:0x01fc, B:85:0x0200, B:107:0x024e, B:109:0x0256, B:104:0x0244, B:110:0x025c, B:112:0x0260, B:120:0x02b7, B:122:0x02bf, B:123:0x02c5, B:125:0x02cb, B:140:0x0335, B:142:0x033d, B:143:0x0343, B:145:0x0347, B:167:0x0398, B:169:0x03a0, B:164:0x038b, B:170:0x03a6, B:172:0x03aa, B:187:0x0455, B:189:0x045d, B:86:0x020a, B:88:0x0212, B:98:0x022f, B:99:0x023c, B:89:0x0217, B:91:0x021d, B:93:0x0221, B:94:0x0226, B:101:0x0240, B:102:0x0242, B:22:0x00ba, B:24:0x00c2, B:34:0x00e0, B:35:0x00ed, B:33:0x00dd, B:25:0x00c7, B:27:0x00cd, B:29:0x00d1, B:30:0x00d6, B:37:0x00f1, B:38:0x00f5, B:6:0x0029, B:8:0x003b, B:10:0x0047, B:11:0x0060, B:13:0x0078, B:15:0x009b, B:191:0x0465, B:49:0x011d, B:51:0x0129, B:52:0x0134, B:54:0x0138, B:61:0x0163, B:63:0x0169, B:65:0x016d, B:67:0x017d, B:74:0x01b1, B:81:0x01ec, B:82:0x01fb, B:113:0x0268, B:115:0x027f, B:117:0x02a7, B:119:0x02b4, B:126:0x02d3, B:128:0x02fe, B:130:0x0302, B:133:0x030a, B:135:0x030e, B:137:0x031e, B:139:0x0326, B:173:0x03b2, B:175:0x03db, B:177:0x03f2, B:179:0x03fc, B:181:0x0400, B:183:0x0406, B:185:0x0419, B:186:0x0448, B:146:0x0351, B:148:0x0359, B:158:0x0376, B:159:0x0383, B:149:0x035e, B:151:0x0364, B:153:0x0368, B:154:0x036d, B:161:0x0387, B:162:0x0389), top: B:212:0x001b, inners: #2, #3, #4, #5 }] */
            /* JADX WARN: Removed duplicated region for block: B:145:0x0347 A[Catch: all -> 0x047a, TRY_LEAVE, TryCatch #7 {all -> 0x047a, blocks: (B:3:0x001b, B:5:0x0021, B:16:0x009e, B:18:0x00a6, B:193:0x0467, B:196:0x0472, B:197:0x0475, B:19:0x00ac, B:21:0x00b0, B:43:0x0101, B:45:0x0109, B:40:0x00f7, B:46:0x010f, B:48:0x0115, B:55:0x0147, B:57:0x014f, B:58:0x0155, B:60:0x015b, B:68:0x0195, B:70:0x019d, B:71:0x01a3, B:73:0x01a9, B:75:0x01d0, B:77:0x01d8, B:78:0x01de, B:80:0x01e4, B:83:0x01fc, B:85:0x0200, B:107:0x024e, B:109:0x0256, B:104:0x0244, B:110:0x025c, B:112:0x0260, B:120:0x02b7, B:122:0x02bf, B:123:0x02c5, B:125:0x02cb, B:140:0x0335, B:142:0x033d, B:143:0x0343, B:145:0x0347, B:167:0x0398, B:169:0x03a0, B:164:0x038b, B:170:0x03a6, B:172:0x03aa, B:187:0x0455, B:189:0x045d, B:86:0x020a, B:88:0x0212, B:98:0x022f, B:99:0x023c, B:89:0x0217, B:91:0x021d, B:93:0x0221, B:94:0x0226, B:101:0x0240, B:102:0x0242, B:22:0x00ba, B:24:0x00c2, B:34:0x00e0, B:35:0x00ed, B:33:0x00dd, B:25:0x00c7, B:27:0x00cd, B:29:0x00d1, B:30:0x00d6, B:37:0x00f1, B:38:0x00f5, B:6:0x0029, B:8:0x003b, B:10:0x0047, B:11:0x0060, B:13:0x0078, B:15:0x009b, B:191:0x0465, B:49:0x011d, B:51:0x0129, B:52:0x0134, B:54:0x0138, B:61:0x0163, B:63:0x0169, B:65:0x016d, B:67:0x017d, B:74:0x01b1, B:81:0x01ec, B:82:0x01fb, B:113:0x0268, B:115:0x027f, B:117:0x02a7, B:119:0x02b4, B:126:0x02d3, B:128:0x02fe, B:130:0x0302, B:133:0x030a, B:135:0x030e, B:137:0x031e, B:139:0x0326, B:173:0x03b2, B:175:0x03db, B:177:0x03f2, B:179:0x03fc, B:181:0x0400, B:183:0x0406, B:185:0x0419, B:186:0x0448, B:146:0x0351, B:148:0x0359, B:158:0x0376, B:159:0x0383, B:149:0x035e, B:151:0x0364, B:153:0x0368, B:154:0x036d, B:161:0x0387, B:162:0x0389), top: B:212:0x001b, inners: #2, #3, #4, #5 }] */
            /* JADX WARN: Removed duplicated region for block: B:172:0x03aa A[Catch: all -> 0x047a, TRY_LEAVE, TryCatch #7 {all -> 0x047a, blocks: (B:3:0x001b, B:5:0x0021, B:16:0x009e, B:18:0x00a6, B:193:0x0467, B:196:0x0472, B:197:0x0475, B:19:0x00ac, B:21:0x00b0, B:43:0x0101, B:45:0x0109, B:40:0x00f7, B:46:0x010f, B:48:0x0115, B:55:0x0147, B:57:0x014f, B:58:0x0155, B:60:0x015b, B:68:0x0195, B:70:0x019d, B:71:0x01a3, B:73:0x01a9, B:75:0x01d0, B:77:0x01d8, B:78:0x01de, B:80:0x01e4, B:83:0x01fc, B:85:0x0200, B:107:0x024e, B:109:0x0256, B:104:0x0244, B:110:0x025c, B:112:0x0260, B:120:0x02b7, B:122:0x02bf, B:123:0x02c5, B:125:0x02cb, B:140:0x0335, B:142:0x033d, B:143:0x0343, B:145:0x0347, B:167:0x0398, B:169:0x03a0, B:164:0x038b, B:170:0x03a6, B:172:0x03aa, B:187:0x0455, B:189:0x045d, B:86:0x020a, B:88:0x0212, B:98:0x022f, B:99:0x023c, B:89:0x0217, B:91:0x021d, B:93:0x0221, B:94:0x0226, B:101:0x0240, B:102:0x0242, B:22:0x00ba, B:24:0x00c2, B:34:0x00e0, B:35:0x00ed, B:33:0x00dd, B:25:0x00c7, B:27:0x00cd, B:29:0x00d1, B:30:0x00d6, B:37:0x00f1, B:38:0x00f5, B:6:0x0029, B:8:0x003b, B:10:0x0047, B:11:0x0060, B:13:0x0078, B:15:0x009b, B:191:0x0465, B:49:0x011d, B:51:0x0129, B:52:0x0134, B:54:0x0138, B:61:0x0163, B:63:0x0169, B:65:0x016d, B:67:0x017d, B:74:0x01b1, B:81:0x01ec, B:82:0x01fb, B:113:0x0268, B:115:0x027f, B:117:0x02a7, B:119:0x02b4, B:126:0x02d3, B:128:0x02fe, B:130:0x0302, B:133:0x030a, B:135:0x030e, B:137:0x031e, B:139:0x0326, B:173:0x03b2, B:175:0x03db, B:177:0x03f2, B:179:0x03fc, B:181:0x0400, B:183:0x0406, B:185:0x0419, B:186:0x0448, B:146:0x0351, B:148:0x0359, B:158:0x0376, B:159:0x0383, B:149:0x035e, B:151:0x0364, B:153:0x0368, B:154:0x036d, B:161:0x0387, B:162:0x0389), top: B:212:0x001b, inners: #2, #3, #4, #5 }] */
            /* JADX WARN: Removed duplicated region for block: B:186:0x0448 A[Catch: Exception -> 0x0464, all -> 0x0466, TRY_LEAVE, TryCatch #8 {Exception -> 0x0464, blocks: (B:6:0x0029, B:8:0x003b, B:10:0x0047, B:11:0x0060, B:13:0x0078, B:15:0x009b, B:49:0x011d, B:51:0x0129, B:52:0x0134, B:54:0x0138, B:61:0x0163, B:63:0x0169, B:65:0x016d, B:67:0x017d, B:74:0x01b1, B:81:0x01ec, B:82:0x01fb, B:113:0x0268, B:115:0x027f, B:117:0x02a7, B:119:0x02b4, B:126:0x02d3, B:128:0x02fe, B:130:0x0302, B:133:0x030a, B:135:0x030e, B:137:0x031e, B:139:0x0326, B:173:0x03b2, B:175:0x03db, B:177:0x03f2, B:179:0x03fc, B:181:0x0400, B:183:0x0406, B:185:0x0419, B:186:0x0448), top: B:213:0x0029, outer: #4 }] */
            /* JADX WARN: Removed duplicated region for block: B:48:0x0115 A[Catch: all -> 0x047a, TRY_LEAVE, TryCatch #7 {all -> 0x047a, blocks: (B:3:0x001b, B:5:0x0021, B:16:0x009e, B:18:0x00a6, B:193:0x0467, B:196:0x0472, B:197:0x0475, B:19:0x00ac, B:21:0x00b0, B:43:0x0101, B:45:0x0109, B:40:0x00f7, B:46:0x010f, B:48:0x0115, B:55:0x0147, B:57:0x014f, B:58:0x0155, B:60:0x015b, B:68:0x0195, B:70:0x019d, B:71:0x01a3, B:73:0x01a9, B:75:0x01d0, B:77:0x01d8, B:78:0x01de, B:80:0x01e4, B:83:0x01fc, B:85:0x0200, B:107:0x024e, B:109:0x0256, B:104:0x0244, B:110:0x025c, B:112:0x0260, B:120:0x02b7, B:122:0x02bf, B:123:0x02c5, B:125:0x02cb, B:140:0x0335, B:142:0x033d, B:143:0x0343, B:145:0x0347, B:167:0x0398, B:169:0x03a0, B:164:0x038b, B:170:0x03a6, B:172:0x03aa, B:187:0x0455, B:189:0x045d, B:86:0x020a, B:88:0x0212, B:98:0x022f, B:99:0x023c, B:89:0x0217, B:91:0x021d, B:93:0x0221, B:94:0x0226, B:101:0x0240, B:102:0x0242, B:22:0x00ba, B:24:0x00c2, B:34:0x00e0, B:35:0x00ed, B:33:0x00dd, B:25:0x00c7, B:27:0x00cd, B:29:0x00d1, B:30:0x00d6, B:37:0x00f1, B:38:0x00f5, B:6:0x0029, B:8:0x003b, B:10:0x0047, B:11:0x0060, B:13:0x0078, B:15:0x009b, B:191:0x0465, B:49:0x011d, B:51:0x0129, B:52:0x0134, B:54:0x0138, B:61:0x0163, B:63:0x0169, B:65:0x016d, B:67:0x017d, B:74:0x01b1, B:81:0x01ec, B:82:0x01fb, B:113:0x0268, B:115:0x027f, B:117:0x02a7, B:119:0x02b4, B:126:0x02d3, B:128:0x02fe, B:130:0x0302, B:133:0x030a, B:135:0x030e, B:137:0x031e, B:139:0x0326, B:173:0x03b2, B:175:0x03db, B:177:0x03f2, B:179:0x03fc, B:181:0x0400, B:183:0x0406, B:185:0x0419, B:186:0x0448, B:146:0x0351, B:148:0x0359, B:158:0x0376, B:159:0x0383, B:149:0x035e, B:151:0x0364, B:153:0x0368, B:154:0x036d, B:161:0x0387, B:162:0x0389), top: B:212:0x001b, inners: #2, #3, #4, #5 }] */
            /* JADX WARN: Removed duplicated region for block: B:60:0x015b A[Catch: all -> 0x047a, TRY_LEAVE, TryCatch #7 {all -> 0x047a, blocks: (B:3:0x001b, B:5:0x0021, B:16:0x009e, B:18:0x00a6, B:193:0x0467, B:196:0x0472, B:197:0x0475, B:19:0x00ac, B:21:0x00b0, B:43:0x0101, B:45:0x0109, B:40:0x00f7, B:46:0x010f, B:48:0x0115, B:55:0x0147, B:57:0x014f, B:58:0x0155, B:60:0x015b, B:68:0x0195, B:70:0x019d, B:71:0x01a3, B:73:0x01a9, B:75:0x01d0, B:77:0x01d8, B:78:0x01de, B:80:0x01e4, B:83:0x01fc, B:85:0x0200, B:107:0x024e, B:109:0x0256, B:104:0x0244, B:110:0x025c, B:112:0x0260, B:120:0x02b7, B:122:0x02bf, B:123:0x02c5, B:125:0x02cb, B:140:0x0335, B:142:0x033d, B:143:0x0343, B:145:0x0347, B:167:0x0398, B:169:0x03a0, B:164:0x038b, B:170:0x03a6, B:172:0x03aa, B:187:0x0455, B:189:0x045d, B:86:0x020a, B:88:0x0212, B:98:0x022f, B:99:0x023c, B:89:0x0217, B:91:0x021d, B:93:0x0221, B:94:0x0226, B:101:0x0240, B:102:0x0242, B:22:0x00ba, B:24:0x00c2, B:34:0x00e0, B:35:0x00ed, B:33:0x00dd, B:25:0x00c7, B:27:0x00cd, B:29:0x00d1, B:30:0x00d6, B:37:0x00f1, B:38:0x00f5, B:6:0x0029, B:8:0x003b, B:10:0x0047, B:11:0x0060, B:13:0x0078, B:15:0x009b, B:191:0x0465, B:49:0x011d, B:51:0x0129, B:52:0x0134, B:54:0x0138, B:61:0x0163, B:63:0x0169, B:65:0x016d, B:67:0x017d, B:74:0x01b1, B:81:0x01ec, B:82:0x01fb, B:113:0x0268, B:115:0x027f, B:117:0x02a7, B:119:0x02b4, B:126:0x02d3, B:128:0x02fe, B:130:0x0302, B:133:0x030a, B:135:0x030e, B:137:0x031e, B:139:0x0326, B:173:0x03b2, B:175:0x03db, B:177:0x03f2, B:179:0x03fc, B:181:0x0400, B:183:0x0406, B:185:0x0419, B:186:0x0448, B:146:0x0351, B:148:0x0359, B:158:0x0376, B:159:0x0383, B:149:0x035e, B:151:0x0364, B:153:0x0368, B:154:0x036d, B:161:0x0387, B:162:0x0389), top: B:212:0x001b, inners: #2, #3, #4, #5 }] */
            /* JADX WARN: Removed duplicated region for block: B:73:0x01a9 A[Catch: all -> 0x047a, TRY_LEAVE, TryCatch #7 {all -> 0x047a, blocks: (B:3:0x001b, B:5:0x0021, B:16:0x009e, B:18:0x00a6, B:193:0x0467, B:196:0x0472, B:197:0x0475, B:19:0x00ac, B:21:0x00b0, B:43:0x0101, B:45:0x0109, B:40:0x00f7, B:46:0x010f, B:48:0x0115, B:55:0x0147, B:57:0x014f, B:58:0x0155, B:60:0x015b, B:68:0x0195, B:70:0x019d, B:71:0x01a3, B:73:0x01a9, B:75:0x01d0, B:77:0x01d8, B:78:0x01de, B:80:0x01e4, B:83:0x01fc, B:85:0x0200, B:107:0x024e, B:109:0x0256, B:104:0x0244, B:110:0x025c, B:112:0x0260, B:120:0x02b7, B:122:0x02bf, B:123:0x02c5, B:125:0x02cb, B:140:0x0335, B:142:0x033d, B:143:0x0343, B:145:0x0347, B:167:0x0398, B:169:0x03a0, B:164:0x038b, B:170:0x03a6, B:172:0x03aa, B:187:0x0455, B:189:0x045d, B:86:0x020a, B:88:0x0212, B:98:0x022f, B:99:0x023c, B:89:0x0217, B:91:0x021d, B:93:0x0221, B:94:0x0226, B:101:0x0240, B:102:0x0242, B:22:0x00ba, B:24:0x00c2, B:34:0x00e0, B:35:0x00ed, B:33:0x00dd, B:25:0x00c7, B:27:0x00cd, B:29:0x00d1, B:30:0x00d6, B:37:0x00f1, B:38:0x00f5, B:6:0x0029, B:8:0x003b, B:10:0x0047, B:11:0x0060, B:13:0x0078, B:15:0x009b, B:191:0x0465, B:49:0x011d, B:51:0x0129, B:52:0x0134, B:54:0x0138, B:61:0x0163, B:63:0x0169, B:65:0x016d, B:67:0x017d, B:74:0x01b1, B:81:0x01ec, B:82:0x01fb, B:113:0x0268, B:115:0x027f, B:117:0x02a7, B:119:0x02b4, B:126:0x02d3, B:128:0x02fe, B:130:0x0302, B:133:0x030a, B:135:0x030e, B:137:0x031e, B:139:0x0326, B:173:0x03b2, B:175:0x03db, B:177:0x03f2, B:179:0x03fc, B:181:0x0400, B:183:0x0406, B:185:0x0419, B:186:0x0448, B:146:0x0351, B:148:0x0359, B:158:0x0376, B:159:0x0383, B:149:0x035e, B:151:0x0364, B:153:0x0368, B:154:0x036d, B:161:0x0387, B:162:0x0389), top: B:212:0x001b, inners: #2, #3, #4, #5 }] */
            /* JADX WARN: Removed duplicated region for block: B:80:0x01e4 A[Catch: all -> 0x047a, TRY_LEAVE, TryCatch #7 {all -> 0x047a, blocks: (B:3:0x001b, B:5:0x0021, B:16:0x009e, B:18:0x00a6, B:193:0x0467, B:196:0x0472, B:197:0x0475, B:19:0x00ac, B:21:0x00b0, B:43:0x0101, B:45:0x0109, B:40:0x00f7, B:46:0x010f, B:48:0x0115, B:55:0x0147, B:57:0x014f, B:58:0x0155, B:60:0x015b, B:68:0x0195, B:70:0x019d, B:71:0x01a3, B:73:0x01a9, B:75:0x01d0, B:77:0x01d8, B:78:0x01de, B:80:0x01e4, B:83:0x01fc, B:85:0x0200, B:107:0x024e, B:109:0x0256, B:104:0x0244, B:110:0x025c, B:112:0x0260, B:120:0x02b7, B:122:0x02bf, B:123:0x02c5, B:125:0x02cb, B:140:0x0335, B:142:0x033d, B:143:0x0343, B:145:0x0347, B:167:0x0398, B:169:0x03a0, B:164:0x038b, B:170:0x03a6, B:172:0x03aa, B:187:0x0455, B:189:0x045d, B:86:0x020a, B:88:0x0212, B:98:0x022f, B:99:0x023c, B:89:0x0217, B:91:0x021d, B:93:0x0221, B:94:0x0226, B:101:0x0240, B:102:0x0242, B:22:0x00ba, B:24:0x00c2, B:34:0x00e0, B:35:0x00ed, B:33:0x00dd, B:25:0x00c7, B:27:0x00cd, B:29:0x00d1, B:30:0x00d6, B:37:0x00f1, B:38:0x00f5, B:6:0x0029, B:8:0x003b, B:10:0x0047, B:11:0x0060, B:13:0x0078, B:15:0x009b, B:191:0x0465, B:49:0x011d, B:51:0x0129, B:52:0x0134, B:54:0x0138, B:61:0x0163, B:63:0x0169, B:65:0x016d, B:67:0x017d, B:74:0x01b1, B:81:0x01ec, B:82:0x01fb, B:113:0x0268, B:115:0x027f, B:117:0x02a7, B:119:0x02b4, B:126:0x02d3, B:128:0x02fe, B:130:0x0302, B:133:0x030a, B:135:0x030e, B:137:0x031e, B:139:0x0326, B:173:0x03b2, B:175:0x03db, B:177:0x03f2, B:179:0x03fc, B:181:0x0400, B:183:0x0406, B:185:0x0419, B:186:0x0448, B:146:0x0351, B:148:0x0359, B:158:0x0376, B:159:0x0383, B:149:0x035e, B:151:0x0364, B:153:0x0368, B:154:0x036d, B:161:0x0387, B:162:0x0389), top: B:212:0x001b, inners: #2, #3, #4, #5 }] */
            /* JADX WARN: Removed duplicated region for block: B:83:0x01fc A[Catch: all -> 0x047a, TRY_ENTER, TryCatch #7 {all -> 0x047a, blocks: (B:3:0x001b, B:5:0x0021, B:16:0x009e, B:18:0x00a6, B:193:0x0467, B:196:0x0472, B:197:0x0475, B:19:0x00ac, B:21:0x00b0, B:43:0x0101, B:45:0x0109, B:40:0x00f7, B:46:0x010f, B:48:0x0115, B:55:0x0147, B:57:0x014f, B:58:0x0155, B:60:0x015b, B:68:0x0195, B:70:0x019d, B:71:0x01a3, B:73:0x01a9, B:75:0x01d0, B:77:0x01d8, B:78:0x01de, B:80:0x01e4, B:83:0x01fc, B:85:0x0200, B:107:0x024e, B:109:0x0256, B:104:0x0244, B:110:0x025c, B:112:0x0260, B:120:0x02b7, B:122:0x02bf, B:123:0x02c5, B:125:0x02cb, B:140:0x0335, B:142:0x033d, B:143:0x0343, B:145:0x0347, B:167:0x0398, B:169:0x03a0, B:164:0x038b, B:170:0x03a6, B:172:0x03aa, B:187:0x0455, B:189:0x045d, B:86:0x020a, B:88:0x0212, B:98:0x022f, B:99:0x023c, B:89:0x0217, B:91:0x021d, B:93:0x0221, B:94:0x0226, B:101:0x0240, B:102:0x0242, B:22:0x00ba, B:24:0x00c2, B:34:0x00e0, B:35:0x00ed, B:33:0x00dd, B:25:0x00c7, B:27:0x00cd, B:29:0x00d1, B:30:0x00d6, B:37:0x00f1, B:38:0x00f5, B:6:0x0029, B:8:0x003b, B:10:0x0047, B:11:0x0060, B:13:0x0078, B:15:0x009b, B:191:0x0465, B:49:0x011d, B:51:0x0129, B:52:0x0134, B:54:0x0138, B:61:0x0163, B:63:0x0169, B:65:0x016d, B:67:0x017d, B:74:0x01b1, B:81:0x01ec, B:82:0x01fb, B:113:0x0268, B:115:0x027f, B:117:0x02a7, B:119:0x02b4, B:126:0x02d3, B:128:0x02fe, B:130:0x0302, B:133:0x030a, B:135:0x030e, B:137:0x031e, B:139:0x0326, B:173:0x03b2, B:175:0x03db, B:177:0x03f2, B:179:0x03fc, B:181:0x0400, B:183:0x0406, B:185:0x0419, B:186:0x0448, B:146:0x0351, B:148:0x0359, B:158:0x0376, B:159:0x0383, B:149:0x035e, B:151:0x0364, B:153:0x0368, B:154:0x036d, B:161:0x0387, B:162:0x0389), top: B:212:0x001b, inners: #2, #3, #4, #5 }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                long j;
                boolean zA0F;
                int i;
                Object obj;
                Object obj2;
                String str;
                boolean zA00;
                Boolean bool;
                Object obj3;
                C185368ng c185368ng;
                boolean zA002;
                Boolean bool2;
                Object obj4;
                CallSurfaceLoggingParams callSurfaceLoggingParams;
                boolean zA003;
                Boolean bool3;
                Object obj5;
                AudioDeviceApi audioDeviceApi;
                C8Lf c8LfA03 = C8BY.A03(c8by);
                String str2 = strAwk;
                C8Le c8Le = c8LfA03.A00.A00;
                AtomicInteger atomicInteger = C1Y5.A04;
                atomicInteger.getAndIncrement();
                C1YE c1ye = c8Le.A0c;
                c1ye.A05("rtc.calllifecycle.CallLifecyclePluginInterfaceSpec", "onCallActive");
                try {
                    try {
                        if (C8Le.A00(c8Le)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("rtc.calllifecycle.callaudio.CallAudioCallLifecycle", "onCallActive");
                            try {
                                CallAudioCallLifecycle callAudioCallLifecycle = c8Le.A01;
                                if (!((C174148Bf) callAudioCallLifecycle.A0H.A00.get()).A01() && (audioDeviceApi = (AudioDeviceApi) callAudioCallLifecycle.A04.A00.get()) != null) {
                                    audioDeviceApi.setAudioOutputRoute(C8N8.A00(((C8BY) callAudioCallLifecycle.A07.A00.get()).A0Y().AhZ()));
                                }
                                C0M4 c0m42 = callAudioCallLifecycle.A0G.A00;
                                c0m42.get();
                                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36321640774584051L)) {
                                    boolean zAc7 = C273418w.A0B(callAudioCallLifecycle.A0B).Ac7(AbstractC103204s7.A0A, C18N.A1X(C1CO.A09(c0m42), 36321640774321905L));
                                    AudioApi audioApi = (AudioApi) C273418w.A0D(callAudioCallLifecycle.A03);
                                    if (audioApi != null) {
                                        audioApi.enableNoiseSuppression(zAc7);
                                    }
                                }
                                long j2 = c1ye.A00;
                                if (Systrace.A0F(j2)) {
                                    C0CT.A00(j2, 820237276);
                                }
                            } catch (Exception e) {
                                throw e;
                            }
                        }
                        if (c8Le.A0L == null) {
                            atomicInteger.getAndIncrement();
                            c1ye.A02("rtc.calllifecycle.missedcall.MissedCallLifecycle");
                            try {
                                try {
                                    Boolean boolBZU = c8Le.A0b.BZU("com.facebook.rtc.plugins.calllifecycle.CalllifecycleKillSwitch");
                                    if (boolBZU != null) {
                                        zA003 = boolBZU.booleanValue();
                                    } else {
                                        int i2 = C1Y5.A00;
                                        zA003 = (C8Lg.A00 != i2 || (bool3 = C8Lg.A01) == null) ? C8Lg.A00(c1ye, atomicInteger, i2) : bool3.booleanValue();
                                    }
                                    if (zA003) {
                                        c8Le.A0A = new MissedCallLifecycle(c8Le.A0a, c8Le.A0Z);
                                        obj5 = C1Y5.A02;
                                    } else {
                                        obj5 = C1Y5.A03;
                                    }
                                    c8Le.A0L = obj5;
                                    long j3 = c1ye.A00;
                                    if (Systrace.A0F(j3)) {
                                        C0CT.A00(j3, -1763805368);
                                    }
                                    obj = c8Le.A0L;
                                    obj2 = C1Y5.A03;
                                    if (obj != obj2) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("rtc.calllifecycle.missedcall.MissedCallLifecycle", "onCallActive");
                                        MissedCallLifecycle missedCallLifecycle = c8Le.A0A;
                                        C80113nm c80113nmA01 = AbstractC79973nY.A01(null, str2, false);
                                        missedCallLifecycle.A00 = c80113nmA01;
                                        Function0 function0A01 = c80113nmA01 != null ? c80113nmA01.A01(new C186588qH(missedCallLifecycle, 6), true) : null;
                                        missedCallLifecycle.A01 = function0A01;
                                        if (function0A01 == null) {
                                            C78343kV.A03.A06(AbstractC22351AkC.A00(363), "Failed to subscribe to rpStore; missed call notification will not show", new Object[0]);
                                        }
                                        long j4 = c1ye.A00;
                                        if (Systrace.A0F(j4)) {
                                            C0CT.A00(j4, 820237276);
                                        }
                                    }
                                    if (C8Le.A01(c8Le)) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("rtc.calllifecycle.callsurfacelogger.CallSurfaceLoggingLifecycyle", "onCallActive");
                                        RtcCallStartParams rtcCallStartParams = c8Le.A03.A00;
                                        if (rtcCallStartParams != null && (callSurfaceLoggingParams = rtcCallStartParams.A02) != null) {
                                            C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "rtc_call_surface_event");
                                            if (c62112rgA0A.isSampled()) {
                                                c62112rgA0A.A7f("call_surface", callSurfaceLoggingParams.A00);
                                                c62112rgA0A.A7f("call_trigger", callSurfaceLoggingParams.A01);
                                                c62112rgA0A.A7f("entry_to_call_surface", callSurfaceLoggingParams.A02);
                                                AbstractC165617oR.A14(c62112rgA0A, str2);
                                            }
                                        }
                                        long j5 = c1ye.A00;
                                        if (Systrace.A0F(j5)) {
                                            C0CT.A00(j5, 820237276);
                                        }
                                    }
                                    if (C8Le.A05(c8Le)) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("rtc.calllifecycle.logging.LoggingCallLifecycle", "onCallActive");
                                        LoggingCallLifecycle loggingCallLifecycle = c8Le.A09;
                                        ((C40531pn) AbstractC29061Hl.A06(loggingCallLifecycle.A00, 65715)).A09(str2);
                                        AbstractC79973nY.A01(null, str2, false).A01(new C186588qH(loggingCallLifecycle, 5), true);
                                        long j6 = c1ye.A00;
                                        if (Systrace.A0F(j6)) {
                                            C0CT.A00(j6, 820237276);
                                        }
                                    }
                                    if (!C8Le.A06(c8Le)) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("rtc.calllifecycle.mediastream.SUPVideoCallingCallLifecycle", "onCallActive");
                                        AbstractC95744e2.A01.A00("SUPVideoCallingCallLifecycle", "onCallActive - initialize shared state");
                                        throw AnonymousClass001.A0R("mediaStreamSharedState$delegate");
                                    }
                                    if (c8Le.A0I != null) {
                                        if (c8Le.A0I != obj2) {
                                        }
                                        if (C8Le.A09(c8Le)) {
                                        }
                                        if (c8Le.A0H == null) {
                                        }
                                        if (c8Le.A0H != obj2) {
                                        }
                                        return;
                                    }
                                    atomicInteger.getAndIncrement();
                                    c1ye.A02("rtc.calllifecycle.callprefs.CallPrefsCallLifecycle");
                                    try {
                                        try {
                                            Boolean boolBZU2 = c8Le.A0b.BZU("com.facebook.rtc.plugins.calllifecycle.CalllifecycleKillSwitch");
                                            if (boolBZU2 != null) {
                                                zA002 = boolBZU2.booleanValue();
                                            } else {
                                                int i3 = C1Y5.A00;
                                                zA002 = (C8Lg.A00 != i3 || (bool2 = C8Lg.A01) == null) ? C8Lg.A00(c1ye, atomicInteger, i3) : bool2.booleanValue();
                                            }
                                            if (zA002) {
                                                c8Le.A02 = new CallPrefsCallLifecycle(c8Le.A0a, c8Le.A0Z);
                                                obj4 = C1Y5.A02;
                                            } else {
                                                obj4 = obj2;
                                            }
                                            c8Le.A0I = obj4;
                                            long j7 = c1ye.A00;
                                            if (Systrace.A0F(j7)) {
                                                C0CT.A00(j7, -1763805368);
                                            }
                                            if (c8Le.A0I != obj2) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("rtc.calllifecycle.callprefs.CallPrefsCallLifecycle", "onCallActive");
                                                C272118f.A01(66855);
                                                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36324402438100517L)) {
                                                    boolean zAc72 = ((FbSharedPreferences) C272118f.A01(65663)).Ac7(AbstractC103204s7.A09, ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342167411651860006L));
                                                    InterfaceC186928qq interfaceC186928qq = (InterfaceC186928qq) C8S7.A01.invoke(str2);
                                                    if (interfaceC186928qq != null) {
                                                        InterfaceC881448s interfaceC881448s = HdVideoApi.CONVERTER;
                                                        C24750yX.A0D(interfaceC881448s);
                                                        HdVideoApi hdVideoApi = (HdVideoApi) interfaceC186928qq.AZE(interfaceC881448s);
                                                        if (hdVideoApi != null) {
                                                            hdVideoApi.setHdVideoUserPreference(zAc72);
                                                        }
                                                    }
                                                }
                                                long j8 = c1ye.A00;
                                                if (Systrace.A0F(j8)) {
                                                    C0CT.A00(j8, 820237276);
                                                }
                                            }
                                            if (C8Le.A09(c8Le)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("rtc.calllifecycle.voicemail.VoicemailCallLifecycle", "onCallActive");
                                                VoicemailCallLifecycle voicemailCallLifecycle = c8Le.A0G;
                                                C80113nm c80113nmA012 = AbstractC79973nY.A01(null, str2, false);
                                                CallModel callModel = (CallModel) ((C80023nd) c80113nmA012.AqB().invoke()).A00(CallModel.class);
                                                AbstractC191478zr abstractC191478zrA00 = AbstractC176918Pr.A00((C80023nd) c80113nmA012.AqB().invoke());
                                                ThreadKey threadKey = (!(abstractC191478zrA00 instanceof C185368ng) || (c185368ng = (C185368ng) abstractC191478zrA00) == null) ? null : c185368ng.A00.A0i;
                                                if (callModel != null && callModel.initialDirection == 0 && ((C125315v5) C273418w.A0D(voicemailCallLifecycle.A02)).A01(voicemailCallLifecycle.A01, threadKey) && C18P.A1Z(voicemailCallLifecycle.A05)) {
                                                    voicemailCallLifecycle.A00 = AbstractC42681u7.A02(null, null, new C22689App(voicemailCallLifecycle, null, 43), voicemailCallLifecycle.A06, 3);
                                                }
                                                long j9 = c1ye.A00;
                                                if (Systrace.A0F(j9)) {
                                                    C0CT.A00(j9, 820237276);
                                                }
                                            }
                                            if (c8Le.A0H == null) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A02("rtc.calllifecycle.afterhours.AfterHoursCallLifecycle");
                                                try {
                                                    try {
                                                        Boolean boolBZU3 = c8Le.A0b.BZU("com.facebook.rtc.plugins.calllifecycle.CalllifecycleKillSwitch");
                                                        if (boolBZU3 != null) {
                                                            zA00 = boolBZU3.booleanValue();
                                                        } else {
                                                            int i4 = C1Y5.A00;
                                                            zA00 = (C8Lg.A00 != i4 || (bool = C8Lg.A01) == null) ? C8Lg.A00(c1ye, atomicInteger, i4) : bool.booleanValue();
                                                        }
                                                        if (zA00) {
                                                            c8Le.A00 = new AfterHoursCallLifecycle(c8Le.A0a, c8Le.A0Z);
                                                            obj3 = C1Y5.A02;
                                                        } else {
                                                            obj3 = obj2;
                                                        }
                                                        c8Le.A0H = obj3;
                                                        long j10 = c1ye.A00;
                                                        if (Systrace.A0F(j10)) {
                                                            C0CT.A00(j10, -1763805368);
                                                        }
                                                    } catch (Exception e2) {
                                                        c8Le.A0H = obj2;
                                                        throw e2;
                                                    }
                                                } finally {
                                                    th = th;
                                                    j = c1ye.A00;
                                                    if (!Systrace.A0F(j)) {
                                                    }
                                                    i = -1763805368;
                                                    C0CT.A00(j, i);
                                                    throw th;
                                                }
                                            }
                                            if (c8Le.A0H != obj2) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("rtc.calllifecycle.afterhours.AfterHoursCallLifecycle", "onCallActive");
                                                AfterHoursCallLifecycle afterHoursCallLifecycle = c8Le.A00;
                                                ThreadKey threadKey2 = AbstractC176918Pr.A00((C80023nd) AbstractC79973nY.A01(null, str2, false).AqB().invoke()).A00;
                                                C0M4 c0m43 = afterHoursCallLifecycle.A03.A00;
                                                C125315v5 c125315v5 = (C125315v5) c0m43.get();
                                                FbUserSession fbUserSession3 = afterHoursCallLifecycle.A01;
                                                if (c125315v5.A01(fbUserSession3, threadKey2)) {
                                                    C273418w.A0G(afterHoursCallLifecycle.A02);
                                                    C1BN.A0A();
                                                    if (C18N.A1X(C1CO.A08(), 36313570535677320L)) {
                                                        c0m43.get();
                                                        User userA00 = C125315v5.A00(fbUserSession3, threadKey2);
                                                        if (userA00 != null && (str = userA00.A17) != null && str.length() != 0) {
                                                            C207749tV c207749tV = new C207749tV(threadKey2, afterHoursCallLifecycle, str, str2);
                                                            C0M4 c0m44 = afterHoursCallLifecycle.A05.A00;
                                                            if (!((C206789rN) c0m44.get()).A00) {
                                                                C206789rN c206789rN = (C206789rN) c0m44.get();
                                                                Context context = afterHoursCallLifecycle.A00;
                                                                AB1 ab1 = new AB1();
                                                                ab1.A01.A06("page_id", str);
                                                                ((C5LB) C273418w.A0D(c206789rN.A01)).A08(new C188778v3(c207749tV, 2), "biz_rtc_hours_query", new CallableC188238tw(1, context, fbUserSession3, ab1));
                                                                c206789rN.A00 = true;
                                                            }
                                                        }
                                                    } else {
                                                        ((C8N9) afterHoursCallLifecycle.A04.A00.get()).A00(false, null, null);
                                                    }
                                                    long j11 = c1ye.A00;
                                                    if (Systrace.A0F(j11)) {
                                                        C0CT.A00(j11, 820237276);
                                                    }
                                                }
                                            }
                                            return;
                                        } catch (Exception e3) {
                                            c8Le.A0I = obj2;
                                            throw e3;
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        j = c1ye.A00;
                                        if (!Systrace.A0F(j)) {
                                            throw th;
                                        }
                                        i = -1763805368;
                                        C0CT.A00(j, i);
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    j = c1ye.A00;
                                    if (!Systrace.A0F(j)) {
                                        throw th;
                                    }
                                    i = -1763805368;
                                    C0CT.A00(j, i);
                                    throw th;
                                }
                            } catch (Exception e4) {
                                c8Le.A0L = C1Y5.A03;
                                throw e4;
                            }
                        }
                        obj = c8Le.A0L;
                        obj2 = C1Y5.A03;
                        if (obj != obj2) {
                        }
                        if (C8Le.A01(c8Le)) {
                        }
                        if (C8Le.A05(c8Le)) {
                        }
                        if (!C8Le.A06(c8Le)) {
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        if (!zA0F) {
                            throw th;
                        }
                        i = 820237276;
                    }
                    C0CT.A00(j, i);
                    throw th;
                } finally {
                    c1ye.A00();
                }
            }
        });
        C1C7.A02(null, fbUserSession, 66857);
        this.A04.A00.get();
        boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36318947829627635L);
        if (videoSubscriptionsApi != null) {
            videoSubscriptionsApi.updateSubscriptions(new VideoSubscriptions(C05A.A0E(), 1, zAc4));
        } else {
            C78343kV.A03.A06("OrcaRsysCallUtils", "videoSubscriptionsApi is null", new Object[0]);
        }
    }

    public final void A0C(Map map) {
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                A05((Optional) entry.getValue(), (String) entry.getKey(), true);
            }
        }
    }
}
