package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.media.PlaybackParams;
import android.net.Uri;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.xapp.messaging.audio.playback.event.OnAudioMessagePlaybackCompleted;
import com.facebook.xapp.messaging.audio.waveforms.VoiceVisualizer;
import com.facebook.xapp.messaging.threadview.renderer.audio.waveforms.AudioMessageWaveformsBubbleView;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* renamed from: X.8tG, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8tG extends HTS {
    public static final C28051Cd A0X = C18O.A0K(AbstractC28041Cc.A04, "voice_playback_speed/");
    public float A00;
    public ThreadKey A01;
    public C6BA A02;
    public MigColorScheme A03;
    public InterfaceC22258Aie A04;
    public GBm A05;
    public C137926d9 A06;
    public InterfaceC875945w A07;
    public C207499t2 A08;
    public InterfaceC22136AgM A09;
    public InterfaceC21908AcS A0A;
    public C148256vi A0B;
    public C8tL A0C;
    public C206619r1 A0D;
    public Integer A0E;
    public boolean A0F;
    public Integer A0G;
    public final GestureDetector A0H;
    public final View.OnClickListener A0I;
    public final FbUserSession A0J;
    public final C273418w A0K;
    public final C273418w A0L;
    public final C273418w A0M;
    public final C273418w A0N;
    public final C273418w A0O;
    public final AudioMessageWaveformsBubbleView A0P;
    public final Runnable A0Q;
    public final Runnable A0R;
    public final Runnable A0S;
    public final Runnable A0T;
    public final C0K4 A0U;
    public final C188608ul A0V;
    public final InterfaceC22246AiQ A0W;

    public C8tG(final Context context) {
        super(context);
        this.A0O = C273318u.A01(context, 65552);
        this.A0N = AbstractC165607oQ.A0K();
        this.A0L = C273318u.A00(69332);
        this.A0V = (C188608ul) AbstractC272018e.A05(69254);
        this.A0U = AnonymousClass016.A01(new C187728sQ(context, 5));
        this.A0M = C18N.A0L();
        this.A0R = new Runnable() { // from class: X.8tU
            public static final String __redex_internal_original_name = "AudioMessageWaveformsPlayerView$updateLoadingStateRunnable$1";

            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                this.A00.A09(C0RG.A00);
            }
        };
        this.A0Q = new Runnable() { // from class: X.8tV
            public static final String __redex_internal_original_name = "AudioMessageWaveformsPlayerView$updateInactiveStateRunnable$1";

            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                this.A00.A09(C0RG.A0N);
            }
        };
        this.A0T = new Runnable() { // from class: X.8tW
            public static final String __redex_internal_original_name = "AudioMessageWaveformsPlayerView$updatePlayingStateRunnable$1";

            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                this.A00.A09(C0RG.A01);
            }
        };
        this.A0S = new Runnable() { // from class: X.8tX
            public static final String __redex_internal_original_name = "AudioMessageWaveformsPlayerView$updatePausedStateRunnable$1";

            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                this.A00.A09(C0RG.A0C);
            }
        };
        this.A0W = new InterfaceC22246AiQ() { // from class: X.8tT
            private final void A00() throws Resources.NotFoundException {
                C8tG c8tG = this;
                C8tG.A05(c8tG, C0RG.A01, c8tG.A0T);
                if (c8tG.A0F) {
                    ((C93814aK) c8tG.A0U.getValue()).A02();
                }
                InterfaceC21908AcS interfaceC21908AcS = c8tG.A0A;
                if (interfaceC21908AcS != null) {
                    long seconds = TimeUnit.MILLISECONDS.toSeconds(AbstractC187088rA.A02(interfaceC21908AcS));
                    Uri uri = ((C6BT) ((C131016Ek) interfaceC21908AcS).A00).A01;
                    float f = c8tG.A00;
                    long j = (long) ((seconds * f) / 100.0f);
                    if (f <= 0.0f || f >= 100.0f) {
                        InterfaceC22258Aie interfaceC22258Aie = c8tG.A04;
                        if (interfaceC22258Aie != null) {
                            interfaceC22258Aie.BgY(uri, AbstractC77253iK.A00(c8tG.A01), 0L, seconds);
                        }
                    } else {
                        InterfaceC22258Aie interfaceC22258Aie2 = c8tG.A04;
                        if (interfaceC22258Aie2 != null) {
                            interfaceC22258Aie2.BgU(uri, AbstractC77253iK.A00(c8tG.A01), j, seconds);
                        }
                        C8tG.A03(c8tG, c8tG.A00);
                    }
                    C206619r1 c206619r1 = c8tG.A0D;
                    if (c206619r1 != null) {
                        C21076A1m c21076A1m = c206619r1.A00;
                        if (false == c21076A1m.A01) {
                            c21076A1m.A01 = true;
                            C21076A1m.A00(c21076A1m, false);
                        }
                    }
                    C8tG.A02(c8tG);
                }
            }

            @Override // p000X.InterfaceC22246AiQ
            public void C8e() throws Resources.NotFoundException {
                InterfaceC21908AcS interfaceC21908AcS;
                C8tG c8tG = this;
                C8tG.A05(c8tG, C0RG.A0N, c8tG.A0Q);
                C137926d9 c137926d9 = c8tG.A06;
                if (c137926d9 == null || c137926d9.A01(c8tG.A0J) || (interfaceC21908AcS = c8tG.A0A) == null) {
                    return;
                }
                C8tG.A04(c8tG, 100.0f, AbstractC187088rA.A02(interfaceC21908AcS));
            }

            @Override // p000X.InterfaceC22246AiQ
            public void CD1() throws Resources.NotFoundException {
                C8tG c8tG = this;
                C8tG.A05(c8tG, C0RG.A00, c8tG.A0R);
            }

            @Override // p000X.InterfaceC22246AiQ
            public void CJT(long j) throws Resources.NotFoundException {
                C8tG c8tG = this;
                C8tG.A05(c8tG, C0RG.A0C, c8tG.A0S);
                if (c8tG.A0F) {
                    ((C93814aK) c8tG.A0U.getValue()).A04();
                }
                C8tG.A01(c8tG);
            }

            @Override // p000X.InterfaceC22246AiQ
            public void CKW() {
                C8tG c8tG = this;
                C28051Cd c28051Cd = C8tG.A0X;
                C206619r1 c206619r1 = c8tG.A0D;
                if (c206619r1 != null) {
                    C21076A1m c21076A1m = c206619r1.A00;
                    if (true == c21076A1m.A01) {
                        c21076A1m.A01 = false;
                        C21076A1m.A00(c21076A1m, true);
                    }
                }
            }

            @Override // p000X.InterfaceC22246AiQ
            public void CKX() {
                C8tG c8tG = this;
                C28051Cd c28051Cd = C8tG.A0X;
                InterfaceC21908AcS interfaceC21908AcS = c8tG.A0A;
                if (interfaceC21908AcS != null) {
                    long seconds = TimeUnit.MILLISECONDS.toSeconds(AbstractC187088rA.A02(interfaceC21908AcS));
                    Uri uri = ((C6BT) ((C131016Ek) interfaceC21908AcS).A00).A01;
                    long j = (long) ((seconds * c8tG.A00) / 100.0f);
                    InterfaceC22258Aie interfaceC22258Aie = c8tG.A04;
                    if (interfaceC22258Aie != null) {
                        interfaceC22258Aie.BgS(uri, AbstractC77253iK.A00(c8tG.A01), j, seconds);
                    }
                }
            }

            @Override // p000X.InterfaceC22246AiQ
            public void CKk() {
            }

            @Override // p000X.InterfaceC22246AiQ
            public void CQi() throws Resources.NotFoundException {
                AbstractC93754aD.A14(context);
                A00();
            }

            @Override // p000X.InterfaceC22246AiQ
            public void CWC() throws Resources.NotFoundException {
                AbstractC93754aD.A14(context);
                A00();
            }

            @Override // p000X.InterfaceC22246AiQ
            public void CX6() throws Resources.NotFoundException {
                InterfaceC21908AcS interfaceC21908AcS;
                C8tG c8tG = this;
                C8tG.A05(c8tG, C0RG.A0N, c8tG.A0Q);
                C8tG.A01(c8tG);
                C137926d9 c137926d9 = c8tG.A06;
                if (c137926d9 == null || c137926d9.A01(c8tG.A0J) || (interfaceC21908AcS = c8tG.A0A) == null) {
                    return;
                }
                C8tG.A04(c8tG, 100.0f, AbstractC187088rA.A02(interfaceC21908AcS));
            }

            @Override // p000X.InterfaceC22246AiQ
            public void CcM(long j, float f) {
                C8tG.A04(this, f, j);
            }

            @Override // p000X.InterfaceC22246AiQ
            public void CcP(double d) {
            }
        };
        FbUserSession fbUserSession = C19p.A07;
        this.A0J = C273418w.A04(this.A0O);
        this.A0I = A8B.A00(this, 77);
        this.A0K = C273518x.A00(68502);
        this.A0F = true;
        this.A0E = C8tI.A00(C273418w.A0B(this.A0M).Ap8(A0X, C8tH.A00(C0RG.A00)));
        setContentView(C01932._name_removed__res_0x7f1e0088);
        AudioMessageWaveformsBubbleView audioMessageWaveformsBubbleView = (AudioMessageWaveformsBubbleView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0181);
        this.A0P = audioMessageWaveformsBubbleView;
        final FbUserSession fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(context, 65552));
        C273418w.A0G(this.A0L);
        this.A0C = new C8tL(fbUserSessionA06, new AIE(), audioMessageWaveformsBubbleView.A0I);
        this.A0H = new GestureDetector(getContext(), new AbstractC1932299r() { // from class: X.8tY
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onDoubleTap(MotionEvent motionEvent) {
                C8tG c8tG = this;
                C28051Cd c28051Cd = C8tG.A0X;
                InterfaceC21908AcS interfaceC21908AcS = c8tG.A0A;
                InterfaceC22136AgM interfaceC22136AgM = c8tG.A09;
                if (interfaceC21908AcS == null || interfaceC22136AgM == null || !interfaceC22136AgM.BVO(interfaceC21908AcS)) {
                    return false;
                }
                interfaceC22136AgM.C1R(interfaceC21908AcS);
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onDown(MotionEvent motionEvent) {
                FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(context);
                C8tG c8tG = this;
                C8tL c8tL = c8tG.A0C;
                C54003QlR c54003QlR = C8tG.A00(fbUserSessionA0M, c8tG).A03;
                if (c54003QlR == null) {
                    c54003QlR = null;
                }
                return c8tL.A03(c54003QlR);
            }

            @Override // p000X.AbstractC1932299r, android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                C24750yX.A0G(motionEvent2, 1);
                FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(context);
                C8tG c8tG = this;
                C8tL c8tL = c8tG.A0C;
                C54003QlR c54003QlR = C8tG.A00(fbUserSessionA0M, c8tG).A03;
                if (c54003QlR == null) {
                    c54003QlR = null;
                }
                return c8tL.A02(motionEvent2, c8tG.getParent(), c54003QlR, c8tG.A01);
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                C24750yX.A0G(motionEvent, 0);
                C8tG c8tG = this;
                C8tL c8tL = c8tG.A0C;
                FbUserSession fbUserSession2 = fbUserSessionA06;
                C54003QlR c54003QlR = C8tG.A00(fbUserSession2, c8tG).A03;
                if (c54003QlR == null) {
                    c54003QlR = null;
                }
                ThreadKey threadKey = c8tG.A01;
                if (c54003QlR != null && !c54003QlR.A0E() && c54003QlR.A0D() && !c8tL.A00) {
                    RectF rectFA00 = AbstractC204269ml.A00(c8tL.A02);
                    if (rectFA00.contains(motionEvent.getRawX(), motionEvent.getRawY())) {
                        C8tL.A00(c54003QlR, threadKey, c8tL, (motionEvent.getRawX() - rectFA00.left) / rectFA00.width(), false);
                    }
                } else if (!c8tL.A00 && (c54003QlR == null || !c54003QlR.A0D() || c54003QlR.A0E())) {
                    c8tG.A08(fbUserSession2);
                    return false;
                }
                return false;
            }
        });
    }

    public static final C148256vi A00(FbUserSession fbUserSession, C8tG c8tG) {
        C148256vi c148256vi = c8tG.A0B;
        if (c148256vi == null) {
            AbstractC272018e.A05(69017);
            c148256vi = new C148256vi(fbUserSession, c8tG.getContext());
        }
        if (c148256vi.A05 == null) {
            c148256vi.A06(fbUserSession, c8tG.A0W);
        }
        InterfaceC21908AcS interfaceC21908AcS = c8tG.A0A;
        C6BT c6bt = interfaceC21908AcS != null ? (C6BT) ((C131016Ek) interfaceC21908AcS).A00 : null;
        C6BA c6ba = c8tG.A02;
        if (interfaceC21908AcS != null && c6ba != null) {
            C273418w.A0G(c8tG.A0K);
            c148256vi.A04(fbUserSession, c6ba, c6bt, !C40701qF.A00(c8tG.getContext(), fbUserSession));
        }
        c8tG.A0B = c148256vi;
        A02(c8tG);
        return c148256vi;
    }

    public static final void A01(C8tG c8tG) throws Resources.NotFoundException {
        InterfaceC21908AcS interfaceC21908AcS;
        GBm gBm;
        if (c8tG.A0F) {
            ((C93814aK) c8tG.A0U.getValue()).A04();
        }
        InterfaceC21908AcS interfaceC21908AcS2 = c8tG.A0A;
        if (interfaceC21908AcS2 != null) {
            float f = c8tG.A00;
            if (f <= 0.0f || f >= 100.0f) {
                A05(c8tG, C0RG.A0N, c8tG.A0Q);
            } else {
                long seconds = TimeUnit.MILLISECONDS.toSeconds(AbstractC187088rA.A02(interfaceC21908AcS2));
                Uri uri = ((C6BT) ((C131016Ek) interfaceC21908AcS2).A00).A01;
                long j = (long) ((seconds * c8tG.A00) / 100.0f);
                InterfaceC22258Aie interfaceC22258Aie = c8tG.A04;
                if (interfaceC22258Aie != null) {
                    interfaceC22258Aie.BgT(uri, AbstractC77253iK.A00(c8tG.A01), j, seconds);
                }
                C206619r1 c206619r1 = c8tG.A0D;
                if (c206619r1 != null) {
                    C21076A1m c21076A1m = c206619r1.A00;
                    if (true == c21076A1m.A01) {
                        c21076A1m.A01 = false;
                        C21076A1m.A00(c21076A1m, true);
                    }
                }
            }
            C137926d9 c137926d9 = c8tG.A06;
            if (c137926d9 != null) {
                FbUserSession fbUserSession = c8tG.A0J;
                if (c137926d9.A01(fbUserSession) && (interfaceC21908AcS = c8tG.A0A) != null && (gBm = c8tG.A05) != null) {
                    gBm.A00(fbUserSession, AbstractC165607oQ.A0w(interfaceC21908AcS).A08, c8tG.A00);
                }
            }
            C137926d9 c137926d92 = c8tG.A06;
            if (c137926d92 != null && c137926d92.A01(c8tG.A0J) && c8tG.A00 == 100.0f) {
                A04(c8tG, 0.0f, AbstractC187088rA.A02(interfaceC21908AcS2));
                A03(c8tG, 0.0f);
            }
        }
    }

    public static final void A02(C8tG c8tG) {
        InterfaceC56007RuB interfaceC56007RuB;
        if (c8tG.A06 != null) {
            Integer numA00 = C8tI.A00(C273418w.A0B(c8tG.A0M).Ap8(A0X, C8tH.A00(C0RG.A00)));
            c8tG.A0E = numA00;
            C148256vi c148256vi = c8tG.A0B;
            if (c148256vi != null) {
                float fA00 = C8tH.A00(numA00);
                C54003QlR c54003QlR = c148256vi.A03;
                if (c54003QlR != null && !c54003QlR.A0E() && (interfaceC56007RuB = c54003QlR.A02) != null && c54003QlR.A0D()) {
                    try {
                        PlaybackParams speed = new PlaybackParams().setSpeed(fA00);
                        C24750yX.A0C(speed);
                        interfaceC56007RuB.D2w(speed);
                        c54003QlR.A00 = fA00;
                    } catch (IllegalArgumentException e) {
                        C18960nH.A0H("AudioMessageManager", AbstractC10760Rg.A0U("Failed to set playback params with speed ", fA00), e);
                    }
                }
                AudioMessageWaveformsBubbleView audioMessageWaveformsBubbleView = c8tG.A0P;
                Integer num = c8tG.A0E;
                C24750yX.A0G(num, 0);
                audioMessageWaveformsBubbleView.A0C.setText(C8tI.A01(AbstractC165607oQ.A08(audioMessageWaveformsBubbleView), num));
            }
        }
    }

    public static final void A03(C8tG c8tG, float f) {
        C148256vi c148256vi;
        C54003QlR c54003QlR;
        C137926d9 c137926d9 = c8tG.A06;
        if (c137926d9 == null || !c137926d9.A01(c8tG.A0J) || (c148256vi = c8tG.A0B) == null || (c54003QlR = c148256vi.A03) == null) {
            return;
        }
        int iA03 = (int) (c54003QlR.A03() * (f / 100.0f));
        if (c54003QlR.A0D()) {
            InterfaceC56007RuB interfaceC56007RuB = c54003QlR.A02;
            C24750yX.A0F(interfaceC56007RuB);
            interfaceC56007RuB.seekTo(iA03);
        }
        C54003QlR.A02(c54003QlR, C0RG.A0Y);
        C54003QlR.A02(c54003QlR, C0RG.A03);
    }

    @NeverInline
    public static final void A04(C8tG c8tG, float f, long j) {
        if (AbstractC165637oT.A1V()) {
            c8tG.A06(j, f);
        } else {
            C273418w.A0E(c8tG.A0N).execute(new AUZ(c8tG, f, j));
        }
    }

    public static final void A05(C8tG c8tG, Integer num, Runnable runnable) throws Resources.NotFoundException {
        if (AbstractC165637oT.A1V()) {
            c8tG.A09(num);
        } else {
            C273418w.A0E(c8tG.A0N).execute(runnable);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A06(long j, float f) {
        int iCeil;
        float f2;
        C6BT c6bt;
        AudioMessageWaveformsBubbleView audioMessageWaveformsBubbleView = this.A0P;
        InterfaceC21908AcS interfaceC21908AcS = this.A0A;
        long j2 = (interfaceC21908AcS == null || (c6bt = (C6BT) ((C131016Ek) interfaceC21908AcS).A00) == null) ? 0L : c6bt.A00;
        C24750yX.A0G(this.A0J, 3);
        if (f > 0.0f && f < 100.0f) {
            long j3 = j2 - j;
            C273418w.A0G(audioMessageWaveformsBubbleView.A0E);
            if (C18N.A1X(C1CO.A03(), 72343488536193001L)) {
                f2 = j3;
            }
            iCeil = Math.round(f2 / 1000.0f);
            audioMessageWaveformsBubbleView.A0D.setText(StringFormatUtil.formatStrLocaleSafe("%d:%02d", Integer.valueOf(iCeil / 60), Integer.valueOf(iCeil % 60)));
            audioMessageWaveformsBubbleView.setProgress(f / 100.0f);
            if (f >= 100.0f) {
            }
            this.A00 = f;
        }
        C273418w.A0G(audioMessageWaveformsBubbleView.A0E);
        if (C18N.A1X(C1CO.A03(), 72343488536127464L)) {
            iCeil = (int) Math.ceil(j / 1000.0f);
            audioMessageWaveformsBubbleView.A0D.setText(StringFormatUtil.formatStrLocaleSafe("%d:%02d", Integer.valueOf(iCeil / 60), Integer.valueOf(iCeil % 60)));
            audioMessageWaveformsBubbleView.setProgress(f / 100.0f);
            if (f >= 100.0f) {
                float f3 = this.A00;
                if (f3 > 0.0f && f3 < 100.0f && this.A0G == C0RG.A01) {
                    audioMessageWaveformsBubbleView.A0A = true;
                    AudioMessageWaveformsBubbleView.A00(audioMessageWaveformsBubbleView);
                    InterfaceC21908AcS interfaceC21908AcS2 = this.A0A;
                    if (interfaceC21908AcS2 != null) {
                        InterfaceC875945w interfaceC875945w = this.A07;
                        if (interfaceC875945w != null) {
                            interfaceC875945w.Cjl(new OnAudioMessagePlaybackCompleted((C6BT) ((C131016Ek) interfaceC21908AcS2).A00));
                        }
                        InterfaceC22258Aie interfaceC22258Aie = this.A04;
                        if (interfaceC22258Aie != null) {
                            C6BT c6bt2 = (C6BT) ((C131016Ek) interfaceC21908AcS2).A00;
                            interfaceC22258Aie.BgR(c6bt2.A01, AbstractC77253iK.A00(this.A01), TimeUnit.MILLISECONDS.toSeconds(c6bt2.A00));
                        }
                    }
                }
            }
            this.A00 = f;
        }
        f2 = j;
        iCeil = Math.round(f2 / 1000.0f);
        audioMessageWaveformsBubbleView.A0D.setText(StringFormatUtil.formatStrLocaleSafe("%d:%02d", Integer.valueOf(iCeil / 60), Integer.valueOf(iCeil % 60)));
        audioMessageWaveformsBubbleView.setProgress(f / 100.0f);
        if (f >= 100.0f) {
        }
        this.A00 = f;
    }

    public final void A07(Drawable drawable, InterfaceC21908AcS interfaceC21908AcS) throws Resources.NotFoundException {
        Long l;
        Integer[] numArr;
        int i;
        C8AL c8al = (C8AL) AbstractC165607oQ.A0w(interfaceC21908AcS).B09(C6RK.A00);
        if (c8al != null && (l = c8al.A00) != null) {
            C82S c82s = new C82S();
            int dimensionPixelSize = getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19000d);
            C1289965x c1289965x = new C1289965x();
            c1289965x.A00(dimensionPixelSize);
            c82s.A06(new C1290065y(c1289965x));
            int iLongValue = (int) l.longValue();
            int i2 = C188608ul.A04;
            if (iLongValue == 2) {
                numArr = new Integer[2];
                AbstractC165607oQ.A1X(numArr, C188608ul.A00, 0);
                i = C188608ul.A01;
            } else if (iLongValue == 3) {
                numArr = new Integer[2];
                AbstractC165607oQ.A1X(numArr, C188608ul.A04, 0);
                i = C188608ul.A05;
            } else if (iLongValue == 4) {
                numArr = new Integer[2];
                AbstractC165607oQ.A1X(numArr, C188608ul.A02, 0);
                i = C188608ul.A03;
            }
            AbstractC165607oQ.A1X(numArr, i, 1);
            List listA1H = AbstractC16250gj.A1H(numArr);
            if (listA1H.size() >= 2) {
                C21060A0n c21060A0n = new C21060A0n(C0RG.A00, new int[]{AbstractC93754aD.A06(listA1H, 0), AbstractC93754aD.A06(listA1H, 1)});
                if (c82s.A01 != c21060A0n) {
                    c82s.A01 = c21060A0n;
                    c82s.invalidateSelf();
                }
                super.setBackground(c82s);
                return;
            }
        }
        super.setBackground(drawable);
    }

    public final void A08(FbUserSession fbUserSession) {
        C207499t2 c207499t2;
        C24750yX.A0G(fbUserSession, 0);
        C6BA c6ba = this.A02;
        if (this.A0G == C0RG.A00 || c6ba == null) {
            return;
        }
        InterfaceC21908AcS interfaceC21908AcS = this.A0A;
        if (interfaceC21908AcS == null || (c207499t2 = this.A08) == null || AbstractC169587wD.A00(interfaceC21908AcS)) {
            A00(fbUserSession, this).A05(fbUserSession, c6ba, false);
            return;
        }
        AbstractC272018e.A05(68575);
        InterfaceC90084Ig interfaceC90084Ig = c207499t2.A01;
        ThreadKey threadKey = c207499t2.A00;
        String str = c207499t2.A02;
        C0X0 c0x0BjJ = interfaceC90084Ig.BjJ();
        if (c0x0BjJ != null) {
            C157627aL.A00(c0x0BjJ, threadKey, str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A09(Integer num) throws Resources.NotFoundException {
        boolean z;
        Integer num2;
        C24750yX.A0G(num, 0);
        this.A0G = num;
        AudioMessageWaveformsBubbleView audioMessageWaveformsBubbleView = this.A0P;
        C24750yX.A0G(this.A0J, 0);
        audioMessageWaveformsBubbleView.A07 = num;
        AudioMessageWaveformsBubbleView.A00(audioMessageWaveformsBubbleView);
        boolean z2 = false;
        if (audioMessageWaveformsBubbleView.A05 != null && ((num2 = audioMessageWaveformsBubbleView.A07) == C0RG.A01 || num2 == C0RG.A0C)) {
            CharSequence text = audioMessageWaveformsBubbleView.A0C.getText();
            C24750yX.A0C(text);
            if (text.length() > 0) {
                z2 = true;
            }
        }
        int i = z2 ? 0 : 8;
        Integer num3 = C0RG.A0Y;
        Integer num4 = audioMessageWaveformsBubbleView.A07;
        int i2 = num3 == num4 ? 4 : 0;
        Integer num5 = C0RG.A01;
        if (num4 != num5) {
            z = num4 == C0RG.A0C;
        }
        TextView textView = audioMessageWaveformsBubbleView.A0D;
        textView.setVisibility(i2);
        audioMessageWaveformsBubbleView.A0G.setVisibility(i2);
        VoiceVisualizer voiceVisualizer = audioMessageWaveformsBubbleView.A0I;
        voiceVisualizer.setVisibility(i2);
        C137926d9 c137926d9 = audioMessageWaveformsBubbleView.A05;
        if (c137926d9 != null) {
            if (c137926d9.A08 || C18N.A1X(C1CO.A08(), 36318544102963134L)) {
                boolean z3 = z;
                voiceVisualizer.A06 = z3;
                voiceVisualizer.invalidate();
            }
        }
        TextView textView2 = audioMessageWaveformsBubbleView.A0C;
        if (i != textView2.getVisibility()) {
            boolean z4 = i != 8;
            Context context = audioMessageWaveformsBubbleView.getContext();
            int i3 = R.anim._name_removed__res_0x7f010075;
            if (z4) {
                i3 = R.anim._name_removed__res_0x7f010076;
            }
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, i3);
            C24750yX.A0C(animationLoadAnimation);
            int i4 = R.anim._name_removed__res_0x7f010095;
            if (z4) {
                i4 = R.anim._name_removed__res_0x7f010096;
            }
            Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(context, i4);
            C24750yX.A0C(animationLoadAnimation2);
            textView2.clearAnimation();
            textView.clearAnimation();
            textView2.startAnimation(animationLoadAnimation);
            textView.startAnimation(animationLoadAnimation2);
            textView2.setVisibility(i);
            C273418w.A0G(audioMessageWaveformsBubbleView.A0E);
            if (C18N.A1X(C1CO.A03(), 72343488536586221L)) {
                audioMessageWaveformsBubbleView.A0H.setOnClickListener(i == 0 ? audioMessageWaveformsBubbleView.A01 : audioMessageWaveformsBubbleView.A02);
            }
        }
        audioMessageWaveformsBubbleView.setKeepScreenOn(C18O.A1W(num, num5));
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.A0P.setBackgroundColor(i);
    }
}
