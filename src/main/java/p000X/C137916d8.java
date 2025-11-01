package p000X;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.Chronometer;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.audio.plugins.voiceclip.instructions.listener.InstructionsVoiceClipListenerImplementation;
import com.facebook.messaging.audio.plugins.voiceclip.orientation.LockOrientationVoiceClipListener;
import com.facebook.messaging.composer.OneLineComposerView;
import com.facebook.messaging.composer.mediaclips.recordingcontrols.RecordingControlsDialogFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.systrace.Systrace;
import com.facebook.widget.OverlayLayout;
import com.facebook.xapp.messaging.audio.waveforms.VoiceVisualizer;
import com.facebook.xapp.messaging.composer.audio.recordcontrols.fragments.BaseRecordingControlsDialogFragment;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.base.Preconditions;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.6d8 */
/* loaded from: classes4.dex */
public final class C137916d8 {
    public int A00;
    public long A01;
    public View A02;
    public C137936dA A03;
    public A5f A04;
    public A62 A05;
    public C209499xf A06;
    public ThreadKey A07;
    public ThreadCustomization A08;
    public ThreadViewColorScheme A09;
    public MediaResource A0A;
    public ThreadThemeInfo A0B;
    public Integer A0C;
    public Integer A0D;
    public Integer A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public C155747Ov A0K;
    public final C0X0 A0L;
    public final AbstractC90674Kz A0M;
    public final C0M4 A0N;
    public final C0M4 A0O;
    public final C0M4 A0P;
    public final C0M4 A0Q;
    public final C0M4 A0R;
    public final C0M4 A0S;
    public final OverlayLayout A0T;
    public final C0M4 A0U;
    public final C0M4 A0V;
    public final InterfaceC161457h9 A0W;
    public final EBB A0X;
    public final C137926d9 A0Y;

    public C137916d8(C0X0 c0x0, AbstractC90674Kz abstractC90674Kz, InterfaceC161457h9 interfaceC161457h9, EBB ebb, OverlayLayout overlayLayout) {
        this.A0T = overlayLayout;
        this.A0X = ebb;
        this.A0M = abstractC90674Kz;
        this.A0L = c0x0;
        this.A0W = interfaceC161457h9;
        Integer num = C0RG.A00;
        this.A0D = num;
        this.A0C = num;
        this.A0Y = new C137926d9(false);
        Context context = overlayLayout.getContext();
        C24750yX.A0C(context);
        this.A0P = C273318u.A01(context, 474);
        this.A0R = C273518x.A00(68226);
        this.A0Q = C273318u.A01(context, 69432);
        this.A0S = C273318u.A01(context, 67376);
        this.A0N = C273318u.A01(context, 69252);
        this.A0U = C273318u.A01(context, 66568);
        this.A0O = C273518x.A00(69370);
        this.A0V = C273318u.A01(context, 67873);
    }

    public static final C155747Ov A00(FbUserSession fbUserSession, C137916d8 c137916d8) {
        C155747Ov c155747Ov = c137916d8.A0K;
        if (c155747Ov == null) {
            C205229oW c205229oW = (C205229oW) C1Y5.A00("com_facebook_messaging_audio_plugins_interfaces_recording_VoiceClipRecordingListenerInterfaceSpec", "All", new Object[]{fbUserSession, c137916d8.A0T.getContext(), c137916d8.A0X, new Object() { // from class: X.9pA
                public C205599pA() {
                }
            }, c137916d8.A0M, c137916d8.A0W});
            c155747Ov = new C155747Ov();
            c155747Ov.A00 = c205229oW;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c137916d8.A0K = c155747Ov;
        }
        C24750yX.A0F(c155747Ov);
        return c155747Ov;
    }

    public static final RecordingControlsDialogFragment A01(FbUserSession fbUserSession, C137916d8 c137916d8, boolean z) {
        Context contextA0B = AbstractC93734aB.A0B(c137916d8.A0T);
        C271918d c271918d = new C271918d(contextA0B, 65720);
        if (c137916d8.A0B != null && c137916d8.A08 != null) {
            InterfaceC187048r6 interfaceC187048r6 = (InterfaceC187048r6) c271918d.get();
            ThreadCustomization threadCustomization = c137916d8.A08;
            C24750yX.A0F(threadCustomization);
            ThreadThemeInfo threadThemeInfo = c137916d8.A0B;
            C24750yX.A0F(threadThemeInfo);
            ThreadKey threadKey = c137916d8.A07;
            if (threadKey == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            interfaceC187048r6.CyA(threadKey, threadCustomization, threadThemeInfo);
        }
        if (c137916d8.A09 != null) {
            InterfaceC187048r6 interfaceC187048r62 = (InterfaceC187048r6) c271918d.get();
            ThreadViewColorScheme threadViewColorScheme = c137916d8.A09;
            C24750yX.A0F(threadViewColorScheme);
            interfaceC187048r62.CxP(threadViewColorScheme);
        }
        if (c137916d8.A09 == null) {
            return null;
        }
        C0X0 c0x0 = c137916d8.A0L;
        AbstractC90674Kz abstractC90674Kz = c137916d8.A0M;
        if (c137916d8.A07 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        InterfaceC22259Aif interfaceC22259Aif = (InterfaceC22259Aif) c271918d.get();
        Object obj = c137916d8.A0U.get();
        C24750yX.A0C(obj);
        long jA07 = AnonymousClass001.A07(obj);
        C137926d9 c137926d9 = c137916d8.A0Y;
        MediaResource mediaResource = c137916d8.A0A;
        boolean z2 = c137916d8.A0F;
        C205609pB c205609pB = new C205609pB(c137916d8);
        ThreadViewColorScheme threadViewColorScheme2 = c137916d8.A09;
        C24750yX.A0F(threadViewColorScheme2);
        MigColorScheme migColorScheme = threadViewColorScheme2.A0E;
        C24750yX.A0C(migColorScheme);
        C24750yX.A0G(fbUserSession, 2);
        C18O.A1P(interfaceC22259Aif, 5, c137926d9);
        AbstractC272018e.A05(69432);
        C23929BRg c23929BRg = new C23929BRg(((C84583wT) C273418w.A0D(((C126735xu) AbstractC272018e.A07(contextA0B, 100106)).A00)).A03(migColorScheme, interfaceC22259Aif.BIk()), C7VG.A00(migColorScheme, migColorScheme.Abf(), migColorScheme.BOc()), C7VG.A00(migColorScheme, interfaceC22259Aif.BOW(), migColorScheme.CsG(C29V.A09)), interfaceC22259Aif.AfW());
        if (!C18N.A1X(C1CO.A08(), 36313055135799813L)) {
            return null;
        }
        Fragment fragmentA0a = c0x0.A0a("RECORDING_CONTROLS_DIALOG_FRAGMENT_TAG");
        if (fragmentA0a instanceof RecordingControlsDialogFragment) {
            return (RecordingControlsDialogFragment) fragmentA0a;
        }
        EnumC139026fD enumC139026fD = z ? EnumC139026fD.A05 : null;
        RecordingControlsDialogFragment recordingControlsDialogFragment = new RecordingControlsDialogFragment();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("RECORDING_CONTROLS_DIALOG_FRAGMENT_MEDIA_RESOURCE_KEY", mediaResource);
        bundleA0G.putLong("RECORDING_CONTROLS_DIALOG_FRAGMENT_RECORDING_LIMIT_KEY", jA07);
        recordingControlsDialogFragment.A00 = abstractC90674Kz;
        recordingControlsDialogFragment.A02 = c205609pB;
        recordingControlsDialogFragment.A01 = c23929BRg;
        recordingControlsDialogFragment.A05 = c137926d9;
        ((BaseRecordingControlsDialogFragment) recordingControlsDialogFragment).A04 = z2;
        recordingControlsDialogFragment.A06 = enumC139026fD;
        recordingControlsDialogFragment.setArguments(bundleA0G);
        if (c0x0.A1S()) {
            return recordingControlsDialogFragment;
        }
        recordingControlsDialogFragment.A0t(c0x0, "RECORDING_CONTROLS_DIALOG_FRAGMENT_TAG");
        return recordingControlsDialogFragment;
    }

    public static final void A02(FbUserSession fbUserSession, C137916d8 c137916d8) {
        C209499xf c209499xf = c137916d8.A06;
        if (c209499xf != null) {
            c209499xf.A01();
        }
        C137936dA c137936dA = c137916d8.A03;
        if (c137936dA != null) {
            OneLineComposerView oneLineComposerView = (OneLineComposerView) c137936dA.A01.A0B;
            int iA01 = OneLineComposerView.A01(oneLineComposerView);
            oneLineComposerView.CxV(C0RG.A0u);
            oneLineComposerView.DJ6();
            if (iA01 > 0) {
                oneLineComposerView.A0Z.A07(oneLineComposerView.A0Y.A04.getWidth() - (iA01 + OneLineComposerView.A00(oneLineComposerView)));
            }
            oneLineComposerView.A0S.A00.A1d();
        }
        c137916d8.A0C = C0RG.A0C;
        A03(fbUserSession, c137916d8);
        A1G a1g = A00(fbUserSession, c137916d8).A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = a1g.A09;
        c1ye.A05("messaging.audio.recording.VoiceClipRecordingListenerInterfaceSpec", "onLock");
        try {
            if (A1G.A00(a1g)) {
                AbstractC93744aC.A1I(c1ye, "onLock", atomicIntegerA15);
                try {
                    try {
                        a1g.A04.A04.BSc("voice_clip");
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            }
        } finally {
            c1ye.A00();
        }
    }

    public static final void A03(FbUserSession fbUserSession, C137916d8 c137916d8) {
        C137936dA c137936dA;
        int i;
        if (C18N.A1X(C1CO.A08(), 36313055134947842L) || (c137936dA = c137916d8.A03) == null) {
            return;
        }
        if (c137916d8.A0J && !c137916d8.A0I) {
            int iIntValue = c137916d8.A0D.intValue();
            if (iIntValue == 1) {
                i = 2132033405;
            } else if (iIntValue == 2) {
                i = 2132033407;
            } else if (iIntValue != 3) {
                int iIntValue2 = c137916d8.A0C.intValue();
                if (iIntValue2 == 0) {
                    c137916d8.A0Q.get();
                    boolean zA00 = C157327Zo.A00(fbUserSession);
                    c137936dA = c137916d8.A03;
                    if (zA00) {
                        C24750yX.A0F(c137936dA);
                        i = 2132033403;
                    } else {
                        C24750yX.A0F(c137936dA);
                        i = 2132033402;
                    }
                } else if (iIntValue2 == 1) {
                    i = 2132033406;
                }
            } else {
                i = 2132033404;
            }
            C136646ar c136646ar = c137936dA.A01;
            C43961wV c43961wV = c136646ar.A0V;
            if (c43961wV != null) {
                TextView textView = (TextView) c43961wV.A01();
                InterfaceC187048r6 interfaceC187048r6 = c136646ar.A0P;
                Preconditions.checkNotNull(interfaceC187048r6);
                MigColorScheme migColorSchemeB0P = interfaceC187048r6.B0P();
                textView.setTextColor(migColorSchemeB0P.B7S());
                if (C0BV.A01(migColorSchemeB0P.BHB())) {
                    textView.setBackground(new ColorDrawable(migColorSchemeB0P.BHB()));
                }
                textView.setText(i);
                C43961wV c43961wV2 = c136646ar.A0V;
                if (c43961wV2 != null && c43961wV2.A01() != null && c137936dA.A00 != i) {
                    c137936dA.A00 = i;
                    c136646ar.A0V.A01().announceForAccessibility(AbstractC93744aC.A05(c136646ar).getString(i));
                }
                c136646ar.A0V.A04();
                return;
            }
            return;
        }
        C43961wV c43961wV3 = c137936dA.A01.A0V;
        if (c43961wV3 != null) {
            c43961wV3.A03();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r3v2, types: [X.1YE] */
    /* JADX WARN: Type inference failed for: r3v5, types: [X.1YE] */
    /* JADX WARN: Type inference failed for: r3v6, types: [X.1YE] */
    /* JADX WARN: Type inference failed for: r3v7, types: [X.1YE] */
    public static final void A04(FbUserSession fbUserSession, C137916d8 c137916d8) {
        C1YE c1ye;
        C1YE c1ye2;
        if (!c137916d8.A0J || (c1ye = c137916d8.A0C) == C0RG.A0C) {
            return;
        }
        int iIntValue = c137916d8.A0D.intValue();
        try {
            if (iIntValue == 1) {
                A1G a1g = A00(fbUserSession, c137916d8).A00.A00;
                AtomicInteger atomicIntegerA15 = C18N.A15();
                c1ye = a1g.A09;
                c1ye.A05("messaging.audio.recording.VoiceClipRecordingListenerInterfaceSpec", "onCancelHover");
                c1ye2 = c1ye;
                if (A1G.A00(a1g)) {
                    AbstractC93744aC.A1I(c1ye, "onCancelHover", atomicIntegerA15);
                    try {
                        try {
                            InstructionsVoiceClipListenerImplementation instructionsVoiceClipListenerImplementation = a1g.A04;
                            instructionsVoiceClipListenerImplementation.A04.CgE(instructionsVoiceClipListenerImplementation.A01, "voice_clip");
                            C18P.A18(c1ye);
                            c1ye2 = c1ye;
                        } catch (Exception e) {
                            throw e;
                        }
                    } finally {
                    }
                }
            } else if (iIntValue == 2) {
                A1G a1g2 = A00(fbUserSession, c137916d8).A00.A00;
                C1Y5.A04.getAndIncrement();
                C1YE c1ye3 = a1g2.A09;
                c1ye3.A05("messaging.audio.recording.VoiceClipRecordingListenerInterfaceSpec", "onPreviewHover");
                c1ye2 = c1ye3;
            } else if (iIntValue != 3) {
                Integer num = C0RG.A01;
                A1G a1g3 = A00(fbUserSession, c137916d8).A00.A00;
                AtomicInteger atomicIntegerA152 = C18N.A15();
                if (c1ye == num) {
                    c1ye = a1g3.A09;
                    c1ye.A05("messaging.audio.recording.VoiceClipRecordingListenerInterfaceSpec", "onLockHover");
                    c1ye2 = c1ye;
                    if (A1G.A00(a1g3)) {
                        AbstractC93744aC.A1I(c1ye, "onLockHover", atomicIntegerA152);
                        try {
                            try {
                                InstructionsVoiceClipListenerImplementation instructionsVoiceClipListenerImplementation2 = a1g3.A04;
                                instructionsVoiceClipListenerImplementation2.A04.CgE(instructionsVoiceClipListenerImplementation2.A02, "voice_clip");
                            } catch (Exception e2) {
                                throw e2;
                            }
                        } finally {
                        }
                    }
                } else {
                    c1ye = a1g3.A09;
                    c1ye.A05("messaging.audio.recording.VoiceClipRecordingListenerInterfaceSpec", "onHoverReset");
                    c1ye2 = c1ye;
                    if (A1G.A00(a1g3)) {
                        AbstractC93744aC.A1I(c1ye, "onHoverReset", atomicIntegerA152);
                        try {
                            try {
                                InstructionsVoiceClipListenerImplementation instructionsVoiceClipListenerImplementation3 = a1g3.A04;
                                instructionsVoiceClipListenerImplementation3.A04.CgE(instructionsVoiceClipListenerImplementation3.A03, "voice_clip");
                                C18P.A18(c1ye);
                                c1ye2 = c1ye;
                            } catch (Throwable th) {
                                C18P.A18(c1ye);
                                throw th;
                            }
                        } catch (Exception e3) {
                            throw e3;
                        }
                    }
                }
            } else {
                A1G a1g4 = A00(fbUserSession, c137916d8).A00.A00;
                AtomicInteger atomicIntegerA153 = C18N.A15();
                c1ye = a1g4.A09;
                c1ye.A05("messaging.audio.recording.VoiceClipRecordingListenerInterfaceSpec", "onAvatarHover");
                c1ye2 = c1ye;
                if (A1G.A00(a1g4)) {
                    AbstractC93744aC.A1I(c1ye, "onAvatarHover", atomicIntegerA153);
                    try {
                        try {
                            InstructionsVoiceClipListenerImplementation instructionsVoiceClipListenerImplementation4 = a1g4.A04;
                            instructionsVoiceClipListenerImplementation4.A04.CgE(instructionsVoiceClipListenerImplementation4.A00, "voice_clip");
                            C18P.A18(c1ye);
                            c1ye2 = c1ye;
                        } catch (Exception e4) {
                            throw e4;
                        }
                    } finally {
                    }
                }
            }
        } finally {
            c1ye.A00();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x00b2 A[Catch: all -> 0x00df, TRY_LEAVE, TryCatch #4 {all -> 0x00df, blocks: (B:91:0x0089, B:93:0x008f, B:101:0x00a9, B:98:0x00a0, B:114:0x00d4, B:115:0x00da, B:102:0x00ac, B:104:0x00b2, B:108:0x00c5, B:112:0x00cc, B:105:0x00bb, B:107:0x00bf, B:110:0x00ca, B:94:0x0092, B:96:0x009e), top: B:127:0x0089, inners: #2, #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A05(FbUserSession fbUserSession, C137916d8 c137916d8, Integer num) {
        long j;
        boolean zA0F;
        Chronometer chronometer;
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            A62 a62 = c137916d8.A05;
            C24750yX.A0F(a62);
            A62.A03(a62, true);
        } else if (iIntValue != 1) {
            A5f a5f = c137916d8.A04;
            if (a5f != null && (chronometer = a5f.A06) != null) {
                chronometer.stop();
                chronometer.setKeepScreenOn(false);
            }
            C137936dA c137936dA = c137916d8.A03;
            if (c137936dA != null) {
                c137936dA.A01();
            }
            C209499xf c209499xf = c137916d8.A06;
            if (c209499xf != null) {
                c209499xf.A01();
            }
            A62 a622 = c137916d8.A05;
            C24750yX.A0F(a622);
            a622.A06 = C0RG.A0C;
            A62.A01(a622);
            ((C209609xw) c137916d8.A0O.get()).A02(false);
            c137916d8.A0G = A01(fbUserSession, c137916d8, false) != null;
        } else {
            A62 a623 = c137916d8.A05;
            C24750yX.A0F(a623);
            a623.A0A(((C209609xw) c137916d8.A0O.get()).A00(fbUserSession));
        }
        Integer num2 = C0RG.A0C;
        if (num != num2) {
            Integer num3 = C0RG.A00;
            c137916d8.A0D = num3;
            c137916d8.A0C = num3;
        }
        A03(fbUserSession, c137916d8);
        A1G a1g = A00(fbUserSession, c137916d8).A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = a1g.A09;
        c1ye.A05("messaging.audio.recording.VoiceClipRecordingListenerInterfaceSpec", "onRecordingFinished");
        try {
            if (!A1G.A00(a1g)) {
                if (A1G.A01(a1g)) {
                }
                return;
            }
            AbstractC93744aC.A1I(c1ye, "onRecordingFinished", atomicIntegerA15);
            try {
                try {
                    a1g.A04.A04.BSc("voice_clip");
                    C18P.A18(c1ye);
                    if (A1G.A01(a1g)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.audio.voiceclip.orientation.LockOrientationVoiceClipListener", "onRecordingFinished");
                        try {
                            try {
                                LockOrientationVoiceClipListener lockOrientationVoiceClipListener = a1g.A05;
                                if (num != num2) {
                                    lockOrientationVoiceClipListener.A01.A05(-1);
                                }
                                C18P.A18(c1ye);
                            } catch (Exception e) {
                                throw e;
                            }
                        } finally {
                            th = th;
                            if (!zA0F) {
                            }
                        }
                    }
                    return;
                } catch (Throwable th) {
                    th = th;
                    j = c1ye.A00;
                    if (!Systrace.A0F(j)) {
                        throw th;
                    }
                }
            } catch (Exception e2) {
                throw e2;
            }
            C0CT.A00(j, 820237276);
            throw th;
        } finally {
            c1ye.A00();
        }
    }

    public static final boolean A06(C137916d8 c137916d8) {
        return C18N.A1X(C1CO.A09(c137916d8.A0Q), 36313055135799813L);
    }

    public void A07(FbUserSession fbUserSession, boolean z) {
        Chronometer chronometer;
        C24750yX.A0G(fbUserSession, 0);
        if (this.A0J) {
            AbstractC64482w2 abstractC64482w2 = (AbstractC64482w2) this.A0N.get();
            long j = this.A01;
            ThreadKey threadKey = this.A07;
            if (threadKey == null) {
                throw AnonymousClass001.A0O();
            }
            abstractC64482w2.A06("recording_bar", C18O.A0g(threadKey), 0L, j, false, z);
            boolean zA1X = C18N.A1X(C1CO.A09(this.A0V), 36321645069158134L);
            if (zA1X) {
                A5f a5f = this.A04;
                if (a5f != null && (chronometer = a5f.A06) != null) {
                    chronometer.stop();
                    chronometer.setKeepScreenOn(false);
                }
                A62 a62 = this.A05;
                C24750yX.A0F(a62);
                a62.A06 = C0RG.A0C;
                A62.A01(a62);
            }
            C137936dA c137936dA = this.A03;
            if (c137936dA != null) {
                c137936dA.A01();
            }
            C209499xf c209499xf = this.A06;
            if (c209499xf != null) {
                c209499xf.A01();
            }
            ((C209609xw) this.A0O.get()).A02(true);
            this.A0G = A01(fbUserSession, this, zA1X ^ true) != null;
        }
    }

    public void A08(boolean z) {
        if (this.A0J) {
            FbUserSession fbUserSessionA02 = C1BN.A02();
            A05(fbUserSessionA02, this, z ? C0RG.A00 : C0RG.A01);
            A5f a5f = this.A04;
            if (a5f != null) {
                VoiceVisualizer voiceVisualizer = a5f.A0A;
                if (voiceVisualizer != null) {
                    voiceVisualizer.A0C.clear();
                }
                A5f a5f2 = this.A04;
                C24750yX.A0F(a5f2);
                Chronometer chronometer = a5f2.A06;
                if (chronometer != null) {
                    chronometer.stop();
                    chronometer.setKeepScreenOn(false);
                }
            }
            C209499xf c209499xf = this.A06;
            if (c209499xf != null) {
                c209499xf.A01();
            }
            C137936dA c137936dA = this.A03;
            if (c137936dA != null) {
                c137936dA.A00();
                C137936dA c137936dA2 = this.A03;
                C24750yX.A0F(c137936dA2);
                C43961wV c43961wV = c137936dA2.A01.A0V;
                if (c43961wV != null) {
                    c43961wV.A03();
                }
            }
            C24750yX.A0C(this.A0T.getContext());
            C0X0 c0x0 = this.A0L;
            C24750yX.A0G(fbUserSessionA02, 0);
            AbstractC272018e.A05(69432);
            if (C18N.A1X(C1CO.A08(), 36313055135799813L)) {
                Fragment fragmentA0a = c0x0.A0a("RECORDING_CONTROLS_DIALOG_FRAGMENT_TAG");
                if (fragmentA0a instanceof RecordingControlsDialogFragment) {
                    ((C09Z) fragmentA0a).A10();
                }
            }
            this.A0G = false;
            this.A0J = false;
            this.A0E = null;
        }
    }

    public void A09(boolean z) {
        C209499xf c209499xf;
        Integer num = this.A0D;
        Integer num2 = C0RG.A0N;
        if (z != C18O.A1W(num, num2)) {
            if (z) {
                this.A0D = num2;
            } else if (num == num2) {
                this.A0D = C0RG.A00;
            }
            FbUserSession fbUserSessionA02 = C1BN.A02();
            A03(fbUserSessionA02, this);
            if (this.A0J && (c209499xf = this.A06) != null) {
                c209499xf.A02(z);
            }
            A04(fbUserSessionA02, this);
        }
    }

    public void A0A(boolean z) {
        C209499xf c209499xf;
        Integer num = this.A0D;
        Integer num2 = C0RG.A01;
        if (z != C18O.A1W(num, num2)) {
            if (z) {
                this.A0D = num2;
            } else if (num == num2) {
                num2 = C0RG.A00;
                this.A0D = num2;
            }
            FbUserSession fbUserSessionA02 = C1BN.A02();
            A03(fbUserSessionA02, this);
            if (this.A0J && (c209499xf = this.A06) != null) {
                c209499xf.A02(z);
            }
            A5f a5f = this.A04;
            if (a5f != null) {
                a5f.A03 = z;
                A5f.A01(a5f);
            }
            A04(fbUserSessionA02, this);
        }
    }
}
