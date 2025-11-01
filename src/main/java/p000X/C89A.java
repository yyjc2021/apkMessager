package p000X;

import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.89A */
/* loaded from: classes5.dex */
public final class C89A {
    public C167327sI A00;
    public final C1CI A01;
    public final C167207rt A02;
    public final C131276Fw A03;
    public final C6IC A04;
    public final C103434sb A05;
    public final C115585c8 A06;
    public final C131916Iu A07;
    public final InterfaceC162837jT A08;
    public final C186198pb A09;
    public final C186198pb A0A;
    public final C186198pb A0B;
    public final C186198pb A0C;
    public final C186198pb A0D;
    public final C186198pb A0E;
    public final C186198pb A0F;
    public final C186198pb A0G;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.6Iu, X.79z] */
    public C89A(C1CI c1ci, C103434sb c103434sb, C115585c8 c115585c8, C167327sI c167327sI, C167207rt c167207rt, C131276Fw c131276Fw, InterfaceC162837jT interfaceC162837jT, C6IC c6ic) {
        C24750yX.A0G(c103434sb, 4);
        C24750yX.A0G(c131276Fw, 7);
        C24750yX.A0G(c1ci, 8);
        this.A00 = c167327sI;
        C186198pb c186198pb = new C186198pb(this, 7);
        this.A0D = c186198pb;
        C186198pb c186198pb2 = new C186198pb(this, 6);
        this.A0C = c186198pb2;
        C186198pb c186198pb3 = new C186198pb(this, 5);
        this.A0B = c186198pb3;
        C186198pb c186198pb4 = new C186198pb(this, 10);
        this.A0G = c186198pb4;
        C186198pb c186198pb5 = new C186198pb(this, 3);
        this.A09 = c186198pb5;
        C186198pb c186198pb6 = new C186198pb(this, 8);
        this.A0E = c186198pb6;
        ?? r2 = new AbstractC1521779z() { // from class: X.6Iu
            public final AtomicReference A00;
            public final AtomicReference A01;

            {
                super(false);
                this.A01 = new AtomicReference(null);
                this.A00 = new AtomicReference(null);
            }

            @Override // p000X.HVH
            public Class A05() {
                return C6JV.class;
            }

            @Override // p000X.HVH
            public /* bridge */ /* synthetic */ void A06(InterfaceC21871Abq interfaceC21871Abq) {
                C6JV c6jv = (C6JV) interfaceC21871Abq;
                C24750yX.A0G(c6jv, 0);
                C167327sI c167327sI2 = this.A02.A00;
                if (c167327sI2 != null) {
                    c167327sI2.B6L();
                    EnumC105054wK enumC105054wK = c6jv.A03;
                    int i = c6jv.A02;
                    c167327sI2.Ahp();
                    if (i != -1) {
                        c167327sI2.A1J(enumC105054wK, i);
                    }
                    int i2 = c6jv.A01;
                    if (i2 != -1) {
                        c167327sI2.A1D(i2);
                    }
                }
            }
        };
        this.A07 = r2;
        C186198pb c186198pb7 = new C186198pb(this, 9);
        this.A0F = c186198pb7;
        C186198pb c186198pb8 = new C186198pb(this, 4);
        this.A0A = c186198pb8;
        c6ic.Cm7(c186198pb);
        c6ic.Cm7(c186198pb3);
        c6ic.Cm7(c186198pb4);
        c6ic.Cm7(c186198pb5);
        c6ic.Cm7(c186198pb6);
        c6ic.Cm7(c186198pb2);
        c6ic.Cm7(r2);
        c6ic.Cm7(c186198pb7);
        c6ic.Cm7(c186198pb8);
        this.A04 = c6ic;
        this.A05 = c103434sb;
        this.A01 = c1ci;
        this.A06 = c115585c8;
        this.A02 = c167207rt;
        this.A03 = c131276Fw;
        this.A08 = interfaceC162837jT;
    }
}
