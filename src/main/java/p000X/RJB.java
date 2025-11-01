package p000X;

import androidx.core.view.inputmethod.EditorInfoCompat;
import androidx.media3.common.util.Util;
import com.facebook.forker.Process;
import com.facebook.privacy.e2ee.KeyPairVersion;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RJB implements InterfaceC55947Rt1 {
    public double A00;
    public double A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public long A0A;
    public C133336Oj A0B;
    public C6OJ A0C;
    public C6OJ A0D;
    public InterfaceC56102Rvs A0E;
    public QJE A0F;
    public String A0G;
    public String A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;

    public static int A00(C133336Oj c133336Oj, int i, int i2, int i3) {
        AbstractC116205dI.A05(AbstractC36437HSs.A1Z(Math.max(Math.max(i, i2), i3), 31));
        int i4 = (1 << i) - 1;
        int i5 = (1 << i2) - 1;
        AbstractC29171Hy.A00(AbstractC29171Hy.A00(i4, i5), 1 << i3);
        if (c133336Oj.A01() < i) {
            return -1;
        }
        int iA03 = c133336Oj.A03(i);
        if (iA03 == i4) {
            if (c133336Oj.A01() < i2) {
                return -1;
            }
            int iA032 = c133336Oj.A03(i2);
            iA03 += iA032;
            if (iA032 == i5) {
                if (c133336Oj.A01() >= i3) {
                    return iA03 + c133336Oj.A03(i3);
                }
                return -1;
            }
        }
        return iA03;
    }

    public static void A01(C133336Oj c133336Oj) {
        int i;
        int iA03 = c133336Oj.A03(2);
        if (iA03 == 0) {
            i = 6;
        } else {
            int iA00 = A00(c133336Oj, 5, 8, 16) + 1;
            if (iA03 != 1) {
                if (iA03 == 2) {
                    boolean zA0C = c133336Oj.A0C();
                    int i2 = 5;
                    int i3 = zA0C ? 1 : 5;
                    int i4 = 6;
                    if (zA0C) {
                        i2 = 7;
                        i4 = 8;
                    }
                    int i5 = 0;
                    while (i5 < iA00) {
                        if (c133336Oj.A0C()) {
                            c133336Oj.A07(7);
                        } else {
                            if (c133336Oj.A03(2) == 3 && c133336Oj.A03(i2) * i3 != 0) {
                                c133336Oj.A05();
                            }
                            int iA032 = c133336Oj.A03(i4) * i3;
                            if (iA032 != 0 && iA032 != 180) {
                                c133336Oj.A05();
                            }
                            c133336Oj.A05();
                            if (iA032 != 0 && iA032 != 180 && c133336Oj.A0C()) {
                                i5++;
                            }
                        }
                        i5++;
                    }
                    return;
                }
                return;
            }
            i = iA00 * 7;
        }
        c133336Oj.A07(i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:462:0x039c, code lost:
    
        throw p000X.C152217Ae.A00(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:316:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:465:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:474:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:475:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x0406  */
    /* JADX WARN: Removed duplicated region for block: B:491:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:494:0x0469  */
    /* JADX WARN: Removed duplicated region for block: B:512:0x03eb A[SYNTHETIC] */
    @Override // p000X.InterfaceC55947Rt1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void AHt(C6OJ c6oj) throws C152217Ae {
        int i;
        double d;
        int iA03;
        StringBuilder sbA0k;
        int iA032;
        int i2;
        char c;
        char c2;
        int iA033;
        int i3;
        int iA00;
        int i4;
        double d2;
        long j;
        long j2;
        int i5;
        String str;
        AbstractC116205dI.A02(this.A0E);
        while (true) {
            int iA05 = c6oj.A05();
            if (iA05 <= 0) {
                return;
            }
            int i6 = this.A07;
            if (i6 == 0) {
                int i7 = this.A02;
                if ((i7 & 2) == 0) {
                    c6oj.A0X(c6oj.A00);
                } else {
                    if ((i7 & 4) == 0) {
                        while (c6oj.A05() > 0) {
                            int i8 = this.A08 << 8;
                            this.A08 = i8;
                            int iA0B = i8 | c6oj.A0B();
                            this.A08 = iA0B;
                            if ((iA0B & 16777215) == 12583333) {
                                c6oj.A0X(c6oj.A01 - 3);
                                this.A08 = 0;
                            }
                        }
                    }
                    this.A07 = 1;
                }
            } else if (i6 != 1) {
                QJE qje = this.A0F;
                int i9 = qje.A01;
                if (i9 == 1 || i9 == 17) {
                    C6OJ c6oj2 = this.A0C;
                    int i10 = c6oj.A01;
                    int iMin = Math.min(iA05, c6oj2.A05());
                    c6oj.A0a(c6oj2.A02, c6oj2.A01, iMin);
                    c6oj2.A0Y(iMin);
                    c6oj.A0X(i10);
                }
                int iA07 = AbstractC50863Ofy.A07(this.A0F.A00, this.A04, c6oj.A05());
                this.A0E.CtJ(c6oj, iA07);
                int i11 = this.A04 + iA07;
                this.A04 = i11;
                if (i11 != qje.A00) {
                    continue;
                } else {
                    int i12 = qje.A01;
                    if (i12 == 1) {
                        C133336Oj c133336Oj = new C133336Oj(this.A0C.A02);
                        int iA034 = c133336Oj.A03(8);
                        int iA035 = c133336Oj.A03(5);
                        if (iA035 != 31) {
                            switch (iA035) {
                                case 0:
                                    iA032 = 96000;
                                    break;
                                case 1:
                                    iA032 = 88200;
                                    break;
                                case 2:
                                    iA032 = 64000;
                                    break;
                                case 3:
                                    iA032 = 48000;
                                    break;
                                case 4:
                                    iA032 = 44100;
                                    break;
                                case 5:
                                    iA032 = 32000;
                                    break;
                                case 6:
                                    iA032 = 24000;
                                    break;
                                case 7:
                                    iA032 = 22050;
                                    break;
                                case 8:
                                    iA032 = 16000;
                                    break;
                                case 9:
                                    iA032 = 12000;
                                    break;
                                case 10:
                                    iA032 = 11025;
                                    break;
                                case 11:
                                    iA032 = 8000;
                                    break;
                                case 12:
                                    iA032 = 7350;
                                    break;
                                case 13:
                                case 14:
                                default:
                                    sbA0k = AnonymousClass001.A0k();
                                    sbA0k.append("Unsupported sampling rate index ");
                                    sbA0k.append(iA035);
                                    break;
                                case 15:
                                    iA032 = 57600;
                                    break;
                                case 16:
                                    iA032 = 51200;
                                    break;
                                case 17:
                                    iA032 = 40000;
                                    break;
                                case 18:
                                    iA032 = 38400;
                                    break;
                                case 19:
                                    iA032 = 34150;
                                    break;
                                case 20:
                                    iA032 = 28800;
                                    break;
                                case 21:
                                    iA032 = 25600;
                                    break;
                                case 22:
                                    iA032 = 20000;
                                    break;
                                case 23:
                                    iA032 = 19200;
                                    break;
                                case 24:
                                    iA032 = 17075;
                                    break;
                                case 25:
                                    iA032 = 14400;
                                    break;
                                case 26:
                                    iA032 = 12800;
                                    break;
                                case 27:
                                    iA032 = 9600;
                                    break;
                            }
                        } else {
                            iA032 = c133336Oj.A03(24);
                        }
                        int iA036 = c133336Oj.A03(3);
                        if (iA036 == 0) {
                            i2 = 768;
                        } else if (iA036 == 1) {
                            i2 = 1024;
                        } else if (iA036 == 2 || iA036 == 3) {
                            i2 = EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
                        } else if (iA036 == 4) {
                            i2 = 4096;
                        } else {
                            sbA0k = AnonymousClass001.A0k();
                            sbA0k.append("Unsupported coreSbrFrameLengthIndex ");
                            sbA0k.append(iA036);
                        }
                        if (iA036 != 0 && iA036 != 1) {
                            c = 2;
                            if (iA036 != 2) {
                                c = 3;
                                c2 = 1;
                                if (iA036 == 3) {
                                }
                                c133336Oj.A07(2);
                                A01(c133336Oj);
                                iA033 = c133336Oj.A03(5);
                                int iA002 = 0;
                                for (i3 = 0; i3 < iA033 + 1; i3++) {
                                    int iA037 = c133336Oj.A03(3);
                                    iA002 += A00(c133336Oj, 5, 8, 16) + 1;
                                    if ((iA037 == 0 || iA037 == 2) && c133336Oj.A0C()) {
                                        A01(c133336Oj);
                                    }
                                }
                                iA00 = A00(c133336Oj, 4, 8, 16) + 1;
                                c133336Oj.A05();
                                for (i4 = 0; i4 < iA00; i4++) {
                                    int iA038 = c133336Oj.A03(2);
                                    if (iA038 == 0) {
                                        if (AbstractC50865Og0.A1Z(c133336Oj, 3)) {
                                            c133336Oj.A07(13);
                                        }
                                        if (c2 > 0) {
                                            c133336Oj.A07(3);
                                            boolean zA1Z = AbstractC50865Og0.A1Z(c133336Oj, 8);
                                            boolean zA0C = c133336Oj.A0C();
                                            if (zA1Z) {
                                                c133336Oj.A07(5);
                                            }
                                            if (zA0C) {
                                                i5 = 6;
                                                c133336Oj.A07(i5);
                                            }
                                        }
                                    } else if (iA038 == 1) {
                                        if (AbstractC50865Og0.A1Z(c133336Oj, 3)) {
                                            c133336Oj.A07(13);
                                            c133336Oj.A05();
                                        }
                                        if (c2 > 0) {
                                            c133336Oj.A07(3);
                                            boolean zA1Z2 = AbstractC50865Og0.A1Z(c133336Oj, 8);
                                            boolean zA0C2 = c133336Oj.A0C();
                                            if (zA1Z2) {
                                                c133336Oj.A07(5);
                                            }
                                            if (zA0C2) {
                                                c133336Oj.A07(6);
                                            }
                                            int iA039 = c133336Oj.A03(2);
                                            if (iA039 > 0) {
                                                int iA08 = AbstractC50865Og0.A08(c133336Oj, 6, 2);
                                                if (AbstractC50865Og0.A1Z(c133336Oj, 4)) {
                                                    c133336Oj.A07(5);
                                                }
                                                if (iA039 == 2 || iA039 == 3) {
                                                    c133336Oj.A07(6);
                                                }
                                                if (iA08 == 2) {
                                                    c133336Oj.A05();
                                                }
                                            }
                                        }
                                        int iFloor = ((int) Math.floor(Math.log(iA002 - 1) / Math.log(2.0d))) + 1;
                                        int iA0310 = c133336Oj.A03(2);
                                        if (iA0310 > 0) {
                                            AbstractC50866Og1.A1C(c133336Oj, iFloor);
                                        }
                                        AbstractC50866Og1.A1C(c133336Oj, iFloor);
                                        if (c2 == 0 && iA0310 == 0) {
                                            c133336Oj.A05();
                                        }
                                    } else if (iA038 == 3) {
                                        A00(c133336Oj, 4, 8, 16);
                                        int iA003 = A00(c133336Oj, 4, 8, 16);
                                        if (c133336Oj.A0C()) {
                                            A00(c133336Oj, 8, 16, 0);
                                        }
                                        c133336Oj.A05();
                                        if (iA003 > 0) {
                                            i5 = iA003 * 8;
                                            c133336Oj.A07(i5);
                                        }
                                    }
                                }
                                byte[] bArr = null;
                                if (c133336Oj.A0C()) {
                                    int iA004 = A00(c133336Oj, 2, 4, 8) + 1;
                                    for (int i13 = 0; i13 < iA004; i13++) {
                                        int iA005 = A00(c133336Oj, 4, 8, 16);
                                        int iA006 = A00(c133336Oj, 4, 8, 16);
                                        if (iA005 == 7) {
                                            int iA072 = AbstractC50865Og0.A07(c133336Oj, 4);
                                            c133336Oj.A07(4);
                                            bArr = new byte[iA072];
                                            for (int i14 = 0; i14 < iA072; i14++) {
                                                bArr[i14] = (byte) c133336Oj.A03(8);
                                            }
                                        } else {
                                            c133336Oj.A07(iA006 * 8);
                                        }
                                    }
                                }
                                switch (iA032) {
                                    case 14700:
                                    case 16000:
                                        d2 = 3.0d;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        this.A05 = (int) (iA032 * d2);
                                        this.A06 = (int) (i2 * d2);
                                        j = this.A0A;
                                        j2 = this.A0F.A02;
                                        if (j != j2) {
                                            this.A0A = j2;
                                            String strA0Z = iA034 != -1 ? AbstractC10760Rg.A0Z("mhm1", String.format(".%02X", AnonymousClass001.A1Z(iA034))) : "mhm1";
                                            ImmutableList immutableListM412of = (bArr == null || bArr.length <= 0) ? null : ImmutableList.m412of((Object) Util.A07, (Object) bArr);
                                            C133136No c133136NoA0M = AbstractC50863Ofy.A0M();
                                            c133136NoA0M.A0W = this.A0H;
                                            c133136NoA0M.A01(this.A0G);
                                            c133136NoA0M.A02("audio/mhm1");
                                            c133136NoA0M.A0J = this.A05;
                                            c133136NoA0M.A0U = strA0Z;
                                            c133136NoA0M.A0a = immutableListM412of;
                                            this.A0E.AVT(AbstractC50863Ofy.A0O(c133136NoA0M));
                                        }
                                        this.A0I = true;
                                        break;
                                    case 22050:
                                    case 24000:
                                        d2 = 2.0d;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        this.A05 = (int) (iA032 * d2);
                                        this.A06 = (int) (i2 * d2);
                                        j = this.A0A;
                                        j2 = this.A0F.A02;
                                        if (j != j2) {
                                        }
                                        this.A0I = true;
                                        break;
                                    case 29400:
                                    case 32000:
                                    case 58800:
                                    case 64000:
                                        d2 = 1.5d;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        this.A05 = (int) (iA032 * d2);
                                        this.A06 = (int) (i2 * d2);
                                        j = this.A0A;
                                        j2 = this.A0F.A02;
                                        if (j != j2) {
                                        }
                                        this.A0I = true;
                                        break;
                                    case 44100:
                                    case 48000:
                                    case 88200:
                                    case 96000:
                                        d2 = 1.0d;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        this.A05 = (int) (iA032 * d2);
                                        this.A06 = (int) (i2 * d2);
                                        j = this.A0A;
                                        j2 = this.A0F.A02;
                                        if (j != j2) {
                                        }
                                        this.A0I = true;
                                        break;
                                    default:
                                        sbA0k = AnonymousClass001.A0k();
                                        sbA0k.append("Unsupported sampling rate ");
                                        sbA0k.append(iA032);
                                        break;
                                }
                            }
                        } else {
                            c = 0;
                        }
                        c2 = c;
                        c133336Oj.A07(2);
                        A01(c133336Oj);
                        iA033 = c133336Oj.A03(5);
                        int iA0022 = 0;
                        while (i3 < iA033 + 1) {
                        }
                        iA00 = A00(c133336Oj, 4, 8, 16) + 1;
                        c133336Oj.A05();
                        while (i4 < iA00) {
                        }
                        byte[] bArr2 = null;
                        if (c133336Oj.A0C()) {
                        }
                        switch (iA032) {
                            case 14700:
                            case 16000:
                                break;
                            case 22050:
                            case 24000:
                                break;
                            case 29400:
                            case 32000:
                            case 58800:
                            case 64000:
                                break;
                            case 44100:
                            case 48000:
                            case 88200:
                            case 96000:
                                break;
                        }
                    } else if (i12 == 17) {
                        C133336Oj c133336Oj2 = new C133336Oj(this.A0C.A02);
                        if (c133336Oj2.A0C()) {
                            c133336Oj2.A07(2);
                            iA03 = c133336Oj2.A03(13);
                        } else {
                            iA03 = 0;
                        }
                        this.A09 = iA03;
                    } else if (i12 == 2) {
                        if (this.A0I) {
                            this.A0L = false;
                            i = 1;
                        } else {
                            i = 0;
                        }
                        double d3 = ((this.A06 - this.A09) * 1000000.0d) / this.A05;
                        double d4 = this.A00;
                        long jRound = Math.round(d4);
                        if (this.A0J) {
                            this.A0J = false;
                            d = this.A01;
                        } else {
                            d = d4 + d3;
                        }
                        this.A00 = d;
                        this.A0E.CtU(null, i, this.A03, 0, jRound);
                        this.A0I = false;
                        this.A09 = 0;
                        this.A03 = 0;
                    }
                    this.A07 = 1;
                }
            } else {
                C6OJ c6oj3 = this.A0D;
                int iMin2 = Math.min(iA05, c6oj3.A05());
                c6oj.A0a(c6oj3.A02, c6oj3.A01, iMin2);
                c6oj3.A0Y(iMin2);
                if (c6oj3.A05() == 0) {
                    C6OJ c6oj4 = this.A0D;
                    int i15 = c6oj4.A00;
                    C133336Oj c133336Oj3 = this.A0B;
                    c133336Oj3.A03 = c6oj4.A02;
                    c133336Oj3.A02 = 0;
                    c133336Oj3.A00 = 0;
                    c133336Oj3.A01 = i15;
                    QJE qje2 = this.A0F;
                    c133336Oj3.A02();
                    int iA007 = A00(c133336Oj3, 3, 8, 8);
                    qje2.A01 = iA007;
                    if (iA007 != -1) {
                        AbstractC116205dI.A05(AbstractC36437HSs.A1Z(Math.max(Math.max(2, 8), 32), 63));
                        long j3 = (1 << 2) - 1;
                        long j4 = (1 << 8) - 1;
                        C6OZ.A00(C6OZ.A00(j3, j4), 1 << 32);
                        if (c133336Oj3.A01() >= 2) {
                            long jA03 = c133336Oj3.A03(2) & KeyPairVersion.UINT32MAX;
                            if (jA03 == j3) {
                                if (c133336Oj3.A01() >= 8) {
                                    long jA032 = c133336Oj3.A03(8) & KeyPairVersion.UINT32MAX;
                                    jA03 += jA032;
                                    if (jA032 == j4) {
                                        jA03 = c133336Oj3.A01() >= 32 ? jA03 + (c133336Oj3.A03(32) & KeyPairVersion.UINT32MAX) : -1L;
                                    }
                                }
                            }
                            qje2.A02 = jA03;
                            if (jA03 != -1) {
                                if (jA03 <= 16) {
                                    if (jA03 == 0) {
                                        int i16 = qje2.A01;
                                        if (i16 == 1) {
                                            str = "Mpegh3daConfig packet with invalid packet label 0";
                                        } else if (i16 == 2) {
                                            str = "Mpegh3daFrame packet with invalid packet label 0";
                                        } else if (i16 == 17) {
                                            str = "AudioTruncation packet with invalid packet label 0";
                                        }
                                    }
                                    int iA008 = A00(c133336Oj3, 11, 24, 24);
                                    qje2.A00 = iA008;
                                    if (iA008 != -1) {
                                        this.A04 = 0;
                                        this.A03 += iA008 + i15;
                                        c6oj3.A0X(0);
                                        this.A0E.CtJ(c6oj3, c6oj3.A00);
                                        c6oj3.A0V(2);
                                        this.A0C.A0V(this.A0F.A00);
                                        this.A0K = true;
                                        this.A07 = 2;
                                    }
                                } else {
                                    sbA0k = AnonymousClass001.A0k();
                                    sbA0k.append("Contains sub-stream with an invalid packet label ");
                                    sbA0k.append(jA03);
                                }
                            }
                        }
                    }
                    int i17 = c6oj3.A00;
                    if (i17 < 15) {
                        c6oj3.A0W(i17 + 1);
                    }
                }
                this.A0K = false;
            }
        }
        throw C152217Ae.A01(sbA0k.toString());
    }

    @Override // p000X.InterfaceC55947Rt1
    public void AM5(InterfaceC56085Rva interfaceC56085Rva, C53979QkH c53979QkH) {
        this.A0H = C53979QkH.A01(c53979QkH);
        this.A0E = C53979QkH.A00(interfaceC56085Rva, c53979QkH);
    }

    @Override // p000X.InterfaceC55947Rt1
    public void CgN(boolean z) {
    }

    @Override // p000X.InterfaceC55947Rt1
    public void CgO(long j, int i) {
        this.A02 = i;
        if (!this.A0L && (this.A03 != 0 || !this.A0K)) {
            this.A0J = true;
        }
        if (j != -9223372036854775807L) {
            double d = j;
            if (this.A0J) {
                this.A01 = d;
            } else {
                this.A00 = d;
            }
        }
    }

    @Override // p000X.InterfaceC55947Rt1
    public void CuS() {
        this.A07 = 0;
        this.A08 = 0;
        this.A0D.A0V(2);
        this.A04 = 0;
        this.A03 = 0;
        this.A05 = Process.WAIT_RESULT_STOPPED;
        this.A06 = -1;
        this.A09 = 0;
        this.A0A = -1L;
        this.A0I = false;
        this.A0J = false;
        this.A0K = true;
        this.A0L = true;
        this.A00 = -9.223372036854776E18d;
        this.A01 = -9.223372036854776E18d;
    }
}
