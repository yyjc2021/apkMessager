package p000X;

import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Parcelable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.litho.LithoView;
import com.facebook.messaging.business.montageads.models.MontageAdsVideo;
import com.facebook.messaging.business.montageads.models.SingleMontageAd;
import com.facebook.messaging.montage.viewer.progressindicator.MontageProgressIndicatorView;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.base.Present;
import java.util.BitSet;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.GjN, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35030GjN implements HQX, HSZ, InterfaceC36280HMg, CallerContextable {
    public static final PlayerOrigin A0E = new PlayerOrigin(EnumC131616Hn.A1F, "stories");
    public static final String __redex_internal_original_name = "MontageViewerAdsGrootVideoController";
    public int A00;
    public int A01;
    public Context A02;
    public Handler A03;
    public FbUserSession A04;
    public LithoView A05;
    public MontageAdsVideo A06;
    public SingleMontageAd A07;
    public EGk A08;
    public InterfaceC36391HQq A09;
    public MontageProgressIndicatorView A0A;
    public InterfaceC22232AiA A0B;
    public Optional A0C;
    public Runnable A0D;

    public static C167227rv A00(C35030GjN c35030GjN) {
        if (c35030GjN.A06 == null) {
            return null;
        }
        return ((C131276Fw) C272118f.A01(66885)).A07(A0E, c35030GjN.A06.A05);
    }

    public static void A01(C35030GjN c35030GjN) {
        c35030GjN.A06 = null;
        C1C7.A04(c35030GjN.A04, 163997);
        if (C18N.A1X(C1CO.A08(), 36311831070576683L)) {
            c35030GjN.A05.A12(null);
            C167227rv c167227rvA00 = A00(c35030GjN);
            if (c167227rvA00 != null) {
                c167227rvA00.A09();
            }
        }
    }

    private void A02(EnumC105054wK enumC105054wK) {
        C6J9 c6j9;
        C167227rv c167227rvA00 = A00(this);
        if (c167227rvA00 == null || (c6j9 = c167227rvA00.A0L) == null) {
            return;
        }
        C115545c3 c115545c3 = (C115545c3) C272118f.A01(66680);
        FbUserSession fbUserSession = this.A04;
        VideoPlayerParams videoPlayerParams = c6j9.A03;
        C77173i9 c77173i9 = videoPlayerParams.A0d;
        c115545c3.A0g(fbUserSession, C6I3.A09, A0E, videoPlayerParams, c77173i9, enumC105054wK.value, c6j9.A03(), null, null, c167227rvA00.A02());
    }

    private void A03(EnumC105054wK enumC105054wK) {
        C6J9 c6j9;
        C167227rv c167227rvA00 = A00(this);
        if (c167227rvA00 == null || (c6j9 = c167227rvA00.A0L) == null) {
            return;
        }
        C115545c3 c115545c3 = (C115545c3) C272118f.A01(66680);
        FbUserSession fbUserSession = this.A04;
        VideoPlayerParams videoPlayerParams = c6j9.A03;
        C77173i9 c77173i9 = videoPlayerParams.A0d;
        c115545c3.A0h(fbUserSession, C6I3.A09, A0E, videoPlayerParams, c77173i9, enumC105054wK.value, c6j9.A03(), null, null, c167227rvA00.A02());
    }

    private void A04(boolean z) {
        C6IC c6icA07 = A00(this) == null ? null : A00(this).A07();
        if (A05() == z || c6icA07 == null) {
            return;
        }
        EnumC105054wK enumC105054wK = EnumC105054wK.A2g;
        c6icA07.A0A(new C6IT(enumC105054wK, z));
        this.A0C = Optional.m407of(Boolean.valueOf(z));
        if (z) {
            A02(enumC105054wK);
        } else {
            A03(enumC105054wK);
        }
    }

    private boolean A05() {
        if (!this.A0C.isPresent()) {
            C1C7.A04(this.A04, 163997);
            this.A0C = Optional.m407of(C18P.A0b(C1CO.A08(), 2342154840283549734L));
        }
        return AnonymousClass001.A1U(this.A0C.get());
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A06() {
        SingleMontageAd singleMontageAd;
        int i;
        C33717FuR c33717FuR = (C33717FuR) C1C7.A04(this.A04, 101260);
        MontageAdsVideo montageAdsVideo = this.A06;
        if (montageAdsVideo == null || (singleMontageAd = this.A07) == null) {
            return;
        }
        if (montageAdsVideo.A00 >= 16000) {
            if (c33717FuR.A00.contains(singleMontageAd.A0A)) {
                i = this.A06.A00;
                this.A01 = i;
            } else {
                this.A01 = 16000;
                i = 16000;
            }
        }
        this.A0A.A06(i);
    }

    @Override // p000X.HSZ
    public long BJf() {
        if (A00(this) == null) {
            return 0L;
        }
        return Math.max(0L, this.A01 - r0.A02());
    }

    @Override // p000X.HSZ
    public boolean Bbm() {
        C167227rv c167227rvA00 = A00(this);
        return (c167227rvA00 == null || c167227rvA00.A06() == null || !c167227rvA00.A06().A00()) ? false : true;
    }

    @Override // p000X.HQX
    public void BrI() {
    }

    @Override // p000X.HQX
    public void Brn(C62082rd c62082rd, SingleMontageAd singleMontageAd, int i) throws JSONException {
        String string;
        A01(this);
        this.A07 = singleMontageAd;
        Preconditions.checkNotNull(singleMontageAd);
        this.A00 = i;
        MontageAdsVideo montageAdsVideo = ECH.A0H(singleMontageAd, i).A05;
        this.A06 = montageAdsVideo;
        Preconditions.checkNotNull(montageAdsVideo);
        this.A0A.setPosition(0, 1);
        A06();
        Parcelable.Creator creator = VideoDataSource.CREATOR;
        C45V c45v = new C45V();
        MontageAdsVideo montageAdsVideo2 = this.A06;
        c45v.A03 = montageAdsVideo2.A03;
        c45v.A07 = montageAdsVideo2.A04;
        c45v.A04 = C4DM.A05;
        VideoDataSource videoDataSource = new VideoDataSource(c45v);
        C6J1 c6j1 = new C6J1();
        c6j1.A03(montageAdsVideo2.A05);
        c6j1.A0Z = videoDataSource;
        c6j1.A0N = montageAdsVideo2.A00;
        c6j1.A1m = true;
        String str = singleMontageAd.A08;
        C77173i9 c77173i9A0i = ECG.A0i();
        try {
            JSONObject jSONObjectA15 = AnonymousClass001.A15();
            jSONObjectA15.put("ei", str);
            string = jSONObjectA15.toString();
        } catch (Exception unused) {
            string = null;
        }
        c77173i9A0i.A0i(string);
        c6j1.A0c = c77173i9A0i;
        c6j1.A06 = 2;
        VideoPlayerParams videoPlayerParams = new VideoPlayerParams(c6j1);
        C6J8 c6j8 = new C6J8(this.A04);
        c6j8.A02 = videoPlayerParams;
        MontageAdsVideo montageAdsVideo3 = this.A06;
        c6j8.A00 = montageAdsVideo3.A02 / montageAdsVideo3.A01;
        this.A05.setVisibility(0);
        C6J9 c6j9A01 = c6j8.A01();
        LithoView lithoView = this.A05;
        C41681s6 c41681s6 = lithoView.A0A;
        IHO ihoA05 = C38656ITx.A05(c41681s6);
        PlayerOrigin playerOrigin = A0E;
        C38656ITx c38656ITx = ihoA05.A01;
        c38656ITx.A00 = playerOrigin;
        BitSet bitSet = ihoA05.A02;
        bitSet.set(0);
        c38656ITx.A01 = this.A0B;
        bitSet.set(1);
        c38656ITx.A02 = c6j9A01;
        bitSet.set(2);
        int i2 = ((GQL) C28231Dh.A01(this.A02, 101258)).A03((View) lithoView.getParent(), this.A04, this.A07, this.A00).A05;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A20(AnonymousClass277.TOP, i2);
        c26uA01.A2O(ihoA05);
        lithoView.A10(c26uA01.A00);
        this.A09.By3();
    }

    @Override // p000X.HQX
    public void CG1() {
        this.A0A.A02();
        stop();
    }

    @Override // p000X.HQX
    public void CKL(boolean z) {
        if (!z) {
            pause();
            return;
        }
        AudioManager audioManager = (AudioManager) this.A02.getSystemService("audio");
        Preconditions.checkNotNull(audioManager);
        int streamVolume = audioManager.getStreamVolume(3);
        if (A05() || streamVolume == 0) {
            this.A0C = new Present(AnonymousClass001.A0K());
            A02(EnumC105054wK.A09);
        } else if (!A05() && streamVolume > 0) {
            A03(EnumC105054wK.A09);
        }
        C6IC c6icA07 = A00(this) == null ? null : A00(this).A07();
        C167227rv c167227rvA00 = A00(this);
        if (c6icA07 != null && c167227rvA00 != null) {
            c6icA07.A0A(new C6JU(EnumC105054wK.A2g, !Bbm() ? c167227rvA00.A02() : -1));
        }
        this.A03.post(this.A0D);
    }

    @Override // p000X.InterfaceC36280HMg
    public void Cea(int i, int i2) {
        A04(ECH.A1Z(i));
    }

    @Override // p000X.HSZ
    public void D1b(boolean z) {
        A04(z);
    }

    @Override // p000X.HN6
    public void pause() {
        C6IC c6icA07;
        if (A00(this) != null && (c6icA07 = A00(this).A07()) != null) {
            c6icA07.A0A(new C6IF(EnumC105054wK.A2g));
        }
        this.A03.removeCallbacks(this.A0D);
    }

    @Override // p000X.HSZ
    public void stop() {
        C6IC c6icA07;
        if (A00(this) != null && (c6icA07 = A00(this).A07()) != null) {
            EnumC105054wK enumC105054wK = EnumC105054wK.A2g;
            c6icA07.A0A(new C6JV(enumC105054wK, 0));
            c6icA07.A0A(new C6IF(enumC105054wK));
        }
        this.A03.removeCallbacks(this.A0D);
    }
}
