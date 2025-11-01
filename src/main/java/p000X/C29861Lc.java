package p000X;

/* renamed from: X.1Lc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C29861Lc implements InterfaceC89474Fi, InterfaceC90324Jj {
    public C1MW A02;
    public C1MW A03;
    public boolean A04;
    public boolean A05;
    public final C0M4 A08;
    public final C0M4 A09;
    public final InterfaceC12750aj A0A;
    public int A07 = -1;
    public int A06 = -1;
    public int A00 = -1;
    public int A01 = -1;

    public C29861Lc(C0M4 c0m4, C0M4 c0m42, InterfaceC12750aj interfaceC12750aj, boolean z) {
        this.A0A = interfaceC12750aj;
        this.A08 = c0m4;
        this.A09 = c0m42;
        this.A05 = z;
    }

    private void A00() {
        if (!((C273618z) this.A08.get()).A04()) {
            throw AnonymousClass001.A0P("Cannot read params now");
        }
        AbstractC12320Yq.A01("readAnalyticsBatchingConfig");
        try {
            AnonymousClass478 anonymousClass478 = (AnonymousClass478) this.A09.get();
            InterfaceC12750aj interfaceC12750aj = this.A0A;
            interfaceC12750aj.get();
            this.A04 = anonymousClass478.Ali();
            interfaceC12750aj.get();
            this.A00 = Math.max(anonymousClass478.AYq(), 1);
        } finally {
            AbstractC12330Yr.A00();
        }
    }

    private void A01() {
        InterfaceC12750aj interfaceC12750aj;
        int iB9M;
        int iB9L;
        A02((C273618z) this.A08.get());
        AbstractC12320Yq.A01("readMaxEventsPerBatchQE");
        try {
            AnonymousClass478 anonymousClass478 = (AnonymousClass478) this.A09.get();
            boolean z = this.A05;
            if (z) {
                interfaceC12750aj = this.A0A;
                interfaceC12750aj.get();
                iB9M = anonymousClass478.Arh();
            } else {
                interfaceC12750aj = this.A0A;
                interfaceC12750aj.get();
                iB9M = anonymousClass478.B9M();
            }
            this.A07 = iB9M;
            if (z) {
                interfaceC12750aj.get();
                iB9L = anonymousClass478.Arg();
            } else {
                interfaceC12750aj.get();
                iB9L = anonymousClass478.B9L();
            }
            this.A06 = iB9L;
        } finally {
            AbstractC12330Yr.A00();
        }
    }

    public static void A02(C273618z c273618z) {
        AbstractC12320Yq.A01("waitForInitialization");
        try {
            c273618z.A02();
        } finally {
            AbstractC12330Yr.A00();
        }
    }

    @Override // p000X.InterfaceC89474Fi
    public int AYp() {
        if (!((C273618z) this.A08.get()).A04()) {
            return 1;
        }
        if (this.A00 == -1) {
            A00();
        }
        return this.A00;
    }

    @Override // p000X.InterfaceC90324Jj
    public C1MW Aaw() {
        C1MW c1mw;
        if (this.A02 == null) {
            A02((C273618z) this.A08.get());
            AbstractC12320Yq.A01("readBackgroundParamsHiPriData");
            try {
                AnonymousClass478 anonymousClass478 = (AnonymousClass478) this.A09.get();
                if (this.A05) {
                    InterfaceC12750aj interfaceC12750aj = this.A0A;
                    interfaceC12750aj.get();
                    long jArZ = anonymousClass478.ArZ();
                    interfaceC12750aj.get();
                    long jArX = anonymousClass478.ArX();
                    interfaceC12750aj.get();
                    long jArY = anonymousClass478.ArY();
                    interfaceC12750aj.get();
                    c1mw = new C1MW(jArZ, jArX, jArY, anonymousClass478.ArW());
                } else {
                    InterfaceC12750aj interfaceC12750aj2 = this.A0A;
                    interfaceC12750aj2.get();
                    long jB9F = anonymousClass478.B9F();
                    interfaceC12750aj2.get();
                    long jB9D = anonymousClass478.B9D();
                    interfaceC12750aj2.get();
                    long jB9E = anonymousClass478.B9E();
                    interfaceC12750aj2.get();
                    c1mw = new C1MW(jB9F, jB9D, jB9E, anonymousClass478.B9C());
                }
                this.A02 = c1mw;
            } finally {
                AbstractC12330Yr.A00();
            }
        }
        C1MW c1mw2 = this.A02;
        if (c1mw2 != null) {
            return c1mw2;
        }
        C0OO.A00(c1mw2);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC89474Fi
    public int Aca() {
        if (this.A01 == -1) {
            A02((C273618z) this.A08.get());
            AbstractC12320Yq.A01("readBufferSize");
            try {
                AnonymousClass478 anonymousClass478 = (AnonymousClass478) this.A09.get();
                this.A0A.get();
                this.A01 = anonymousClass478.Acb();
            } finally {
                AbstractC12330Yr.A00();
            }
        }
        return this.A01;
    }

    @Override // p000X.InterfaceC89474Fi
    public boolean Alh() {
        if (!((C273618z) this.A08.get()).A04()) {
            return false;
        }
        if (this.A00 == -1) {
            A00();
        }
        return this.A04;
    }

    @Override // p000X.InterfaceC89474Fi
    public boolean Alj() {
        if (!((C273618z) this.A08.get()).A04() || this.A00 == -1) {
            return false;
        }
        return this.A04;
    }

    @Override // p000X.InterfaceC90324Jj
    public C1MW ApS() {
        C1MW c1mw;
        if (this.A03 == null) {
            A02((C273618z) this.A08.get());
            AbstractC12320Yq.A01("readForegroundParamsHiPriData");
            try {
                AnonymousClass478 anonymousClass478 = (AnonymousClass478) this.A09.get();
                if (this.A05) {
                    InterfaceC12750aj interfaceC12750aj = this.A0A;
                    interfaceC12750aj.get();
                    long jArf = anonymousClass478.Arf();
                    interfaceC12750aj.get();
                    long jArd = anonymousClass478.Ard();
                    interfaceC12750aj.get();
                    long jAre = anonymousClass478.Are();
                    interfaceC12750aj.get();
                    c1mw = new C1MW(jArf, jArd, jAre, anonymousClass478.Arc());
                } else {
                    InterfaceC12750aj interfaceC12750aj2 = this.A0A;
                    interfaceC12750aj2.get();
                    long jB9K = anonymousClass478.B9K();
                    interfaceC12750aj2.get();
                    long jB9I = anonymousClass478.B9I();
                    interfaceC12750aj2.get();
                    long jB9J = anonymousClass478.B9J();
                    interfaceC12750aj2.get();
                    c1mw = new C1MW(jB9K, jB9I, jB9J, anonymousClass478.B9H());
                }
                this.A03 = c1mw;
            } finally {
                AbstractC12330Yr.A00();
            }
        }
        C1MW c1mw2 = this.A03;
        C0OO.A00(c1mw2);
        return c1mw2;
    }

    @Override // p000X.InterfaceC89474Fi
    public int Aqy() {
        if (this.A06 == -1) {
            A01();
        }
        return this.A06;
    }

    @Override // p000X.InterfaceC89474Fi
    public int BEj() {
        if (this.A07 == -1) {
            A01();
        }
        return this.A07;
    }
}
