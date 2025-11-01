package p000X;

import android.content.Context;
import android.media.PlaybackParams;
import android.net.Uri;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.attachments.AudioAttachmentData;
import com.facebook.messaging.audio.playback.view.AudioPlayerWaveformBubbleView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.xapp.messaging.audio.waveforms.VoiceVisualizer;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.95i */
/* loaded from: classes5.dex */
public final class C1924195i extends HTS {
    public int A00;
    public long A01;
    public Uri A02;
    public View.OnTouchListener A03;
    public AudioAttachmentData A04;
    public LBS A05;
    public C1924295k A06;
    public C1923995e A07;
    public C54003QlR A08;
    public C181488gO A09;
    public C8tL A0A;
    public ListenableFuture A0B;
    public Integer A0C;
    public boolean A0D;
    public final FbUserSession A0E;
    public final C0M4 A0F;
    public final C273418w A0G;
    public final C273418w A0H;
    public final C273418w A0I;
    public final C273418w A0J;
    public final C273418w A0K;
    public final C6UY A0L;
    public final InterfaceC55676Rmd A0M;
    public final C82503sC A0N;
    public final AudioPlayerWaveformBubbleView A0O;
    public final AudioPlayerWaveformBubbleView A0P;
    public final C43961wV A0Q;
    public final C40691qE A0R;
    public final View.OnAttachStateChangeListener A0S;
    public final View.OnClickListener A0T;
    public final View.OnClickListener A0U;
    public final View.OnLongClickListener A0V;
    public final AccessibilityManager A0W;
    public final C186188pa A0X;
    public final C79Y A0Y;
    public final C135616Xm A0Z;
    public final InterfaceC21945Ad4 A0a;
    public final C137926d9 A0b;
    public final Executor A0c;

    public C1924195i(final Context context) {
        super(context, null);
        this.A0N = (C82503sC) C272118f.A01(148438);
        this.A0L = (C6UY) C272118f.A01(67198);
        this.A0c = AbstractC93734aB.A1F(16398);
        this.A0G = C273318u.A00(69252);
        Context contextA0B = AbstractC93734aB.A0B(this);
        this.A0W = (AccessibilityManager) C28231Dh.A01(contextA0B, 131268);
        C79Y c79y = (C79Y) AbstractC272018e.A05(65780);
        this.A0Y = c79y;
        C186188pa c186188pa = (C186188pa) AbstractC272018e.A05(165);
        this.A0X = c186188pa;
        this.A0R = (C40691qE) C272118f.A01(16691);
        this.A0K = C273318u.A00(115075);
        C273418w c273418wA0b = AbstractC93734aB.A0b();
        this.A0F = c273418wA0b;
        this.A0H = C273318u.A00(69332);
        this.A0I = C18N.A0L();
        this.A0J = C273318u.A00(99078);
        this.A0b = new C137926d9(false);
        this.A00 = -1;
        C273418w c273418wA01 = C273318u.A01(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA04 = C273418w.A04(c273418wA01);
        this.A0E = fbUserSessionA04;
        AbstractC272018e.A0F(c186188pa);
        try {
            C135616Xm c135616Xm = new C135616Xm(this, fbUserSessionA04);
            AbstractC272018e.A0D();
            this.A0Z = c135616Xm;
            ViewOnAttachStateChangeListenerC36671HbK viewOnAttachStateChangeListenerC36671HbK = new ViewOnAttachStateChangeListenerC36671HbK(context, this, 2);
            this.A0S = viewOnAttachStateChangeListenerC36671HbK;
            this.A0M = new C1925395y(this, 0);
            this.A05 = LBS.A04;
            this.A0C = C8tI.A00(C273418w.A0B(this.A0I).Ap8(C1DM.A5C, C8tH.A00(C0RG.A00)));
            this.A01 = -1L;
            this.A0T = A8B.A00(this, 2);
            this.A0U = A8B.A00(this, 3);
            this.A0V = new View.OnLongClickListener() { // from class: X.960
                @Override // android.view.View.OnLongClickListener
                public boolean onLongClick(View view) {
                    C24750yX.A0G(view, 0);
                    return view.showContextMenu();
                }
            };
            this.A0a = new InterfaceC21945Ad4() { // from class: X.95z
                @Override // p000X.InterfaceC21945Ad4
                public final boolean C9m(MotionEvent motionEvent) {
                    C8tL c8tL;
                    return motionEvent.getAction() == 2 && (c8tL = this.A00.A0A) != null && c8tL.A01(motionEvent);
                }
            };
            setContentView(C01932._name_removed__res_0x7f1e0089);
            AudioPlayerWaveformBubbleView audioPlayerWaveformBubbleView = (AudioPlayerWaveformBubbleView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0181);
            this.A0P = audioPlayerWaveformBubbleView;
            AudioPlayerWaveformBubbleView audioPlayerWaveformBubbleView2 = (AudioPlayerWaveformBubbleView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0180);
            this.A0O = audioPlayerWaveformBubbleView2;
            VoiceVisualizer voiceVisualizer = audioPlayerWaveformBubbleView.A0F;
            if (voiceVisualizer != null) {
                FbUserSession fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(context, 65552));
                C273418w.A0G(this.A0H);
                this.A0A = new C8tL(fbUserSessionA06, (AbstractC64482w2) C273418w.A0D(this.A0G), voiceVisualizer);
            }
            if (audioPlayerWaveformBubbleView2 instanceof View) {
                C24750yX.A0K(audioPlayerWaveformBubbleView2, "null cannot be cast to non-null type android.view.View");
                audioPlayerWaveformBubbleView2.setVisibility(8);
            }
            boolean zA1X = C18N.A1X((InterfaceC88924Cq) C273418w.A0D(c273418wA0b), 36318544102963134L);
            audioPlayerWaveformBubbleView.A04 = zA1X;
            audioPlayerWaveformBubbleView2.A04 = zA1X;
            this.A0Q = AbstractC93754aD.A0e(this, R.id._name_removed__res_0x7f0b0177);
            A07(this);
            C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(context, 65552));
            c79y.A06(new L0J() { // from class: X.963
                public static final String __redex_internal_original_name = "ThreadViewAudioAttachmentView$1";

                @Override // p000X.L0J
                public void Bt5() {
                }

                @Override // p000X.L0J
                public void BxF(Object obj) {
                    FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(context);
                    C1924195i c1924195i = this;
                    c1924195i.A0R.A01("play_audio_interstitial");
                    C1924195i.A02(fbUserSessionA0M, c1924195i);
                }
            }, "play_audio_interstitial", contextA0B.getString(2132035697));
            addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC36671HbK);
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    public static final void A00(Uri uri, FbUserSession fbUserSession, C1924195i c1924195i, boolean z) {
        ListenableFuture listenableFuture = c1924195i.A0B;
        if (listenableFuture != null) {
            listenableFuture.cancel(false);
        }
        C1E4 c1e4A01 = c1924195i.A0L.A01(fbUserSession, new C1521379v(z, uri));
        c1924195i.A0B = c1e4A01;
        C1E6.A0E(new C49932O4r(2, c1e4A01, uri, fbUserSession, c1924195i, z), c1e4A01, c1924195i.A0c);
        c1924195i.A0P.A0H(fbUserSession, C0RG.A00);
    }

    public static final void A01(FbUserSession fbUserSession, C1924195i c1924195i) {
        AudioAttachmentData audioAttachmentData;
        Uri uri;
        AB6 ab6 = new AB6(fbUserSession, c1924195i);
        if (c1924195i.A05 == LBS.A02 || !((audioAttachmentData = c1924195i.A04) == null || (uri = audioAttachmentData.A01) == null || !"mms".equals(uri.getAuthority()))) {
            A02(fbUserSession, c1924195i);
            return;
        }
        C40691qE c40691qE = c1924195i.A0R;
        if (!c40691qE.A05(C18M.A00(49))) {
            c1924195i.A0Y.A05(null, "play_audio_interstitial");
        } else if (c40691qE.A06("play_audio_interstitial")) {
            ((C41719JmP) C273418w.A0D(c1924195i.A0K)).A00(AbstractC93734aB.A0B(c1924195i), ab6, null, "play_audio_interstitial");
        } else {
            ab6.BxF(null);
        }
    }

    public static final void A02(FbUserSession fbUserSession, C1924195i c1924195i) {
        AudioAttachmentData audioAttachmentData;
        if (!A0C(c1924195i)) {
            if (c1924195i.A05 != LBS.A02 && c1924195i.A04 != null) {
                A06(c1924195i);
                AudioAttachmentData audioAttachmentData2 = c1924195i.A04;
                C24750yX.A0F(audioAttachmentData2);
                Uri uri = audioAttachmentData2.A01;
                C24750yX.A0C(uri);
                A00(uri, fbUserSession, c1924195i, false);
            }
            int iOrdinal = c1924195i.A05.ordinal();
            if (iOrdinal != 1) {
                if (iOrdinal == 2) {
                    AbstractC64482w2 abstractC64482w2 = (AbstractC64482w2) C273418w.A0D(c1924195i.A0G);
                    AudioAttachmentData audioAttachmentData3 = c1924195i.A04;
                    abstractC64482w2.BgS(audioAttachmentData3 != null ? audioAttachmentData3.A01 : null, null, 0L, TimeUnit.MILLISECONDS.toSeconds(c1924195i.A01));
                    Context context = c1924195i.getContext();
                    AbstractC165607oQ.A1G(context, context.getString(2132018787), 0);
                    return;
                }
                return;
            }
            C1923995e c1923995e = c1924195i.A07;
            if (c1923995e != null && (audioAttachmentData = c1923995e.A00) != null && audioAttachmentData.A02 != null && !c1923995e.A03) {
                c1923995e.A02 = new AM1(fbUserSession, c1924195i);
                InterfaceC22241AiL interfaceC22241AiL = c1923995e.A01;
                if (interfaceC22241AiL != null) {
                    interfaceC22241AiL.DFx(c1923995e);
                }
                c1924195i.A0P.A0H(fbUserSession, C0RG.A00);
                return;
            }
            if (A0B(c1924195i)) {
                C54003QlR c54003QlR = c1924195i.A08;
                if (c54003QlR == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                boolean zA0E = c54003QlR.A0E();
                C54003QlR c54003QlR2 = c1924195i.A08;
                if (zA0E) {
                    if (c54003QlR2 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    c54003QlR2.A09();
                    return;
                } else {
                    if (c54003QlR2 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    c54003QlR2.A07();
                    return;
                }
            }
            C82503sC c82503sC = c1924195i.A0N;
            Uri uri2 = c1924195i.A02;
            if (uri2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            C54003QlR c54003QlRA04 = c82503sC.A04(uri2, null);
            c1924195i.A08 = c54003QlRA04;
            A04(fbUserSession, c1924195i, c54003QlRA04);
        }
        C1924295k c1924295k = c1924195i.A06;
        if (c1924295k != null) {
            c1924295k.A00.Bq2(c1924295k.A01);
        }
    }

    public static final void A03(FbUserSession fbUserSession, C1924195i c1924195i) {
        long jA04;
        if (c1924195i.A04 == null || c1924195i.A08 == null || c1924195i.A01 <= 0 || !c1924195i.A0b.A01(fbUserSession)) {
            return;
        }
        C54003QlR c54003QlR = c1924195i.A08;
        C24750yX.A0F(c54003QlR);
        if (c54003QlR.A04() < 0) {
            jA04 = c1924195i.A01;
        } else {
            C54003QlR c54003QlR2 = c1924195i.A08;
            C24750yX.A0F(c54003QlR2);
            jA04 = c54003QlR2.A04();
        }
        double d = jA04;
        GBm gBm = (GBm) C273418w.A0D(c1924195i.A0J);
        AudioAttachmentData audioAttachmentData = c1924195i.A04;
        C24750yX.A0F(audioAttachmentData);
        String str = audioAttachmentData.A05;
        C24750yX.A0C(str);
        gBm.A00(fbUserSession, str, (d / c1924195i.A01) * 100.0d);
    }

    public static final void A04(FbUserSession fbUserSession, C1924195i c1924195i, C54003QlR c54003QlR) {
        C24750yX.A0G(fbUserSession, 0);
        if (c54003QlR == null || c1924195i.A04 == null) {
            return;
        }
        c54003QlR.A0B(c1924195i.A0M);
        c54003QlR.A0B(c1924195i.A0Z);
        C133736Py c133736Py = (C133736Py) C273418w.A0D(c1924195i.A0G);
        AudioAttachmentData audioAttachmentData = c1924195i.A04;
        C24750yX.A0F(audioAttachmentData);
        Uri uri = audioAttachmentData.A01;
        C24750yX.A0C(uri);
        long j = c1924195i.A01;
        C24750yX.A0G(c133736Py, 2);
        ABM abm = new ABM();
        abm.A02 = fbUserSession;
        abm.A03 = c133736Py;
        abm.A04 = c54003QlR;
        abm.A01 = uri;
        abm.A00 = j;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c54003QlR.A0B(abm);
    }

    public static final void A05(C1924195i c1924195i) {
        long j = c1924195i.A01;
        AudioPlayerWaveformBubbleView audioPlayerWaveformBubbleView = c1924195i.A0P;
        audioPlayerWaveformBubbleView.A0F(j);
        c1924195i.A0O.A0F(j);
        A0A(c1924195i);
        audioPlayerWaveformBubbleView.setProgress(1.0f);
    }

    public static final void A06(C1924195i c1924195i) {
        A05(c1924195i);
        if (c1924195i.A05 == LBS.A02) {
            AudioPlayerWaveformBubbleView audioPlayerWaveformBubbleView = c1924195i.A0P;
            FbUserSession fbUserSession = c1924195i.A0E;
            Integer num = C0RG.A0N;
            audioPlayerWaveformBubbleView.A0H(fbUserSession, num);
            c1924195i.A0O.A0H(fbUserSession, num);
        }
    }

    public static final void A07(C1924195i c1924195i) {
        View.OnClickListener onClickListener;
        View.OnClickListener onClickListener2;
        InterfaceC21945Ad4 interfaceC21945Ad4;
        View.OnTouchListener anonymousClass961 = null;
        if (c1924195i.A0D) {
            onClickListener = null;
            onClickListener2 = null;
            interfaceC21945Ad4 = null;
        } else {
            onClickListener = c1924195i.A0T;
            onClickListener2 = c1924195i.A0U;
            View.OnLongClickListener onLongClickListener = c1924195i.A0V;
            interfaceC21945Ad4 = c1924195i.A0a;
            if (onLongClickListener != null) {
                c1924195i.A0P.setOnLongClickListener(onLongClickListener);
                c1924195i.A0O.setOnLongClickListener(onLongClickListener);
            }
        }
        AudioPlayerWaveformBubbleView audioPlayerWaveformBubbleView = c1924195i.A0P;
        if (audioPlayerWaveformBubbleView instanceof View) {
            FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(C18P.A0H());
            if (!c1924195i.A0D && (anonymousClass961 = c1924195i.A03) == null) {
                anonymousClass961 = C18N.A1X((InterfaceC88924Cq) c1924195i.A0F.get(), 36313055134882305L) ? new AnonymousClass961(0, new GestureDetector(new AnonymousClass962(c1924195i, 0)), fbUserSessionA0G, c1924195i) : new A8E(new GestureDetector(new C1932499t(fbUserSessionA0G, c1924195i, 0)), 0);
                c1924195i.A03 = anonymousClass961;
            }
            if (audioPlayerWaveformBubbleView == null) {
                C24750yX.A0K(audioPlayerWaveformBubbleView, "null cannot be cast to non-null type android.view.View");
                throw C0RU.createAndThrow();
            }
            audioPlayerWaveformBubbleView.setOnTouchListener(anonymousClass961);
        }
        audioPlayerWaveformBubbleView.A00 = interfaceC21945Ad4;
        audioPlayerWaveformBubbleView.A0E.setOnClickListener(onClickListener);
        audioPlayerWaveformBubbleView.A09.setOnClickListener(onClickListener2);
    }

    public static final void A08(C1924195i c1924195i) {
        C54003QlR c54003QlR = c1924195i.A08;
        if (c54003QlR == null) {
            throw AnonymousClass001.A0O();
        }
        Integer num = c54003QlR.A0E() ? C0RG.A0C : C0RG.A01;
        AudioPlayerWaveformBubbleView audioPlayerWaveformBubbleView = c1924195i.A0P;
        FbUserSession fbUserSession = c1924195i.A0E;
        audioPlayerWaveformBubbleView.A0H(fbUserSession, num);
        c1924195i.A0O.A0H(fbUserSession, num);
    }

    public static final void A09(C1924195i c1924195i) {
        c1924195i.A0C = C8tI.A00(C273418w.A0B(c1924195i.A0I).Ap8(C1DM.A5C, C8tH.A00(C0RG.A00)));
        try {
            C54003QlR c54003QlR = c1924195i.A08;
            if (c54003QlR == null || !c54003QlR.A0D() || c54003QlR.A0E() || C8tH.A00(c1924195i.A0C) <= 0.0f) {
                return;
            }
            C54003QlR c54003QlR2 = c1924195i.A08;
            C24750yX.A0F(c54003QlR2);
            InterfaceC56007RuB interfaceC56007RuB = c54003QlR2.A02;
            if (interfaceC56007RuB == null) {
                throw AnonymousClass001.A0O();
            }
            C54003QlR c54003QlR3 = c1924195i.A08;
            C24750yX.A0F(c54003QlR3);
            InterfaceC56007RuB interfaceC56007RuB2 = c54003QlR3.A02;
            C24750yX.A0F(interfaceC56007RuB2);
            PlaybackParams speed = interfaceC56007RuB2.B63().setSpeed(C8tH.A00(c1924195i.A0C));
            C24750yX.A0C(speed);
            interfaceC56007RuB.D2w(speed);
        } catch (IllegalArgumentException e) {
            C18960nH.A0H("ThreadViewAudioAttachmentView", "failed to update speed", e);
        }
    }

    public static final void A0A(C1924195i c1924195i) {
        AudioPlayerWaveformBubbleView audioPlayerWaveformBubbleView = c1924195i.A0P;
        Integer num = c1924195i.A0C;
        C24750yX.A0G(num, 0);
        audioPlayerWaveformBubbleView.A09.setText(C8tI.A01(AbstractC165607oQ.A08(audioPlayerWaveformBubbleView), num));
        AudioPlayerWaveformBubbleView audioPlayerWaveformBubbleView2 = c1924195i.A0O;
        Integer num2 = c1924195i.A0C;
        C24750yX.A0G(num2, 0);
        audioPlayerWaveformBubbleView2.A09.setText(C8tI.A01(AbstractC165607oQ.A08(audioPlayerWaveformBubbleView2), num2));
    }

    public static final boolean A0B(C1924195i c1924195i) {
        C54003QlR c54003QlR;
        if (c1924195i.A02 == null || (c54003QlR = c1924195i.A08) == null || !C24750yX.areEqual(c54003QlR.A05(), c1924195i.A02)) {
            return false;
        }
        C54003QlR c54003QlR2 = c1924195i.A08;
        C24750yX.A0F(c54003QlR2);
        return c54003QlR2.A02 != null;
    }

    public static final boolean A0C(C1924195i c1924195i) {
        C181488gO c181488gO = c1924195i.A09;
        if ((c181488gO != null ? c181488gO.A05 : null) == null) {
            return false;
        }
        C24750yX.A0F(c181488gO);
        if (!C2TH.A07(c181488gO.A05)) {
            return false;
        }
        C181488gO c181488gO2 = c1924195i.A09;
        C24750yX.A0F(c181488gO2);
        return !c181488gO2.A04.A02("public_channels_is_user_subscribed");
    }

    public final void A0D() {
        InterfaceC22241AiL interfaceC22241AiL;
        C54003QlR c54003QlR = this.A08;
        if (c54003QlR == null) {
            String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("Invalid audio clip player: { state: %s, hasData: %b, hasUri: %b }", this.A05, Boolean.valueOf(AnonymousClass001.A1S(this.A04)), Boolean.valueOf(this.A02 != null));
            C24750yX.A0C(strLocaleSafe);
            C18960nH.A0E("ThreadViewAudioAttachmentView", strLocaleSafe);
            A05(this);
            return;
        }
        if (this.A01 == -2) {
            long jA03 = c54003QlR.A03();
            this.A01 = jA03;
            C18960nH.A0E("ThreadViewAudioAttachmentView", StringFormatUtil.formatStrLocaleSafe("Updating unknown audio duration to: %dms", C18N.A1a(jA03)));
            long j = this.A01;
            this.A0P.A0F(j);
            this.A0O.A0F(j);
        }
        A0A(this);
        C54003QlR c54003QlR2 = this.A08;
        C24750yX.A0F(c54003QlR2);
        int iA04 = c54003QlR2.A04();
        C54003QlR c54003QlR3 = this.A08;
        C24750yX.A0F(c54003QlR3);
        int iA03 = c54003QlR3.A03();
        long j2 = iA03;
        long j3 = iA04;
        long j4 = j2 - ((j3 / 1000) * 1000);
        if (j4 < 0) {
            C18960nH.A0E("ThreadViewAudioAttachmentView", StringFormatUtil.formatStrLocaleSafe("Invalid audio clip progress: (%dms of %dms)", AnonymousClass001.A1a(Integer.valueOf(iA04), iA03)));
            return;
        }
        C1923995e c1923995e = this.A07;
        if (c1923995e != null && (interfaceC22241AiL = c1923995e.A04) != null) {
            interfaceC22241AiL.D2y(j3, j2);
        }
        AudioPlayerWaveformBubbleView audioPlayerWaveformBubbleView = this.A0P;
        audioPlayerWaveformBubbleView.A0F(j4);
        this.A0O.A0F(j4);
        audioPlayerWaveformBubbleView.setProgress((float) (iA04 / iA03));
    }

    public final void A0E(FbUserSession fbUserSession) {
        C54003QlR c54003QlRA03;
        Uri uri;
        Uri uri2;
        C24750yX.A0G(fbUserSession, 0);
        C188628un c188628un = (C188628un) C1C7.A05(fbUserSession, 131266);
        AudioAttachmentData audioAttachmentData = this.A04;
        if (audioAttachmentData != null && (uri = audioAttachmentData.A01) != null && (uri2 = (Uri) c188628un.A00.AsH(uri)) != null && this.A02 == null) {
            this.A02 = uri2;
            this.A05 = LBS.A02;
        }
        Uri uri3 = this.A02;
        if (uri3 == null || this.A05 != LBS.A02 || (c54003QlRA03 = this.A0N.A03(uri3)) == null) {
            return;
        }
        c54003QlRA03.A0B(this.A0M);
        this.A08 = c54003QlRA03;
        A0D();
        if (A0B(this)) {
            A08(this);
        }
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        C24750yX.A0G(accessibilityEvent, 0);
        if (this.A0W.isTouchExplorationEnabled() && A0B(this)) {
            return true;
        }
        return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x003b  */
    @Override // p000X.HTS, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i, int i2) {
        if (View.MeasureSpec.getMode(i) != Integer.MIN_VALUE) {
            super.onMeasure(i, i2);
            return;
        }
        int size = View.MeasureSpec.getSize(i);
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int i3 = size - paddingLeft;
        int iA00 = this.A00;
        if (i3 != iA00) {
            Context context = getContext();
            AbstractC29061Hl.A06(AbstractC165637oT.A0G(context), 67776);
            long j = this.A01;
            int suggestedMinimumWidth = getSuggestedMinimumWidth();
            AudioAttachmentData audioAttachmentData = this.A04;
            if (audioAttachmentData != null) {
                boolean z = audioAttachmentData.A02 != null;
                iA00 = C178628aW.A00(context, i3, suggestedMinimumWidth, j, z);
                this.A00 = iA00;
            }
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(iA00 + paddingLeft, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING), i2);
    }
}
