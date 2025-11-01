package p000X;

import android.app.Application;

/* renamed from: X.0sL */
/* loaded from: classes.dex */
public final class C21840sL implements InterfaceC21720s7 {
    public final C19260nm A00;
    public final C24320xZ A01;

    @Override // p000X.InterfaceC21720s7
    public void A7l(C20970qr c20970qr, Integer num) {
        InterfaceC20940qo c269117a;
        EnumC20320pd enumC20320pd;
        C24750yX.A0G(num, 0);
        C24750yX.A0G(c20970qr, 1);
        int iIntValue = num.intValue();
        switch (iIntValue) {
            case 2:
            case 5:
            case 6:
            case 7:
                c20970qr.A05(AbstractC20300pb.A00() ? EnumC20320pd.LARGE_REPORT : EnumC20320pd.CRITICAL_REPORT, new InterfaceC20940qo() { // from class: X.0sI
                    @Override // p000X.InterfaceC20940qo
                    public /* bridge */ /* synthetic */ Object AJC(C21070r1 c21070r1) {
                        return new C19910ov();
                    }
                });
            case 3:
            case 8:
            default:
                if (iIntValue == 6) {
                    c269117a = new C269117a(this, 8);
                    c20970qr.A05(EnumC20320pd.CRITICAL_REPORT, c269117a);
                    enumC20320pd = EnumC20320pd.LARGE_REPORT;
                } else if (iIntValue != 9 || iIntValue == 4 || iIntValue == 3) {
                    C269117a c269117a2 = new C269117a(this, 9);
                    c20970qr.A06(EnumC20320pd.CRITICAL_REPORT, c269117a2);
                    c20970qr.A06(EnumC20320pd.LARGE_REPORT, c269117a2);
                    break;
                } else if (iIntValue == 10) {
                    c269117a = new InterfaceC20940qo() { // from class: X.0sK
                        @Override // p000X.InterfaceC20940qo
                        public /* bridge */ /* synthetic */ Object AJC(C21070r1 c21070r1) {
                            C24750yX.A0G(c21070r1, 0);
                            Application application = c21070r1.A08;
                            C24750yX.A0C(application);
                            return new InterfaceC13230bV(application) { // from class: X.036
                                public final Application A00;

                                @Override // p000X.InterfaceC13230bV
                                public void Chi(C19700oY c19700oY, EnumC20320pd enumC20320pd2) {
                                    C24750yX.A0G(c19700oY, 0);
                                    String strA01 = C1BE.A00(this.A00).A01();
                                    C24750yX.A0C(strA01);
                                    c19700oY.A0A(AbstractC19630oQ.A9T, strA01);
                                }

                                @Override // p000X.InterfaceC13230bV
                                public Integer B1V() {
                                    return C0RG.A0q;
                                }

                                public AnonymousClass036(Application application2) {
                                    this.A00 = application2;
                                }

                                @Override // p000X.InterfaceC13230bV
                                public /* synthetic */ boolean BRP(Integer num2) {
                                    return false;
                                }
                            };
                        }
                    };
                    enumC20320pd = EnumC20320pd.CRITICAL_REPORT;
                }
                c20970qr.A05(enumC20320pd, c269117a);
                break;
            case 4:
            case 9:
                c20970qr.A06(EnumC20320pd.CRITICAL_REPORT, new InterfaceC20940qo() { // from class: X.0sJ
                    @Override // p000X.InterfaceC20940qo
                    public /* bridge */ /* synthetic */ Object AJC(C21070r1 c21070r1) {
                        return new C19910ov();
                    }
                });
                if (iIntValue != 9) {
                    break;
                }
                C269117a c269117a22 = new C269117a(this, 9);
                c20970qr.A06(EnumC20320pd.CRITICAL_REPORT, c269117a22);
                c20970qr.A06(EnumC20320pd.LARGE_REPORT, c269117a22);
                break;
        }
    }

    @Override // p000X.InterfaceC21720s7
    public void A7m(C0r3 c0r3, C21710s6 c21710s6) {
        C24750yX.A0G(c0r3, 1);
    }

    public C21840sL(C19260nm c19260nm, C24320xZ c24320xZ) {
        this.A00 = c19260nm;
        this.A01 = c24320xZ;
    }
}
