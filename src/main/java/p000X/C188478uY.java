package p000X;

import android.app.Activity;
import android.os.PowerManager;
import android.util.Rational;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.rsys.audio.gen.AudioModel;
import com.facebook.rsys.audio.gen.AudioOutputRoute;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.call.gen.CallParticipant;
import com.facebook.rsys.callcontext.gen.CallContext;
import com.facebook.rsys.cowatch.gen.CowatchPlayerModel;
import com.facebook.rsys.roomtypecalling.gen.CallingAppContextUtils;
import com.facebook.rsys.screenshare.gen.ScreenShareModel;
import com.facebook.rsys.state.gen.State;
import com.facebook.rtc.plugins.calllifecycle.rsys.RsysCallLifecycle;
import com.facebook.user.model.UserKey;
import com.google.common.base.Optional;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;

/* renamed from: X.8uY */
/* loaded from: classes5.dex */
public final class C188478uY implements C4BO {

    /* renamed from: $t */
    public final int f566$t;
    public final Object A00;

    public C188478uY(Object obj, int i) {
        this.f566$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(AbstractC186988qx abstractC186988qx, Object obj) {
        boolean z;
        C24750yX.A0G(abstractC186988qx, 0);
        C8Q9 c8q9 = (C8Q9) ((C188478uY) obj).A00;
        CowatchPlayerModel cowatchPlayerModel = (CowatchPlayerModel) AbstractC186988qx.A04(CowatchPlayerModel.CONVERTER, abstractC186988qx);
        boolean z2 = false;
        if (cowatchPlayerModel != null) {
            String str = cowatchPlayerModel.mediaID;
            if (str != null) {
                boolean z3 = cowatchPlayerModel.mediaSource != null;
                if (str != null) {
                    boolean z4 = str.length() != 0;
                    if (cowatchPlayerModel.mediaPlaybackState != 3 || cowatchPlayerModel.contentAvailability == 3) {
                        z = false;
                        if (!z3 || z4 || z) {
                            z2 = true;
                        }
                    } else {
                        z = true;
                        if (cowatchPlayerModel.internal.cowatchSessionID == null) {
                        }
                        if (!z3) {
                            z2 = true;
                        }
                    }
                }
            }
        }
        c8q9.A00 = z2;
    }

    @Override // p000X.C4BO
    public String BKa() {
        switch (this.f566$t) {
            case 0:
                return "EffectAvailabilitySharedStateImpl";
            case 1:
                return C175488Hc.__redex_internal_original_name;
            case 2:
                return "ScreenShareControllerImpl";
            case 3:
                return "LeaveCallScreenButtonRsysPresenter";
            case 4:
                return "ActiveCallControlsPresenter";
            case 5:
                return "CallControlsPresenter";
            case 6:
                return "ActiveDrawerContainerPresenter";
            case 7:
                return "ActiveCallSharedStateImpl";
            case 8:
                return "CoplayStateSyncTopicManager";
            case 9:
                return "EffectViewSharedStateImpl";
            case 10:
                return "MediaGridRsysPresenter";
            case 11:
                return "CowatchMediaSyncHelper";
            case 12:
                return "MultiParticipantRsysPresenter";
            case 13:
                return "PictureInPictureActivityController";
            case 14:
                return "ScreenSharingLauncher";
            case 15:
                return "InCallSensorManager";
            case 16:
                return "VolumeStreamAudioOutputRouteChangedListener";
            case 17:
                return "ParticipantPresenter";
            case 18:
                return "AudioParticipantRsysPresenter";
            case 19:
                return "RtcAppDeathObserver";
            case 20:
                return "CallStatusBarPresenter";
            case 21:
                return "RtcPiPLogger";
            default:
                return "RsysCallLifecycle";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:423:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:521:0x0404  */
    /* JADX WARN: Removed duplicated region for block: B:617:0x05ec  */
    @Override // p000X.C4BO
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CFc(AbstractC186988qx abstractC186988qx) {
        boolean z;
        UserKey userKey;
        String str;
        int i;
        C200679fZ c200679fZ;
        InterfaceC21880Abz c8kw;
        int i2;
        boolean z2;
        Activity activity;
        Activity activity2;
        AudioOutputRoute audioOutputRoute;
        C8CD c8cd;
        C98D c98dA03;
        String str2;
        CallParticipant callParticipantA02;
        int i3;
        boolean z3;
        int i4;
        C8GI c8gi;
        int i5;
        switch (this.f566$t) {
            case 0:
                C24750yX.A0G(abstractC186988qx, 0);
                InterfaceC881448s interfaceC881448s = State.CONVERTER;
                C24750yX.A0D(interfaceC881448s);
                if (((State) abstractC186988qx.A06(interfaceC881448s)).callState == 0) {
                    C06A c06a = ((C175478Hb) this.A00).A04;
                    synchronized (c06a) {
                        c06a.clear();
                    }
                    return;
                }
                return;
            case 1:
                C24750yX.A0G(abstractC186988qx, 0);
                InterfaceC881448s interfaceC881448s2 = State.CONVERTER;
                C24750yX.A0D(interfaceC881448s2);
                if (((State) abstractC186988qx.A06(interfaceC881448s2)).callState == 0) {
                    ((C175488Hc) this.A00).A02 = false;
                    return;
                }
                return;
            case 2:
                C24750yX.A0G(abstractC186988qx, 0);
                C8NV c8nv = (C8NV) this.A00;
                InterfaceC881448s interfaceC881448s3 = ScreenShareModel.CONVERTER;
                C24750yX.A0D(interfaceC881448s3);
                ScreenShareModel screenShareModel = (ScreenShareModel) abstractC186988qx.A05(interfaceC881448s3);
                if (screenShareModel == null || (i = screenShareModel.screenShareState) == c8nv.A00) {
                    return;
                }
                if (i == 0) {
                    C200679fZ c200679fZ2 = c8nv.A01;
                    if (c200679fZ2 != null) {
                        c200679fZ2.A04.stop();
                    }
                } else if (i == 1) {
                    C200679fZ c200679fZ3 = c8nv.A01;
                    if (c200679fZ3 != null) {
                        c200679fZ3.A04.pause();
                    }
                } else if (i == 2 && (c200679fZ = c8nv.A01) != null) {
                    C21154AAk c21154AAk = c200679fZ.A04;
                    c21154AAk.CxE(c200679fZ.A00, c200679fZ.A02);
                    c21154AAk.start();
                }
                c8nv.A00 = screenShareModel.screenShareState;
                return;
            case 3:
                C24750yX.A0G(abstractC186988qx, 0);
                C176188Kh c176188Kh = (C176188Kh) this.A00;
                InterfaceC881448s interfaceC881448s4 = CallModel.CONVERTER;
                C24750yX.A0D(interfaceC881448s4);
                CallModel callModel = (CallModel) abstractC186988qx.A05(interfaceC881448s4);
                c176188Kh.A06.A00.get();
                if (callModel == null || ((C40601pw) c176188Kh.A04.A00.get()).A05()) {
                    i5 = 0;
                } else {
                    String str3 = callModel.selfParticipant.userProfile.actorId;
                    if ((str3 == null || str3.length() == 0) && !(Optional.fromNullable(((C8r3) c176188Kh).A00).isPresent() && ((InterfaceC22314Ajb) Optional.fromNullable(((C8r3) c176188Kh).A00).get()).getContext().getResources().getConfiguration().orientation == 2)) {
                        c176188Kh.A01.A00.get();
                        CallContext callContext = callModel.callContext;
                        C24750yX.A0B(callContext);
                        i5 = 2;
                        if (CallingAppContextUtils.CProxy.getThreadId(callContext) != null) {
                            i5 = 1;
                        }
                    } else {
                        i5 = 3;
                    }
                }
                c8kw = new C190018xF(i5);
                c8gi = c176188Kh;
                break;
            case 4:
                C24750yX.A0G(abstractC186988qx, 0);
                InterfaceC881448s interfaceC881448s5 = State.CONVERTER;
                C24750yX.A0D(interfaceC881448s5);
                State state = (State) abstractC186988qx.A06(interfaceC881448s5);
                InterfaceC881448s interfaceC881448s6 = CallModel.CONVERTER;
                C24750yX.A0D(interfaceC881448s6);
                CallModel callModel2 = (CallModel) abstractC186988qx.A05(interfaceC881448s6);
                C8GI c8gi2 = (C8GI) this.A00;
                int i6 = c8gi2.A02;
                int i7 = state.callState;
                if (i6 != i7 || (callModel2 != null && callModel2.inCallState != c8gi2.A01)) {
                    c8gi2.A02 = i7;
                    c8gi2.A01 = callModel2 != null ? callModel2.inCallState : 0;
                    C8KV c8kvA05 = C8GI.A05(c8gi2);
                    c8kvA05.A0S = state.callState == 2;
                    c8kw = new C8KW(c8kvA05);
                    c8gi = c8gi2;
                    break;
                } else {
                    return;
                }
            case 5:
                C176178Kg.A01((C176178Kg) this.A00);
                return;
            case 6:
                C176168Kf.A03((C176168Kf) this.A00);
                return;
            case 7:
                C24750yX.A0G(abstractC186988qx, 0);
                InterfaceC881448s interfaceC881448s7 = State.CONVERTER;
                C24750yX.A0D(interfaceC881448s7);
                State state2 = (State) abstractC186988qx.A05(interfaceC881448s7);
                if (state2 != null) {
                    C8J7 c8j7 = (C8J7) this.A00;
                    C8J7.A03(c8j7);
                    if (state2.callState == 4) {
                        c8j7.A0A(C0RG.A01);
                        return;
                    }
                    return;
                }
                return;
            case 8:
                C24750yX.A0G(abstractC186988qx, 0);
                InterfaceC881448s interfaceC881448s8 = CallModel.CONVERTER;
                C24750yX.A0D(interfaceC881448s8);
                CallModel callModel3 = (CallModel) abstractC186988qx.A05(interfaceC881448s8);
                if (callModel3 != null) {
                    C8IF c8if = (C8IF) this.A00;
                    if (!((C8IE) c8if.A04.A00.get()).A00() || (i2 = callModel3.inCallState) == c8if.A00) {
                        return;
                    }
                    if (i2 == 0) {
                        c8if.A01 = false;
                    } else if (i2 == 7) {
                        C8IF.A00(c8if);
                    }
                    c8if.A00 = callModel3.inCallState;
                    return;
                }
                return;
            case 9:
                C24750yX.A0G(abstractC186988qx, 0);
                InterfaceC881448s interfaceC881448s9 = State.CONVERTER;
                C24750yX.A0D(interfaceC881448s9);
                State state3 = (State) abstractC186988qx.A06(interfaceC881448s9);
                C8JB c8jb = (C8JB) this.A00;
                int i8 = c8jb.A00;
                int i9 = state3.callState;
                if (i8 != i9 && i9 == 0) {
                    c8jb.A09 = false;
                    c8jb.A01 = 0;
                }
                c8jb.A00 = i9;
                return;
            case 10:
                C24750yX.A0G(abstractC186988qx, 0);
                C197379Rk.A00((C197379Rk) this.A00, abstractC186988qx);
                return;
            case 11:
                A00(abstractC186988qx, this);
                return;
            case 12:
                C24750yX.A0G(abstractC186988qx, 0);
                InterfaceC881448s interfaceC881448s10 = State.CONVERTER;
                C24750yX.A0D(interfaceC881448s10);
                State state4 = (State) abstractC186988qx.A05(interfaceC881448s10);
                if (state4 != null && state4.callState == 0) {
                    ((C8Ki) this.A00).A00 = ImmutableList.m410of();
                }
                C8Ki.A04((C8Ki) this.A00, abstractC186988qx);
                return;
            case 13:
                C24750yX.A0G(abstractC186988qx, 0);
                InterfaceC881448s interfaceC881448s11 = State.CONVERTER;
                C24750yX.A0D(interfaceC881448s11);
                State state5 = (State) abstractC186988qx.A06(interfaceC881448s11);
                InterfaceC881448s interfaceC881448s12 = AudioModel.CONVERTER;
                C24750yX.A0D(interfaceC881448s12);
                AudioModel audioModel = (AudioModel) abstractC186988qx.A05(interfaceC881448s12);
                if (audioModel != null && (audioOutputRoute = audioModel.activeAudioOutputRoute) != null) {
                    C175248Fx c175248Fx = (C175248Fx) this.A00;
                    Rational rational = C175248Fx.A0a;
                    if (!audioOutputRoute.equals(c175248Fx.A04)) {
                        c175248Fx.A04 = audioOutputRoute;
                        C175248Fx.A02(c175248Fx);
                    }
                }
                C175248Fx c175248Fx2 = (C175248Fx) this.A00;
                Rational rational2 = C175248Fx.A0a;
                InterfaceC881448s interfaceC881448s13 = CallModel.CONVERTER;
                C24750yX.A0D(interfaceC881448s13);
                CallModel callModel4 = (CallModel) abstractC186988qx.A05(interfaceC881448s13);
                if (C8R2.A0F(callModel4) == c175248Fx2.A05) {
                    z2 = C8R2.A0H(callModel4) != c175248Fx2.A06;
                }
                c175248Fx2.A05 = C8R2.A0F(callModel4);
                c175248Fx2.A06 = C8R2.A0H(callModel4);
                if (z2) {
                    C175248Fx.A02(c175248Fx2);
                }
                if (state5.callState != 4 || (activity = c175248Fx2.A00) == null || !activity.isInPictureInPictureMode() || (activity2 = c175248Fx2.A00) == null) {
                    return;
                }
                activity2.finish();
                return;
            case 14:
                C24750yX.A0G(abstractC186988qx, 0);
                if (AbstractC186988qx.A02(abstractC186988qx).callState == 0) {
                    C8GT c8gt = (C8GT) this.A00;
                    ((C8Pz) ((InterfaceC22282Aj2) C273418w.A0D(c8gt.A0E))).A03 = false;
                    C8GT.A01(c8gt);
                    return;
                }
                return;
            case 15:
                C24750yX.A0G(abstractC186988qx, 0);
                C8GW c8gw = (C8GW) this.A00;
                CallModel callModelA01 = C8QN.A01(abstractC186988qx);
                c8gw.A02 = callModelA01;
                if (callModelA01 != null) {
                    c8gw.A00 = C8QV.A00(abstractC186988qx).callState;
                    InterfaceC881448s interfaceC881448s14 = AudioModel.CONVERTER;
                    C24750yX.A0D(interfaceC881448s14);
                    AudioModel audioModel2 = (AudioModel) abstractC186988qx.A05(interfaceC881448s14);
                    boolean zAreEqual = C24750yX.areEqual(audioModel2 != null ? audioModel2.activeAudioOutputRoute : null, AudioOutputRoute.EARPIECE);
                    if (callModelA01.inCallState == 2 && (c8cd = (C8CD) c8gw.A0G.A00.get()) != null) {
                        C0M4 c0m4 = c8cd.A06.A00;
                        PowerManager powerManager = (PowerManager) c0m4.get();
                        C24750yX.A0G(powerManager, 0);
                        if (!AbstractC1928397x.A00(powerManager)) {
                            PowerManager powerManager2 = (PowerManager) c0m4.get();
                            String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%s:%s:%s", "IncallWakeLocks", AnonymousClass000.A00(184), "InCallSensorManager");
                            PowerManager.WakeLock wakeLockNewWakeLock = powerManager2.newWakeLock(805306374, strLocaleSafe);
                            C0HQ.A02(wakeLockNewWakeLock, strLocaleSafe);
                            C0HT.A00(wakeLockNewWakeLock);
                            C0HT.A01(wakeLockNewWakeLock);
                        }
                    }
                    c8gw.A07 = zAreEqual;
                    C8GW.A01(c8gw, callModelA01);
                    return;
                }
                return;
            case 16:
                C24750yX.A0G(abstractC186988qx, 0);
                InterfaceC881448s interfaceC881448s15 = AudioModel.CONVERTER;
                C24750yX.A0D(interfaceC881448s15);
                AudioModel audioModel3 = (AudioModel) abstractC186988qx.A05(interfaceC881448s15);
                AudioOutputRoute audioOutputRoute2 = audioModel3 != null ? audioModel3.activeAudioOutputRoute : null;
                C175298Gd c175298Gd = (C175298Gd) this.A00;
                if (C24750yX.areEqual(audioOutputRoute2, c175298Gd.A01)) {
                    return;
                }
                if (audioOutputRoute2 == null) {
                    audioOutputRoute2 = AudioOutputRoute.UNKNOWN;
                }
                c175298Gd.A01 = audioOutputRoute2;
                int i10 = C8N8.A01(audioOutputRoute2) ? 6 : 0;
                Activity activity3 = c175298Gd.A00;
                if (activity3 != null) {
                    activity3.setVolumeControlStream(i10);
                    return;
                }
                return;
            case 17:
                boolean z4 = false;
                C24750yX.A0G(abstractC186988qx, 0);
                InterfaceC881448s interfaceC881448s16 = CallModel.CONVERTER;
                C24750yX.A0D(interfaceC881448s16);
                CallModel callModel5 = (CallModel) abstractC186988qx.A05(interfaceC881448s16);
                C176128Kb c176128Kb = (C176128Kb) this.A00;
                boolean z5 = ((C8HR) c176128Kb.A0P.A00.get()).A00 instanceof C8HS;
                if (callModel5 != null) {
                    int i11 = callModel5.inCallState;
                    if (i11 == c176128Kb.A00 && z5 == c176128Kb.A04) {
                        return;
                    }
                    c176128Kb.A00 = i11;
                    c176128Kb.A04 = z5;
                    FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c176128Kb.A0V.A00.get();
                    C4JC c4jcA06 = AbstractC28041Cc.A05.A06("rtc_stats_overlay");
                    C24750yX.A0C(c4jcA06);
                    boolean z6 = false;
                    if (fbSharedPreferences.Ac7((C28051Cd) c4jcA06, false)) {
                        C98E c98e = c176128Kb.A0f;
                        if (c98e.A07) {
                            callParticipantA02 = callModel5.selfParticipant;
                        } else {
                            UserKey userKey2 = c98e.A06;
                            if (userKey2 != null && (str2 = userKey2.f3830id) != null && (callParticipantA02 = C8R2.A02(callModel5, str2)) != null) {
                            }
                        }
                        if (callParticipantA02.state == 7 && callModel5.inCallState == 7) {
                            z6 = true;
                        }
                    }
                    c176128Kb.A05 = z6;
                    if (c176128Kb.A0f.A07) {
                        if (c176128Kb.A00 == 0 && !C8r5.A00(((AbstractC191338zW) c176128Kb).A00)) {
                            c98dA03 = C176128Kb.A03(c176128Kb);
                        } else if (AbstractC189448wA.A00((C80023nd) ((AbstractC191338zW) c176128Kb).A00.AqB().invoke()).A01()) {
                            c98dA03 = C176128Kb.A03(c176128Kb);
                            z4 = true;
                        }
                        c98dA03.A0B = z4;
                        C186858qj.A00(c98dA03, c176128Kb);
                    } else {
                        C176128Kb.A0D(c176128Kb);
                        C176128Kb.A0E(c176128Kb);
                        C176128Kb.A09(c176128Kb);
                        C176128Kb.A0H(c176128Kb);
                    }
                    if (c176128Kb.A00 != 7) {
                        C98D c98dA032 = C176128Kb.A03(c176128Kb);
                        c98dA032.A05 = null;
                        c8kw = new C186858qj(c98dA032);
                        c8gi = c176128Kb;
                        break;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
                break;
            case 18:
                C24750yX.A0G(abstractC186988qx, 0);
                C176118Ka c176118Ka = (C176118Ka) this.A00;
                C176118Ka.A02(c176118Ka, C176118Ka.A00(c176118Ka, abstractC186988qx));
                BTN btn = c176118Ka.A02;
                if (btn == null || (userKey = (UserKey) btn.A00) == null || (str = userKey.f3830id) == null || !((C8HQ) ((InterfaceC22287Aj7) c176118Ka.A0F.A00.get())).A0F.contains(str)) {
                    z = false;
                } else {
                    z = true;
                    if (!((C8JB) c176118Ka.A0D.A00.get()).A0P()) {
                    }
                }
                c176118Ka.A08 = !z;
                C176118Ka.A03(c176118Ka, abstractC186988qx);
                return;
            case 19:
                C24750yX.A0G(abstractC186988qx, 0);
                InterfaceC881448s interfaceC881448s17 = State.CONVERTER;
                C24750yX.A0D(interfaceC881448s17);
                State state6 = (State) abstractC186988qx.A06(interfaceC881448s17);
                C176998Qn c176998Qn = (C176998Qn) this.A00;
                int i12 = c176998Qn.A00;
                int i13 = state6.callState;
                if (i12 != i13) {
                    C78343kV.A03.A05("RtcAppDeathObserver", "RsysAppModel onModelUpdate, CallState %d -> %d", Integer.valueOf(i12), Integer.valueOf(i13));
                    int i14 = state6.callState;
                    c176998Qn.A00 = i14;
                    C176998Qn.A01(C0R9.A03, String.valueOf(i14));
                    if (c176998Qn.A00 == 0) {
                        c176998Qn.A02();
                        return;
                    }
                    return;
                }
                return;
            case 20:
                C24750yX.A0G(abstractC186988qx, 0);
                InterfaceC881448s interfaceC881448s18 = State.CONVERTER;
                C24750yX.A0D(interfaceC881448s18);
                State state7 = (State) abstractC186988qx.A06(interfaceC881448s18);
                InterfaceC881448s interfaceC881448s19 = CallModel.CONVERTER;
                C24750yX.A0D(interfaceC881448s19);
                CallModel callModel6 = (CallModel) abstractC186988qx.A05(interfaceC881448s19);
                C176238Kr c176238Kr = (C176238Kr) this.A00;
                int i15 = c176238Kr.A00;
                if ((i15 == 4 || i15 == 0) && (i3 = state7.callState) != 4 && i3 != 0) {
                    AbstractC165627oS.A0j(c176238Kr.A0D).A0C(c176238Kr.A0E);
                }
                int i16 = c176238Kr.A00;
                if (i16 != 4 && i16 != 0 && ((i4 = state7.callState) == 4 || i4 == 0)) {
                    c176238Kr.A0b();
                }
                c176238Kr.A00 = state7.callState;
                if (!C8R2.A0K(callModel6)) {
                    z3 = false;
                    if (callModel6 == null) {
                        return;
                    }
                    if (callModel6.inviteRequestedVideo) {
                        z3 = true;
                        if (callModel6 == null) {
                            return;
                        }
                    }
                }
                int i17 = c176238Kr.A01;
                int i18 = callModel6.inCallState;
                if (i17 == i18 && c176238Kr.A03 == z3) {
                    return;
                }
                c176238Kr.A03 = z3;
                c176238Kr.A01 = i18;
                c176238Kr.A0b();
                return;
            case 21:
                C24750yX.A0G(abstractC186988qx, 0);
                InterfaceC881448s interfaceC881448s20 = State.CONVERTER;
                C24750yX.A0D(interfaceC881448s20);
                State state8 = (State) abstractC186988qx.A06(interfaceC881448s20);
                C8LJ c8lj = (C8LJ) this.A00;
                int i19 = c8lj.A00;
                int i20 = state8.callState;
                if (i19 != i20 && i20 == 4) {
                    c8lj.A00(false);
                    if (c8lj.A02 > 0) {
                        AbstractC165637oT.A0n().A01(((C191188zH) AbstractC165627oS.A0m(c8lj.A04)).A01, new AGJ(ImmutableMap.m424of((Object) TraceFieldType.Duration, (Object) String.valueOf(c8lj.A02)), "PIP_DURATION"), "PIP_DURATION");
                    }
                }
                c8lj.A00 = state8.callState;
                return;
            default:
                C24750yX.A0G(abstractC186988qx, 0);
                boolean zA0G = C8R2.A0G(C8QN.A01(abstractC186988qx));
                RsysCallLifecycle rsysCallLifecycle = (RsysCallLifecycle) this.A00;
                if (zA0G != rsysCallLifecycle.A02) {
                    rsysCallLifecycle.A02 = zA0G;
                    C191188zH.A03(AbstractC165627oS.A0l(rsysCallLifecycle.A05), "ENGINE", zA0G ? "CONNECTED" : "DISCONNECTED", null);
                }
                int i21 = C8QV.A00(abstractC186988qx).callState;
                if (i21 == 4 && rsysCallLifecycle.A01) {
                    AbstractC165637oT.A0n().A03(AbstractC165627oS.A0l(rsysCallLifecycle.A05).A01, "rejoin_attempt_failed");
                }
                CallModel callModelA012 = C8QN.A01(abstractC186988qx);
                boolean z7 = (callModelA012 != null ? callModelA012.rejoinAttempts : 0L) > 0;
                if (z7 != rsysCallLifecycle.A01) {
                    rsysCallLifecycle.A01 = z7;
                    AbstractC165637oT.A0n().A03(AbstractC165627oS.A0l(rsysCallLifecycle.A05).A01, z7 ? "rejoin_attempt_started" : "rejoin_attempt_succeeded");
                }
                if (i21 != rsysCallLifecycle.A00) {
                    rsysCallLifecycle.A00 = i21;
                    boolean zA0B = C8R2.A0B(C8QN.A01(abstractC186988qx));
                    CallModel callModelA013 = C8QN.A01(abstractC186988qx);
                    Integer numValueOf = callModelA013 != null ? Integer.valueOf(callModelA013.initialDirection) : null;
                    if (i21 == 4) {
                        if (zA0B || numValueOf == null || numValueOf.intValue() != 1) {
                            C0M4 c0m42 = rsysCallLifecycle.A04.A00;
                            if (!((C174278Bu) c0m42.get()).A00.isMarkerOn(887560851)) {
                                ((C174278Bu) c0m42.get()).A03(null, zA0B, C8R2.A0K(C8QN.A01(abstractC186988qx)));
                            }
                            ((C174278Bu) c0m42.get()).A00.markerPoint(887560851, "call_state_ended");
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
        c8gi.A0a(c8kw);
    }
}
