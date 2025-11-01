package p000X;

import android.text.TextUtils;
import com.facebook.messaging.audio.playback.view.AudioPlayerWaveformBubbleView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.sdk.mca.MailboxSDK$MediaSendOptions;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.xapp.messaging.audio.waveforms.VoiceVisualizer;
import com.facebook.xapp.messaging.threadview.model.audio.WaveformData;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.constants.MapboxConstants;

/* renamed from: X.ABe, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21174ABe implements InterfaceC22247AiR {
    public final /* synthetic */ C273418w A00;
    public final /* synthetic */ C273418w A01;
    public final /* synthetic */ C21077A1o A02;

    public C21174ABe(C273418w c273418w, C273418w c273418w2, C21077A1o c21077A1o) {
        this.A02 = c21077A1o;
        this.A00 = c273418w;
        this.A01 = c273418w2;
    }

    @Override // p000X.InterfaceC22247AiR
    public MediaResource Bpg(ThreadKey threadKey, MediaResource mediaResource) {
        String strJoin;
        ImmutableList immutableList;
        String path = mediaResource.A0G.getPath();
        if (path != null) {
            WaveformData waveformData = mediaResource.A0a;
            if (waveformData == null || (immutableList = waveformData.A01) == null) {
                strJoin = null;
            } else {
                strJoin = TextUtils.join(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, immutableList);
                C24750yX.A0C(strJoin);
            }
            C273418w c273418w = this.A00;
            InterfaceC89594Fw interfaceC89594Fw = C21077A1o.A0F;
            C877146l c877146l = (C877146l) C273418w.A0D(c273418w);
            String strA01 = ((C112785Qg) C273418w.A0D(this.A01)).A01(threadKey);
            Long lValueOf = Long.valueOf(mediaResource.A08);
            Integer numValueOf = waveformData != null ? Integer.valueOf(waveformData.A00) : null;
            C21077A1o c21077A1o = this.A02;
            MailboxSDK$MediaSendOptions mailboxSDK$MediaSendOptions = new MailboxSDK$MediaSendOptions();
            Boolean boolA0g = C18N.A0g();
            mailboxSDK$MediaSendOptions.shouldTranscode = boolA0g;
            mailboxSDK$MediaSendOptions.sendByServer = true;
            mailboxSDK$MediaSendOptions.shouldDedupe = boolA0g;
            mailboxSDK$MediaSendOptions.useFilePathUpload = boolA0g;
            mailboxSDK$MediaSendOptions.ephemeralMediaViewMode = null;
            c877146l.A0P(null, mailboxSDK$MediaSendOptions, null, lValueOf, numValueOf, null, strA01, null, path, AbstractC93724aA.A00(MapboxConstants.ANIMATION_DURATION), strJoin, null).A00(new C187208rO(c21077A1o, 28));
        }
        return mediaResource;
    }

    @Override // p000X.InterfaceC22247AiR
    public void CKV() {
        C21077A1o c21077A1o = this.A02;
        InterfaceC89594Fw interfaceC89594Fw = C21077A1o.A0F;
        C209579xs c209579xs = c21077A1o.A0A;
        if (c209579xs == null) {
            C24750yX.A0O("stateController");
            throw C0RU.createAndThrow();
        }
        c209579xs.A02(EnumC139026fD.A02);
    }

    @Override // p000X.InterfaceC22247AiR
    public void CKe() {
    }

    @Override // p000X.InterfaceC22247AiR
    public void CKh() {
    }

    @Override // p000X.InterfaceC22247AiR
    public void CKi(long j, long j2) {
        C21077A1o c21077A1o = this.A02;
        InterfaceC89594Fw interfaceC89594Fw = C21077A1o.A0F;
        ((A2I) c21077A1o.A0B.getValue()).A01(j, j2);
    }

    @Override // p000X.InterfaceC22247AiR
    public void CKj() {
    }

    @Override // p000X.InterfaceC22247AiR
    public void CKo() {
    }

    @Override // p000X.InterfaceC22247AiR
    public void COP() {
        C21077A1o c21077A1o = this.A02;
        InterfaceC89594Fw interfaceC89594Fw = C21077A1o.A0F;
        A62 a62 = c21077A1o.A04;
        if (a62 == null) {
            C24750yX.A0O("audioRecordingAPI");
            throw C0RU.createAndThrow();
        }
        a62.A06 = C0RG.A0C;
        A62.A01(a62);
    }

    @Override // p000X.InterfaceC22247AiR
    public void COQ(MediaResource mediaResource) {
        C21077A1o c21077A1o = this.A02;
        InterfaceC89594Fw interfaceC89594Fw = C21077A1o.A0F;
        ((A2I) c21077A1o.A0B.getValue()).A03(mediaResource, null);
        if (mediaResource.A08 >= c21077A1o.A00 - 500) {
            C209579xs c209579xs = c21077A1o.A0A;
            if (c209579xs == null) {
                C24750yX.A0O("stateController");
                throw C0RU.createAndThrow();
            }
            c209579xs.A00();
        }
        c21077A1o.A07 = mediaResource;
    }

    @Override // p000X.InterfaceC22247AiR
    public void D6n(double d) {
        C21077A1o c21077A1o = this.A02;
        InterfaceC89594Fw interfaceC89594Fw = C21077A1o.A0F;
        AudioPlayerWaveformBubbleView audioPlayerWaveformBubbleView = ((A2I) c21077A1o.A0B.getValue()).A02;
        if (audioPlayerWaveformBubbleView != null) {
            VoiceVisualizer voiceVisualizer = audioPlayerWaveformBubbleView.A0F;
            voiceVisualizer.A0D.clear();
            voiceVisualizer.A02((float) AbstractC1520579m.A00(d));
        }
    }

    @Override // p000X.InterfaceC22247AiR
    public void D9k(Throwable th) {
    }

    @Override // p000X.InterfaceC22247AiR
    public void DIs(long j) {
        C21077A1o c21077A1o = this.A02;
        InterfaceC89594Fw interfaceC89594Fw = C21077A1o.A0F;
        A2I a2i = (A2I) c21077A1o.A0B.getValue();
        Long lValueOf = Long.valueOf(j);
        AudioPlayerWaveformBubbleView audioPlayerWaveformBubbleView = a2i.A02;
        if (audioPlayerWaveformBubbleView != null) {
            audioPlayerWaveformBubbleView.A0F(AbstractC93754aD.A0A(lValueOf));
        }
    }
}
