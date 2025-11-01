package p000X;

import java.io.EOFException;

/* loaded from: classes10.dex */
public final class RIZ implements InterfaceC56102Rvs {
    public int A00;
    public int A01;
    public C132756Mc A02;
    public C6OJ A03;
    public InterfaceC56102Rvs A04;
    public InterfaceC56086Rvb A05;
    public boolean A06;
    public byte[] A07;
    public InterfaceC55843Rqq A08;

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

    @Override // p000X.InterfaceC56102Rvs
    public void AVT(C132756Mc c132756Mc) {
        String str = c132756Mc.A0b;
        AbstractC116205dI.A01(str);
        AbstractC116205dI.A05(AnonymousClass001.A1P(AbstractC116985ea.A00(str), 3));
        if (!c132756Mc.equals(this.A02)) {
            this.A02 = c132756Mc;
            InterfaceC56086Rvb interfaceC56086Rvb = this.A05;
            this.A08 = interfaceC56086Rvb.DEF(c132756Mc) ? interfaceC56086Rvb.AJA(c132756Mc) : null;
        }
        InterfaceC55843Rqq interfaceC55843Rqq = this.A08;
        InterfaceC56102Rvs interfaceC56102Rvs = this.A04;
        if (interfaceC55843Rqq != null) {
            C133136No c133136NoA0N = AbstractC50863Ofy.A0N(c132756Mc);
            c133136NoA0N.A02("application/x-media3-cues");
            c133136NoA0N.A0U = str;
            c133136NoA0N.A0P = Long.MAX_VALUE;
            c133136NoA0N.A06 = this.A05.AhR(c132756Mc);
            c132756Mc = AbstractC50863Ofy.A0O(c133136NoA0N);
        }
        interfaceC56102Rvs.AVT(c132756Mc);
    }

    @Override // p000X.InterfaceC56102Rvs
    public /* synthetic */ void CtJ(C6OJ c6oj, int i) {
        CtK(c6oj, i, 0);
    }

    @Override // p000X.InterfaceC56102Rvs
    public void CtK(C6OJ c6oj, int i, int i2) {
        if (this.A08 == null) {
            this.A04.CtK(c6oj, i, i2);
            return;
        }
        A00(i);
        c6oj.A0a(this.A07, this.A00, i);
        this.A00 += i;
    }

    @Override // p000X.InterfaceC56102Rvs
    /* renamed from: CtP */
    public int CtI(InterfaceC55595RlI interfaceC55595RlI, int i, boolean z) throws EOFException {
        if (this.A08 == null) {
            return this.A04.CtI(interfaceC55595RlI, i, z);
        }
        A00(i);
        int i2 = interfaceC55595RlI.read(this.A07, this.A00, i);
        if (i2 != -1) {
            this.A00 += i2;
            return i2;
        }
        if (z) {
            return -1;
        }
        throw AbstractC50863Ofy.A0c();
    }

    @Override // p000X.InterfaceC56102Rvs
    public void CtU(C52826Pu5 c52826Pu5, int i, int i2, int i3, long j) {
        if (this.A08 == null) {
            this.A04.CtU(c52826Pu5, i, i2, i3, j);
            return;
        }
        AbstractC116205dI.A07(AnonymousClass001.A1T(c52826Pu5), "DRM on subtitles is not supported");
        int i4 = (this.A00 - i3) - i2;
        try {
            InterfaceC55843Rqq interfaceC55843Rqq = this.A08;
            byte[] bArr = this.A07;
            interfaceC55843Rqq.CgV(new C54219QyX(this, i, 1, j), QIQ.A02, bArr, i4, i2);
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
