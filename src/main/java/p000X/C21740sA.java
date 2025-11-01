package p000X;

import android.app.Application;

/* renamed from: X.0sA */
/* loaded from: classes.dex */
public final class C21740sA implements InterfaceC21720s7 {
    public final long A00;
    public final C19260nm A01;
    public final C24320xZ A02;
    public final Application A03;
    public final C23030uQ A04;
    public final InterfaceC12750aj A05;
    public final boolean A06;

    @Override // p000X.InterfaceC21720s7
    public void A7m(C0r3 c0r3, C21710s6 c21710s6) {
        C269117a c269117a;
        C17Z c17z;
        C269117a c269117a2;
        C269117a c269117a3;
        C17Z c17z2;
        C269117a c269117a4 = new C269117a(this, 7);
        C17Z c17z3 = null;
        if (AbstractC20300pb.A00()) {
            c17z3 = new C17Z(41);
            c269117a = new C269117a(this, 4);
            c17z = new C17Z(42);
            c269117a2 = new C269117a(this, 5);
            c269117a3 = new C269117a(this, 6);
            c17z2 = new C17Z(43);
        } else {
            c269117a = null;
            c17z = null;
            c269117a2 = null;
            c269117a3 = null;
            c17z2 = null;
        }
        C16390h0 c16390h0 = this.A02.A02;
        if (c16390h0.A9C) {
            Application application = this.A03;
            C23030uQ c23030uQ = this.A04;
            InterfaceC12750aj interfaceC12750aj = this.A05;
            C19260nm c19260nm = this.A01;
            boolean z = this.A06;
            boolean z2 = !c16390h0.A8z;
            int i = c16390h0.A0A;
            boolean z3 = !c16390h0.A90;
            int i2 = c16390h0.A0D;
            boolean z4 = !c16390h0.A9K;
            int i3 = c16390h0.A1Z;
            C20970qr c20970qr = new C20970qr(EnumC20980qs.A1A);
            c20970qr.A00 = new C269617f(c19260nm, interfaceC12750aj, i, i2, i3, 0, z2, z3, z4, z);
            c20970qr.A02 = C0RG.A00;
            c20970qr.A03 = true;
            C20970qr.A00(application, c20970qr, c23030uQ, 2);
            EnumC20320pd enumC20320pd = EnumC20320pd.CRITICAL_REPORT;
            A00(enumC20320pd, c269117a4, c17z3, c269117a, c20970qr);
            A00(enumC20320pd, c17z, c269117a2, c269117a3, c20970qr);
            C20970qr.A03(c20970qr, c0r3);
        }
        Application application2 = this.A03;
        C23030uQ c23030uQ2 = this.A04;
        InterfaceC12750aj interfaceC12750aj2 = this.A05;
        boolean z5 = !c16390h0.A94;
        int i4 = c16390h0.A0H;
        C20970qr c20970qr2 = new C20970qr(EnumC20980qs.A0T);
        c20970qr2.A00 = new C269317c(interfaceC12750aj2, i4, 1, z5);
        Integer num = C0RG.A00;
        c20970qr2.A02 = num;
        c20970qr2.A03 = true;
        C20970qr.A00(application2, c20970qr2, c23030uQ2, 3);
        EnumC20320pd enumC20320pd2 = EnumC20320pd.CRITICAL_REPORT;
        A00(enumC20320pd2, c269117a4, c17z3, c269117a, c20970qr2);
        c20970qr2.A06(enumC20320pd2, c17z);
        c20970qr2.A06(enumC20320pd2, c269117a3);
        C20970qr.A03(c20970qr2, c0r3);
        boolean z6 = !c16390h0.A98;
        int i5 = c16390h0.A0K;
        C20970qr c20970qr3 = new C20970qr(EnumC20980qs.A0g);
        c20970qr3.A00 = new C269517e(application2, interfaceC12750aj2, i5, 0, z6);
        c20970qr3.A02 = num;
        c20970qr3.A03 = true;
        C20970qr.A00(application2, c20970qr3, c23030uQ2, 4);
        A00(enumC20320pd2, c269117a4, c17z3, c269117a, c20970qr3);
        A00(enumC20320pd2, c17z, c269117a3, c17z2, c20970qr3);
        C20970qr.A03(c20970qr3, c0r3);
        boolean z7 = !c16390h0.A8s;
        int i6 = c16390h0.A07;
        C20970qr c20970qr4 = new C20970qr(EnumC20980qs.A06);
        c20970qr4.A00 = new C269317c(interfaceC12750aj2, i6, 2, z7);
        c20970qr4.A02 = num;
        c20970qr4.A03 = true;
        C20970qr.A00(application2, c20970qr4, c23030uQ2, 5);
        A00(enumC20320pd2, c269117a4, c269117a, c269117a3, c20970qr4);
        C20970qr.A03(c20970qr4, c0r3);
    }

    public C21740sA(Application application, C19260nm c19260nm, C23030uQ c23030uQ, C24320xZ c24320xZ, InterfaceC12750aj interfaceC12750aj, long j, boolean z) {
        this.A03 = application;
        this.A02 = c24320xZ;
        this.A04 = c23030uQ;
        this.A05 = interfaceC12750aj;
        this.A06 = z;
        this.A01 = c19260nm;
        this.A00 = j;
    }

    public static void A00(EnumC20320pd enumC20320pd, InterfaceC20940qo interfaceC20940qo, InterfaceC20940qo interfaceC20940qo2, InterfaceC20940qo interfaceC20940qo3, C20970qr c20970qr) {
        c20970qr.A06(enumC20320pd, interfaceC20940qo);
        c20970qr.A06(enumC20320pd, interfaceC20940qo2);
        c20970qr.A06(enumC20320pd, interfaceC20940qo3);
    }

    @Override // p000X.InterfaceC21720s7
    public void A7l(C20970qr c20970qr, Integer num) {
    }
}
