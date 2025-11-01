package p000X;

import android.net.Uri;
import android.util.SparseArray;

/* renamed from: X.6ON */
/* loaded from: classes4.dex */
public final class C6ON implements InterfaceC164687mb {
    public final InterfaceC164687mb A00;
    public final InterfaceC116245dM A01;
    public final C6OO A02;

    public C6ON(InterfaceC164687mb interfaceC164687mb, InterfaceC55965RtN interfaceC55965RtN, InterfaceC116245dM interfaceC116245dM) {
        this.A00 = interfaceC164687mb;
        this.A01 = interfaceC116245dM;
        this.A02 = interfaceC55965RtN instanceof C6OO ? (C6OO) interfaceC55965RtN : null;
    }

    @Override // p000X.InterfaceC164687mb
    public InterfaceC164687mb BLo() {
        return this.A00.BLo();
    }

    @Override // p000X.InterfaceC164687mb
    public void BTG(final C7B7 c7b7) {
        final InterfaceC116245dM interfaceC116245dM = this.A01;
        this.A00.BTG(new C7B7(c7b7, interfaceC116245dM) { // from class: X.6OV
            public final C7B7 A01;
            public final InterfaceC116245dM A02;
            public final SparseArray A00 = new SparseArray();
            public final C6OW A03 = new C6OW();

            {
                this.A01 = c7b7;
                this.A02 = interfaceC116245dM;
            }

            @Override // p000X.C7B7
            public void ARX() {
                this.A01.ARX();
            }

            @Override // p000X.C7B7
            public void CuU(InterfaceC164077lX interfaceC164077lX) {
                this.A01.CuU(interfaceC164077lX);
            }

            @Override // p000X.C7B7
            public InterfaceC55965RtN DFP(int i, final int i2) {
                SparseArray sparseArray = this.A00;
                InterfaceC55965RtN interfaceC55965RtN = (InterfaceC55965RtN) sparseArray.get(i);
                if (interfaceC55965RtN != null) {
                    return interfaceC55965RtN;
                }
                final InterfaceC55965RtN interfaceC55965RtNDFP = this.A01.DFP(i, i2);
                final InterfaceC116245dM interfaceC116245dM2 = this.A02;
                final C6OW c6ow = this.A03;
                InterfaceC55965RtN interfaceC55965RtN2 = new InterfaceC55965RtN(interfaceC55965RtNDFP, interfaceC116245dM2, c6ow, i2) { // from class: X.6Oq
                    public C132756Mc A00;
                    public final InterfaceC55965RtN A01;
                    public final int A02;
                    public final InterfaceC116245dM A03;
                    public final C6OW A04;
                    public final boolean A05 = AbstractC116625dy.A02(EnumC116615dx.A10);

                    {
                        this.A01 = interfaceC55965RtNDFP;
                        this.A02 = i2;
                        this.A03 = interfaceC116245dM2;
                        this.A04 = c6ow;
                    }

                    @Override // p000X.InterfaceC55965RtN
                    public void AQB(long j) {
                        this.A01.AQB(j);
                        if (AbstractC116625dy.A02(EnumC116615dx.A13)) {
                            this.A03.Cb0(this.A02, j);
                        }
                    }

                    @Override // p000X.InterfaceC55965RtN
                    public void AVT(C132756Mc c132756Mc) {
                        this.A00 = c132756Mc;
                        this.A01.AVT(c132756Mc);
                    }

                    @Override // p000X.InterfaceC55965RtN
                    public int CtI(InterfaceC55595RlI interfaceC55595RlI, int i3, boolean z) {
                        return this.A01.CtI(interfaceC55595RlI, i3, z);
                    }

                    @Override // p000X.InterfaceC55965RtN
                    public void CtJ(C6OJ c6oj, int i3) {
                        this.A01.CtJ(c6oj, i3);
                    }

                    @Override // p000X.InterfaceC55965RtN
                    public void CtK(C6OJ c6oj, int i3, int i4) {
                        this.A01.CtK(c6oj, i3, i4);
                    }

                    @Override // p000X.InterfaceC55965RtN
                    public int CtO(InterfaceC55595RlI interfaceC55595RlI, int i3, int i4, boolean z) {
                        return this.A01.CtO(interfaceC55595RlI, i3, i4, z);
                    }

                    @Override // p000X.InterfaceC55965RtN
                    public void CtS(C133386Oo c133386Oo, int i3, int i4, int i5, long j) {
                        C132756Mc c132756Mc;
                        long j2 = j;
                        int i6 = i3;
                        if (AbstractC116625dy.A02(EnumC116615dx.A1M) && (c132756Mc = this.A00) != null && AbstractC57752iI.A00(c132756Mc.A0b, "application/x-mp4-vtt")) {
                            i6 = i3 | 1;
                        }
                        boolean z = this.A05;
                        if (z && this.A02 == 5) {
                            long j3 = this.A04.A00;
                            if (j3 != -9223372036854775807L) {
                                j2 = j3;
                            }
                        }
                        this.A01.CtS(c133386Oo, i6, i4, i5, j2);
                        if (z && this.A02 == 1) {
                            this.A04.A00 = j2;
                        }
                    }
                };
                sparseArray.put(i, interfaceC55965RtN2);
                return interfaceC55965RtN2;
            }
        });
    }

    @Override // p000X.InterfaceC164687mb
    public int Ckf(InterfaceC56107Rw7 interfaceC56107Rw7, C6O0 c6o0) {
        Uri uriBME;
        C6OO c6oo = this.A02;
        if (c6oo != null && (interfaceC56107Rw7 instanceof C6OG) && (uriBME = ((InterfaceC56106Rw6) ((C6OG) interfaceC56107Rw7).A05).BME()) != null) {
            c6oo.A01 = uriBME;
        }
        return this.A00.Ckf(interfaceC56107Rw7, c6o0);
    }

    @Override // p000X.InterfaceC164687mb
    public void CuT(long j, long j2) {
        this.A00.CuT(j, j2);
    }

    @Override // p000X.InterfaceC164687mb
    public boolean DBE(InterfaceC56107Rw7 interfaceC56107Rw7) {
        return this.A00.DBE(interfaceC56107Rw7);
    }

    @Override // p000X.InterfaceC164687mb
    public void release() {
        this.A00.release();
    }
}
