package com.facebook.xapp.messaging.composer.audio.recordcontrols.fragments;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import java.util.BitSet;
import p000X.A2I;
import p000X.AbstractC88894Cm;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C137236bs;
import p000X.C137926d9;
import p000X.C139046fF;
import p000X.C148256vi;
import p000X.C1GB;
import p000X.C209579xs;
import p000X.C21364AIu;
import p000X.C23929BRg;
import p000X.C24750yX;
import p000X.C41681s6;
import p000X.C9JH;
import p000X.C9Q6;
import p000X.EnumC139026fD;
import p000X.InterfaceC1518978u;
import p000X.InterfaceC164877mu;
import p000X.InterfaceC22258Aie;

/* loaded from: classes5.dex */
public final class XappRecordingControlsDialogFragment extends BaseRecordingControlsDialogFragment {
    public long A00;
    public C23929BRg A01;
    public ThreadKey A02;
    public C137926d9 A03;
    public InterfaceC164877mu A04;
    public EnumC139026fD A05;
    public InterfaceC1518978u A06;
    public C137236bs A07;
    public C148256vi A08;

    /* JADX WARN: Removed duplicated region for block: B:15:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x008e  */
    @Override // com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A1c(C41681s6 c41681s6) {
        C23929BRg c23929BRg;
        String str;
        C24750yX.A0G(c41681s6, 0);
        if (super.A03 == null) {
            EnumC139026fD enumC139026fDA1g = A1g();
            C209579xs c209579xs = new C209579xs();
            c209579xs.A01 = enumC139026fDA1g;
            super.A03 = c209579xs;
        }
        C139046fF c139046fF = super.A00;
        if (c139046fF == null) {
            C9JH c9jhA05 = C9Q6.A05(c41681s6);
            c9jhA05.A01.A00 = this.fbUserSession;
            c9jhA05.A02.set(4);
            MigColorScheme migColorSchemeA1U = A1U();
            C9Q6 c9q6 = c9jhA05.A01;
            c9q6.A07 = migColorSchemeA1U;
            BitSet bitSet = c9jhA05.A02;
            bitSet.set(2);
            c9q6.A0A = new C21364AIu(this);
            bitSet.set(1);
            c9jhA05.A01.A0B = A1e();
            c9jhA05.A02.set(8);
            A2I a2iA1f = A1f();
            C9Q6 c9q62 = c9jhA05.A01;
            c9q62.A0C = a2iA1f;
            BitSet bitSet2 = c9jhA05.A02;
            bitSet2.set(11);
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
                C137236bs c137236bs = this.A07;
                if (c137236bs == null) {
                    str = "composerContext";
                } else {
                    c9q63.A0D = c137236bs;
                    bitSet3.set(3);
                    InterfaceC164877mu interfaceC164877mu = this.A04;
                    str = "audioComposerViewProxy";
                    if (interfaceC164877mu != null) {
                        c9q63.A04 = interfaceC164877mu.BM4();
                        bitSet3.set(9);
                        c9q63.A05 = interfaceC164877mu.BM5();
                        bitSet3.set(10);
                        C137926d9 c137926d9 = this.A03;
                        if (c137926d9 != null) {
                            c9q63.A09 = c137926d9;
                            bitSet3.set(0);
                            c9q63.A06 = super.A04 ? super.A00 : null;
                            C139046fF c139046fF2 = super.A00;
                            c9q63.A0E = c139046fF2 != null ? c139046fF2.A09 : false;
                            AbstractC88894Cm.A05(bitSet3, c9jhA05.A03, 12);
                            c9jhA05.A0D();
                            C9Q6 c9q64 = c9jhA05.A01;
                            C24750yX.A0C(c9q64);
                            return c9q64;
                        }
                        str = "audioGatingConfig";
                    }
                }
            }
        } else {
            ThreadKey threadKey = this.A02;
            if (threadKey == null) {
                str = "threadKey";
            } else {
                c139046fF.A06 = threadKey;
                C9JH c9jhA052 = C9Q6.A05(c41681s6);
                c9jhA052.A01.A00 = this.fbUserSession;
                c9jhA052.A02.set(4);
                MigColorScheme migColorSchemeA1U2 = A1U();
                C9Q6 c9q65 = c9jhA052.A01;
                c9q65.A07 = migColorSchemeA1U2;
                BitSet bitSet4 = c9jhA052.A02;
                bitSet4.set(2);
                c9q65.A0A = new C21364AIu(this);
                bitSet4.set(1);
                c9jhA052.A01.A0B = A1e();
                c9jhA052.A02.set(8);
                A2I a2iA1f2 = A1f();
                C9Q6 c9q622 = c9jhA052.A01;
                c9q622.A0C = a2iA1f2;
                BitSet bitSet22 = c9jhA052.A02;
                bitSet22.set(11);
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
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.xapp.messaging.composer.audio.recordcontrols.fragments.BaseRecordingControlsDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-410875682);
        super.onDestroy();
        InterfaceC164877mu interfaceC164877mu = this.A04;
        if (interfaceC164877mu != null) {
            interfaceC164877mu.AAb(C0RG.A0j);
        }
        InterfaceC22258Aie interfaceC22258Aie = super.A02;
        if (interfaceC22258Aie != null) {
            interfaceC22258Aie.Bgq();
        }
        C0DX.A08(294241107, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(2104696781);
        A10();
        super.onPause();
        C0DX.A08(1852619870, iA02);
    }
}
