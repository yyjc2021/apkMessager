package p000X;

import com.facebook.privacy.e2ee.KeyPairVersion;
import java.util.Map;

/* loaded from: classes11.dex */
public abstract class TH1 {
    public UCH A00;
    public UCH A01;
    public Map A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;

    public static final void A00(AbstractC57098Sdp abstractC57098Sdp, TH1 th1, S7C s7c, int i) {
        long jA08;
        boolean z;
        int iA0Z;
        long jA0H = AbstractC56224RyX.A0H(i);
        long j = jA0H << 32;
        loop0: while (true) {
            jA08 = j | (jA0H & KeyPairVersion.UINT32MAX);
            do {
                z = th1 instanceof S70;
                if (z) {
                    S7F s7fA0j = s7c.A0j();
                    C24750yX.A0F(s7fA0j);
                    long j2 = s7fA0j.A00;
                    jA08 = C58570TUn.A02(AbstractC56226RyZ.A0S((int) (j2 >> 32), (int) (j2 & KeyPairVersion.UINT32MAX)), jA08);
                } else {
                    jA08 = S7C.A08(s7c, jA08);
                }
                s7c = s7c.A08;
                C24750yX.A0F(s7c);
                if (C24750yX.areEqual(s7c, th1.A00.AtB())) {
                    break loop0;
                }
            } while (!th1.A01(s7c).containsKey(abstractC57098Sdp));
            if (z) {
                S7F s7fA0j2 = s7c.A0j();
                C24750yX.A0F(s7fA0j2);
                iA0Z = s7fA0j2.A0Z(abstractC57098Sdp);
            } else {
                iA0Z = s7c.A0Z(abstractC57098Sdp);
            }
            jA0H = AbstractC56224RyX.A0H(iA0Z);
            j = jA0H << 32;
        }
        int iRound = Math.round(Float.intBitsToFloat((int) (abstractC57098Sdp instanceof C56438S6n ? jA08 & KeyPairVersion.UINT32MAX : jA08 >> 32)));
        Map map = th1.A02;
        if (map.containsKey(abstractC57098Sdp)) {
            iRound = AnonymousClass001.A01(abstractC57098Sdp.A00.invoke(Integer.valueOf(AnonymousClass001.A01(C0NO.A0H(abstractC57098Sdp, map))), Integer.valueOf(iRound)));
        }
        C18N.A1N(abstractC57098Sdp, map, iRound);
    }

    public Map A01(S7C s7c) {
        InterfaceC60141UAh interfaceC60141UAhA0b;
        if (this instanceof S70) {
            S7F s7fA0j = s7c.A0j();
            C24750yX.A0F(s7fA0j);
            interfaceC60141UAhA0b = s7fA0j.A0b();
        } else {
            interfaceC60141UAhA0b = s7c.A0b();
        }
        return interfaceC60141UAhA0b.AYY();
    }

    public final void A02() {
        this.A03 = true;
        UCH uch = this.A00;
        UCH uchB4P = uch.B4P();
        if (uchB4P != null) {
            if (this.A05) {
                uch.CrO();
            }
            if (this.A04) {
                uch.requestLayout();
            }
            uchB4P.AYX().A02();
        }
    }

    public final void A03() {
        Map map = this.A02;
        map.clear();
        UCH uch = this.A00;
        uch.AVF(U3P.A00(this, 23));
        map.putAll(A01(uch.AtB()));
        this.A03 = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0009  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A04() {
        boolean z;
        TH1 th1AYX;
        TH1 th1AYX2;
        if (!this.A05) {
            z = this.A04;
        }
        UCH uch = this.A00;
        if (!z) {
            UCH uchB4P = uch.B4P();
            if (uchB4P == null) {
                return;
            }
            uch = uchB4P.AYX().A01;
            if (uch != null) {
                TH1 th1AYX3 = uch.AYX();
                if (!th1AYX3.A05 && !th1AYX3.A04) {
                    UCH uch2 = this.A01;
                    if (uch2 == null) {
                        return;
                    }
                    TH1 th1AYX4 = uch2.AYX();
                    if (th1AYX4.A05 || th1AYX4.A04) {
                        return;
                    }
                    UCH uchB4P2 = uch2.B4P();
                    if (uchB4P2 != null && (th1AYX2 = uchB4P2.AYX()) != null) {
                        th1AYX2.A04();
                    }
                    UCH uchB4P3 = uch2.B4P();
                    uch = (uchB4P3 == null || (th1AYX = uchB4P3.AYX()) == null) ? null : th1AYX.A01;
                }
            }
        }
        this.A01 = uch;
    }
}
