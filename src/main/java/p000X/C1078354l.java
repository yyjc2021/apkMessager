package p000X;

/* renamed from: X.54l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1078354l implements InterfaceC88784By {
    public final InterfaceC165327nm[] A00;

    public C1078354l(InterfaceC165327nm... interfaceC165327nmArr) {
        this.A00 = interfaceC165327nmArr;
    }

    public static boolean A00(final InterfaceC877346o interfaceC877346o, final C4Hb c4Hb, final C1078354l c1078354l, final int i) {
        C78303kQ c78303kQ = ((C46J) c4Hb).A07.A09;
        while (true) {
            InterfaceC165327nm[] interfaceC165327nmArr = c1078354l.A00;
            if (i >= interfaceC165327nmArr.length) {
                return false;
            }
            if (interfaceC165327nmArr[i].ADa(c78303kQ)) {
                if (i == -1) {
                    return false;
                }
                interfaceC165327nmArr[i].CjS(new C4L0(interfaceC877346o, c4Hb, c1078354l, i) { // from class: X.32W
                    public final int A00;
                    public final C78303kQ A01;
                    public final C4Hb A02;
                    public final /* synthetic */ C1078354l A03;

                    {
                        this.A03 = c1078354l;
                        this.A02 = c4Hb;
                        this.A00 = i;
                        this.A01 = ((C46J) c4Hb).A07.A09;
                    }

                    @Override // p000X.C4EF
                    public /* bridge */ /* synthetic */ void A05(Object obj, int i2) {
                        C2CF c2cf = (C2CF) obj;
                        if (c2cf != null && ((i2 & 1) != 1 || AbstractC1078754p.A01(this.A01, c2cf))) {
                            ((C4L0) this).A00.CHQ(c2cf, i2);
                            return;
                        }
                        if ((i2 & 1) == 1) {
                            if (c2cf != null) {
                                c2cf.close();
                            }
                            C1078354l c1078354l2 = this.A03;
                            int i3 = this.A00 + 1;
                            InterfaceC877346o interfaceC877346o2 = ((C4L0) this).A00;
                            if (C1078354l.A00(interfaceC877346o2, this.A02, c1078354l2, i3)) {
                                return;
                            }
                            interfaceC877346o2.CHQ(null, 1);
                        }
                    }

                    @Override // p000X.C4EF
                    public void A06(Throwable th) {
                        C1078354l c1078354l2 = this.A03;
                        int i2 = this.A00 + 1;
                        InterfaceC877346o interfaceC877346o2 = ((C4L0) this).A00;
                        if (C1078354l.A00(interfaceC877346o2, this.A02, c1078354l2, i2)) {
                            return;
                        }
                        interfaceC877346o2.onFailure(th);
                    }
                }, c4Hb);
                return true;
            }
            i++;
        }
    }

    @Override // p000X.InterfaceC88784By
    public void CjS(InterfaceC877346o interfaceC877346o, C4Hb c4Hb) {
        if (((C46J) c4Hb).A07.A09 == null || !A00(interfaceC877346o, c4Hb, this, 0)) {
            interfaceC877346o.CHQ(null, 1);
        }
    }
}
