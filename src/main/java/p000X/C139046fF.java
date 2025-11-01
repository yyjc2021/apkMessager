package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.composer.mediaclips.avataraudiomessages.msys.data.AvatarAudioMessagePose;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.xapp.messaging.composer.audio.recordcontrols.fragments.BaseRecordingControlsDialogFragment;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.6fF */
/* loaded from: classes4.dex */
public final class C139046fF {
    public long A00;
    public long A01;
    public Context A02;
    public FbUserSession A03;
    public C0M4 A04;
    public C52790PtQ A05;
    public ThreadKey A06;
    public BaseRecordingControlsDialogFragment A07;
    public InterfaceC22241AiL A08;
    public boolean A09;
    public final C0K4 A0F = AnonymousClass016.A00(C0RG.A00, C148216ve.A00);
    public final C273418w A0A = C273318u.A00(69252);
    public final C273418w A0B = C273518x.A00(69370);
    public final C273418w A0C = C273318u.A00(67873);
    public final InterfaceC22102Afk A0D = new InterfaceC22102Afk() { // from class: X.6vf
        @Override // p000X.InterfaceC22102Afk
        public void CLA(ArrayList arrayList) {
        }

        @Override // p000X.InterfaceC22102Afk
        public void CT5(AvatarAudioMessagePose avatarAudioMessagePose, boolean z) throws Resources.NotFoundException {
            boolean zA19;
            boolean zA192;
            AvatarAudioMessagePose avatarAudioMessagePose2 = AvatarAudioMessagePose.A0D;
            boolean zEquals = avatarAudioMessagePose.equals(avatarAudioMessagePose2);
            String strA0g = null;
            C139046fF c139046fF = this.A00;
            if (zEquals) {
                C273418w.A0G(c139046fF.A0A);
            } else if (c139046fF.A09 || z) {
                AbstractC64482w2 abstractC64482w2 = (AbstractC64482w2) C273418w.A0D(c139046fF.A0A);
                long j = c139046fF.A01;
                long j2 = c139046fF.A00;
                ThreadKey threadKey = c139046fF.A06;
                if (threadKey != null) {
                    strA0g = C18O.A0g(threadKey);
                    zA19 = threadKey.A19();
                } else {
                    zA19 = false;
                }
                C62112rg c62112rgA0A = C18O.A0A(abstractC64482w2.A03(), "audio_clips_recording_preview_avatar_effect_switch");
                if (c62112rgA0A.isSampled()) {
                    AbstractC93734aB.A1M(c62112rgA0A, "");
                    c62112rgA0A.A6X("position", Long.valueOf(j));
                    c62112rgA0A.A6X(TraceFieldType.Duration, Long.valueOf(j2));
                    c62112rgA0A.A7f(C18M.A00(105), strA0g);
                    c62112rgA0A.A5N("is_e2ee", Boolean.valueOf(zA19));
                    c62112rgA0A.Beo();
                }
            } else {
                c139046fF.A09 = true;
                AbstractC64482w2 abstractC64482w22 = (AbstractC64482w2) C273418w.A0D(c139046fF.A0A);
                long j3 = c139046fF.A01;
                long j4 = c139046fF.A00;
                ThreadKey threadKey2 = c139046fF.A06;
                if (threadKey2 != null) {
                    strA0g = C18O.A0g(threadKey2);
                    zA192 = threadKey2.A19();
                } else {
                    zA192 = false;
                }
                abstractC64482w22.A06("recording_preview", strA0g, j3, j4, zA192, false);
            }
            BaseRecordingControlsDialogFragment baseRecordingControlsDialogFragment = c139046fF.A07;
            if (baseRecordingControlsDialogFragment != null) {
                boolean z2 = !avatarAudioMessagePose.equals(avatarAudioMessagePose2);
                C57162hE c57162hE = (C57162hE) c139046fF.A0F.getValue();
                C24750yX.A0G(c57162hE, 1);
                C196979Pq.A05(baseRecordingControlsDialogFragment.A1d().A0A, c57162hE, z2);
                baseRecordingControlsDialogFragment.A1e().A01();
            }
            BaseRecordingControlsDialogFragment baseRecordingControlsDialogFragment2 = c139046fF.A07;
            if (baseRecordingControlsDialogFragment2 != null) {
                List listA00 = avatarAudioMessagePose.A00();
                C9sK c9sK = baseRecordingControlsDialogFragment2.A1e().A00;
                if (c9sK == null) {
                    C24750yX.A0O("callback");
                    throw C0RU.createAndThrow();
                }
                C41681s6 c41681s6 = c9sK.A00;
                if (c41681s6.A02 != null) {
                    c41681s6.A0S(new C52122Sr(new Object[]{listA00}, 2), "updateState:RecordingControlsDialog.updateButtonGradientColors");
                }
                baseRecordingControlsDialogFragment2.A1f().A02(baseRecordingControlsDialogFragment2.fbUserSession, listA00);
            }
        }
    };
    public final InterfaceC30098E8k A0E = new InterfaceC30098E8k() { // from class: X.6vg
        @Override // p000X.InterfaceC30098E8k
        public void CwR(InterfaceC22241AiL interfaceC22241AiL) {
            this.A00.A08 = interfaceC22241AiL;
        }
    };

    public void A00(C54003QlR c54003QlR) {
        C52790PtQ c52790PtQ = this.A05;
        if (c52790PtQ != null) {
            c54003QlR.A03 = new C53376QEm(c52790PtQ);
        }
    }
}
