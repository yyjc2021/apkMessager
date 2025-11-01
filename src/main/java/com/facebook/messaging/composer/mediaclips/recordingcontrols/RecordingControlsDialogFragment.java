package com.facebook.messaging.composer.mediaclips.recordingcontrols;

import android.os.Bundle;
import android.view.View;
import android.widget.Chronometer;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.xapp.messaging.composer.audio.recordcontrols.fragments.BaseRecordingControlsDialogFragment;
import java.util.BitSet;
import p000X.A5f;
import p000X.A62;
import p000X.AbstractC165607oQ;
import p000X.AbstractC272018e;
import p000X.AbstractC88894Cm;
import p000X.AbstractC90674Kz;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C1071551n;
import p000X.C133736Py;
import p000X.C137916d8;
import p000X.C137926d9;
import p000X.C139046fF;
import p000X.C199429ba;
import p000X.C1GB;
import p000X.C205609pB;
import p000X.C209579xs;
import p000X.C209609xw;
import p000X.C21172ABc;
import p000X.C21362AIs;
import p000X.C23929BRg;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C41681s6;
import p000X.C9JH;
import p000X.C9Q6;
import p000X.EnumC139026fD;
import p000X.InterfaceC187048r6;
import p000X.InterfaceC22247AiR;

/* loaded from: classes5.dex */
public final class RecordingControlsDialogFragment extends BaseRecordingControlsDialogFragment {
    public AbstractC90674Kz A00;
    public C23929BRg A01;
    public C205609pB A02;
    public A62 A03;
    public C209609xw A04;
    public C137926d9 A05;
    public EnumC139026fD A06;
    public C133736Py A07;
    public final InterfaceC22247AiR A08 = new C21172ABc(this);

    /* JADX WARN: Removed duplicated region for block: B:17:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d8  */
    @Override // com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A1c(C41681s6 c41681s6) {
        C139046fF c139046fF;
        C23929BRg c23929BRg;
        String str;
        C24750yX.A0G(c41681s6, 0);
        this.A04 = (C209609xw) C272118f.A01(69370);
        C133736Py c133736Py = (C133736Py) AbstractC272018e.A05(69252);
        this.A07 = c133736Py;
        if (c133736Py != null) {
            c133736Py.Bgr();
        }
        super.A02 = this.A07;
        AbstractC165607oQ.A1O(c41681s6);
        A62 a62 = this.A03;
        if (a62 != null) {
            c139046fF = super.A00;
            if (c139046fF != null) {
                A62 a622 = this.A03;
                c139046fF.A06 = a622 != null ? a622.A02 : null;
            }
            if (super.A03 == null) {
                EnumC139026fD enumC139026fDA1g = A1g();
                C209579xs c209579xs = new C209579xs();
                c209579xs.A01 = enumC139026fDA1g;
                super.A03 = c209579xs;
            }
            C9JH c9jhA05 = C9Q6.A05(c41681s6);
            c9jhA05.A01.A00 = this.fbUserSession;
            c9jhA05.A02.set(4);
            MigColorScheme migColorSchemeA1U = A1U();
            C9Q6 c9q6 = c9jhA05.A01;
            c9q6.A07 = migColorSchemeA1U;
            BitSet bitSet = c9jhA05.A02;
            bitSet.set(2);
            c9q6.A0A = new C21362AIs(this);
            bitSet.set(1);
            c9jhA05.A01.A0C = A1f();
            c9jhA05.A02.set(11);
            C209579xs c209579xsA1e = A1e();
            C9Q6 c9q62 = c9jhA05.A01;
            c9q62.A0B = c209579xsA1e;
            BitSet bitSet2 = c9jhA05.A02;
            bitSet2.set(8);
            MediaResource mediaResource = super.A01;
            c9q62.A08 = mediaResource;
            bitSet2.set(6);
            boolean zA1h = A1h(mediaResource);
            C9Q6 c9q63 = c9jhA05.A01;
            c9q63.A0F = zA1h;
            BitSet bitSet3 = c9jhA05.A02;
            bitSet3.set(5);
            c23929BRg = this.A01;
            if (c23929BRg != null) {
                str = "recordControlsColorsConfig";
            } else {
                c9q63.A01 = c23929BRg;
                bitSet3.set(7);
                c9q63.A0D = null;
                bitSet3.set(3);
                c9q63.A04 = null;
                bitSet3.set(9);
                c9q63.A05 = null;
                bitSet3.set(10);
                c9q63.A06 = super.A04 ? super.A00 : null;
                C139046fF c139046fF2 = super.A00;
                c9q63.A0E = c139046fF2 != null ? c139046fF2.A09 : false;
                C137926d9 c137926d9 = this.A05;
                if (c137926d9 != null) {
                    c9q63.A09 = c137926d9;
                    bitSet3.set(0);
                    AbstractC88894Cm.A05(bitSet3, c9jhA05.A03, 12);
                    c9jhA05.A0D();
                    C9Q6 c9q64 = c9jhA05.A01;
                    C24750yX.A0C(c9q64);
                    return c9q64;
                }
                str = "audioGatingConfig";
            }
        } else {
            AbstractC90674Kz abstractC90674Kz = this.A00;
            if (abstractC90674Kz != null) {
                a62 = (A62) abstractC90674Kz.A00(69550);
                this.A03 = a62;
            }
            if (a62 != null) {
                InterfaceC22247AiR interfaceC22247AiR = this.A08;
                C24750yX.A0G(interfaceC22247AiR, 0);
                C199429ba c199429ba = a62.A01;
                if (c199429ba == null) {
                    str = "callback";
                } else {
                    c199429ba.A00.add(interfaceC22247AiR);
                    c139046fF = super.A00;
                    if (c139046fF != null) {
                    }
                    if (super.A03 == null) {
                    }
                    C9JH c9jhA052 = C9Q6.A05(c41681s6);
                    c9jhA052.A01.A00 = this.fbUserSession;
                    c9jhA052.A02.set(4);
                    MigColorScheme migColorSchemeA1U2 = A1U();
                    C9Q6 c9q65 = c9jhA052.A01;
                    c9q65.A07 = migColorSchemeA1U2;
                    BitSet bitSet4 = c9jhA052.A02;
                    bitSet4.set(2);
                    c9q65.A0A = new C21362AIs(this);
                    bitSet4.set(1);
                    c9jhA052.A01.A0C = A1f();
                    c9jhA052.A02.set(11);
                    C209579xs c209579xsA1e2 = A1e();
                    C9Q6 c9q622 = c9jhA052.A01;
                    c9q622.A0B = c209579xsA1e2;
                    BitSet bitSet22 = c9jhA052.A02;
                    bitSet22.set(8);
                    MediaResource mediaResource2 = super.A01;
                    c9q622.A08 = mediaResource2;
                    bitSet22.set(6);
                    boolean zA1h2 = A1h(mediaResource2);
                    C9Q6 c9q632 = c9jhA052.A01;
                    c9q632.A0F = zA1h2;
                    BitSet bitSet32 = c9jhA052.A02;
                    bitSet32.set(5);
                    c23929BRg = this.A01;
                    if (c23929BRg != null) {
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0043  */
    @Override // com.facebook.xapp.messaging.composer.audio.recordcontrols.fragments.BaseRecordingControlsDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onDestroy() {
        C205609pB c205609pB;
        String str;
        A62 a62;
        int iA02 = C0DX.A02(219053636);
        super.onDestroy();
        if (A1e().A01 == EnumC139026fD.A05 && (a62 = this.A03) != null) {
            a62.A06 = C0RG.A0C;
            A62.A01(a62);
        }
        A62 a622 = this.A03;
        if (a622 != null) {
            InterfaceC22247AiR interfaceC22247AiR = this.A08;
            C24750yX.A0G(interfaceC22247AiR, 0);
            C199429ba c199429ba = a622.A01;
            if (c199429ba == null) {
                str = "callback";
            } else {
                c199429ba.A00.remove(interfaceC22247AiR);
                c205609pB = this.A02;
                if (c205609pB == null) {
                    C137916d8 c137916d8 = c205609pB.A00;
                    A5f a5f = c137916d8.A04;
                    if (a5f != null) {
                        a5f.A04(C0RG.A0j);
                        A5f a5f2 = c137916d8.A04;
                        C24750yX.A0F(a5f2);
                        a5f2.A04 = true;
                        A5f.A01(a5f2);
                        InterfaceC187048r6 interfaceC187048r6 = a5f2.A09;
                        A5f.A02(a5f2, interfaceC187048r6.BIk());
                        Chronometer chronometer = a5f2.A06;
                        if (chronometer != null) {
                            chronometer.setTextColor(a5f2.A04 ? interfaceC187048r6.BOW() : -1);
                        }
                    }
                    C133736Py c133736Py = this.A07;
                    if (c133736Py != null) {
                        c133736Py.Bgq();
                    }
                    C0DX.A08(-75515300, iA02);
                    return;
                }
                str = "composerCallback";
            }
        } else {
            c205609pB = this.A02;
            if (c205609pB == null) {
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment, com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        A1d().A15(new C1071551n(this));
        A1d().A0z(this);
    }
}
