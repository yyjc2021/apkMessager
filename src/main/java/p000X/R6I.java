package p000X;

/* loaded from: classes10.dex */
public final class R6I implements InterfaceC55910RsC, InterfaceC56016RuM, InterfaceC55911RsD {
    public InterfaceC55974Rta A00;
    public AbstractC54072Qnj A01;
    public boolean A02;
    public boolean A03;
    public int A04;
    public int A05;
    public int A06;
    public InterfaceC55992Rtt A07;
    public C53541QNg A08;
    public final QYK A09;
    public final C54443R6b A0A;
    public final AbstractC54072Qnj A0B;
    public final boolean A0C;
    public volatile int A0D;
    public volatile InterfaceC55685Rmm A0E;

    public R6I(QYK qyk, AbstractC54072Qnj abstractC54072Qnj, AbstractC54072Qnj abstractC54072Qnj2, boolean z) {
        this.A0A = new C54443R6b();
        this.A09 = qyk;
        this.A0B = abstractC54072Qnj;
        this.A01 = abstractC54072Qnj2;
        this.A0C = z;
        this.A0D = 5;
    }

    private void A00() {
        if (this.A00 == null) {
            InterfaceC55992Rtt interfaceC55992Rtt = this.A07;
            if (interfaceC55992Rtt == null) {
                this.A09.A00(PhV.A0F);
                return;
            }
            int i = this.A06;
            boolean zA1T = C18O.A1T(i);
            int i2 = this.A05;
            boolean z = i2 > 0;
            if (!zA1T) {
                this.A09.A00(PhV.A0H);
                if (z) {
                    return;
                }
            } else if (z) {
                InterfaceC55974Rta interfaceC55974RtaAKP = interfaceC55992Rtt.BIj().AKP(interfaceC55992Rtt, i, i2, this.A0C);
                this.A00 = interfaceC55974RtaAKP;
                C54443R6b c54443R6b = this.A0A;
                QPw texture = interfaceC55974RtaAKP.getTexture();
                c54443R6b.A04 = texture;
                int i3 = this.A00.is10Bit() ? 7 : 3;
                c54443R6b.A00 = i3;
                if (texture != null) {
                    texture.A02.A00 = i3;
                    return;
                }
                return;
            }
            this.A09.A00(PhV.A0G);
        }
    }

    private void A01() {
        InterfaceC55974Rta interfaceC55974Rta = this.A00;
        if (interfaceC55974Rta != null) {
            try {
                interfaceC55974Rta.release();
            } finally {
                this.A00 = null;
                this.A0A.A04 = null;
            }
        }
    }

    public void A02(int i, int i2, int i3) {
        int i4 = i;
        int i5 = i2;
        if (i3 % 180 != 0) {
            i4 = i2;
            i5 = i;
        }
        if (this.A06 == i4 && this.A05 == i5 && this.A04 == i3 && this.A00 != null) {
            return;
        }
        this.A04 = i3;
        this.A06 = i4;
        this.A05 = i5;
        if (this.A07 != null) {
            A01();
            A00();
        }
        AbstractC54072Qnj abstractC54072Qnj = this.A0B;
        abstractC54072Qnj.A0A(this.A06, this.A05, i, i2, this.A04, false, false);
        this.A0A.A05 = abstractC54072Qnj.A09();
    }

    @Override // p000X.InterfaceC55910RsC
    public void AAP(InterfaceC55992Rtt interfaceC55992Rtt) {
        this.A07 = interfaceC55992Rtt;
        A00();
    }

    @Override // p000X.InterfaceC55910RsC
    public void AO1() {
        A01();
        this.A07 = null;
    }

    @Override // p000X.InterfaceC56016RuM
    public /* synthetic */ int Af8() {
        return 0;
    }

    @Override // p000X.InterfaceC55911RsD
    public /* synthetic */ InterfaceC55999Ru2 Apr(Long l) {
        return this.A0A;
    }

    @Override // p000X.InterfaceC55911RsD
    public int AtD() {
        return this.A0A.A00;
    }

    @Override // p000X.InterfaceC56016RuM
    public Object Awo() {
        return this;
    }

    @Override // p000X.InterfaceC56016RuM
    public int B3k() {
        return this.A0A.A00;
    }

    @Override // p000X.InterfaceC56016RuM
    public synchronized int B3q() {
        return this.A0D;
    }

    @Override // p000X.InterfaceC55910RsC
    public void BTP(QjH qjH) {
    }

    @Override // p000X.InterfaceC56016RuM
    public boolean BWu(InterfaceC55999Ru2 interfaceC55999Ru2) {
        return true;
    }

    @Override // p000X.InterfaceC56016RuM
    public /* synthetic */ boolean BZi() {
        return false;
    }

    @Override // p000X.InterfaceC56016RuM
    public boolean Bc8() {
        return this.A03;
    }

    @Override // p000X.InterfaceC56016RuM
    public Exception Bi2() {
        InterfaceC55974Rta interfaceC55974Rta = this.A00;
        if (interfaceC55974Rta == null || this.A07 == null) {
            if (interfaceC55974Rta == null) {
                this.A09.A00(PhV.A0J);
                return AnonymousClass001.A0P("Frame buffer is null");
            }
            if (this.A07 == null) {
                this.A09.A00(PhV.A0K);
                return AnonymousClass001.A0P("Gl context is null");
            }
        }
        try {
            interfaceC55974Rta.bind();
            AbstractC50863Ofy.A1Q("Failure to bind frame buffer");
            return null;
        } catch (C55182Rc2 e) {
            this.A09.A00(PhV.A0I);
            return e;
        }
    }

    @Override // p000X.InterfaceC56016RuM
    public void CxS(int i) {
        C54443R6b c54443R6b = this.A0A;
        c54443R6b.A00 = i;
        QPw qPw = c54443R6b.A04;
        if (qPw != null) {
            qPw.A02.A00 = i;
        }
    }

    @Override // p000X.InterfaceC55911RsD
    public /* synthetic */ void Czg(C52376PmE c52376PmE) {
    }

    @Override // p000X.InterfaceC55911RsD
    public void D1y(InterfaceC55685Rmm interfaceC55685Rmm) {
        this.A0E = interfaceC55685Rmm;
    }

    @Override // p000X.InterfaceC56016RuM
    public void D21(C53541QNg c53541QNg) {
        this.A08 = c53541QNg;
    }

    @Override // p000X.InterfaceC56016RuM
    public /* synthetic */ void D5D(int i) {
    }

    @Override // p000X.InterfaceC56016RuM
    public C53554QNu DId(InterfaceC55999Ru2 interfaceC55999Ru2) {
        return DIe(interfaceC55999Ru2, this.A01);
    }

    @Override // p000X.InterfaceC56016RuM
    public C53554QNu DIe(InterfaceC55999Ru2 interfaceC55999Ru2, AbstractC54072Qnj abstractC54072Qnj) {
        QYK qyk;
        PhV phV;
        C53554QNu c53554QNuBOC = interfaceC55999Ru2.BOC();
        if (c53554QNuBOC == null) {
            qyk = this.A09;
            phV = PhV.A0P;
        } else {
            if (c53554QNuBOC.A00()) {
                abstractC54072Qnj.A0A(c53554QNuBOC.A01, c53554QNuBOC.A00, this.A06, this.A05, -this.A04, false, this.A02);
                C54443R6b c54443R6b = this.A0A;
                c54443R6b.A02 = interfaceC55999Ru2.B3o();
                c54443R6b.A01 = interfaceC55999Ru2.Ajq();
                long timestamp = interfaceC55999Ru2.getTimestamp();
                Boolean boolBaT = interfaceC55999Ru2.BaT();
                EnumC52162Pdq enumC52162PdqBJs = interfaceC55999Ru2.BJs();
                c54443R6b.A03 = timestamp;
                c54443R6b.A09 = boolBaT;
                c54443R6b.A08 = enumC52162PdqBJs;
                c54443R6b.A07 = interfaceC55999Ru2.BXs();
                return abstractC54072Qnj.A09();
            }
            qyk = this.A09;
            phV = PhV.A0O;
        }
        qyk.A00(phV);
        return null;
    }

    @Override // p000X.InterfaceC56016RuM
    public /* synthetic */ C53554QNu DIf(InterfaceC55999Ru2 interfaceC55999Ru2, AbstractC54072Qnj abstractC54072Qnj, Long l) {
        return DIe(interfaceC55999Ru2, this.A01);
    }

    @Override // p000X.InterfaceC56016RuM
    public boolean contains(Object obj) {
        return obj == this;
    }

    @Override // p000X.InterfaceC55910RsC
    public void release() {
    }

    @Override // p000X.InterfaceC56016RuM
    public void swapBuffers() {
        InterfaceC55974Rta interfaceC55974Rta = this.A00;
        if (interfaceC55974Rta == null) {
            this.A09.A00(PhV.A0N);
            return;
        }
        C53541QNg c53541QNg = this.A08;
        if (c53541QNg != null) {
            c53541QNg.A00(interfaceC55974Rta.getWidth(), interfaceC55974Rta.getHeight());
        }
        this.A00.unbind();
        InterfaceC55685Rmm interfaceC55685Rmm = this.A0E;
        if (interfaceC55685Rmm != null) {
            interfaceC55685Rmm.onFrameAvailable();
        }
    }

    public R6I(QYK qyk, AbstractC54072Qnj abstractC54072Qnj, AbstractC54072Qnj abstractC54072Qnj2) {
        this(qyk, abstractC54072Qnj, abstractC54072Qnj2, false);
    }
}
