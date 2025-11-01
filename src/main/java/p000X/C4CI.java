package p000X;

/* renamed from: X.4CI, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C4CI extends AbstractC29761Kr {
    public final C50602Ku A00;
    public final AnonymousClass446 A01;

    public C4CI(AnonymousClass446 anonymousClass446, InterfaceC88784By interfaceC88784By, C50602Ku c50602Ku) {
        C4EF c4ef;
        C24750yX.A0G(interfaceC88784By, 1);
        this.A00 = c50602Ku;
        this.A01 = anonymousClass446;
        try {
            if (C2B6.A00().Bc3()) {
                C2B6.A03("AbstractProducerToDataSourceAdapter()");
                this.A04 = c50602Ku.A0C;
                if (C2B6.A00().Bc3()) {
                    C2B6.A03("AbstractProducerToDataSourceAdapter()->onRequestStart");
                    try {
                        anonymousClass446.CPr(c50602Ku);
                    } finally {
                        C2B6.A02();
                    }
                } else {
                    anonymousClass446.CPr(c50602Ku);
                }
                if (C2B6.A00().Bc3()) {
                    C2B6.A03("AbstractProducerToDataSourceAdapter()->produceResult");
                    try {
                        interfaceC88784By.CjS(new C4EF() { // from class: X.2L0
                            @Override // p000X.C4EF
                            public void A03() {
                                C4CI c4ci = this.A00;
                                synchronized (c4ci) {
                                    C0CO.A04(c4ci.isClosed());
                                }
                            }

                            @Override // p000X.C4EF
                            public void A04(float f) {
                                this.A00.A05(f);
                            }

                            @Override // p000X.C4EF
                            public void A05(Object obj, int i) {
                                C4CI c4ci = this.A00;
                                c4ci.A0A(c4ci.A00, obj, i);
                            }

                            @Override // p000X.C4EF
                            public void A06(Throwable th) {
                                C24750yX.A0G(th, 0);
                                C4CI.A01(this.A00, th);
                            }
                        }, c50602Ku);
                        C2B6.A02();
                        C2B6.A02();
                    } catch (Throwable th) {
                        C2B6.A02();
                        throw th;
                    }
                }
                c4ef = new C4EF() { // from class: X.2L0
                    @Override // p000X.C4EF
                    public void A03() {
                        C4CI c4ci = this.A00;
                        synchronized (c4ci) {
                            C0CO.A04(c4ci.isClosed());
                        }
                    }

                    @Override // p000X.C4EF
                    public void A04(float f) {
                        this.A00.A05(f);
                    }

                    @Override // p000X.C4EF
                    public void A05(Object obj, int i) {
                        C4CI c4ci = this.A00;
                        c4ci.A0A(c4ci.A00, obj, i);
                    }

                    @Override // p000X.C4EF
                    public void A06(Throwable th2) {
                        C24750yX.A0G(th2, 0);
                        C4CI.A01(this.A00, th2);
                    }
                };
            } else {
                this.A04 = c50602Ku.A0C;
                if (C2B6.A00().Bc3()) {
                    C2B6.A03("AbstractProducerToDataSourceAdapter()->onRequestStart");
                    anonymousClass446.CPr(c50602Ku);
                    C2B6.A02();
                } else {
                    anonymousClass446.CPr(c50602Ku);
                }
                if (!C2B6.A00().Bc3()) {
                    interfaceC88784By.CjS(new C4EF() { // from class: X.2L0
                        @Override // p000X.C4EF
                        public void A03() {
                            C4CI c4ci = this.A00;
                            synchronized (c4ci) {
                                C0CO.A04(c4ci.isClosed());
                            }
                        }

                        @Override // p000X.C4EF
                        public void A04(float f) {
                            this.A00.A05(f);
                        }

                        @Override // p000X.C4EF
                        public void A05(Object obj, int i) {
                            C4CI c4ci = this.A00;
                            c4ci.A0A(c4ci.A00, obj, i);
                        }

                        @Override // p000X.C4EF
                        public void A06(Throwable th2) {
                            C24750yX.A0G(th2, 0);
                            C4CI.A01(this.A00, th2);
                        }
                    }, c50602Ku);
                    return;
                } else {
                    C2B6.A03("AbstractProducerToDataSourceAdapter()->produceResult");
                    c4ef = new C4EF() { // from class: X.2L0
                        @Override // p000X.C4EF
                        public void A03() {
                            C4CI c4ci = this.A00;
                            synchronized (c4ci) {
                                C0CO.A04(c4ci.isClosed());
                            }
                        }

                        @Override // p000X.C4EF
                        public void A04(float f) {
                            this.A00.A05(f);
                        }

                        @Override // p000X.C4EF
                        public void A05(Object obj, int i) {
                            C4CI c4ci = this.A00;
                            c4ci.A0A(c4ci.A00, obj, i);
                        }

                        @Override // p000X.C4EF
                        public void A06(Throwable th2) {
                            C24750yX.A0G(th2, 0);
                            C4CI.A01(this.A00, th2);
                        }
                    };
                }
            }
            interfaceC88784By.CjS(c4ef, c50602Ku);
            C2B6.A02();
        } catch (Throwable th2) {
            C2B6.A02();
            throw th2;
        }
    }

    public static final void A01(C4CI c4ci, Throwable th) {
        C50602Ku c50602Ku = c4ci.A00;
        if (super.A09(th, c50602Ku.Anh())) {
            c4ci.A01.CPk(c50602Ku, th);
        }
    }

    public void A0A(C4Hb c4Hb, Object obj, int i) {
        boolean z = (i & 1) == 1;
        if (super.A08(obj, c4Hb.Anh(), z) && z) {
            this.A01.CPt(this.A00);
        }
    }

    @Override // p000X.AbstractC29761Kr, p000X.C4AG
    public boolean AGF() {
        if (!super.AGF()) {
            return false;
        }
        if (super.BXc()) {
            return true;
        }
        AnonymousClass446 anonymousClass446 = this.A01;
        C50602Ku c50602Ku = this.A00;
        anonymousClass446.CPY(c50602Ku);
        c50602Ku.A04();
        return true;
    }
}
