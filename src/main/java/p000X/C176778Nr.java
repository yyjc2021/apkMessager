package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.mediapipeline.services.multipeer.implementation.MultipeerBinaryMessageTopicHandlerHybrid;
import com.facebook.cameracore.mediapipeline.services.multipeer.implementation.MultipeerTopicHandlerHybrid;
import com.facebook.cameracore.mediapipeline.services.participant.implementation.ParticipantUpdateHandlerHybrid;
import com.facebook.cameracore.mediapipeline.services.participant.interfaces.ParticipantData;
import com.facebook.rsys.rtc.RSVideoFrame;
import com.facebook.rsys.videoeffectcommunication.gen.GetGroupEffectConfirmationCompletion;
import com.facebook.rsys.videoeffectcommunication.gen.GroupEffectConfirmationPromptCompletion;
import com.facebook.rsys.videoeffectcommunication.gen.PeerConsentVideoEffectAlertCompletion;
import com.facebook.rsys.videoeffectcommunication.gen.UnapprovedEffectAlertCompletion;
import com.facebook.rsys.videoeffectcommunication.gen.VideoEffectCommunicationApi;
import com.facebook.rsys.videoeffectcommunication.gen.VideoEffectCommunicationParticipant;
import com.facebook.rsys.videoeffectcommunication.gen.VideoEffectCommunicationProxy;
import com.facebook.rsys.videoeffectcommunication.gen.VideoEffectCommunicationSharedEffectInfo;
import java.util.ArrayList;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.8Nr */
/* loaded from: classes5.dex */
public final class C176778Nr extends VideoEffectCommunicationProxy {
    public VideoEffectCommunicationApi A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;

    public C176778Nr(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = fbUserSession;
        this.A03 = C273318u.A00(16396);
        this.A02 = C273318u.A00(67102);
    }

    @Override // com.facebook.rsys.videoeffectcommunication.gen.VideoEffectCommunicationProxy
    public void getGroupEffectConfirmationPromptState(GetGroupEffectConfirmationCompletion getGroupEffectConfirmationCompletion) {
    }

    @Override // com.facebook.rsys.videoeffectcommunication.gen.VideoEffectCommunicationProxy
    public void onActiveCallLayoutChanged(long j, long j2) {
    }

    @Override // com.facebook.rsys.videoeffectcommunication.gen.VideoEffectCommunicationProxy
    public void onCallLayoutRemoved(VideoEffectCommunicationSharedEffectInfo videoEffectCommunicationSharedEffectInfo, String str, boolean z) {
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x005b  */
    @Override // com.facebook.rsys.videoeffectcommunication.gen.VideoEffectCommunicationProxy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onEffectParticipantsUpdated(VideoEffectCommunicationParticipant videoEffectCommunicationParticipant, ArrayList arrayList, long j) {
        int i;
        C24750yX.A0G(arrayList, 1);
        C208059uE c208059uE = (C208059uE) AbstractC29061Hl.A06(this.A01, 66768);
        Long l = c208059uE.A07;
        if (l == null || j != l.longValue()) {
            return;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            VideoEffectCommunicationParticipant videoEffectCommunicationParticipant2 = (VideoEffectCommunicationParticipant) it.next();
            String str = videoEffectCommunicationParticipant2.participantId;
            boolean z = videoEffectCommunicationParticipant2.isActiveInCall;
            boolean z2 = videoEffectCommunicationParticipant2.isActiveInSameEffect;
            int i2 = videoEffectCommunicationParticipant2.loadStatus;
            if (i2 != 0) {
                i = 1;
                if (i2 == 1 || i2 == 2) {
                    i = 0;
                } else if (i2 != 3) {
                    i = 2;
                    if (i2 != 4) {
                        i = 3;
                    }
                }
            }
            ParticipantData participantData = new ParticipantData();
            participantData.mParticipantId = str;
            participantData.mIsActiveInCall = z;
            participantData.mIsActiveInSameEffect = z2;
            participantData.mloadStatus = i;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0t.add(participantData);
        }
        C21137A9t c21137A9t = c208059uE.A01;
        if (c21137A9t == null || c21137A9t.A03.A07 == null) {
            return;
        }
        c21137A9t.A01 = arrayListA0t;
        ParticipantUpdateHandlerHybrid participantUpdateHandlerHybrid = c21137A9t.A00;
        if (participantUpdateHandlerHybrid != null) {
            participantUpdateHandlerHybrid.onParticipantDataUpdateNative(arrayListA0t);
        }
    }

    @Override // com.facebook.rsys.videoeffectcommunication.gen.VideoEffectCommunicationProxy
    public void onMultipeerBinaryMessage(String str, byte[] bArr) {
        MultipeerBinaryMessageTopicHandlerHybrid multipeerBinaryMessageTopicHandlerHybrid;
        C24750yX.A0I(str, bArr);
        C21136A9s c21136A9s = ((C201189gd) AbstractC29061Hl.A06(this.A01, 66878)).A01;
        if (c21136A9s == null || (multipeerBinaryMessageTopicHandlerHybrid = (MultipeerBinaryMessageTopicHandlerHybrid) c21136A9s.A00.get(str)) == null) {
            return;
        }
        multipeerBinaryMessageTopicHandlerHybrid.onMessageNative(bArr);
    }

    @Override // com.facebook.rsys.videoeffectcommunication.gen.VideoEffectCommunicationProxy
    public void onMultipeerMessage(String str, String str2) {
        MultipeerTopicHandlerHybrid multipeerTopicHandlerHybrid;
        C24750yX.A0I(str, str2);
        C21136A9s c21136A9s = ((C201189gd) AbstractC29061Hl.A06(this.A01, 66878)).A01;
        if (c21136A9s == null || (multipeerTopicHandlerHybrid = (MultipeerTopicHandlerHybrid) c21136A9s.A01.get(str)) == null) {
            return;
        }
        multipeerTopicHandlerHybrid.onMessageNative(str2);
    }

    @Override // com.facebook.rsys.videoeffectcommunication.gen.VideoEffectCommunicationProxy
    public void onReadyForSplitScreenChanged(boolean z) {
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0036  */
    @Override // com.facebook.rsys.videoeffectcommunication.gen.VideoEffectCommunicationProxy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onReceiveGroupEffect(VideoEffectCommunicationSharedEffectInfo videoEffectCommunicationSharedEffectInfo) {
        C24750yX.A0G(videoEffectCommunicationSharedEffectInfo, 0);
        C177198Rk c177198Rk = (C177198Rk) C273418w.A0D(this.A02);
        String str = videoEffectCommunicationSharedEffectInfo.cryptoHash;
        if (str == null || str.length() == 0) {
            if (!C18N.A1V(C1DO.A0A, C177198Rk.A00(c177198Rk), 36315236977878607L)) {
                return;
            }
        } else {
            if (!C18N.A1V(C1DO.A0A, C177198Rk.A00(c177198Rk), 2342158246192227921L)) {
            }
        }
        AbstractC93754aD.A0I(this.A03).post(new ASS(this, videoEffectCommunicationSharedEffectInfo));
    }

    @Override // com.facebook.rsys.videoeffectcommunication.gen.VideoEffectCommunicationProxy
    public void onVideoFrameUpdated(RSVideoFrame rSVideoFrame, String str) {
    }

    @Override // com.facebook.rsys.videoeffectcommunication.gen.VideoEffectCommunicationProxy
    public void setApi(VideoEffectCommunicationApi videoEffectCommunicationApi) {
        C24750yX.A0G(videoEffectCommunicationApi, 0);
        this.A00 = videoEffectCommunicationApi;
    }

    @Override // com.facebook.rsys.videoeffectcommunication.gen.VideoEffectCommunicationProxy
    public void showGroupEffectConfirmationPrompt(GroupEffectConfirmationPromptCompletion groupEffectConfirmationPromptCompletion) {
    }

    @Override // com.facebook.rsys.videoeffectcommunication.gen.VideoEffectCommunicationProxy
    public void showPeerConsentVideoEffectAlert(VideoEffectCommunicationSharedEffectInfo videoEffectCommunicationSharedEffectInfo, PeerConsentVideoEffectAlertCompletion peerConsentVideoEffectAlertCompletion) {
    }

    @Override // com.facebook.rsys.videoeffectcommunication.gen.VideoEffectCommunicationProxy
    public void showUnapprovedVideoEffectAlert(UnapprovedEffectAlertCompletion unapprovedEffectAlertCompletion) {
    }
}
