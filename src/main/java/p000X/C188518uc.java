package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.audioevents.AudioEventsImplementation;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.lowbatterynotification.LowBatteryNotificationImplementation;
import com.facebook.messaging.wearable.callengine.RsysBridge;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.rsys.audio.gen.AudioModel;
import com.facebook.rsys.audioevents.gen.AudioEventsModel;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.codecavatarstatesync.gen.ServerGeneratedVideoConfigurationsModel;
import com.facebook.rsys.coplay.gen.CoplayMatchState;
import com.facebook.rsys.coplay.gen.CoplayOutputState;
import com.facebook.rsys.ended.gen.EndedModel;
import com.facebook.rsys.log.gen.LogModel;
import com.facebook.rsys.reactions.gen.EmojiModel;
import com.facebook.rsys.reactions.gen.EmojiReactionsModel;
import com.facebook.rsys.reactions.gen.EmojiReactionsParticipantModel;
import com.facebook.rsys.state.gen.State;
import com.google.common.base.Strings;
import com.google.common.base.VerifyException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8uc */
/* loaded from: classes5.dex */
public final class C188518uc implements C4BO {

    /* renamed from: $t */
    public final int f570$t;
    public final Object A00;

    public C188518uc(Object obj, int i) {
        this.f570$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C4BO
    public String BKa() {
        switch (this.f570$t) {
            case 0:
                return "MultipeerEffectNuxDialog";
            case 1:
                return "RtcBugReportMiscDataMapProvider";
            case 2:
                return "ScreenSharingDrawerPluginRsysPresenter";
            case 3:
                return "CoplayRsysController";
            case 4:
                return "CoplayContainerPresenter";
            case 5:
                return "CountdownRsysPresenter";
            case 6:
                return "ParticipantEmojiReactionStateController";
            case 7:
                return "EmojiReactionsGating";
            case 8:
                return "SidebarPresenter";
            case 9:
                return "RaisedHandsQueueStateImpl";
            case 10:
                return "ScrimContactsPickerSharedStateImpl";
            case 11:
                return "ParticipantOverflowRsysState";
            case 12:
                return "AudioEventsImplementation";
            case 13:
                return "LowBatteryNotificationImplementation";
            case 14:
                return "VoiceActivityImplementation";
            case 15:
                return "CallUiPerfLogger";
            case 16:
                return "ScreenSharingParticipantRsysPresenter";
            case 17:
                return "RoomsAppDeathObserver";
            case 18:
                return "OrcaConnectFunnelLogger";
            case 19:
                return "RsysBridge";
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:407:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x0400  */
    @Override // p000X.C4BO
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CFc(AbstractC186988qx abstractC186988qx) throws NumberFormatException {
        String str;
        int i;
        CoplayMatchState coplayMatchState;
        int i2;
        int i3;
        CoplayMatchState coplayMatchState2;
        int i4;
        EmojiReactionsParticipantModel emojiReactionsParticipantModelA00;
        EmojiReactionsParticipantModel emojiReactionsParticipantModelA002;
        EmojiReactionsParticipantModel emojiReactionsParticipantModelA003;
        G8Q g8q;
        switch (this.f570$t) {
            case 0:
                C24750yX.A0G(abstractC186988qx, 0);
                if (AbstractC186988qx.A02(abstractC186988qx).callState == 0) {
                    C200649fQ c200649fQ = (C200649fQ) this.A00;
                    DialogInterfaceC37358Hog dialogInterfaceC37358Hog = c200649fQ.A00;
                    if (dialogInterfaceC37358Hog != null) {
                        dialogInterfaceC37358Hog.dismiss();
                    }
                    FbUserSession fbUserSession = C19p.A07;
                    ((C40561pr) AbstractC165617oR.A0m(c200649fQ.A02, C1BN.A06(c200649fQ.A01), 68177)).A02(this);
                    return;
                }
                return;
            case 1:
                C24750yX.A0G(abstractC186988qx, 0);
                C191208zJ c191208zJ = (C191208zJ) this.A00;
                InterfaceC881448s interfaceC881448s = CallModel.CONVERTER;
                C24750yX.A0D(interfaceC881448s);
                CallModel callModel = (CallModel) abstractC186988qx.A05(interfaceC881448s);
                InterfaceC881448s interfaceC881448s2 = EndedModel.CONVERTER;
                C24750yX.A0D(interfaceC881448s2);
                EndedModel endedModel = (EndedModel) abstractC186988qx.A05(interfaceC881448s2);
                InterfaceC881448s interfaceC881448s3 = State.CONVERTER;
                C24750yX.A0D(interfaceC881448s3);
                State state = (State) abstractC186988qx.A05(interfaceC881448s3);
                if (state == null || state.callState == 0) {
                    return;
                }
                c191208zJ.A00 = new BTM(endedModel != null ? Integer.valueOf(endedModel.reason) : null, callModel != null ? callModel.sharedCallId : null, state.localCallId, (String) null, 8);
                return;
            case 2:
                AnonymousClass984.A00((AnonymousClass984) this.A00);
                return;
            case 3:
                C24750yX.A0G(abstractC186988qx, 0);
                P4G p4g = (P4G) this.A00;
                CoplayOutputState coplayOutputState = (CoplayOutputState) AbstractC186988qx.A04(CoplayOutputState.CONVERTER, abstractC186988qx);
                if (!C24750yX.areEqual(p4g.A03, coplayOutputState)) {
                    C78353kW c78353kW = C78343kV.A03;
                    c78353kW.A05("CoplayRsysController", "prevState: %s\n newState: %s", p4g.A03, coplayOutputState);
                    CoplayOutputState coplayOutputState2 = p4g.A03;
                    if (coplayOutputState2 == null) {
                        CoplayMatchState coplayMatchState3 = coplayOutputState != null ? coplayOutputState.matchState : null;
                        CoplayMatchState coplayMatchState4 = coplayOutputState2 != null ? coplayOutputState2.matchState : null;
                        if (coplayMatchState3 == null || coplayMatchState4 == null) {
                            str = "none";
                            c78353kW.A05("CoplayRsysController", "action: %s", str);
                        } else {
                            ArrayList arrayList = coplayMatchState3.participants;
                            ArrayList arrayList2 = coplayMatchState4.participants;
                            C24750yX.A0F(arrayList);
                            if (arrayList2.containsAll(arrayList)) {
                                ArrayList arrayList3 = coplayMatchState4.participants;
                                ArrayList arrayList4 = coplayMatchState3.participants;
                                C24750yX.A0F(arrayList3);
                                if (!arrayList4.containsAll(arrayList3)) {
                                }
                                c78353kW.A05("CoplayRsysController", "action: %s", str);
                            }
                            str = "coplay_update_participant";
                            c78353kW.A05("CoplayRsysController", "action: %s", str);
                        }
                    } else {
                        CoplayMatchState coplayMatchState5 = coplayOutputState2.matchState;
                        if (coplayMatchState5 != null && (((i3 = coplayMatchState5.matchStatus) == 0 || i3 == 1) && coplayOutputState != null && (coplayMatchState2 = coplayOutputState.matchState) != null && ((i4 = coplayMatchState2.matchStatus) == 3 || i4 == 2))) {
                            str = "coplay_end_game";
                        } else if (coplayMatchState5 != null && (((i = coplayMatchState5.matchStatus) == 3 || i == 2) && coplayOutputState != null && (coplayMatchState = coplayOutputState.matchState) != null && ((i2 = coplayMatchState.matchStatus) == 0 || i2 == 1))) {
                            String str2 = (String) AbstractC93754aD.A0l(66270);
                            ArrayList arrayList5 = coplayMatchState.participants;
                            if (arrayList5 == null || ((arrayList5 instanceof Collection) && arrayList5.isEmpty())) {
                                str = "coplay_start_game";
                            } else {
                                Iterator it = arrayList5.iterator();
                                while (it.hasNext()) {
                                    Number number = (Number) it.next();
                                    long j = Long.parseLong(str2);
                                    if (number != null && j == number.longValue()) {
                                        str = "coplay_join_game";
                                    }
                                }
                                str = "coplay_start_game";
                            }
                        }
                        c78353kW.A05("CoplayRsysController", "action: %s", str);
                    }
                }
                p4g.A03 = coplayOutputState;
                return;
            case 4:
                C24750yX.A0G(abstractC186988qx, 0);
                C176248Ks c176248Ks = (C176248Ks) this.A00;
                if (C8R2.A00(AbstractC186988qx.A01(abstractC186988qx)) < 2) {
                    c176248Ks.A0c(null);
                }
                Object objA04 = AbstractC186988qx.A04(State.CONVERTER, abstractC186988qx);
                Object[] objArr = new Object[0];
                if (objA04 == null) {
                    throw new VerifyException(Strings.lenientFormat("expected a non-null reference", objArr));
                }
                if (((State) objA04).callState == 4) {
                    AbstractC165627oS.A0g(c176248Ks.A0B).A01();
                    return;
                }
                return;
            case 5:
                C24750yX.A0G(abstractC186988qx, 0);
                C1921193q.A00((C1921193q) this.A00);
                return;
            case 6:
                C24750yX.A0G(abstractC186988qx, 0);
                C190388xs c190388xs = (C190388xs) this.A00;
                InterfaceC881448s interfaceC881448s4 = EmojiReactionsModel.CONVERTER;
                C24750yX.A0D(interfaceC881448s4);
                EmojiReactionsModel emojiReactionsModel = (EmojiReactionsModel) abstractC186988qx.A05(interfaceC881448s4);
                if (C24750yX.areEqual(emojiReactionsModel, c190388xs.A01)) {
                    return;
                }
                EmojiModel emojiModel = null;
                EmojiModel emojiModel2 = (emojiReactionsModel == null || (emojiReactionsParticipantModelA003 = C190388xs.A00(emojiReactionsModel, c190388xs.A02)) == null) ? null : emojiReactionsParticipantModelA003.emoji;
                EmojiReactionsModel emojiReactionsModel2 = c190388xs.A01;
                if (emojiReactionsModel2 != null && (emojiReactionsParticipantModelA002 = C190388xs.A00(emojiReactionsModel2, c190388xs.A02)) != null) {
                    emojiModel = emojiReactionsParticipantModelA002.emoji;
                }
                if (C24750yX.areEqual(emojiModel2, emojiModel)) {
                    return;
                }
                c190388xs.A01 = emojiReactionsModel;
                if (emojiReactionsModel == null || (emojiReactionsParticipantModelA00 = C190388xs.A00(emojiReactionsModel, c190388xs.A02)) == null) {
                    return;
                }
                C190388xs.A01(c190388xs, emojiReactionsParticipantModelA00);
                return;
            case 7:
                C24750yX.A0G(abstractC186988qx, 0);
                C189988xC c189988xC = (C189988xC) this.A00;
                if (c189988xC.A01 == c189988xC.A01(abstractC186988qx) || (g8q = c189988xC.A00) == null) {
                    return;
                }
                g8q.A00(c189988xC.A01);
                return;
            case 8:
                C24750yX.A0G(abstractC186988qx, 0);
                CallModel callModelA01 = AbstractC186988qx.A01(abstractC186988qx);
                if (callModelA01 != null) {
                    int i5 = callModelA01.inCallState;
                    C197389Rl c197389Rl = (C197389Rl) this.A00;
                    if (i5 != c197389Rl.A00) {
                        C197389Rl.A03(c197389Rl);
                        c197389Rl.A00 = callModelA01.inCallState;
                        return;
                    }
                    return;
                }
                return;
            case 9:
                C24750yX.A0G(abstractC186988qx, 0);
                C190238xc.A00((C190238xc) this.A00, abstractC186988qx);
                return;
            case 10:
                C24750yX.A0G(abstractC186988qx, 0);
                State stateA02 = AbstractC186988qx.A02(abstractC186988qx);
                int i6 = stateA02.callState;
                C35281GpO c35281GpO = (C35281GpO) this.A00;
                if (i6 != c35281GpO.A00 && i6 == 0) {
                    C35281GpO.A02(c35281GpO);
                }
                c35281GpO.A00 = stateA02.callState;
                return;
            case 11:
                C24750yX.A0G(abstractC186988qx, 0);
                C189808wr.A00((C189808wr) this.A00, abstractC186988qx);
                return;
            case 12:
                C24750yX.A0G(abstractC186988qx, 0);
                AudioEventsImplementation audioEventsImplementation = (AudioEventsImplementation) this.A00;
                InterfaceC881448s interfaceC881448s5 = AudioEventsModel.CONVERTER;
                C24750yX.A0D(interfaceC881448s5);
                AudioEventsModel audioEventsModel = (AudioEventsModel) abstractC186988qx.A05(interfaceC881448s5);
                if (audioEventsModel != null) {
                    InterfaceC881448s interfaceC881448s6 = State.CONVERTER;
                    C24750yX.A0D(interfaceC881448s6);
                    State state2 = (State) abstractC186988qx.A05(interfaceC881448s6);
                    if (state2 == null || state2.callState != 2) {
                        return;
                    }
                    int i7 = audioEventsModel.latestAudioEvent;
                    if ((i7 == 3 || i7 == 1 || i7 == 2) && !audioEventsImplementation.A00) {
                        C8KB c8kb = ((AbstractC199529br) audioEventsImplementation).A00;
                        if (c8kb != null) {
                            c8kb.A03(new C194939Hi(null, null, EnumC34131dQ.A2x, EnumC45771zl.SIZE_32, null, null, C9Z8.A03, C18N.A0t(audioEventsImplementation.A01, 2132018803), null, C17700kr.A00, 0, 0, ((MobileConfigUnsafeContext) C1CO.A08()).AxJ(36598004739871017L, 3000L), false));
                        }
                        audioEventsImplementation.A00 = true;
                        return;
                    }
                    return;
                }
                return;
            case 13:
                C24750yX.A0G(abstractC186988qx, 0);
                LowBatteryNotificationImplementation.A00((LowBatteryNotificationImplementation) this.A00, abstractC186988qx);
                return;
            case 14:
                C24750yX.A0G(abstractC186988qx, 0);
                InterfaceC881448s interfaceC881448s7 = CallModel.CONVERTER;
                C24750yX.A0D(interfaceC881448s7);
                abstractC186988qx.A05(interfaceC881448s7);
                return;
            case 15:
                C24750yX.A0G(abstractC186988qx, 0);
                int i8 = C8QV.A00(abstractC186988qx).callState;
                String str3 = C8QV.A00(abstractC186988qx).localCallId;
                C186958qt c186958qt = (C186958qt) this.A00;
                if (i8 != c186958qt.A00 && i8 == 0) {
                    for (int i9 : c186958qt.A0J) {
                        if (i9 == 16252930 && str3 != null) {
                            C186958qt.A06(c186958qt, "call_state_idle", str3.hashCode());
                        } else if (C273418w.A0C(c186958qt.A07).isMarkerOn(i9)) {
                            C273418w.A0C(c186958qt.A07).markerAnnotate(i9, "cancel_reason", "call_state_idle");
                            C186958qt.A05(c186958qt, i9, (short) 4);
                        }
                    }
                }
                c186958qt.A00 = i8;
                return;
            case 16:
                C24750yX.A0G(abstractC186988qx, 0);
                C197369Rj.A00((C197369Rj) this.A00, abstractC186988qx);
                return;
            case 17:
                C24750yX.A0G(abstractC186988qx, 0);
                int i10 = C8QV.A00(abstractC186988qx).callState;
                C208049uC c208049uC = (C208049uC) this.A00;
                if (i10 != c208049uC.A00 && i10 == 0) {
                    C208049uC.A00(c208049uC);
                }
                c208049uC.A00 = i10;
                return;
            case 18:
                C24750yX.A0G(abstractC186988qx, 0);
                CallModel callModelA012 = C8QN.A01(abstractC186988qx);
                if (callModelA012 != null) {
                    int i11 = callModelA012.inCallState;
                    C191158zE c191158zE = (C191158zE) this.A00;
                    if (i11 != c191158zE.A00) {
                        c191158zE.A00 = i11;
                        C191158zE.A01(c191158zE);
                        return;
                    }
                    return;
                }
                return;
            case 19:
                C24750yX.A0G(abstractC186988qx, 0);
                InterfaceC881448s interfaceC881448s8 = State.CONVERTER;
                C24750yX.A0D(interfaceC881448s8);
                State state3 = (State) abstractC186988qx.A06(interfaceC881448s8);
                InterfaceC881448s interfaceC881448s9 = CallModel.CONVERTER;
                C24750yX.A0D(interfaceC881448s9);
                CallModel callModel2 = (CallModel) abstractC186988qx.A05(interfaceC881448s9);
                InterfaceC881448s interfaceC881448s10 = EndedModel.CONVERTER;
                C24750yX.A0D(interfaceC881448s10);
                EndedModel endedModel2 = (EndedModel) abstractC186988qx.A05(interfaceC881448s10);
                InterfaceC881448s interfaceC881448s11 = AudioModel.CONVERTER;
                C24750yX.A0D(interfaceC881448s11);
                AudioModel audioModel = (AudioModel) abstractC186988qx.A05(interfaceC881448s11);
                InterfaceC881448s interfaceC881448s12 = LogModel.CONVERTER;
                C24750yX.A0D(interfaceC881448s12);
                LogModel logModel = (LogModel) abstractC186988qx.A05(interfaceC881448s12);
                RsysBridge rsysBridge = (RsysBridge) this.A00;
                boolean z = ((C40531pn) ((C49W) rsysBridge.A05.A00.get())).A0V;
                String strAqh = ((C49W) rsysBridge.A05.A00.get()).Aqh();
                ThreadSummary threadSummary = ((C40531pn) ((C49W) rsysBridge.A05.A00.get())).A06;
                Uri uri = threadSummary != null ? threadSummary.A0S : null;
                InterfaceC881448s interfaceC881448s13 = ServerGeneratedVideoConfigurationsModel.CONVERTER;
                C24750yX.A0D(interfaceC881448s13);
                ServerGeneratedVideoConfigurationsModel serverGeneratedVideoConfigurationsModel = (ServerGeneratedVideoConfigurationsModel) abstractC186988qx.A05(interfaceC881448s13);
                Function1 function1 = rsysBridge.A0N;
                C24750yX.A0F(state3);
                function1.invoke(new C51289OpW(new BTR(strAqh, uri, 24), audioModel, callModel2, serverGeneratedVideoConfigurationsModel, endedModel2, logModel, state3, z));
                rsysBridge.A0K.invoke(state3.localCallId);
                return;
            default:
                return;
        }
    }
}
