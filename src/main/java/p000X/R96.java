package p000X;

import android.content.Context;
import android.media.AudioManager;
import android.media.PlaybackParams;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import com.facebook.inject.FbInjector;
import com.facebook.video.exoserviceclient.FbVpsController;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import java.io.FileDescriptor;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes10.dex */
public final class R96 implements InterfaceC56030Ruc, InterfaceC56007RuB {
    public QP2 A00;
    public C131986Jb A01;
    public final C50905Ogl A02;
    public final AtomicBoolean A03;
    public final Context A04;
    public final Handler A05;
    public final FbVpsController A06;
    public final AtomicBoolean A07;

    public R96() {
        Context contextA00 = FbInjector.A00();
        this.A04 = contextA00;
        this.A05 = AnonymousClass001.A09();
        this.A03 = AbstractC36435HSq.A1K(false);
        this.A07 = AbstractC36435HSq.A1K(false);
        FbVpsController fbVpsController = (FbVpsController) C272118f.A01(49291);
        this.A06 = fbVpsController;
        C24750yX.A0C(contextA00);
        InterfaceC56087Rvc interfaceC56087Rvc = InterfaceC56087Rvc.A01;
        C6JN c6jnA09 = fbVpsController.A09();
        HeroPlayerSetting heroPlayerSettingA01 = FbVpsController.A01(fbVpsController);
        C24750yX.A0G(heroPlayerSettingA01, 0);
        Looper looperA0L = AbstractC50863Ofy.A0L(AbstractC93744aC.A08("HeroPlayerInternalThread", -2));
        C24750yX.A0C(looperA0L);
        R9E r9e = new R9E();
        R94 r94 = new R94();
        R95 r95 = new R95();
        AnonymousClass890 anonymousClass890 = new AnonymousClass890();
        Handler handlerA09 = AnonymousClass001.A09();
        R93 r93 = new R93();
        Object systemService = contextA00.getSystemService("audio");
        C24750yX.A0K(systemService, AbstractC93724aA.A00(45));
        C82513sD c82513sD = new C82513sD((AudioManager) systemService);
        InterfaceC56095Rvk interfaceC56095Rvk = InterfaceC56095Rvk.A01;
        this.A02 = new C50905Ogl(contextA00, handlerA09, looperA0L, c82513sD, InterfaceC56079RvU.A01, C189118vc.A00, anonymousClass890, r93, r94, r95, this, interfaceC56087Rvc, null, new R9C(), r9e, c6jnA09, heroPlayerSettingA01, interfaceC56095Rvk, null);
    }

    @Override // p000X.InterfaceC56007RuB
    public PlaybackParams B63() {
        PlaybackParams playbackParams = new PlaybackParams();
        try {
            playbackParams.setSpeed(this.A02.A0B.A0T);
            return playbackParams;
        } catch (Exception e) {
            C18960nH.A0H("MsgrGrootPlayerImpl", "Error getting playback params", e);
            return playbackParams;
        }
    }

    @Override // p000X.InterfaceC56030Ruc
    public /* synthetic */ void BqD(C6J6 c6j6, int i) {
    }

    @Override // p000X.InterfaceC56030Ruc
    public /* synthetic */ void Bz2(List list) {
    }

    @Override // p000X.InterfaceC56030Ruc
    public /* synthetic */ void Bzd(String str, boolean z) {
    }

    @Override // p000X.InterfaceC56030Ruc
    public /* synthetic */ void C1t(C6PD c6pd, List list, boolean z) {
    }

    @Override // p000X.InterfaceC56030Ruc
    public /* synthetic */ void C29() {
    }

    @Override // p000X.InterfaceC56030Ruc
    public /* synthetic */ void C3a(C53860QhX c53860QhX, String str) {
    }

    @Override // p000X.InterfaceC56030Ruc
    public /* synthetic */ void C6w(String str) {
    }

    @Override // p000X.InterfaceC56030Ruc
    public /* synthetic */ void C93(String str, byte[] bArr, long j) {
    }

    @Override // p000X.InterfaceC56030Ruc
    public /* synthetic */ void C9G() {
    }

    @Override // p000X.InterfaceC56030Ruc
    public /* synthetic */ void CBn(boolean z) {
    }

    @Override // p000X.InterfaceC56030Ruc
    public /* synthetic */ void CBo(String str, byte[] bArr, long j, long j2) {
    }

    @Override // p000X.InterfaceC56030Ruc
    public /* synthetic */ void CFU(Object obj) {
    }

    @Override // p000X.InterfaceC56030Ruc
    public void CKZ(QXJ qxj, C53860QhX c53860QhX, C6JQ c6jq, C6JP c6jp) {
        this.A05.post(new RunnableC54758RMc(this));
    }

    @Override // p000X.InterfaceC56030Ruc
    public /* synthetic */ void CKg(EnumC116725e8 enumC116725e8) {
    }

    @Override // p000X.InterfaceC56030Ruc
    public /* synthetic */ void CM4(String str) {
    }

    @Override // p000X.InterfaceC56030Ruc
    public /* synthetic */ void CSl() {
    }

    @Override // p000X.InterfaceC56030Ruc
    public /* synthetic */ void CVr() {
    }

    @Override // p000X.InterfaceC56030Ruc
    public /* synthetic */ void CWz() {
    }

    @Override // p000X.InterfaceC56030Ruc
    public /* synthetic */ void CXM(boolean z) {
    }

    @Override // p000X.InterfaceC56030Ruc
    public /* synthetic */ void CYX(String str) {
    }

    @Override // p000X.InterfaceC56030Ruc
    public /* synthetic */ void CYe() {
    }

    @Override // p000X.InterfaceC56030Ruc
    public /* synthetic */ void CYt() {
    }

    @Override // p000X.InterfaceC56030Ruc
    public /* synthetic */ void CaF(List list) {
    }

    @Override // p000X.InterfaceC56030Ruc
    public /* synthetic */ void Cb3(List list) {
    }

    @Override // p000X.InterfaceC56030Ruc
    public /* synthetic */ void CdL() {
    }

    @Override // p000X.InterfaceC56030Ruc
    public void CdU() {
        this.A05.post(new RunnableC54759RMd(this));
    }

    @Override // p000X.InterfaceC56030Ruc
    public /* synthetic */ void Cdg(long j, boolean z) {
    }

    @Override // p000X.InterfaceC56030Ruc
    public /* synthetic */ void Cdi() {
    }

    @Override // p000X.InterfaceC56030Ruc
    public /* synthetic */ void Cdl() {
    }

    @Override // p000X.InterfaceC56030Ruc
    public /* synthetic */ void Cdq(int i, int i2, float f) {
    }

    @Override // p000X.InterfaceC56030Ruc
    public /* synthetic */ void Cdx(C6JP c6jp, String str, String str2, boolean z) {
    }

    @Override // p000X.InterfaceC56030Ruc
    public /* synthetic */ void Cei(C53860QhX c53860QhX) {
    }

    @Override // p000X.InterfaceC56007RuB
    public void CiR() {
        this.A05.post(new RunnableC54761RMf(this));
    }

    @Override // p000X.InterfaceC56007RuB
    public void CyF(FileDescriptor fileDescriptor) {
    }

    @Override // p000X.InterfaceC56007RuB
    public void D0h(QP2 qp2) {
        this.A00 = qp2;
    }

    @Override // p000X.InterfaceC56007RuB
    public void D2w(PlaybackParams playbackParams) {
        this.A05.post(new RunnableC54853RQe(playbackParams, this));
    }

    @Override // p000X.InterfaceC56007RuB
    public void D5y(Uri uri) {
        this.A01 = C131986Jb.A00(uri, null, null, "voice_message", "messaging_audio", "audio_clip", OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, null, null, C05A.A0E(), -1, -1, -1, -1L, -1L, false, false, false, false, false, false, false, false, false, false);
    }

    @Override // p000X.InterfaceC56007RuB
    public int getCurrentPosition() {
        int iA0E = 0;
        try {
            if (!this.A03.get()) {
                return 0;
            }
            iA0E = (int) this.A02.A0B.A0E();
            return iA0E;
        } catch (Exception e) {
            C18960nH.A0H("MsgrGrootPlayerImpl", "Error getting current position", e);
            return iA0E;
        }
    }

    @Override // p000X.InterfaceC56007RuB
    public int getDuration() {
        int iA0G = 0;
        try {
            if (!this.A03.get()) {
                return 0;
            }
            iA0G = (int) this.A02.A0B.A0G();
            return iA0G;
        } catch (Exception e) {
            C18960nH.A0H("MsgrGrootPlayerImpl", "Error getting duration", e);
            return iA0G;
        }
    }

    @Override // p000X.InterfaceC56007RuB
    public boolean isPlaying() {
        return this.A07.get();
    }

    @Override // p000X.InterfaceC56007RuB
    public void pause() {
        this.A07.set(false);
        this.A05.post(new RunnableC54760RMe(this));
    }

    @Override // p000X.InterfaceC56007RuB
    public void release() {
        this.A07.set(false);
        this.A05.post(new RunnableC54762RMg(this));
    }

    @Override // p000X.InterfaceC56007RuB
    public void seekTo(int i) {
        this.A05.post(new RunnableC54852RQd(this, i));
    }

    @Override // p000X.InterfaceC56007RuB
    public void start() {
        this.A07.set(true);
        this.A05.post(new RunnableC54763RMh(this));
    }
}
