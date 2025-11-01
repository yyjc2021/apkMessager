package p000X;

import java.io.IOException;

/* renamed from: X.OzP, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51727OzP extends AbstractC54242Qyu {
    public int A00;
    public int A01;
    public int A02;
    public C115915ck A03;
    public AbstractC152207Ac A04;
    public InterfaceC165187nV A05;
    public InterfaceC165187nV A06;
    public InterfaceC161377h1 A07;
    public IOException A08;
    public String A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public C6OB A0D;

    private final int A00(byte[] bArr, int i, int i2) {
        byte[] bArr2;
        int i3 = this.A01;
        if (i3 < 0) {
            this.A01 = 0;
            i3 = 0;
        }
        int i4 = super.A00 - i3;
        if (i4 == 0 || (bArr2 = super.A03) == null) {
            return 0;
        }
        if (i4 <= i2) {
            i2 = i4;
        }
        System.arraycopy(bArr2, i3, bArr, i, i2);
        this.A01 += i2;
        return i2;
    }

    @Override // p000X.InterfaceC56106Rw6
    public void A7p(InterfaceC55897Rrz interfaceC55897Rrz) {
        this.A06 = (InterfaceC165187nV) AbstractC50867Og2.A0P(interfaceC55897Rrz);
    }

    @Override // p000X.InterfaceC56106Rw6, p000X.InterfaceC165177nU
    public long Cf9(C6OB c6ob) {
        EnumC139586g8 enumC139586g8;
        C24750yX.A0G(c6ob, 0);
        this.A0D = c6ob;
        synchronized (this) {
            enumC139586g8 = A03() ? EnumC139586g8.CACHED : EnumC139586g8.SEMI_CACHED;
        }
        InterfaceC165187nV interfaceC165187nV = this.A06;
        if (interfaceC165187nV != null) {
            interfaceC165187nV.CbJ(c6ob, enumC139586g8);
        }
        synchronized (this) {
            if (super.A01 < 0 && super.A00 < 0) {
                try {
                    wait(this.A00);
                } catch (InterruptedException unused) {
                }
                if (super.A01 < 0 && super.A00 < 0) {
                    this.A0C = false;
                    IOException iOExceptionA0H = AnonymousClass001.A0H("prefetch no bytes after connect wait");
                    this.A08 = iOExceptionA0H;
                    InterfaceC165187nV interfaceC165187nV2 = this.A06;
                    if (interfaceC165187nV2 == null) {
                        throw iOExceptionA0H;
                    }
                    interfaceC165187nV2.CbE(iOExceptionA0H);
                    throw iOExceptionA0H;
                }
            }
            A02(this.A06);
        }
        InterfaceC165187nV interfaceC165187nV3 = this.A06;
        if (interfaceC165187nV3 != null) {
            interfaceC165187nV3.CbL(this, AbstractC139646gE.A00(c6ob, this.A0B), true);
        }
        return super.A01;
    }

    @Override // p000X.InterfaceC165167nT
    public void cancel() {
        if (this.A0A) {
            InterfaceC165157nS interfaceC165157nS = super.A02;
            if (interfaceC165157nS != null) {
                interfaceC165157nS.cancel();
            }
            InterfaceC165187nV interfaceC165187nV = this.A06;
            if (interfaceC165187nV != null) {
                interfaceC165187nV.CbC();
            }
        }
    }

    @Override // p000X.InterfaceC56106Rw6, p000X.InterfaceC165177nU
    public void close() {
        InterfaceC165187nV interfaceC165187nV = this.A06;
        if (interfaceC165187nV != null) {
            C6OB c6ob = this.A0D;
            C6OB c6ob2 = AbstractC139646gE.A00;
            if (c6ob == null) {
                c6ob = AbstractC139646gE.A00;
            }
            interfaceC165187nV.CbD(this, c6ob, true);
            this.A06 = null;
        }
        synchronized (this) {
            this.A0C = false;
            InterfaceC165157nS interfaceC165157nS = super.A02;
            if (interfaceC165157nS != null) {
                try {
                    interfaceC165157nS.close();
                } catch (IOException unused) {
                }
                super.A02 = null;
            }
        }
    }

    @Override // p000X.InterfaceC55595RlI, p000X.InterfaceC165177nU
    public int read(byte[] bArr, int i, int i2) throws IOException {
        InterfaceC165157nS interfaceC165157nS;
        int iA00;
        InterfaceC165187nV interfaceC165187nV;
        C24750yX.A0G(bArr, 0);
        while (true) {
            if (this.A0C) {
                synchronized (this) {
                    iA00 = A00(bArr, i, i2);
                    if (iA00 > 0) {
                        InterfaceC165187nV interfaceC165187nV2 = this.A06;
                        if (interfaceC165187nV2 != null) {
                            C6OB c6ob = this.A0D;
                            C6OB c6ob2 = AbstractC139646gE.A00;
                            if (c6ob == null) {
                                c6ob = AbstractC139646gE.A00;
                            }
                            interfaceC165187nV2.BsL(this, c6ob, iA00, true);
                        }
                    } else {
                        try {
                            wait(this.A02);
                        } catch (InterruptedException unused) {
                        }
                    }
                }
            } else {
                IOException iOException = this.A08;
                if (iOException != null) {
                    InterfaceC165187nV interfaceC165187nV3 = this.A06;
                    if (interfaceC165187nV3 == null) {
                        throw iOException;
                    }
                    interfaceC165187nV3.CbE(iOException);
                    throw iOException;
                }
                int iA002 = A00(bArr, i, i2);
                if (iA002 > 0) {
                    InterfaceC165187nV interfaceC165187nV4 = this.A06;
                    if (interfaceC165187nV4 != null) {
                        C6OB c6ob3 = this.A0D;
                        C6OB c6ob4 = AbstractC139646gE.A00;
                        if (c6ob3 == null) {
                            c6ob3 = AbstractC139646gE.A00;
                        }
                        interfaceC165187nV4.BsL(this, c6ob3, iA002, true);
                    }
                    return iA002;
                }
                synchronized (this) {
                    interfaceC165157nS = super.A02;
                }
                if (interfaceC165157nS == null) {
                    return -1;
                }
                try {
                    iA00 = interfaceC165157nS.read(bArr, i, i2);
                    if (iA00 > 0 && (interfaceC165187nV = this.A06) != null) {
                        C6OB c6ob5 = this.A0D;
                        C6OB c6ob6 = AbstractC139646gE.A00;
                        if (c6ob5 == null) {
                            c6ob5 = AbstractC139646gE.A00;
                        }
                        interfaceC165187nV.BsL(this, c6ob5, iA00, true);
                        return iA00;
                    }
                } catch (IOException e) {
                    InterfaceC165187nV interfaceC165187nV5 = this.A06;
                    if (interfaceC165187nV5 != null) {
                        interfaceC165187nV5.CbE(e);
                    }
                    try {
                        interfaceC165157nS.close();
                    } catch (IOException unused2) {
                    }
                    super.A02 = null;
                    throw e;
                }
            }
        }
        return iA00;
    }
}
