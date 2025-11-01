package p000X;

/* loaded from: classes10.dex */
public final class R6C implements InterfaceC55910RsC, InterfaceC55911RsD, InterfaceC55684Rml {
    public int A00;
    public int A01;
    public final InterfaceC55975Rtb A03;
    public final AbstractC54072Qnj A04;
    public final C54443R6b A02 = new C54443R6b();
    public final float[] A05 = AbstractC50863Ofy.A1Y();
    public final boolean A06 = C53841Qh7.A00();

    public R6C(InterfaceC55975Rtb interfaceC55975Rtb, AbstractC54072Qnj abstractC54072Qnj) {
        this.A04 = abstractC54072Qnj;
        this.A03 = interfaceC55975Rtb;
    }

    @Override // p000X.InterfaceC55910RsC
    public void AAP(InterfaceC55992Rtt interfaceC55992Rtt) {
        InterfaceC55975Rtb interfaceC55975Rtb;
        int i;
        QPw qPw;
        int i2;
        C54443R6b c54443R6b = this.A02;
        if (c54443R6b.A04 == null) {
            if (this.A06) {
                C51740Ozi c51740Ozi = new C51740Ozi();
                c54443R6b.A04 = c51740Ozi;
                interfaceC55975Rtb = this.A03;
                i = c51740Ozi.A00.A00;
                qPw = c51740Ozi;
            } else {
                interfaceC55975Rtb = this.A03;
                QPw qPwALH = interfaceC55992Rtt.BIj().ALH();
                c54443R6b.A04 = qPwALH;
                i = qPwALH.A00;
                qPw = qPwALH;
            }
            interfaceC55975Rtb.CZS(i);
            int i3 = this.A01;
            if (i3 <= 0 || (i2 = this.A00) <= 0) {
                return;
            }
            qPw.A00(i3, i2);
        }
    }

    @Override // p000X.InterfaceC55910RsC
    public void AO1() {
        C54443R6b c54443R6b = this.A02;
        QPw qPw = c54443R6b.A04;
        if (qPw != null) {
            qPw.A01();
            c54443R6b.A04 = null;
        }
        this.A03.CZT();
    }

    @Override // p000X.InterfaceC55911RsD
    public /* synthetic */ InterfaceC55999Ru2 Apr(Long l) {
        try {
            InterfaceC55975Rtb interfaceC55975Rtb = this.A03;
            interfaceC55975Rtb.DJR();
            float[] fArr = this.A05;
            interfaceC55975Rtb.BKs(fArr);
            AbstractC54072Qnj abstractC54072Qnj = this.A04;
            abstractC54072Qnj.A0B(fArr);
            C54443R6b c54443R6b = this.A02;
            c54443R6b.A00(fArr);
            c54443R6b.A05 = abstractC54072Qnj.A09();
            long timestamp = interfaceC55975Rtb.getTimestamp();
            Boolean boolBaT = interfaceC55975Rtb.BaT();
            EnumC52162Pdq enumC52162PdqAtL = interfaceC55975Rtb.AtL();
            c54443R6b.A03 = timestamp;
            c54443R6b.A09 = boolBaT;
            c54443R6b.A08 = enumC52162PdqAtL;
        } catch (RuntimeException unused) {
        }
        return this.A02;
    }

    @Override // p000X.InterfaceC55911RsD
    public /* synthetic */ int AtD() {
        return 0;
    }

    @Override // p000X.InterfaceC55910RsC
    public void BTP(QjH qjH) {
    }

    @Override // p000X.InterfaceC55911RsD
    public /* synthetic */ void Czg(C52376PmE c52376PmE) {
    }

    @Override // p000X.InterfaceC55911RsD
    public void D1y(InterfaceC55685Rmm interfaceC55685Rmm) {
        this.A03.D1y(interfaceC55685Rmm);
    }

    @Override // p000X.InterfaceC55684Rml
    public C53554QNu DIF(int i, int i2, int i3, int i4, int i5, int i6, int i7, boolean z) {
        this.A01 = i;
        this.A00 = i2;
        C54443R6b c54443R6b = this.A02;
        QPw qPw = c54443R6b.A04;
        if (qPw != null) {
            qPw.A00(i, i2);
        }
        AbstractC54072Qnj abstractC54072Qnj = this.A04;
        abstractC54072Qnj.A0A(this.A01, this.A00, i3, i4, 0, false, false);
        c54443R6b.A02 = i5;
        c54443R6b.A01 = i6;
        c54443R6b.A00 = i7;
        QPw qPw2 = c54443R6b.A04;
        if (qPw2 != null) {
            qPw2.A02.A00 = i7;
        }
        c54443R6b.A07 = z;
        return abstractC54072Qnj.A09();
    }

    @Override // p000X.InterfaceC55910RsC
    public void release() {
    }
}
