package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TYR implements InterfaceC60156UBl {
    public final float A00;
    public final C57249Sje A01;

    public TYR(float f, float f2, float f3) {
        this.A00 = f3;
        C57249Sje c57249Sje = new C57249Sje();
        c57249Sje.A02 = 1.0f;
        double dSqrt = Math.sqrt(50.0d);
        c57249Sje.A00 = dSqrt;
        c57249Sje.A01 = 1.0f;
        if (f < 0.0f) {
            throw AnonymousClass001.A0L(AbstractC93724aA.A00(636));
        }
        c57249Sje.A01 = f;
        if (((float) (dSqrt * dSqrt)) <= 0.0f) {
            throw AnonymousClass001.A0L(AbstractC93724aA.A00(849));
        }
        c57249Sje.A00 = Math.sqrt(f2);
        this.A01 = c57249Sje;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x016a A[EDGE_INSN: B:91:0x016a->B:56:0x016a BREAK  A[LOOP:2: B:79:0x01f2->B:94:?], SYNTHETIC] */
    @Override // p000X.InterfaceC60156UBl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long Ako(float f, float f2, float f3) {
        double dLog;
        double dAbs;
        long j;
        double d;
        double d2;
        C57249Sje c57249Sje = this.A01;
        double d3 = c57249Sje.A00;
        float f4 = (float) (d3 * d3);
        float f5 = c57249Sje.A01;
        float f6 = this.A00;
        float f7 = (f - f2) / f6;
        float f8 = f3 / f6;
        if (f5 == 0.0f) {
            j = 9223372036854L;
        } else {
            double d4 = f4;
            double d5 = f5;
            double d6 = f8;
            double d7 = f7;
            double dSqrt = 2.0d * d5 * Math.sqrt(d4);
            double d8 = (dSqrt * dSqrt) - (4.0d * d4);
            double dSqrt2 = d8 < 0.0d ? 0.0d : Math.sqrt(d8);
            double d9 = -dSqrt;
            double d10 = (d9 + dSqrt2) * 0.5d;
            double dSqrt3 = (d8 < 0.0d ? Math.sqrt(Math.abs(d8)) : 0.0d) * 0.5d;
            double d11 = (d9 - dSqrt2) * 0.5d;
            if (d7 == 0.0d && d6 == 0.0d) {
                j = 0;
            } else {
                if (d7 < 0.0d) {
                    d6 = -d6;
                }
                double dAbs2 = Math.abs(d7);
                if (d5 > 1.0d) {
                    double d12 = d10 - d11;
                    double d13 = ((d10 * dAbs2) - d6) / d12;
                    double d14 = dAbs2 - d13;
                    dLog = Math.log(Math.abs(1.0d / d14)) / d10;
                    double dLog2 = Math.log(Math.abs(1.0d / d13)) / d11;
                    if ((Double.doubleToRawLongBits(dLog) & Long.MAX_VALUE) >= 9218868437227405312L) {
                        dLog = dLog2;
                    } else if ((Double.doubleToRawLongBits(dLog2) & Long.MAX_VALUE) < 9218868437227405312L) {
                        dLog = Math.max(dLog, dLog2);
                    }
                    double d15 = d14 * d10;
                    double dLog3 = Math.log(d15 / ((-d13) * d11)) / (d11 - d10);
                    if (Double.isNaN(dLog3) || dLog3 <= 0.0d) {
                        d = -1.0d;
                        d2 = d13 * d11;
                        if (Math.abs((d15 * Math.exp(d10 * dLog)) + (d2 * Math.exp(d11 * dLog))) >= 1.0E-4d) {
                            int i = 0;
                            do {
                                i++;
                                double dExp = Math.exp(d10 * dLog);
                                double dExp2 = Math.exp(d11 * dLog);
                                double d16 = dLog - ((((dExp * d14) + (dExp2 * d13)) + d) / ((d15 * dExp) + (d2 * dExp2)));
                                double dAbs3 = Math.abs(dLog - d16);
                                dLog = d16;
                                if (dAbs3 <= 0.001d) {
                                    break;
                                }
                            } while (i < 100);
                        }
                    } else if (dLog3 <= 0.0d || (-((d14 * Math.exp(d10 * dLog3)) + (d13 * Math.exp(d11 * dLog3)))) >= 1.0d) {
                        dLog = Math.log((-((d13 * d11) * d11)) / (d15 * d10)) / d12;
                        d = 1.0d;
                        d2 = d13 * d11;
                        if (Math.abs((d15 * Math.exp(d10 * dLog)) + (d2 * Math.exp(d11 * dLog))) >= 1.0E-4d) {
                        }
                    } else {
                        if (d13 > 0.0d && d14 < 0.0d) {
                            dLog = 0.0d;
                        }
                        d = -1.0d;
                        d2 = d13 * d11;
                        if (Math.abs((d15 * Math.exp(d10 * dLog)) + (d2 * Math.exp(d11 * dLog))) >= 1.0E-4d) {
                        }
                    }
                } else if (d5 < 1.0d) {
                    double d17 = (d6 - (d10 * dAbs2)) / dSqrt3;
                    dLog = Math.log(1.0d / Math.sqrt((dAbs2 * dAbs2) + (d17 * d17))) / d10;
                } else {
                    double d18 = 1.0d;
                    double d19 = d10 * dAbs2;
                    double d20 = d6 - d19;
                    double dLog4 = Math.log(Math.abs(1.0d / dAbs2)) / d10;
                    double dLog5 = Math.log(Math.abs(1.0d / d20));
                    int i2 = 0;
                    double dLog6 = dLog5;
                    int i3 = 0;
                    do {
                        dLog6 = dLog5 - Math.log(Math.abs(dLog6 / d10));
                        i3++;
                    } while (i3 < 6);
                    double d21 = dLog6 / d10;
                    if ((Double.doubleToRawLongBits(dLog4) & Long.MAX_VALUE) >= 9218868437227405312L) {
                        dLog4 = d21;
                    } else if ((Double.doubleToRawLongBits(d21) & Long.MAX_VALUE) < 9218868437227405312L) {
                        dLog4 = Math.max(dLog4, d21);
                    }
                    double d22 = (-(d19 + d20)) / (d10 * d20);
                    double dExp3 = Math.exp(d10 * d22);
                    double d23 = (dExp3 * dAbs2) + (d20 * d22 * dExp3);
                    if (Double.isNaN(d22) || d22 <= 0.0d) {
                        d18 = -1.0d;
                        do {
                            i2++;
                            double d24 = d10 * dLog4;
                            double dExp4 = Math.exp(d24);
                            dLog = dLog4 - ((((dAbs2 + (d20 * dLog4)) * dExp4) + d18) / ((((d24 + 1.0d) * d20) + d19) * dExp4));
                            dAbs = Math.abs(dLog4 - dLog);
                            dLog4 = dLog;
                            if (dAbs <= 0.001d) {
                                break;
                            }
                        } while (i2 < 100);
                    } else if (d22 <= 0.0d || (-d23) >= 1.0d) {
                        dLog4 = (-(2.0d / d10)) - (dAbs2 / d20);
                        do {
                            i2++;
                            double d242 = d10 * dLog4;
                            double dExp42 = Math.exp(d242);
                            dLog = dLog4 - ((((dAbs2 + (d20 * dLog4)) * dExp42) + d18) / ((((d242 + 1.0d) * d20) + d19) * dExp42));
                            dAbs = Math.abs(dLog4 - dLog);
                            dLog4 = dLog;
                            if (dAbs <= 0.001d) {
                            }
                        } while (i2 < 100);
                    } else {
                        if (d20 < 0.0d && dAbs2 > 0.0d) {
                            dLog4 = 0.0d;
                        }
                        d18 = -1.0d;
                        do {
                            i2++;
                            double d2422 = d10 * dLog4;
                            double dExp422 = Math.exp(d2422);
                            dLog = dLog4 - ((((dAbs2 + (d20 * dLog4)) * dExp422) + d18) / ((((d2422 + 1.0d) * d20) + d19) * dExp422));
                            dAbs = Math.abs(dLog4 - dLog);
                            dLog4 = dLog;
                            if (dAbs <= 0.001d) {
                            }
                        } while (i2 < 100);
                    }
                }
                j = (long) (dLog * 1000.0d);
            }
        }
        return j * 1000000;
    }

    @Override // p000X.InterfaceC60156UBl
    public float AmH(float f, float f2, float f3) {
        return 0.0f;
    }

    @Override // p000X.InterfaceC60156UBl
    public float BMj(float f, float f2, float f3, long j) {
        C57249Sje c57249Sje = this.A01;
        c57249Sje.A02 = f2;
        return AbstractC36440HSv.A00(c57249Sje.A00(f, f3, j / 1000000));
    }

    @Override // p000X.InterfaceC60156UBl
    public float BMu(float f, float f2, float f3, long j) {
        C57249Sje c57249Sje = this.A01;
        c57249Sje.A02 = f2;
        return AbstractC56224RyX.A03(c57249Sje.A00(f, f3, j / 1000000));
    }

    @Override // p000X.U7F
    public /* bridge */ /* synthetic */ InterfaceC60137UAc DKH(InterfaceC60042U5c interfaceC60042U5c) {
        TYI tyi = new TYI(this);
        TYW tyw = new TYW();
        tyw.A00 = tyi;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return tyw;
    }

    public TYR() {
        this(1.0f, 1500.0f, 0.01f);
    }
}
