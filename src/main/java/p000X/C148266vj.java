package p000X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.activate.event.ActivateEvent;
import com.facebook.xapp.messaging.composer.activity.event.PauseActivityEvent;
import com.facebook.xapp.messaging.composer.activity.event.ResumeActivityEvent;
import com.facebook.xapp.messaging.composer.audio.event.ActivateAudio;
import com.facebook.xapp.messaging.composer.audio.event.RecordingTimeOut;
import com.facebook.xapp.messaging.composer.audio.event.RequestCancelRecording;
import com.facebook.xapp.messaging.composer.audio.event.RequestLockEvent;
import com.facebook.xapp.messaging.composer.audio.event.RequestPauseRecording;
import com.facebook.xapp.messaging.composer.audio.event.RequestPlaybackPause;
import com.facebook.xapp.messaging.composer.audio.event.RequestPlaybackPlay;
import com.facebook.xapp.messaging.composer.audio.event.RequestPreviewRecording;
import com.facebook.xapp.messaging.composer.audio.event.RequestRestartRecording;
import com.facebook.xapp.messaging.composer.audio.event.RequestResumeRecording;
import com.facebook.xapp.messaging.composer.audio.event.RequestSendRecording;
import com.facebook.xapp.messaging.composer.audio.event.RequestStartRecording;
import com.facebook.xapp.messaging.composer.audio.recordcontrols.fragments.BaseRecordingControlsDialogFragment;
import com.facebook.xapp.messaging.composer.audio.recordcontrols.fragments.XappRecordingControlsDialogFragment;
import com.facebook.xapp.messaging.composer.backpress.event.BackPressEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.thread.event.OnThreadClosedEvent;
import com.facebook.xapp.messaging.composer.userflow.event.ComposeMessageUserFlowEvent;
import com.google.common.base.Preconditions;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.6vj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C148266vj implements InterfaceC164527mK {
    public C0M4 A00;
    public HashSet A01;
    public boolean A02;
    public final int A03;
    public final FbUserSession A04;
    public final ThreadKey A05;
    public final C113775Vj A06;
    public final InterfaceC22258Aie A07;
    public final C137926d9 A08;
    public final InterfaceC164877mu A09;
    public final C146906tL A0A = new C146906tL();
    public final C148256vi A0B;
    public final InterfaceC90084Ig A0C;
    public final String A0D;
    public final boolean A0E;
    public final boolean A0F;

    public C148266vj(C148196vc c148196vc) {
        boolean z = c148196vc.A0B;
        Object objValueOf = Boolean.valueOf(z);
        Object obj = objValueOf;
        if (objValueOf != null) {
            this.A0F = z;
            this.A06 = c148196vc.A03;
            this.A07 = c148196vc.A04;
            InterfaceC164877mu interfaceC164877mu = c148196vc.A06;
            obj = interfaceC164877mu;
            if (interfaceC164877mu != null) {
                this.A09 = interfaceC164877mu;
                this.A0B = c148196vc.A07;
                String str = c148196vc.A09;
                obj = str;
                if (str != null) {
                    this.A0D = str;
                    this.A08 = c148196vc.A05;
                    int i = c148196vc.A00;
                    Object objValueOf2 = Integer.valueOf(i);
                    obj = objValueOf2;
                    if (objValueOf2 != null) {
                        this.A03 = i;
                        ThreadKey threadKey = c148196vc.A02;
                        obj = threadKey;
                        if (threadKey != null) {
                            this.A05 = threadKey;
                            this.A0C = c148196vc.A08;
                            FbUserSession fbUserSession = c148196vc.A01;
                            obj = fbUserSession;
                            if (fbUserSession != null) {
                                this.A04 = fbUserSession;
                                boolean z2 = c148196vc.A0A;
                                Object objValueOf3 = Boolean.valueOf(z2);
                                obj = objValueOf3;
                                if (objValueOf3 != null) {
                                    this.A0E = z2;
                                    this.A01 = null;
                                    return;
                                }
                            }
                        }
                    }
                }
            }
        }
        Preconditions.checkNotNull(obj);
        throw C0RU.createAndThrow();
    }

    private void A00(C137236bs c137236bs) {
        if (this.A02) {
            return;
        }
        C271918d c271918d = new C271918d(c137236bs.A00, 148421);
        this.A00 = c271918d;
        C139016fC c139016fC = (C139016fC) c271918d.get();
        InterfaceC164877mu interfaceC164877mu = this.A09;
        FbUserSession fbUserSession = this.A04;
        InterfaceC22258Aie interfaceC22258Aie = this.A07;
        C148256vi c148256vi = this.A0B;
        C113775Vj c113775Vj = this.A06;
        String str = this.A0D;
        boolean z = this.A0F;
        boolean z2 = this.A0E;
        int i = this.A03;
        C146906tL c146906tL = this.A0A;
        C139046fF c139046fF = AbstractC148206vd.A04;
        C24750yX.A0G(c139016fC, 1);
        C24750yX.A0G(interfaceC164877mu, 2);
        C24750yX.A0G(fbUserSession, 3);
        C24750yX.A0G(str, 7);
        C24750yX.A0G(c146906tL, 11);
        c146906tL.A00 = new C77v(fbUserSession, c113775Vj, interfaceC22258Aie, interfaceC164877mu, c139016fC, c137236bs, c148256vi, str, i, z, z2);
        this.A02 = true;
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A01;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSet2 = new HashSet(Arrays.asList(C75p.class, RequestPreviewRecording.class, PauseActivityEvent.class, OnThreadClosedEvent.class, RequestPlaybackPause.class, RequestStartRecording.class, RequestCancelRecording.class, BackPressEvent.class, RequestSendRecording.class, RecordingTimeOut.class, ActivateAudio.class, RequestRestartRecording.class, ActivateEvent.class, RequestLockEvent.class, ResumeActivityEvent.class, RequestPauseRecording.class, RequestPlaybackPlay.class, RequestResumeRecording.class));
        this.A01 = hashSet2;
        return hashSet2;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "AudioPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        ComposerEvent composerEventA00;
        InterfaceC164877mu interfaceC164877mu;
        Integer num;
        InterfaceC55960RtG interfaceC55960RtG;
        C0X0 c0x0BjJ;
        C0X0 c0x0BjJ2;
        C0X0 c0x0BjJ3;
        if (composerEvent instanceof ActivateAudio) {
            A00(c137236bs);
            AbstractC148206vd.A00(this.A04, (ActivateAudio) composerEvent, this.A08, (C70K) InterfaceC1518978u.A00(interfaceC1518978u, C70K.class), (C77v) this.A0A.A00, this.A09, (C139016fC) this.A00.get(), interfaceC1518978u, c137236bs);
            return;
        }
        if (!(composerEvent instanceof RequestCancelRecording)) {
            if (composerEvent instanceof RequestPreviewRecording) {
                A00(c137236bs);
                RequestPreviewRecording requestPreviewRecording = (RequestPreviewRecording) composerEvent;
                InterfaceC164877mu interfaceC164877mu2 = this.A09;
                InterfaceC22258Aie interfaceC22258Aie = this.A07;
                C137926d9 c137926d9 = this.A08;
                C148256vi c148256vi = this.A0B;
                InterfaceC90084Ig interfaceC90084Ig = this.A0C;
                ThreadKey threadKey = this.A05;
                C77v c77v = (C77v) this.A0A.A00;
                C139046fF c139046fF = AbstractC148206vd.A04;
                C24750yX.A0G(c137236bs, 0);
                C18Q.A0W(requestPreviewRecording, interfaceC1518978u, interfaceC164877mu2);
                C24750yX.A0G(c137926d9, 5);
                C18O.A1Q(threadKey, 8, c77v);
                if (interfaceC90084Ig == null || (c0x0BjJ2 = interfaceC90084Ig.BjJ()) == null) {
                    return;
                }
                FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(c137236bs.A00);
                long j = AbstractC148206vd.A00;
                MediaResource mediaResource = c77v.A01;
                EnumC139026fD enumC139026fD = requestPreviewRecording.A00;
                C24750yX.A0G(fbUserSessionA0M, 0);
                C24750yX.A0G(enumC139026fD, 11);
                C147186tn c147186tnA01 = InterfaceC1518978u.A01(interfaceC1518978u);
                C23929BRg c23929BRg = new C23929BRg(c147186tnA01.A00, c147186tnA01.A02, c147186tnA01.A03.CsH(C0RG.A0c), c147186tnA01.A01);
                Fragment fragmentA0a = c0x0BjJ2.A0a("XAPP_RECORDING_CONTROLS_DIALOG_FRAGMENT_TAG");
                if (fragmentA0a instanceof XappRecordingControlsDialogFragment) {
                    if (mediaResource != null) {
                        BaseRecordingControlsDialogFragment baseRecordingControlsDialogFragment = (BaseRecordingControlsDialogFragment) fragmentA0a;
                        baseRecordingControlsDialogFragment.A01 = mediaResource;
                        baseRecordingControlsDialogFragment.A1f().A03(mediaResource, null);
                        if (baseRecordingControlsDialogFragment.A1h(mediaResource)) {
                            baseRecordingControlsDialogFragment.A1e().A00();
                            return;
                        }
                        return;
                    }
                    return;
                }
                XappRecordingControlsDialogFragment xappRecordingControlsDialogFragment = new XappRecordingControlsDialogFragment();
                xappRecordingControlsDialogFragment.A06 = interfaceC1518978u;
                xappRecordingControlsDialogFragment.A07 = c137236bs;
                xappRecordingControlsDialogFragment.A01 = c23929BRg;
                xappRecordingControlsDialogFragment.A04 = interfaceC164877mu2;
                if (c148256vi != null) {
                    c148256vi.A06(fbUserSessionA0M, new AMK(xappRecordingControlsDialogFragment));
                }
                xappRecordingControlsDialogFragment.A08 = c148256vi;
                xappRecordingControlsDialogFragment.A03 = c137926d9;
                ((BaseRecordingControlsDialogFragment) xappRecordingControlsDialogFragment).A04 = c137926d9.A02(threadKey);
                xappRecordingControlsDialogFragment.A02 = threadKey;
                xappRecordingControlsDialogFragment.A05 = enumC139026fD;
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putLong("RECORDING_CONTROLS_DIALOG_FRAGMENT_RECORDING_LIMIT_KEY", j);
                bundleA0G.putParcelable("RECORDING_CONTROLS_DIALOG_FRAGMENT_MEDIA_RESOURCE_KEY", mediaResource);
                xappRecordingControlsDialogFragment.setArguments(bundleA0G);
                ((BaseRecordingControlsDialogFragment) xappRecordingControlsDialogFragment).A02 = interfaceC22258Aie;
                if (interfaceC22258Aie != null) {
                    interfaceC22258Aie.Bgr();
                }
                if (c0x0BjJ2.A1S()) {
                    return;
                }
                xappRecordingControlsDialogFragment.A0t(c0x0BjJ2, "XAPP_RECORDING_CONTROLS_DIALOG_FRAGMENT_TAG");
                return;
            }
            if (composerEvent instanceof RequestResumeRecording) {
                A00(c137236bs);
                FbUserSession fbUserSession = this.A04;
                C139016fC c139016fC = (C139016fC) this.A00.get();
                C139046fF c139046fF2 = AbstractC148206vd.A04;
                C24750yX.A0I(fbUserSession, c139016fC);
                C139016fC.A03(fbUserSession, SUP.A04, c139016fC);
                return;
            }
            if (composerEvent instanceof RequestPauseRecording) {
                A00(c137236bs);
                RequestPauseRecording requestPauseRecording = (RequestPauseRecording) composerEvent;
                C139016fC c139016fC2 = (C139016fC) this.A00.get();
                interfaceC164877mu = this.A09;
                FbUserSession fbUserSession2 = this.A04;
                C77v c77v2 = (C77v) this.A0A.A00;
                C139046fF c139046fF3 = AbstractC148206vd.A04;
                C24750yX.A0G(requestPauseRecording, 0);
                C18Q.A0J(1, c139016fC2, interfaceC164877mu, fbUserSession2, c77v2);
                if (!c77v2.A0B.get()) {
                    return;
                }
                c77v2.A0C.set(requestPauseRecording.shouldLaunchPreview);
                c139016fC2.A08(fbUserSession2);
                num = C0RG.A0C;
            } else {
                if (composerEvent instanceof RequestRestartRecording) {
                    A00(c137236bs);
                    C139016fC c139016fC3 = (C139016fC) this.A00.get();
                    FbUserSession fbUserSession3 = this.A04;
                    C139046fF c139046fF4 = AbstractC148206vd.A04;
                    C24750yX.A0I(c139016fC3, fbUserSession3);
                    c139016fC3.A07(fbUserSession3);
                    C139016fC.A03(fbUserSession3, SUP.A06, c139016fC3);
                    return;
                }
                if (composerEvent instanceof RequestSendRecording) {
                    A00(c137236bs);
                    C139016fC c139016fC4 = (C139016fC) this.A00.get();
                    C70K c70k = (C70K) InterfaceC1518978u.A00(interfaceC1518978u, C70K.class);
                    InterfaceC164877mu interfaceC164877mu3 = this.A09;
                    FbUserSession fbUserSession4 = this.A04;
                    InterfaceC90084Ig interfaceC90084Ig2 = this.A0C;
                    C113775Vj c113775Vj = this.A06;
                    C77v c77v3 = (C77v) this.A0A.A00;
                    C139046fF c139046fF5 = AbstractC148206vd.A04;
                    C24750yX.A0G(c139016fC4, 0);
                    AbstractC93764aE.A0k(1, c70k, interfaceC164877mu3, fbUserSession4);
                    C24750yX.A0G(c77v3, 7);
                    C24750yX.A0G(c137236bs, 8);
                    String strA0j = c77v3.A03;
                    if (strA0j == null) {
                        strA0j = AbstractC93744aC.A0j();
                    }
                    if (c113775Vj != null) {
                        c113775Vj.A01(15);
                    }
                    C24750yX.A0G(strA0j, 2);
                    c77v3.A03 = strA0j;
                    AnonymousClass813 anonymousClass813 = new AnonymousClass813();
                    anonymousClass813.A03("audio");
                    AtomicBoolean atomicBoolean = c77v3.A0C;
                    anonymousClass813.A04(atomicBoolean.get() ? AbstractC147366u7.A00(C0RG.A0N) : AbstractC148206vd.A03);
                    AbstractC93764aE.A0z(c137236bs, anonymousClass813, strA0j);
                    String str = c77v3.A03;
                    if (str != null) {
                        C154987Lt c154987Lt = new C154987Lt();
                        c154987Lt.A01(str.hashCode());
                        AbstractC167517se.A02(c137236bs, new C1513972o(c154987Lt));
                    }
                    if (interfaceC90084Ig2 != null && (c0x0BjJ = interfaceC90084Ig2.BjJ()) != null) {
                        Fragment fragmentA0a2 = c0x0BjJ.A0a("XAPP_RECORDING_CONTROLS_DIALOG_FRAGMENT_TAG");
                        if (fragmentA0a2 instanceof XappRecordingControlsDialogFragment) {
                            ((C09Z) fragmentA0a2).A10();
                        }
                    }
                    c139016fC4.A08(fbUserSession4);
                    if (atomicBoolean.get()) {
                        if (!C18N.A1X(AbstractC148206vd.A01, 36317410238411264L)) {
                            C139016fC.A03(fbUserSession4, SUP.A05, c139016fC4);
                        } else if (c139016fC4.A0C == C0RG.A01 && (interfaceC55960RtG = c139016fC4.A00) != null) {
                            interfaceC55960RtG.COT();
                        }
                        atomicBoolean.set(false);
                    } else {
                        C139016fC.A03(fbUserSession4, SUP.A05, c139016fC4);
                    }
                    C157867al c157867al = new C157867al(c70k);
                    c157867al.A05 = false;
                    interfaceC1518978u.Cvj(new C70K(c157867al));
                    AbstractC148206vd.A01(fbUserSession4, c70k, interfaceC164877mu3, c139016fC4, interfaceC1518978u);
                    return;
                }
                if (composerEvent instanceof RecordingTimeOut) {
                    A00(c137236bs);
                    C139016fC c139016fC5 = (C139016fC) this.A00.get();
                    FbUserSession fbUserSession5 = this.A04;
                    C77v c77v4 = (C77v) this.A0A.A00;
                    C139046fF c139046fF6 = AbstractC148206vd.A04;
                    C24750yX.A0G(c139016fC5, 0);
                    C24750yX.A0H(fbUserSession5, 1, c77v4);
                    c139016fC5.A08(fbUserSession5);
                    c77v4.A0C.set(true);
                    return;
                }
                if (composerEvent instanceof RequestPlaybackPlay) {
                    A00(c137236bs);
                    FbUserSession fbUserSession6 = this.A04;
                    C137926d9 c137926d92 = this.A08;
                    C77v c77v5 = (C77v) this.A0A.A00;
                    C139046fF c139046fF7 = AbstractC148206vd.A04;
                    AbstractC93764aE.A13(fbUserSession6, c137926d92, c77v5);
                    C148256vi c148256vi2 = c77v5.A08;
                    if (c148256vi2 != null) {
                        C6BA c6ba = C6BA.A01;
                        C24750yX.A0D(c6ba);
                        c148256vi2.A05(fbUserSession6, c6ba, c137926d92.A09);
                        return;
                    }
                    return;
                }
                if (composerEvent instanceof RequestPlaybackPause) {
                    A00(c137236bs);
                    C77v c77v6 = (C77v) this.A0A.A00;
                    C139046fF c139046fF8 = AbstractC148206vd.A04;
                    C24750yX.A0G(c77v6, 0);
                    C148256vi c148256vi3 = c77v6.A08;
                    if (c148256vi3 != null) {
                        c148256vi3.A03();
                        return;
                    }
                    return;
                }
                if ((composerEvent instanceof PauseActivityEvent) || (composerEvent instanceof OnThreadClosedEvent)) {
                    A00(c137236bs);
                    C70K c70k2 = (C70K) interfaceC1518978u.AW9(C70K.class);
                    C139046fF c139046fF9 = AbstractC148206vd.A04;
                    C24750yX.A0G(c137236bs, 0);
                    C24750yX.A0G(c70k2, 1);
                    if (c70k2.A05) {
                        AbstractC167517se.A02(c137236bs, RequestCancelRecording.A03);
                        return;
                    }
                    return;
                }
                if (composerEvent instanceof BackPressEvent) {
                    A00(c137236bs);
                    C139016fC c139016fC6 = (C139016fC) this.A00.get();
                    InterfaceC164877mu interfaceC164877mu4 = this.A09;
                    FbUserSession fbUserSession7 = this.A04;
                    C70K c70k3 = (C70K) interfaceC1518978u.AW9(C70K.class);
                    C139046fF c139046fF10 = AbstractC148206vd.A04;
                    C24750yX.A0G(c137236bs, 0);
                    C24750yX.A0G(c139016fC6, 2);
                    C24750yX.A0G(interfaceC164877mu4, 3);
                    C24750yX.A0G(fbUserSession7, 4);
                    C24750yX.A0G(c70k3, 5);
                    if (c70k3.A05) {
                        AbstractC148206vd.A01(fbUserSession7, c70k3, interfaceC164877mu4, c139016fC6, interfaceC1518978u);
                        AbstractC167517se.A00(c137236bs);
                        return;
                    }
                    return;
                }
                if (composerEvent instanceof RequestStartRecording) {
                    A00(c137236bs);
                    C139016fC c139016fC7 = (C139016fC) this.A00.get();
                    FbUserSession fbUserSession8 = this.A04;
                    InterfaceC22258Aie interfaceC22258Aie2 = this.A07;
                    C139046fF c139046fF11 = AbstractC148206vd.A04;
                    AbstractC93764aE.A13(c137236bs, c139016fC7, fbUserSession8);
                    AnonymousClass463 anonymousClass463 = (AnonymousClass463) C1C7.A02(null, fbUserSession8, 66124);
                    C133746Pz c133746Pz = (C133746Pz) AbstractC93744aC.A0c(c137236bs.A00, 1, 49494);
                    if (anonymousClass463.A0M(fbUserSession8)) {
                        c133746Pz.A02(new C152387Av(2132035675));
                        return;
                    }
                    AbstractC93754aD.A1I(c137236bs, C80L.A03);
                    C139016fC.A03(fbUserSession8, SUP.A06, c139016fC7);
                    if (interfaceC22258Aie2 != null) {
                        interfaceC22258Aie2.Bgl(C83W.CLICK, null);
                        return;
                    }
                    return;
                }
                if (composerEvent instanceof RequestLockEvent) {
                    A00(c137236bs);
                    C70K c70k4 = (C70K) InterfaceC1518978u.A00(interfaceC1518978u, C70K.class);
                    interfaceC164877mu = this.A09;
                    C139046fF c139046fF12 = AbstractC148206vd.A04;
                    C18P.A1I(c70k4, interfaceC164877mu);
                    if (!c70k4.A06) {
                        return;
                    }
                    C157867al c157867al2 = new C157867al(c70k4);
                    c157867al2.A06 = false;
                    interfaceC1518978u.Cvj(new C70K(c157867al2));
                    num = C0RG.A1G;
                } else {
                    if (composerEvent instanceof ActivateEvent) {
                        A00(c137236bs);
                        C139016fC c139016fC8 = (C139016fC) this.A00.get();
                        InterfaceC164877mu interfaceC164877mu5 = this.A09;
                        FbUserSession fbUserSession9 = this.A04;
                        C70K c70k5 = (C70K) interfaceC1518978u.AW9(C70K.class);
                        C139046fF c139046fF13 = AbstractC148206vd.A04;
                        C24750yX.A0G(c139016fC8, 1);
                        C24750yX.A0G(interfaceC164877mu5, 2);
                        C24750yX.A0G(fbUserSession9, 3);
                        C24750yX.A0G(c70k5, 4);
                        if (!c70k5.A05 || (interfaceC164877mu5 instanceof C146406sW)) {
                            return;
                        }
                        AbstractC148206vd.A01(fbUserSession9, c70k5, interfaceC164877mu5, c139016fC8, interfaceC1518978u);
                        c139016fC8.A00 = null;
                        return;
                    }
                    if (composerEvent instanceof ResumeActivityEvent) {
                        A00(c137236bs);
                        C70K c70k6 = (C70K) interfaceC1518978u.AW9(C70K.class);
                        C139046fF c139046fF14 = AbstractC148206vd.A04;
                        C24750yX.A0G(c137236bs, 0);
                        C24750yX.A0G(c70k6, 1);
                        if (!c70k6.A05) {
                            return;
                        } else {
                            composerEventA00 = C7VN.A00(C70K.class);
                        }
                    } else {
                        if (!(composerEvent instanceof C75p)) {
                            return;
                        }
                        A00(c137236bs);
                        InterfaceC164877mu interfaceC164877mu6 = this.A09;
                        C70K c70k7 = (C70K) InterfaceC1518978u.A00(interfaceC1518978u, C70K.class);
                        C75p c75p = (C75p) composerEvent;
                        C139046fF c139046fF15 = AbstractC148206vd.A04;
                        C24750yX.A0G(c137236bs, 0);
                        C18Q.A0W(interfaceC164877mu6, c70k7, c75p);
                        if (!(interfaceC164877mu6 instanceof C146406sW)) {
                            return;
                        }
                        String name = c75p.A00.getName();
                        Map map = C08O.A03;
                        if (!C24750yX.areEqual(name, AbstractC069208n.A00(C70K.class)) || !c70k7.A01.isEmpty()) {
                            return;
                        } else {
                            composerEventA00 = C72U.A00(c70k7, false);
                        }
                    }
                }
            }
            interfaceC164877mu.AAb(num);
            return;
        }
        A00(c137236bs);
        C139016fC c139016fC9 = (C139016fC) this.A00.get();
        InterfaceC164877mu interfaceC164877mu7 = this.A09;
        InterfaceC90084Ig interfaceC90084Ig3 = this.A0C;
        FbUserSession fbUserSession10 = this.A04;
        C70K c70k8 = (C70K) InterfaceC1518978u.A00(interfaceC1518978u, C70K.class);
        C139046fF c139046fF16 = AbstractC148206vd.A04;
        C24750yX.A0I(c137236bs, c139016fC9);
        C24750yX.A0G(interfaceC164877mu7, 3);
        AbstractC93754aD.A1M(fbUserSession10, c70k8);
        if (!c70k8.A05) {
            return;
        }
        if (interfaceC90084Ig3 != null && (c0x0BjJ3 = interfaceC90084Ig3.BjJ()) != null) {
            Fragment fragmentA0a3 = c0x0BjJ3.A0a("XAPP_RECORDING_CONTROLS_DIALOG_FRAGMENT_TAG");
            if (fragmentA0a3 instanceof XappRecordingControlsDialogFragment) {
                ((C09Z) fragmentA0a3).A10();
            }
        }
        AbstractC148206vd.A01(fbUserSession10, c70k8, interfaceC164877mu7, c139016fC9, interfaceC1518978u);
        composerEventA00 = new ComposeMessageUserFlowEvent(C80L.A03, C0RG.A01, C0RG.A00);
        AbstractC167517se.A02(c137236bs, composerEventA00);
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z) {
            return;
        }
        A00(c137236bs);
    }
}
