package p000X;

import android.content.Context;
import android.view.View;
import android.widget.Chronometer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.xapp.messaging.audio.waveforms.VoiceVisualizer;
import com.facebook.xapp.messaging.composer.audio.event.RequestPauseRecording;
import java.util.BitSet;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.8tN, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8tN extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;
    public C89744Gn A01;
    public C52052Sj A02;
    public C52052Sj A03;
    public C52052Sj A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C5NW A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C147186tn A06;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A07;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A08;

    public C8tN() {
        super("AudioWaveformComposerComponent");
    }

    public static C9JZ A05(C41681s6 c41681s6) {
        C8tN c8tN = new C8tN();
        C9JZ c9jz = new C9JZ(c8tN, c41681s6, 0, 0);
        c9jz.A03 = new String[]{"colorSchemeLayout", "fbUserSession", "mdsBoltTheme"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        c9jz.A02 = bitSetA1D;
        c9jz.A01 = c8tN;
        c9jz.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9jz;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C9QI();
    }

    @Override // p000X.AbstractC63432tz
    public Object A0o(C52052Sj c52052Sj, Object obj, Object[] objArr) {
        int i = c52052Sj.A02;
        if (i == -338849146) {
            C41681s6 c41681s6 = c52052Sj.A00;
            long j = ((C206489qo) obj).A00;
            AtomicReference atomicReference = ((C9QI) C1GB.A01(c41681s6).A00()).A00;
            C24750yX.A0G(atomicReference, 1);
            C8tQ c8tQ = (C8tQ) atomicReference.get();
            if (c8tQ != null) {
                c8tQ.A0G(j);
                return null;
            }
        } else if (i == 635550667) {
            C41681s6 c41681s62 = c52052Sj.A00;
            double d = ((C206499qp) obj).A00;
            AtomicReference atomicReference2 = ((C9QI) C1GB.A01(c41681s62).A00()).A00;
            C24750yX.A0G(atomicReference2, 1);
            C8tQ c8tQ2 = (C8tQ) atomicReference2.get();
            if (c8tQ2 != null) {
                float fA00 = (float) AbstractC1520579m.A00(d);
                VoiceVisualizer voiceVisualizer = c8tQ2.A06;
                voiceVisualizer.A0D.clear();
                voiceVisualizer.A02(fA00);
                c8tQ2.A09.add(Float.valueOf(fA00));
                return null;
            }
        } else if (i == 2081625866) {
            C41681s6 c41681s63 = c52052Sj.A00;
            C4BA c4ba = c52052Sj.A01;
            Integer num = ((C206469qm) obj).A00;
            FbUserSession fbUserSession = ((C8tN) c4ba).A00;
            AtomicReference atomicReference3 = ((C9QI) C1GB.A01(c41681s63).A00()).A00;
            C24750yX.A0H(fbUserSession, 1, atomicReference3);
            C8tQ c8tQ3 = (C8tQ) atomicReference3.get();
            if (c8tQ3 != null && num != null) {
                switch (num.intValue()) {
                    case 0:
                    case 1:
                        c8tQ3.A0C = false;
                        c8tQ3.A02.setKeepScreenOn(true);
                        break;
                    case 2:
                        c8tQ3.A0C = false;
                        c8tQ3.A02.setKeepScreenOn(false);
                        c8tQ3.A07 = C9YV.A05;
                        C8tQ.A00(fbUserSession, c8tQ3);
                        break;
                    case 3:
                        c8tQ3.A0C = false;
                        c8tQ3.A02.setKeepScreenOn(false);
                        VoiceVisualizer voiceVisualizer2 = c8tQ3.A06;
                        voiceVisualizer2.A0C.clear();
                        voiceVisualizer2.clearAnimation();
                        voiceVisualizer2.A0D.clear();
                        c8tQ3.A09.clear();
                        c8tQ3.A0G(0L);
                        c8tQ3.A07 = C9YV.A03;
                        C8tQ.A01(fbUserSession, c8tQ3);
                        break;
                    case 4:
                        c8tQ3.A0F();
                        break;
                    case 5:
                        c8tQ3.A0C = false;
                        RequestPauseRecording requestPauseRecording = RequestPauseRecording.A04;
                        C89744Gn c89744Gn = c8tQ3.A03;
                        if (c89744Gn != null) {
                            C170877yM.A00(c89744Gn, requestPauseRecording);
                        }
                        AbstractC165627oS.A0I(c8tQ3.A06).setDuration(150L).setListener(new C99K(c8tQ3, c8tQ3.A09, 1)).start();
                        c8tQ3.A07 = C9YV.A05;
                        C8tQ.A04(c8tQ3);
                        C8tQ.A00(fbUserSession, c8tQ3);
                        break;
                    case 6:
                        c8tQ3.A0C = false;
                        c8tQ3.A0B = true;
                        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(c8tQ3.getContext());
                        C8tQ.A04(c8tQ3);
                        C8tQ.A01(fbUserSessionA0G, c8tQ3);
                        break;
                    case 7:
                        c8tQ3.A0C = false;
                        c8tQ3.A0B = false;
                        C8tQ.A04(c8tQ3);
                        C8tQ.A01(fbUserSession, c8tQ3);
                        break;
                    case 8:
                        c8tQ3.A0C = true;
                        break;
                }
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public void A0q(C41681s6 c41681s6, C44501xT c44501xT) {
        C52052Sj c52052Sj = this.A02;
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
    public void A0s(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C89744Gn c89744Gn;
        C8tQ c8tQ = (C8tQ) obj;
        C24750yX.A0I(c41681s6, c8tQ);
        C1GB c1gb = c41681s6.A02;
        if (c1gb == null || (c89744Gn = ((C8tN) c1gb).A01) == null) {
            return;
        }
        c8tQ.A03 = c89744Gn;
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C9QI c9qi = (C9QI) C1GB.A01(c41681s6).A00();
        C8tQ c8tQ = (C8tQ) obj;
        FbUserSession fbUserSession = this.A00;
        C147186tn c147186tn = this.A06;
        boolean z = this.A07;
        AtomicReference atomicReference = c9qi.A00;
        C18P.A1I(c8tQ, fbUserSession);
        AbstractC165617oR.A1U(c147186tn, 5, atomicReference);
        if (c8tQ.A0A != z) {
            c8tQ.A0A = z;
            C8tQ.A03(c8tQ);
        }
        c8tQ.A08 = c147186tn;
        InterfaceC22548AnS interfaceC22548AnS = c147186tn.A03;
        C24750yX.A0K(interfaceC22548AnS, "null cannot be cast to non-null type com.facebook.xapp.bolt.theme.mds.MdsBoltTheme");
        c8tQ.A05 = (C5NW) interfaceC22548AnS;
        C8tQ.A04(c8tQ);
        C8tQ.A01(fbUserSession, c8tQ);
        C8tQ.A02(c8tQ);
        atomicReference.set(c8tQ);
    }

    @Override // p000X.AbstractC63432tz
    public void A0u(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C8tQ c8tQ = (C8tQ) obj;
        boolean z = this.A08;
        C24750yX.A0G(c8tQ, 1);
        c8tQ.A03 = null;
        if (z || c8tQ.A0C) {
            return;
        }
        VoiceVisualizer voiceVisualizer = c8tQ.A06;
        voiceVisualizer.A0C.clear();
        voiceVisualizer.clearAnimation();
        voiceVisualizer.A0D.clear();
        c8tQ.A09.clear();
        c8tQ.A0G(0L);
    }

    @Override // p000X.AbstractC63432tz
    public void A0v(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        AtomicReference atomicReference = ((C9QI) C1GB.A01(c41681s6).A00()).A00;
        C24750yX.A0G(atomicReference, 2);
        atomicReference.set(null);
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        ((C9QI) abstractC64162vT).A00 = new AtomicReference();
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                C8tN c8tN = (C8tN) c1gb;
                if (this.A07 == c8tN.A07) {
                    C147186tn c147186tn = this.A06;
                    C147186tn c147186tn2 = c8tN.A06;
                    if (c147186tn != null) {
                        if (c147186tn.equals(c147186tn2)) {
                        }
                    } else if (c147186tn2 != null) {
                        return false;
                    }
                    FbUserSession fbUserSession = this.A00;
                    FbUserSession fbUserSession2 = c8tN.A00;
                    if (fbUserSession != null) {
                        if (!fbUserSession.equals(fbUserSession2)) {
                            return false;
                        }
                    } else if (fbUserSession2 != null) {
                        return false;
                    }
                    if (this.A08 == c8tN.A08) {
                        C5NW c5nw = this.A05;
                        C5NW c5nw2 = c8tN.A05;
                        if (c5nw != null) {
                            if (!c5nw.equals(c5nw2)) {
                                return false;
                            }
                        } else if (c5nw2 != null) {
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
    public EnumC472725y getMountType() {
        return EnumC472725y.VIEW;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        C24750yX.A0G(context, 0);
        C8tQ c8tQ = new C8tQ(context);
        c8tQ.A09 = AnonymousClass001.A0t();
        C9YV c9yv = C9YV.A03;
        c8tQ.A07 = c9yv;
        c8tQ.A01 = View.inflate(context, C01932._name_removed__res_0x7f1e008e, c8tQ);
        c8tQ.A06 = (VoiceVisualizer) AbstractC07540Bh.A02(c8tQ, R.id._name_removed__res_0x7f0b0173);
        c8tQ.A04 = (LithoView) AbstractC07540Bh.A02(c8tQ, R.id._name_removed__res_0x7f0b0170);
        Chronometer chronometer = (Chronometer) AbstractC07540Bh.A02(c8tQ, R.id._name_removed__res_0x7f0b0172);
        c8tQ.A02 = chronometer;
        chronometer.setImportantForAccessibility(2);
        c8tQ.A07 = c9yv;
        C8tQ.A03(c8tQ);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c8tQ;
    }
}
