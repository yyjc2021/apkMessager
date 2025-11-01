package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.montage.composer.MontageComposerFragment;
import com.facebook.messaging.montage.composer.art.circularpicker.CircularArtPickerView;
import com.facebook.messaging.montage.model.art.ArtItem;
import com.facebook.messaging.photos.editing.layer.Layer;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.Jm3 */
/* loaded from: classes8.dex */
public final class C41701Jm3 {
    public FbUserSession A00;
    public C42041JuR A01;
    public C40903JXg A02;
    public C40653JMv A03;
    public JVX A04;
    public InterfaceC44288Ku9 A05;
    public InterfaceC44556Kyc A06;
    public InterfaceC44289KuA A07;
    public InterfaceC36407HRh A08;
    public InterfaceC44293KuE A09;

    public static final boolean A00(C41701Jm3 c41701Jm3) {
        InterfaceC44556Kyc interfaceC44556Kyc = c41701Jm3.A06;
        int iB5O = interfaceC44556Kyc.B5O();
        if (iB5O == 1 || iB5O == 2) {
            interfaceC44556Kyc.D2l(4);
        }
        C42041JuR c42041JuR = c41701Jm3.A01;
        if (c42041JuR.A15()) {
            return true;
        }
        if (c41701Jm3.A07.BYg() && !c41701Jm3.A08.Ba8()) {
            return C42349K4c.A0P(c41701Jm3.A03.A00);
        }
        c42041JuR.A0i();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A01(C41701Jm3 c41701Jm3, Integer num) {
        boolean z;
        C42041JuR c42041JuR = c41701Jm3.A01;
        boolean zA10 = c42041JuR.A10();
        C40903JXg c40903JXg = c41701Jm3.A02;
        C6HZ c6hzA00 = c40903JXg.A00();
        C6HZ c6hz = C6HZ.A02;
        boolean z2 = false;
        if (c6hzA00 == c6hz) {
            z = c41701Jm3.A08.BWd();
        }
        if (zA10 || (z && c41701Jm3.A05.Ahb() != EnumC131556Ha.A06)) {
            z2 = true;
            if (C6HZ.A06 == c40903JXg.A00()) {
                c42041JuR.A0i();
                return true;
            }
            CircularArtPickerView circularArtPickerView = c42041JuR.A0V;
            if (circularArtPickerView != null && circularArtPickerView.getVisibility() == 0) {
                c42041JuR.A0V.A0U();
            }
            C40994JaO c40994JaO = c42041JuR.A0n;
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator it = c40994JaO.A06.iterator();
            while (it.hasNext()) {
                Layer layerA0w = AbstractC36435HSq.A0w(it);
                ArtItem artItem = layerA0w.A06;
                if (artItem == null || artItem.A03 != null) {
                    arrayListA0t.add(layerA0w);
                }
            }
            Iterator it2 = arrayListA0t.iterator();
            while (it2.hasNext()) {
                c40994JaO.A06(AbstractC36435HSq.A0w(it2));
            }
        }
        if (c40903JXg.A01() == C6HV.A03) {
            c42041JuR.A0X();
        }
        if (!C6HW.A03(c40903JXg.A01()) || ((c40903JXg.A00() != c6hz && c40903JXg.A00() != C6HZ.A06) || !C6HW.A02(c40903JXg.A01()))) {
            if (c40903JXg.A00() != C6HZ.A04) {
                if (!z2) {
                    C42349K4c c42349K4c = c41701Jm3.A04.A00;
                    CallerContext callerContext = C42349K4c.A1j;
                    c42349K4c.A1D.A0z();
                    return true;
                }
            } else if (!z2) {
                C42349K4c c42349K4c2 = c40903JXg.A00;
                CallerContext callerContext2 = C42349K4c.A1j;
                C41977Jt8 c41977Jt8 = c42349K4c2.A1G;
                if (c41977Jt8.A03() != null && c41977Jt8.A04() != c42349K4c2.A0R()) {
                    if (num == C0RG.A01 && C6HZ.A06 != c40903JXg.A00()) {
                        C42349K4c c42349K4c3 = c41701Jm3.A04.A00;
                        C1CI c1ci = (C1CI) c42349K4c3.A0A.get();
                        final MontageComposerFragment montageComposerFragment = c42349K4c3.A1D;
                        montageComposerFragment.getClass();
                        c1ci.A08(new Runnable() { // from class: X.KRm
                            public static final String __redex_internal_original_name = "MontageComposerController$OnBackPressedListener$$ExternalSyntheticLambda0";

                            @Override // java.lang.Runnable
                            public final void run() {
                                montageComposerFragment.A0z();
                            }
                        }, 200L);
                        return true;
                    }
                }
            }
            return z2;
        }
        c41701Jm3.A04.A00.A0b(true);
        return true;
    }

    public boolean A02() {
        boolean zA01;
        InterfaceC44556Kyc interfaceC44556Kyc = this.A06;
        int iB5O = interfaceC44556Kyc.B5O();
        boolean z = true;
        if (iB5O != 1 && iB5O != 2) {
            z = false;
        }
        if (z) {
            C42349K4c c42349K4c = this.A04.A00;
            C41977Jt8 c41977Jt8 = c42349K4c.A1G;
            if (c41977Jt8 != null && c41977Jt8.A04() == C6HZ.A02) {
                C41910JrZ.A00(c42349K4c).A1X();
            }
            interfaceC44556Kyc.D2l(4);
            this.A04.A00.A0V();
        } else {
            if (this.A09.BYH()) {
                zA01 = A00(this);
            } else {
                C42041JuR c42041JuR = this.A01;
                if (C42041JuR.A02(c42041JuR) != null) {
                    C40903JXg c40903JXg = this.A02;
                    if (c40903JXg.A00() == C6HZ.A04 && c40903JXg.A01() == C6HV.A0Y) {
                        c42041JuR.A0d();
                        if (A01(this, C0RG.A00)) {
                            return true;
                        }
                    }
                }
                if (!this.A01.A15() && !this.A04.A00()) {
                    zA01 = A01(this, C0RG.A00);
                }
            }
            if (!zA01) {
                C42349K4c.A0A(this.A04.A00);
                return false;
            }
        }
        return true;
    }
}
