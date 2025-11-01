package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.attachments.source.MediaResourceSendSource;
import com.facebook.xapp.messaging.audio.waveforms.VoiceVisualizer;
import com.facebook.xapp.messaging.threadview.model.audio.WaveformData;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.ExecutorService;

/* renamed from: X.ABd, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21173ABd implements InterfaceC22247AiR {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C137916d8 A01;

    public C21173ABd(FbUserSession fbUserSession, C137916d8 c137916d8) {
        this.A01 = c137916d8;
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC22247AiR
    public MediaResource Bpg(final ThreadKey threadKey, MediaResource mediaResource) {
        C137916d8 c137916d8 = this.A01;
        if (c137916d8.A03 == null) {
            return mediaResource;
        }
        C5VS c5vsA00 = C5VS.A00();
        c5vsA00.A08(mediaResource);
        FbUserSession fbUserSession = this.A00;
        if (C137916d8.A06(c137916d8) && c137916d8.A0I) {
            c5vsA00.A0Z = new MediaResourceSendSource(C5VY.A0l, C5VZ.A02);
        }
        A1G a1g = C137916d8.A00(fbUserSession, c137916d8).A00.A00;
        C18N.A19();
        C1YE c1ye = a1g.A09;
        c1ye.A05(AbstractC93724aA.A00(1344), "onBeforeMediaAttach");
        c1ye.A00();
        final MediaResource mediaResourceA0p = AbstractC93734aB.A0p(c5vsA00);
        final C137936dA c137936dA = c137916d8.A03;
        C24750yX.A0F(c137936dA);
        ExecutorService executorService = c137936dA.A01.A0a;
        Preconditions.checkNotNull(executorService);
        executorService.execute(new Runnable() { // from class: X.ATa
            public static final String __redex_internal_original_name = "ComposeFragment$20$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                C137936dA c137936dA2 = c137936dA;
                ThreadKey threadKey2 = threadKey;
                MediaResource mediaResource2 = mediaResourceA0p;
                C136646ar c136646ar = c137936dA2.A01;
                C180208df c180208df = c136646ar.A0I;
                if (c180208df == null || !c180208df.A01.equals(threadKey2)) {
                    return;
                }
                ((C40371pX) c136646ar.A10.get()).A00(AbstractC10760Rg.A0Z("Send media", mediaResource2.A02()), C0RG.A06);
                C136646ar.A0G(C5QV.A1D, c136646ar, "audio", ImmutableList.m411of((Object) mediaResource2));
            }
        });
        return mediaResourceA0p;
    }

    @Override // p000X.InterfaceC22247AiR
    public void CKV() {
        C137916d8 c137916d8 = this.A01;
        A5f a5f = c137916d8.A04;
        if (a5f == null || c137916d8.A0G) {
            return;
        }
        a5f.A04(C0RG.A01);
    }

    @Override // p000X.InterfaceC22247AiR
    public void CKe() {
    }

    @Override // p000X.InterfaceC22247AiR
    public void CKh() {
    }

    @Override // p000X.InterfaceC22247AiR
    public void CKi(long j, long j2) {
        C137916d8 c137916d8 = this.A01;
        A5f a5f = c137916d8.A04;
        if (a5f != null) {
            a5f.A03(j, j2, C137916d8.A06(c137916d8));
        }
    }

    @Override // p000X.InterfaceC22247AiR
    public void CKj() {
    }

    @Override // p000X.InterfaceC22247AiR
    public void CKo() {
    }

    @Override // p000X.InterfaceC22247AiR
    public void COP() {
        C137916d8 c137916d8 = this.A01;
        if (!c137916d8.A0G) {
            FbUserSession fbUserSession = this.A00;
            C0M4 c0m4 = c137916d8.A0Q;
            c0m4.get();
            if (C157327Zo.A00(fbUserSession) && C18N.A1X(C1CO.A09(c0m4), 36313055135144452L)) {
                C137916d8.A05(fbUserSession, c137916d8, C0RG.A0C);
            } else {
                c137916d8.A08(false);
            }
        }
        ((C114775aW) c137916d8.A0R.get()).A0C("voice_clip_timeout");
    }

    @Override // p000X.InterfaceC22247AiR
    public void COQ(MediaResource mediaResource) {
        ImmutableList immutableList;
        C137916d8 c137916d8 = this.A01;
        c137916d8.A0A = mediaResource;
        if (C137916d8.A06(c137916d8)) {
            A5f a5f = c137916d8.A04;
            if (a5f != null) {
                long j = mediaResource.A08;
                a5f.A03(j, j, C137916d8.A06(c137916d8));
            }
        } else {
            A5f a5f2 = c137916d8.A04;
            if (a5f2 != null) {
                a5f2.A04(C0RG.A01);
            }
        }
        c137916d8.A0I = true;
        Integer num = C0RG.A00;
        c137916d8.A0D = num;
        c137916d8.A0C = num;
        if (c137916d8.A04 != null) {
            WaveformData waveformData = mediaResource.A0a;
            if (waveformData == null || (immutableList = waveformData.A01) == null || !AbstractC165607oQ.A1b(immutableList)) {
                A5f a5f3 = c137916d8.A04;
                C24750yX.A0F(a5f3);
                a5f3.A05(VoiceVisualizer.A0J);
            } else {
                A5f a5f4 = c137916d8.A04;
                C24750yX.A0F(a5f4);
                a5f4.A05(immutableList);
            }
        }
    }

    @Override // p000X.InterfaceC22247AiR
    public void D6n(double d) {
        A5f a5f;
        C137916d8 c137916d8 = this.A01;
        if (c137916d8.A0G || c137916d8.A0I || (a5f = c137916d8.A04) == null) {
            return;
        }
        float fA00 = (float) AbstractC1520579m.A00(d);
        VoiceVisualizer voiceVisualizer = a5f.A0A;
        if (voiceVisualizer != null) {
            voiceVisualizer.A02(fA00);
        }
    }

    @Override // p000X.InterfaceC22247AiR
    public void D9k(Throwable th) {
        C137936dA c137936dA = this.A01.A03;
        if (c137936dA != null) {
            C136646ar c136646ar = c137936dA.A01;
            ((C133746Pz) c136646ar.A1O.get()).A02(new C152387Av(2132023194));
            C18N.A0I(c136646ar.A18).softReport(C136646ar.__redex_internal_original_name, "Failed to send media clip.", th);
            c136646ar.A0B.AOi();
        }
    }

    @Override // p000X.InterfaceC22247AiR
    public void DIs(long j) {
        this.A01.A01 = j;
    }
}
