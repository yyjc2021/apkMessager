package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Chronometer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.audio.plugins.voiceclip.instructions.listener.InstructionsVoiceClipListenerImplementation;
import com.facebook.messaging.composer.ComposerBarEditorActionBarContainerView;
import com.facebook.messaging.composer.OneLineComposerView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbLinearLayout;
import com.facebook.widget.OverlayLayout;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.6c5 */
/* loaded from: classes4.dex */
public final class C137316c5 {
    public C137526cQ A00;
    public InterfaceC187048r6 A01;
    public ThreadKey A02;
    public ThreadViewColorScheme A03;
    public Context A04;
    public FbUserSession A05;
    public C137916d8 A06;
    public C209609xw A07;
    public final C0M4 A08;
    public final C0M4 A09;

    public C137316c5(FbUserSession fbUserSession, Context context) {
        this.A04 = context;
        this.A09 = new C27801Bb(context, 49494);
        Integer num = C1C7.A00;
        this.A08 = new C29931Lm(fbUserSession, 66124);
        this.A05 = fbUserSession;
    }

    public static C137916d8 A00(C137316c5 c137316c5) {
        C137526cQ c137526cQ;
        C137916d8 c137916d8 = c137316c5.A06;
        if (c137916d8 != null || (c137526cQ = c137316c5.A00) == null) {
            return c137916d8;
        }
        C137916d8 c137916d8A00 = c137526cQ.A00();
        c137316c5.A06 = c137916d8A00;
        return c137916d8A00;
    }

    /* JADX WARN: Finally extract failed */
    public static void A01(C137316c5 c137316c5, Integer num, boolean z) throws Resources.NotFoundException {
        ThreadThemeInfo threadThemeInfoBIk;
        C133736Py c133736Py;
        Integer num2;
        ThreadCustomization threadCustomization;
        ThreadThemeInfo threadThemeInfo;
        AnonymousClass463 anonymousClass463 = (AnonymousClass463) c137316c5.A08.get();
        FbUserSession fbUserSession = c137316c5.A05;
        if (anonymousClass463.A0M(fbUserSession)) {
            ((C133746Pz) c137316c5.A09.get()).A02(new C152387Av(2132034766));
            return;
        }
        C137916d8 c137916d8A00 = A00(c137316c5);
        if (c137916d8A00 != null) {
            C209609xw c209609xw = c137316c5.A07;
            if (c209609xw == null) {
                c209609xw = (C209609xw) C272118f.A01(69370);
                c137316c5.A07 = c209609xw;
            }
            c209609xw.A02(false);
            InterfaceC187048r6 interfaceC187048r6 = c137316c5.A01;
            ThreadCustomization threadCustomizationAiP = interfaceC187048r6 == null ? ThreadCustomization.A03 : interfaceC187048r6.AiP();
            if (interfaceC187048r6 == null) {
                C56762gV c56762gV = InterfaceC56752gU.A00;
                threadThemeInfoBIk = C56762gV.A00;
            } else {
                threadThemeInfoBIk = interfaceC187048r6.BIk();
            }
            ThreadKey threadKey = c137316c5.A02;
            ThreadViewColorScheme threadViewColorScheme = c137316c5.A03;
            C18O.A1M(fbUserSession, 0, threadThemeInfoBIk);
            if (c137916d8A00.A0J || c137916d8A00.A03 == null) {
                return;
            }
            c137916d8A00.A0J = true;
            c137916d8A00.A0I = false;
            c137916d8A00.A07 = threadKey;
            c137916d8A00.A0B = threadThemeInfoBIk;
            c137916d8A00.A08 = threadCustomizationAiP;
            c137916d8A00.A09 = threadViewColorScheme;
            c137916d8A00.A0E = num;
            if (c137916d8A00.A05 == null) {
                AbstractC90674Kz abstractC90674Kz = c137916d8A00.A0M;
                Context contextA0B = AbstractC93734aB.A0B(c137916d8A00.A0T);
                A62 a62 = (A62) abstractC90674Kz.A00(69550);
                c137916d8A00.A05 = a62;
                C24750yX.A0F(a62);
                a62.A09(contextA0B, new C21173ABd(fbUserSession, c137916d8A00), c137916d8A00.A0E);
            }
            A62 a622 = c137916d8A00.A05;
            C24750yX.A0F(a622);
            a622.A02 = threadKey;
            if (c137916d8A00.A03 == null) {
                throw AnonymousClass001.A0O();
            }
            c137916d8A00.A0S.get();
            C137936dA c137936dA = c137916d8A00.A03;
            C24750yX.A0F(c137936dA);
            ComposerBarEditorActionBarContainerView composerBarEditorActionBarContainerView = ((OneLineComposerView) c137936dA.A01.A0B).A0Z.A0N;
            c137916d8A00.A04 = new A5f(LayoutInflater.from(composerBarEditorActionBarContainerView.A03).inflate(C01932._name_removed__res_0x7f1e008e, (ViewGroup) composerBarEditorActionBarContainerView.A04, false), fbUserSession);
            c137916d8A00.A0Q.get();
            if (C157327Zo.A00(fbUserSession)) {
                A5f a5f = c137916d8A00.A04;
                C24750yX.A0F(a5f);
                a5f.A04(C137916d8.A06(c137916d8A00) ? C0RG.A0Y : C0RG.A00);
                A5f a5f2 = c137916d8A00.A04;
                C24750yX.A0F(a5f2);
                a5f2.A00 = new C206819rQ(fbUserSession, c137916d8A00);
            }
            A5f a5f3 = c137916d8A00.A04;
            if (a5f3 != null && (threadCustomization = c137916d8A00.A08) != null && (threadThemeInfo = c137916d8A00.A0B) != null) {
                ThreadKey threadKey2 = c137916d8A00.A07;
                ThreadViewColorScheme threadViewColorScheme2 = c137916d8A00.A09;
                a5f3.A02 = threadKey2;
                if (threadKey2 != null) {
                    a5f3.A09.CyA(threadKey2, threadCustomization, threadThemeInfo);
                }
                if (threadViewColorScheme2 != null) {
                    a5f3.A09.CxP(threadViewColorScheme2);
                }
                A5f.A02(a5f3, threadThemeInfo);
                A18 a18 = a5f3.A01;
                if (a18 != null) {
                    InterfaceC187048r6 interfaceC187048r62 = a18.A03;
                    interfaceC187048r62.Cy9(threadCustomization, threadThemeInfo);
                    if (threadViewColorScheme2 != null) {
                        interfaceC187048r62.CxP(threadViewColorScheme2);
                    }
                    A18.A00(fbUserSession, a18);
                }
            }
            C137936dA c137936dA2 = c137916d8A00.A03;
            C24750yX.A0F(c137936dA2);
            A5f a5f4 = c137916d8A00.A04;
            C24750yX.A0F(a5f4);
            View view = a5f4.A05;
            OneLineComposerView oneLineComposerView = (OneLineComposerView) c137936dA2.A01.A0B;
            oneLineComposerView.CxV(z ? C0RG.A0u : C0RG.A15);
            oneLineComposerView.DJ6();
            C865541d c865541d = oneLineComposerView.A0Z;
            ComposerBarEditorActionBarContainerView composerBarEditorActionBarContainerView2 = oneLineComposerView.A0Y;
            int width = ((composerBarEditorActionBarContainerView2.getWidth() - composerBarEditorActionBarContainerView2.A02) - composerBarEditorActionBarContainerView2.A01) + OneLineComposerView.A01(oneLineComposerView);
            ComposerBarEditorActionBarContainerView composerBarEditorActionBarContainerView3 = c865541d.A0N;
            composerBarEditorActionBarContainerView3.A04.addView(view);
            composerBarEditorActionBarContainerView3.A04.setVisibility(0);
            composerBarEditorActionBarContainerView3.A08.setVisibility(8);
            FbLinearLayout fbLinearLayout = composerBarEditorActionBarContainerView3.A0B;
            if (fbLinearLayout != null) {
                fbLinearLayout.setVisibility(8);
            }
            c865541d.A07(width);
            C137916d8.A03(fbUserSession, c137916d8A00);
            if (z) {
                C137916d8.A02(fbUserSession, c137916d8A00);
                c133736Py = (C133736Py) c137916d8A00.A0N.get();
                num2 = C0RG.A0C;
            } else {
                C209499xf c209499xf = c137916d8A00.A06;
                if (c209499xf != null || c137916d8A00.A0H) {
                    if (c209499xf != null) {
                    }
                    c133736Py = (C133736Py) c137916d8A00.A0N.get();
                    num2 = C0RG.A01;
                } else {
                    C4MP c4mp = (C4MP) c137916d8A00.A0P.get();
                    OverlayLayout overlayLayout = c137916d8A00.A0T;
                    C7Y3 c7y3 = new C7Y3(fbUserSession, c137916d8A00);
                    AbstractC272018e.A0F(c4mp);
                    try {
                        c209499xf = new C209499xf();
                        c209499xf.A04 = fbUserSession;
                        Context contextA0B2 = AbstractC93734aB.A0B(overlayLayout);
                        c209499xf.A06 = C273318u.A01(contextA0B2, 65720);
                        c209499xf.A05 = C27791Ba.A00(contextA0B2, 69378);
                        c209499xf.A09 = overlayLayout;
                        c209499xf.A08 = c7y3;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC272018e.A0D();
                        c137916d8A00.A06 = c209499xf;
                    } catch (Throwable th) {
                        AbstractC272018e.A0D();
                        throw th;
                    }
                }
                if (c137916d8A00.A04 != null) {
                    ((InterfaceC187048r6) C273418w.A0D(c209499xf.A06)).Cy9(threadCustomizationAiP, threadThemeInfoBIk);
                    if (threadViewColorScheme != null) {
                        ((InterfaceC187048r6) C273418w.A0D(c209499xf.A06)).CxP(threadViewColorScheme);
                    }
                    OverlayLayout overlayLayout2 = c137916d8A00.A0T;
                    Resources resources = overlayLayout2.getResources();
                    int dimensionPixelSize = c137916d8A00.A00 - (resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19001a) / 2);
                    C209499xf c209499xf2 = c137916d8A00.A06;
                    C24750yX.A0F(c209499xf2);
                    A5f a5f5 = c137916d8A00.A04;
                    C24750yX.A0F(a5f5);
                    View view2 = a5f5.A05;
                    int dimensionPixelSize2 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19001a);
                    int dimensionPixelSize3 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190092);
                    int[] iArr = new int[2];
                    view2.getLocationInWindow(iArr);
                    int[] iArr2 = new int[2];
                    overlayLayout2.getLocationInWindow(iArr2);
                    int i = ((iArr[1] - iArr2[1]) - dimensionPixelSize3) - dimensionPixelSize2;
                    FbUserSession fbUserSession2 = c209499xf2.A04;
                    if (c209499xf2.A07 == null) {
                        OverlayLayout overlayLayout3 = c209499xf2.A09;
                        C41681s6 c41681s6 = new C41681s6(overlayLayout3.getContext());
                        Resources resources2 = overlayLayout3.getResources();
                        c209499xf2.A02 = resources2.getDimensionPixelSize(C01882._name_removed__res_0x7f19001a);
                        c209499xf2.A01 = resources2.getDimensionPixelSize(C01882._name_removed__res_0x7f19000f);
                        int[] iArr3 = new int[2];
                        overlayLayout3.getLocationInWindow(iArr3);
                        c209499xf2.A03 = iArr3[1];
                        LithoView lithoView = new LithoView(c41681s6);
                        c209499xf2.A07 = lithoView;
                        int i2 = c209499xf2.A02;
                        overlayLayout3.addView(lithoView, new ViewGroup.LayoutParams(i2, i2));
                        LithoView lithoView2 = c209499xf2.A07;
                        C24750yX.A0F(lithoView2);
                        C209499xf.A00(fbUserSession2, lithoView2, c209499xf2, C0RG.A00);
                    }
                    LithoView lithoView3 = c209499xf2.A07;
                    C24750yX.A0F(lithoView3);
                    lithoView3.setX(dimensionPixelSize);
                    lithoView3.setY(i);
                    c209499xf2.A00 = i;
                    C209499xf.A00(fbUserSession2, lithoView3, c209499xf2, C0RG.A00);
                }
                c133736Py = (C133736Py) c137916d8A00.A0N.get();
                num2 = C0RG.A01;
            }
            c133736Py.A08(num2, c137916d8A00.A0E);
            A62 a623 = c137916d8A00.A05;
            C24750yX.A0F(a623);
            a623.A08();
            A5f a5f6 = c137916d8A00.A04;
            C24750yX.A0F(a5f6);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            Chronometer chronometer = a5f6.A06;
            if (chronometer != null) {
                if (C18N.A1X(C1CO.A08(), 36313055134751232L)) {
                    chronometer.setKeepScreenOn(true);
                }
                chronometer.setBase(jElapsedRealtime);
                chronometer.start();
            }
            c137916d8A00.A0A = null;
            View view3 = c137916d8A00.A02;
            if (view3 != null) {
                view3.clearFocus();
            }
            A1G a1g = C137916d8.A00(fbUserSession, c137916d8A00).A00.A00;
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = a1g.A09;
            c1ye.A05("messaging.audio.recording.VoiceClipRecordingListenerInterfaceSpec", "onRecordingStarted");
            try {
                try {
                    if (A1G.A00(a1g)) {
                        AbstractC93744aC.A1I(c1ye, "onRecordingStarted", atomicIntegerA15);
                        try {
                            InstructionsVoiceClipListenerImplementation instructionsVoiceClipListenerImplementation = a1g.A04;
                            EBB ebb = instructionsVoiceClipListenerImplementation.A04;
                            if (z) {
                                ebb.BSc("voice_clip");
                            } else {
                                ebb.CgE(instructionsVoiceClipListenerImplementation.A03, "voice_clip");
                            }
                        } catch (Exception e) {
                            throw e;
                        }
                    }
                    if (A1G.A01(a1g)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.audio.voiceclip.orientation.LockOrientationVoiceClipListener", "onRecordingStarted");
                        a1g.A05.A01.A02();
                        C18P.A18(c1ye);
                    }
                } finally {
                    C18P.A18(c1ye);
                }
            } finally {
                c1ye.A00();
            }
        }
    }

    public void A02() throws Resources.NotFoundException {
        A01(this, null, true);
        C137916d8 c137916d8A00 = A00(this);
        if (c137916d8A00 != null) {
            c137916d8A00.A0F = true;
            A5f a5f = c137916d8A00.A04;
            if (a5f != null) {
                a5f.A06(true);
            }
            FbUserSession fbUserSession = this.A05;
            C24750yX.A0G(fbUserSession, 0);
            C209499xf c209499xf = c137916d8A00.A06;
            if (c209499xf != null) {
                c209499xf.A01();
            }
            C137936dA c137936dA = c137916d8A00.A03;
            if (c137936dA != null) {
                c137936dA.A01();
            }
            ((C209609xw) c137916d8A00.A0O.get()).A02(true);
            c137916d8A00.A0G = C137916d8.A01(fbUserSession, c137916d8A00, true) != null;
        }
    }
}
