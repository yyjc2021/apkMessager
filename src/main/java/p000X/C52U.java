package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.video.player.RichVideoPlayer;
import com.google.common.collect.ImmutableSet;
import com.mapbox.mapboxsdk.C0424R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.52U */
/* loaded from: classes4.dex */
public final class C52U implements InterfaceC163477kW {
    public volatile WeakReference A05;
    public final Set A03 = new CopyOnWriteArraySet();
    public final AtomicReference A04 = new AtomicReference(null);
    public final C273418w A00 = C273518x.A00(131190);
    public final C273418w A02 = C273518x.A00(66885);
    public final C273418w A01 = C273318u.A00(49513);

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "playerType";
            case 2:
                return "playReason";
            case 3:
                return "isLiveStreaming";
            case 4:
                return "isVideoBroadcast";
            case 5:
                return "playingVideoId";
            case 6:
                return "reportVideoId";
            case 7:
                return "playerVersion";
            case 8:
                return "isNoAudio";
            case 9:
                return "audioAvailability";
            case 10:
                return "audioTrackAvailable";
            case 11:
                return "videoDecoderName";
            case 12:
                return "audioDecoderName";
            case 13:
                return "videoType";
            case 14:
                return "playerSubOrigin";
            case 15:
                return "videoChainingDepthLevel";
            case 16:
                return "videoCodec";
            case 17:
                return "audioCodec";
            case 18:
                return "isLowLatency";
            case 19:
                return "isPredictiveDash";
            case 20:
                return "isSponsored";
            case 21:
                return "isAdBreak";
            case 22:
                return "isProtected";
            case 23:
                return "videoCreatorId";
            case 24:
                return "contentType";
            case 25:
                return AbstractC165597oP.A00(736);
            case 26:
                return "deviceVolume";
            case 27:
                return "playerVolume";
            case 28:
                return "hasMutedSegments";
            case 29:
                return "mutedSegments";
            case 30:
                return "videoDuration";
            case 31:
                return "audioDuration";
            case 32:
                return "videoRepresentationId";
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return "audioRepresentationId";
            case 34:
                return "videoEncodingTag";
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return "audioEncodingTag";
            case 36:
                return "audioFocusStatus";
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return "soundToggleContainerState";
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return "vpsConnectionStatus";
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return "surfaceActions";
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return "playerActions";
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return AbstractC165597oP.A00(555);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return "richVideoPlayerHashCode";
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return "fbGrootPlayerHashCode";
            case 44:
                return "fbGrootPlayerIsReleased";
            case 45:
                return "fbvpSessionId";
            case 46:
                return "surfaceHasInvisibleParent";
            case 47:
                return AbstractC165597oP.A00(737);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return "surfaceType";
            case 49:
                return "surfaceIsValid";
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                return "playerViewIsInvalid";
            case 51:
                return "numOfPlayingPlayers";
            case 52:
                return "playerReuseState";
            case 53:
                return "flytrapEntryCollectType";
            case 54:
                return "audioAvgValue";
            case 55:
                return "numOfAudioSamples";
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                return AbstractC165597oP.A00(762);
            case 57:
                return "noAudioMessageShown";
            case 58:
                return "noAudioMessageVisibility";
            case 59:
                return "audioTrackInitFailedVideoOnlyFallback";
            case 60:
                return "audioTrackInitFailedEventFired";
            case 61:
                return "audioShorterThanVideoEventFired";
            case 62:
                return "playbackWarnings";
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                return "playbackErrors";
            case 64:
                return "lastPlaybackError";
            case 65:
                return "playbackWarningMessages";
            case 66:
                return "playbackSoftErrorMessages";
            case 67:
                return "playbackErrorMessages";
            case 68:
                return "wasWarmedUp";
            case 69:
                return "isApiBroadcast";
            case 70:
                return "playerWidth";
            case 71:
                return "playerHeight";
            case 72:
                return "screenWidth";
            case 73:
                return "screenHeight";
            case 74:
                return "orientation";
            case 75:
                return "is_broadcast_error_ui_on";
            case 76:
                return "broadcaster_id";
            case 77:
                return "wasLiveVodReady";
            case 78:
                return "vodWithLiveDashUri";
            case 79:
                return "lastPlayerError";
            case 80:
                return "lastRetryApproach";
            case 81:
                return "graphQLRefreshState";
            case 82:
                return "autoplayFailureReason";
            case 83:
                return "audioConnectedOutputDevices";
            case 84:
                return "coverImageVisibility";
            default:
                return "playerOrigin";
        }
    }

    public static final ArrayList A01(String str, List list) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C36504HWa c36504HWa = (C36504HWa) it.next();
            if (str != null && str.length() != 0 && str.equals(c36504HWa.A04)) {
                arrayListA0t.add(c36504HWa);
            }
        }
        return arrayListA0t;
    }

    public static final void A02(String str, StringBuilder sb, List list) {
        if (list.isEmpty()) {
            return;
        }
        sb.append(str);
        sb.append(":\n\n");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AnonymousClass001.A1H(sb, it.next());
            sb.append("\n");
        }
        sb.append("\n");
    }

    public static final void A03(StringBuilder sb, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C36504HWa c36504HWa = (C36504HWa) it.next();
            AbstractC93754aD.A1O(sb);
            sb.append(c36504HWa.A01);
        }
    }

    public static final void A04(StringBuilder sb, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C36504HWa c36504HWa = (C36504HWa) it.next();
            AbstractC93754aD.A1O(sb);
            sb.append(c36504HWa.A03);
        }
    }

    public final void A05(C52Q c52q) {
        if (this.A05 == null) {
            ((C52W) this.A00.A00.get()).A05.A03(this);
        }
        this.A05 = new WeakReference(c52q);
    }

    public final void A06(C52Q c52q) {
        WeakReference weakReference = this.A05;
        if (C24750yX.areEqual(weakReference != null ? weakReference.get() : null, c52q)) {
            this.A05 = null;
            ((C52W) this.A00.A00.get()).A05.A04(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x0050  */
    @Override // p000X.InterfaceC163477kW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C7YZ AXp(NE8 ne8) {
        InterfaceC165437nx interfaceC165437nx;
        C52Q c52q;
        String str;
        String strA0D;
        String str2;
        FN1 fn1;
        C0M4 c0m4 = this.A02.A00;
        C167207rt c167207rt = (C167207rt) ((C131276Fw) c0m4.get()).A0I.get();
        C167227rv c167227rvA08 = c167207rt != null ? ((C131276Fw) c0m4.get()).A08(c167207rt) : null;
        c0m4.get();
        String str3 = ne8.A0M;
        HashMap mapA0w = AnonymousClass001.A0w();
        FbUserSession fbUserSessionA03 = C1BN.A03();
        boolean z = true;
        if (c167227rvA08 == null || c167207rt == null || (str2 = c167207rt.A01) == null || !((fn1 = ne8.A05) == FN1.A0b || fn1 == FN1.A0X || str2.equals(str3))) {
            C18960nH.A0F("GlobalPlayerActivityManager", "getAdditionalData: using RVP player as reporter");
            WeakReference weakReference = this.A05;
            if (weakReference == null || (c52q = (C52Q) weakReference.get()) == null) {
                interfaceC165437nx = null;
                str = str3;
            } else {
                WeakReference weakReference2 = c52q.A0G;
                if (weakReference2 != null) {
                    interfaceC165437nx = (RichVideoPlayer) weakReference2.get();
                    str = str3;
                } else {
                    interfaceC165437nx = null;
                    str = str3;
                }
            }
        } else {
            interfaceC165437nx = c167227rvA08;
            if (str3 != null) {
                boolean zEquals = str3.equals(str2);
                String str4 = str3;
                if (!zEquals) {
                    String.valueOf(str3);
                    str4 = str2;
                }
                z = false;
                str = str4;
            }
        }
        C188978vO c188978vO = (C188978vO) C273418w.A0D(this.A01);
        String strValueOf = String.valueOf(str);
        String strValueOf2 = String.valueOf(interfaceC165437nx != null ? interfaceC165437nx.BNI() : null);
        String strA00 = AbstractC18990nK.A00(!z ? c167227rvA08 != null ? c167227rvA08.A04() : null : interfaceC165437nx);
        if (AbstractC131976Ja.A00()) {
            C273418w.A0C(c188978vO.A00).markEventBuilder(1900625, "fbgroot_videoBugReport").annotate(AbstractC165597oP.A00(219), strValueOf).annotate("playing_video_id", strValueOf2).annotate("report_player", strA00).setLevel(7).report();
        }
        if (interfaceC165437nx == null) {
            return null;
        }
        C6G2 c6g2 = new C6G2();
        if (z && (strA0D = ((C131276Fw) c0m4.get()).A0D(fbUserSessionA03)) != null && strA0D.length() != 0) {
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            if ("groot_video_state_snapshot".length() != 0) {
                c6g2.A04("groot_video_state_snapshot", strA0D);
            }
        }
        Map mapA02 = C07260Aa.A02(mapA0w);
        C24750yX.A0G(mapA02, 1);
        interfaceC165437nx.BNl();
        String strBNI = interfaceC165437nx.BNI();
        InterfaceC164627mV interfaceC164627mVBNF = interfaceC165437nx.BNF();
        interfaceC165437nx.Cqg(c6g2);
        ArrayList arrayListA01 = A01(strBNI, interfaceC164627mVBNF.B60());
        ArrayList arrayListA012 = A01(strBNI, interfaceC164627mVBNF.B69());
        ArrayList arrayListA013 = A01(strBNI, interfaceC164627mVBNF.BEg());
        StringBuilder sbA0k = AnonymousClass001.A0k();
        if (interfaceC164627mVBNF.BRT()) {
            sbA0k.append("flytrap timestamp:");
            sbA0k.append(interfaceC164627mVBNF.Ai4());
            sbA0k.append("\n\n");
            A02("PLAYBACK ERRORS", sbA0k, arrayListA01);
            A02("PLAYBACK WARNINGS", sbA0k, arrayListA012);
            A02("SOFT ERRORS", sbA0k, arrayListA013);
        }
        String strA03 = C24750yX.A03(sbA0k);
        StringBuilder sbA0k2 = AnonymousClass001.A0k();
        if (strA03.length() != 0) {
            sbA0k2.append(strA03);
            sbA0k2.append("\n");
        }
        List list = c6g2.A02;
        if (!list.isEmpty()) {
            sbA0k2.append("VIDEO COMPONENT SNAPSHOTS\n\n");
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AnonymousClass001.A1H(sbA0k2, it.next());
                sbA0k2.append("\n");
            }
        }
        if (sbA0k2.length() > 0) {
            c6g2.A04("video_stack_snapshot", C24750yX.A03(sbA0k2));
        }
        List<C7QO> list2 = c6g2.A01;
        List<C7QN> list3 = c6g2.A00;
        for (C7QO c7qo : list2) {
            String strA002 = A00(c7qo.A00);
            String str5 = c7qo.A01;
            if (str5 != null) {
                mapA02.put(strA002, str5);
            }
        }
        StringBuilder sbA0k3 = AnonymousClass001.A0k();
        for (C7QN c7qn : list3) {
            AbstractC93754aD.A1O(sbA0k3);
            sbA0k3.append(AbstractC10760Rg.A0b(1 - c7qn.A00.intValue() != 0 ? "E" : "W", c7qn.A01, ':'));
        }
        A04(sbA0k3, arrayListA012);
        A04(sbA0k3, arrayListA013);
        if (sbA0k3.length() > 0) {
            AbstractC93734aB.A1S(sbA0k3, A00(C0RG.A0x), mapA02);
        }
        StringBuilder sbA0k4 = AnonymousClass001.A0k();
        A04(sbA0k4, arrayListA01);
        if (sbA0k4.length() > 0) {
            AbstractC93734aB.A1S(sbA0k4, A00(C0RG.A0y), mapA02);
        }
        if (!arrayListA01.isEmpty()) {
            mapA02.put(A00(C0RG.A0z), ((C36504HWa) arrayListA01.get(arrayListA01.size() - 1)).A03);
        }
        StringBuilder sbA0k5 = AnonymousClass001.A0k();
        A03(sbA0k5, arrayListA012);
        if (sbA0k5.length() > 0) {
            AbstractC93734aB.A1S(sbA0k5, A00(C0RG.A10), mapA02);
        }
        StringBuilder sbA0k6 = AnonymousClass001.A0k();
        A03(sbA0k6, arrayListA013);
        if (sbA0k6.length() > 0) {
            AbstractC93734aB.A1S(sbA0k6, A00(C0RG.A11), mapA02);
        }
        StringBuilder sbA0k7 = AnonymousClass001.A0k();
        A03(sbA0k7, arrayListA01);
        if (sbA0k7.length() > 0) {
            AbstractC93734aB.A1S(sbA0k7, A00(C0RG.A12), mapA02);
        }
        if (strBNI != null) {
            mapA02.put(A00(C0RG.A0u), strBNI);
        }
        List<C7Sx> list4 = c6g2.A03;
        C24750yX.A0G(list4, 3);
        HashSet hashSetA0x = AnonymousClass001.A0x();
        for (C7Sx c7Sx : list4) {
            C24750yX.A0G(c7Sx, 1);
            C158447bs c158447bs = new C158447bs();
            c158447bs.A00 = c7Sx;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            hashSetA0x.add(c158447bs);
        }
        ImmutableSet immutableSetA08 = ImmutableSet.A08(hashSetA0x);
        C24750yX.A0C(immutableSetA08);
        return new C7YZ(immutableSetA08, null, mapA02);
    }

    @Override // p000X.InterfaceC163477kW
    public String getName() {
        return "VIDEO_PLAYER";
    }
}
