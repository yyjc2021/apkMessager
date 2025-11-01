package p000X;

import java.io.EOFException;

/* renamed from: X.R0f, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54311R0f implements InterfaceC55965RtN {
    public int A00;
    public int A01;
    public C132756Mc A02;
    public C6OJ A03;
    public InterfaceC55965RtN A04;
    public InterfaceC56081RvW A05;
    public boolean A06;
    public byte[] A07;
    public InterfaceC55784RpY A08;

    private void A00(int i) {
        byte[] bArr = this.A07;
        int length = bArr.length;
        int i2 = this.A00;
        if (length - i2 < i) {
            int i3 = this.A01;
            int i4 = i2 - i3;
            int iMax = Math.max(i4 * 2, i + i4);
            byte[] bArr2 = iMax <= length ? bArr : new byte[iMax];
            System.arraycopy(bArr, i3, bArr2, 0, i4);
            this.A01 = 0;
            this.A00 = i4;
            this.A07 = bArr2;
        }
    }

    @Override // p000X.InterfaceC55965RtN
    public /* synthetic */ void AQB(long j) {
    }

    @Override // p000X.InterfaceC55965RtN
    public void AVT(C132756Mc c132756Mc) {
        String str = c132756Mc.A0b;
        AbstractC116205dI.A01(str);
        AbstractC116205dI.A05(AnonymousClass001.A1P(AbstractC116985ea.A00(str), 3));
        if (!c132756Mc.equals(this.A02)) {
            this.A02 = c132756Mc;
            InterfaceC56081RvW interfaceC56081RvW = this.A05;
            this.A08 = interfaceC56081RvW.DEF(c132756Mc) ? interfaceC56081RvW.AIq(c132756Mc) : null;
        }
        InterfaceC55784RpY interfaceC55784RpY = this.A08;
        InterfaceC55965RtN interfaceC55965RtN = this.A04;
        if (interfaceC55784RpY != null) {
            C133136No c133136NoA0N = AbstractC50863Ofy.A0N(c132756Mc);
            c133136NoA0N.A02("application/x-media3-cues");
            c133136NoA0N.A0U = str;
            c133136NoA0N.A0P = Long.MAX_VALUE;
            c133136NoA0N.A06 = this.A05.AhR(c132756Mc);
            c132756Mc = AbstractC50863Ofy.A0O(c133136NoA0N);
        }
        interfaceC55965RtN.AVT(c132756Mc);
    }

    @Override // p000X.InterfaceC55965RtN
    public /* synthetic */ int CtI(InterfaceC55595RlI interfaceC55595RlI, int i, boolean z) {
        return CtO(interfaceC55595RlI, i, 0, z);
    }

    @Override // p000X.InterfaceC55965RtN
    public /* synthetic */ void CtJ(C6OJ c6oj, int i) {
        CtK(c6oj, i, 0);
    }

    @Override // p000X.InterfaceC55965RtN
    public void CtK(C6OJ c6oj, int i, int i2) {
        if (this.A08 == null) {
            this.A04.CtK(c6oj, i, i2);
            return;
        }
        A00(i);
        c6oj.A0a(this.A07, this.A00, i);
        this.A00 += i;
    }

    @Override // p000X.InterfaceC55965RtN
    public int CtO(InterfaceC55595RlI interfaceC55595RlI, int i, int i2, boolean z) throws EOFException {
        if (this.A08 == null) {
            return this.A04.CtO(interfaceC55595RlI, i, i2, z);
        }
        A00(i);
        int i3 = interfaceC55595RlI.read(this.A07, this.A00, i);
        if (i3 != -1) {
            this.A00 += i3;
            return i3;
        }
        if (z) {
            return -1;
        }
        throw AbstractC50863Ofy.A0c();
    }

    @Override // p000X.InterfaceC55965RtN
    public void CtS(C133386Oo c133386Oo, int i, int i2, int i3, long j) {
        if (this.A08 == null) {
            this.A04.CtS(c133386Oo, i, i2, i3, j);
            return;
        }
        AbstractC116205dI.A07(AnonymousClass001.A1T(c133386Oo), "DRM on subtitles is not supported");
        int i4 = (this.A00 - i3) - i2;
        try {
            InterfaceC55784RpY interfaceC55784RpY = this.A08;
            byte[] bArr = this.A07;
            interfaceC55784RpY.CgT(new C54219QyX(this, i, 0, j), C53427QGw.A01, bArr, i4, i2);
        } catch (RuntimeException e) {
            if (!this.A06) {
                throw e;
            }
            AbstractC116545dq.A06("SubtitleTranscodingTO", "Parsing subtitles failed, ignoring sample.", e);
        }
        int i5 = i4 + i2;
        this.A01 = i5;
        if (i5 == this.A00) {
            this.A01 = 0;
            this.A00 = 0;
        }
    }
}
