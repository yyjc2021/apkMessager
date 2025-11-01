package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.audio.playback.view.AudioPlayerWaveformBubbleView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.widget.FbImageView;
import com.facebook.xapp.messaging.audio.waveforms.VoiceVisualizer;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.9Pq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C196979Pq extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A02;
    public C52052Sj A03;
    public C52052Sj A04;
    public C52052Sj A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MediaResource A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C137926d9 A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C207779tY A09;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public A2I A0A;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EnumC139026fD A0B;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0C;

    public C196979Pq() {
        super("RecordingControlsWaveform");
    }

    public static void A05(C41681s6 c41681s6, C57162hE c57162hE, boolean z) {
        C52052Sj eventTrigger = C1GB.getEventTrigger(c41681s6, 1998489358, c57162hE);
        if (eventTrigger != null) {
            C206479qn c206479qn = new C206479qn();
            c206479qn.A00 = z;
            AbstractC165617oR.A1N(eventTrigger, c206479qn);
        }
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C9QT();
    }

    @Override // p000X.AbstractC63432tz
    public Object A0o(C52052Sj c52052Sj, Object obj, Object[] objArr) {
        int i = c52052Sj.A02;
        if (i == -1299219168) {
            C41681s6 c41681s6 = c52052Sj.A00;
            long j = ((C206489qo) obj).A00;
            AtomicReference atomicReference = ((C9QT) AbstractC165617oR.A0K(c41681s6)).A00;
            C24750yX.A0G(atomicReference, 1);
            AudioPlayerWaveformBubbleView audioPlayerWaveformBubbleView = (AudioPlayerWaveformBubbleView) atomicReference.get();
            if (audioPlayerWaveformBubbleView != null) {
                audioPlayerWaveformBubbleView.A0F(j);
                return null;
            }
        } else if (i == 928851057) {
            C41681s6 c41681s62 = c52052Sj.A00;
            double d = ((C206499qp) obj).A00;
            AtomicReference atomicReference2 = ((C9QT) AbstractC165617oR.A0K(c41681s62)).A00;
            C24750yX.A0G(atomicReference2, 1);
            AudioPlayerWaveformBubbleView audioPlayerWaveformBubbleView2 = (AudioPlayerWaveformBubbleView) atomicReference2.get();
            if (audioPlayerWaveformBubbleView2 != null) {
                VoiceVisualizer voiceVisualizer = audioPlayerWaveformBubbleView2.A0F;
                voiceVisualizer.A0D.clear();
                voiceVisualizer.A02((float) AbstractC1520579m.A00(d));
                return null;
            }
        } else if (i == 1998489358) {
            C41681s6 c41681s63 = c52052Sj.A00;
            boolean z = ((C206479qn) obj).A00;
            c41681s63.A0I();
            if (c41681s63.A02 != null) {
                c41681s63.A0S(new C52122Sr(AbstractC93744aC.A1a(z), 0), "updateState:RecordingControlsWaveform.onUpdateAvatarAudioMessageEnabled");
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public void A0q(C41681s6 c41681s6, C44501xT c44501xT) {
        C52052Sj c52052Sj = this.A05;
        if (c52052Sj != null) {
            c52052Sj.A00 = c41681s6;
            c52052Sj.A01 = this;
            c44501xT.A02(c52052Sj);
        }
        C52052Sj c52052Sj2 = this.A04;
        if (c52052Sj2 != null) {
            c52052Sj2.A00 = c41681s6;
            c52052Sj2.A01 = this;
            c44501xT.A02(c52052Sj2);
        }
        C52052Sj c52052Sj3 = this.A03;
        if (c52052Sj3 != null) {
            c52052Sj3.A00 = c41681s6;
            c52052Sj3.A01 = this;
            c44501xT.A02(c52052Sj3);
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0r(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C44301x5 c44301x5, C49852Hm c49852Hm, int i, int i2) {
        C18O.A1M(c41681s6, 0, c44301x5);
        AbstractC53732aN.A05(c44301x5, i, i2, View.MeasureSpec.getSize(i), (int) AbstractC165607oQ.A09(c41681s6).getDimension(C01882._name_removed__res_0x7f190039));
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x012c  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) throws Resources.NotFoundException {
        InterfaceC56007RuB interfaceC56007RuB;
        VoiceVisualizer voiceVisualizer;
        View.OnTouchListener anonymousClass961;
        C9QT c9qt = (C9QT) AbstractC165617oR.A0K(c41681s6);
        AudioPlayerWaveformBubbleView audioPlayerWaveformBubbleView = (AudioPlayerWaveformBubbleView) obj;
        FbUserSession fbUserSession = this.A02;
        final A2I a2i = this.A0A;
        int i = this.A01;
        MigColorScheme migColorScheme = this.A06;
        EnumC139026fD enumC139026fD = this.A0B;
        C207779tY c207779tY = this.A09;
        MediaResource mediaResource = this.A07;
        int i2 = this.A00;
        C137926d9 c137926d9 = this.A08;
        boolean z = c9qt.A01;
        AtomicReference atomicReference = c9qt.A00;
        C18Q.A0W(audioPlayerWaveformBubbleView, fbUserSession, a2i);
        AbstractC93764aE.A14(migColorScheme, enumC139026fD, c207779tY);
        AbstractC165617oR.A1W(c137926d9, 10, atomicReference);
        a2i.A02 = audioPlayerWaveformBubbleView;
        VoiceVisualizer voiceVisualizer2 = audioPlayerWaveformBubbleView.A0F;
        if (voiceVisualizer2 != null) {
            a2i.A05 = new C8tL(fbUserSession, a2i.A0B, voiceVisualizer2);
        }
        a2i.A04 = enumC139026fD;
        a2i.A03 = c207779tY;
        AudioPlayerWaveformBubbleView audioPlayerWaveformBubbleView2 = a2i.A02;
        if (audioPlayerWaveformBubbleView2 != null) {
            audioPlayerWaveformBubbleView2.A0E.setOnClickListener(A8B.A00(a2i, 74));
        }
        AudioPlayerWaveformBubbleView audioPlayerWaveformBubbleView3 = a2i.A02;
        if (audioPlayerWaveformBubbleView3 != null) {
            final C8tL c8tL = a2i.A05;
            if (c8tL == null) {
                anonymousClass961 = new K0Y(2);
            } else {
                anonymousClass961 = new AnonymousClass961(1, c8tL, new GestureDetector(new AbstractC1932299r() { // from class: X.9CY
                    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
                    public boolean onDown(MotionEvent motionEvent) {
                        C54003QlR c54003QlR = a2i.A01;
                        if (c54003QlR == null) {
                            return false;
                        }
                        c8tL.A03(c54003QlR);
                        return true;
                    }

                    @Override // p000X.AbstractC1932299r, android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
                    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                        C24750yX.A0G(motionEvent2, 1);
                        A2I a2i2 = a2i;
                        C54003QlR c54003QlR = a2i2.A01;
                        if (c54003QlR == null) {
                            return false;
                        }
                        C8tL c8tL2 = c8tL;
                        AudioPlayerWaveformBubbleView audioPlayerWaveformBubbleView4 = a2i2.A02;
                        return c8tL2.A02(motionEvent2, audioPlayerWaveformBubbleView4 != null ? audioPlayerWaveformBubbleView4.getParent() : null, c54003QlR, null);
                    }
                }), a2i);
                a2i.A00 = anonymousClass961;
            }
            audioPlayerWaveformBubbleView3.setOnTouchListener(anonymousClass961);
        }
        AudioPlayerWaveformBubbleView audioPlayerWaveformBubbleView4 = a2i.A02;
        if (audioPlayerWaveformBubbleView4 != null) {
            audioPlayerWaveformBubbleView4.A00 = a2i.A0A;
        }
        if (a2i.A04 == EnumC139026fD.A05) {
            InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
            if (a2i.A0C) {
                boolean z2 = C18N.A1X(interfaceC90164IoA08, 36326094655478703L);
                int iBIn = migColorScheme.BIn();
                boolean zBooleanValue = Boolean.valueOf(z2).booleanValue();
                a2i.A06 = Integer.valueOf(i2);
                if (zBooleanValue) {
                    i2 = iBIn;
                }
                A2I.A00(fbUserSession, migColorScheme, a2i, i2, true);
                AudioPlayerWaveformBubbleView audioPlayerWaveformBubbleView5 = a2i.A02;
                if (audioPlayerWaveformBubbleView5 != null) {
                    FbImageView fbImageView = audioPlayerWaveformBubbleView5.A0E;
                    fbImageView.setVisibility(8);
                    fbImageView.requestLayout();
                }
                AudioPlayerWaveformBubbleView audioPlayerWaveformBubbleView6 = a2i.A02;
                if (audioPlayerWaveformBubbleView6 != null && (voiceVisualizer = audioPlayerWaveformBubbleView6.A0F) != null) {
                    voiceVisualizer.A0C.clear();
                }
                AudioPlayerWaveformBubbleView audioPlayerWaveformBubbleView7 = a2i.A02;
                if (audioPlayerWaveformBubbleView7 != null) {
                    audioPlayerWaveformBubbleView7.setProgress(1.0f);
                }
            }
        } else {
            InterfaceC90164Io interfaceC90164IoA082 = C1CO.A08();
            if (a2i.A0C) {
                boolean z3 = C18N.A1X(interfaceC90164IoA082, 36326094655478703L);
                int iBIn2 = migColorScheme.BIn();
                boolean zBooleanValue2 = Boolean.valueOf(z3).booleanValue();
                a2i.A06 = Integer.valueOf(i);
                if (zBooleanValue2) {
                    i = iBIn2;
                }
                A2I.A00(fbUserSession, migColorScheme, a2i, i, false);
            }
        }
        int iOrdinal = a2i.A04.ordinal();
        Integer num = iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 1 ? C0RG.A0N : C0RG.A0Y : C0RG.A0C : C0RG.A01;
        AudioPlayerWaveformBubbleView audioPlayerWaveformBubbleView8 = a2i.A02;
        if (audioPlayerWaveformBubbleView8 != null) {
            audioPlayerWaveformBubbleView8.A0H(fbUserSession, num);
        }
        if (mediaResource != null) {
            C54003QlR c54003QlR = a2i.A01;
            a2i.A03(mediaResource, (c54003QlR == null || (interfaceC56007RuB = c54003QlR.A02) == null) ? null : C18N.A0l(interfaceC56007RuB.getCurrentPosition()));
        }
        atomicReference.set(audioPlayerWaveformBubbleView);
        audioPlayerWaveformBubbleView.A0D.setVisibility(AbstractC165627oS.A01(z ? 1 : 0));
        audioPlayerWaveformBubbleView.A04 = c137926d9.A08 ? true : C18N.A1X(C1CO.A08(), 36318544102963134L);
    }

    @Override // p000X.AbstractC63432tz
    public void A0v(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        AtomicReference atomicReference = ((C9QT) AbstractC165617oR.A0K(c41681s6)).A00;
        C24750yX.A0G(atomicReference, 2);
        atomicReference.set(null);
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C9QT c9qt = (C9QT) abstractC64162vT;
        boolean z = this.A0C;
        AtomicReference atomicReference = new AtomicReference();
        c9qt.A01 = Boolean.valueOf(z).booleanValue();
        c9qt.A00 = atomicReference;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                C196979Pq c196979Pq = (C196979Pq) c1gb;
                C137926d9 c137926d9 = this.A08;
                C137926d9 c137926d92 = c196979Pq.A08;
                if (c137926d9 != null) {
                    if (c137926d9.equals(c137926d92)) {
                    }
                } else if (c137926d92 != null) {
                    return false;
                }
                if (this.A0C == c196979Pq.A0C && this.A00 == c196979Pq.A00) {
                    MigColorScheme migColorScheme = this.A06;
                    MigColorScheme migColorScheme2 = c196979Pq.A06;
                    if (migColorScheme != null) {
                        if (!migColorScheme.equals(migColorScheme2)) {
                            return false;
                        }
                    } else if (migColorScheme2 != null) {
                        return false;
                    }
                    A2I a2i = this.A0A;
                    A2I a2i2 = c196979Pq.A0A;
                    if (a2i != null) {
                        if (!a2i.equals(a2i2)) {
                            return false;
                        }
                    } else if (a2i2 != null) {
                        return false;
                    }
                    MediaResource mediaResource = this.A07;
                    MediaResource mediaResource2 = c196979Pq.A07;
                    if (mediaResource != null) {
                        if (!mediaResource.equals(mediaResource2)) {
                            return false;
                        }
                    } else if (mediaResource2 != null) {
                        return false;
                    }
                    if (this.A01 == c196979Pq.A01) {
                        FbUserSession fbUserSession = this.A02;
                        FbUserSession fbUserSession2 = c196979Pq.A02;
                        if (fbUserSession != null) {
                            if (!fbUserSession.equals(fbUserSession2)) {
                                return false;
                            }
                        } else if (fbUserSession2 != null) {
                            return false;
                        }
                        C207779tY c207779tY = this.A09;
                        C207779tY c207779tY2 = c196979Pq.A09;
                        if (c207779tY != null) {
                            if (!c207779tY.equals(c207779tY2)) {
                                return false;
                            }
                        } else if (c207779tY2 != null) {
                            return false;
                        }
                        EnumC139026fD enumC139026fD = this.A0B;
                        EnumC139026fD enumC139026fD2 = c196979Pq.A0B;
                        if (enumC139026fD != null) {
                            if (!enumC139026fD.equals(enumC139026fD2)) {
                                return false;
                            }
                        } else if (enumC139026fD2 != null) {
                            return false;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public EnumC472725y getMountType() {
        return EnumC472725y.VIEW;
    }

    @Override // p000X.C1GB
    public boolean isPureRender() {
        return true;
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        C24750yX.A0G(context, 0);
        return new AudioPlayerWaveformBubbleView(context, null, 0);
    }
}
