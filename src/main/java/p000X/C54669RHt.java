package p000X;

import android.util.Pair;
import androidx.media3.common.util.Util;
import com.facebook.privacy.e2ee.KeyPairVersion;
import com.google.common.collect.ImmutableList;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.RHt, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54669RHt implements InterfaceC55963RtL {
    public InterfaceC56085Rva A04;
    public InterfaceC56102Rvs A05;
    public InterfaceC55895Rrw A06;
    public int A01 = 0;
    public long A03 = -1;
    public int A00 = -1;
    public long A02 = -1;

    @Override // p000X.InterfaceC55963RtL
    public /* synthetic */ List BEZ() {
        return ImmutableList.m410of();
    }

    @Override // p000X.InterfaceC55963RtL
    public void BTS(InterfaceC56085Rva interfaceC56085Rva) {
        this.A04 = interfaceC56085Rva;
        this.A05 = interfaceC56085Rva.DFQ(0, 1);
        interfaceC56085Rva.ARX();
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x01dd, code lost:
    
        if (r16 != 0) goto L65;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01d7  */
    @Override // p000X.InterfaceC55963RtL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int Ckh(InterfaceC56108Rw8 interfaceC56108Rw8, C53417QGi c53417QGi) throws C152217Ae {
        int i;
        String strA0C;
        long jA0I;
        byte[] bArr;
        StringBuilder sbA0k;
        String str;
        String string;
        int iBitCount;
        int iA05;
        InterfaceC56085Rva interfaceC56085Rva;
        InterfaceC56102Rvs interfaceC56102Rvs;
        String str2;
        RJJ rjj;
        AbstractC116205dI.A02(this.A05);
        int i2 = this.A01;
        if (i2 == 0) {
            i = 1;
            AbstractC116205dI.A06(AnonymousClass001.A1O((interfaceC56108Rw8.B6d() > 0L ? 1 : (interfaceC56108Rw8.B6d() == 0L ? 0 : -1))));
            int i3 = this.A00;
            if (i3 != -1) {
                interfaceC56108Rw8.DB5(i3);
                this.A01 = 4;
                return 0;
            }
            if (!AbstractC53839Qh4.A01(interfaceC56108Rw8)) {
                strA0C = "Unsupported or unrecognized wav file type.";
                throw C152217Ae.A00(strA0C);
            }
            interfaceC56108Rw8.DB5((int) (interfaceC56108Rw8.B55() - interfaceC56108Rw8.B6d()));
            this.A01 = i;
            return 0;
        }
        if (i2 == 1) {
            C6OJ c6ojA0R = AbstractC50863Ofy.A0R(8);
            QIB qibA00 = QIB.A00(c6ojA0R, interfaceC56108Rw8);
            if (qibA00.A00 != 1685272116) {
                interfaceC56108Rw8.Cs1();
                jA0I = -1;
            } else {
                interfaceC56108Rw8.A81(8);
                c6ojA0R.A0X(0);
                InterfaceC56108Rw8.A01(c6ojA0R, interfaceC56108Rw8, 8);
                jA0I = c6ojA0R.A0I();
                interfaceC56108Rw8.DB5(((int) qibA00.A01) + 8);
            }
            this.A03 = jA0I;
            i = 2;
        } else if (i2 == 2) {
            C6OJ c6ojA0R2 = AbstractC50863Ofy.A0R(16);
            long j = AbstractC53839Qh4.A00(c6ojA0R2, interfaceC56108Rw8, 1718449184).A01;
            AbstractC116205dI.A06(C18O.A1S((j > 16L ? 1 : (j == 16L ? 0 : -1))));
            InterfaceC56108Rw8.A01(c6ojA0R2, interfaceC56108Rw8, 16);
            c6ojA0R2.A0X(0);
            int iA09 = c6ojA0R2.A09();
            int iA092 = c6ojA0R2.A09();
            int iA08 = c6ojA0R2.A08();
            c6ojA0R2.A08();
            int iA093 = c6ojA0R2.A09();
            int iA094 = c6ojA0R2.A09();
            int i4 = ((int) j) - 16;
            if (i4 > 0) {
                bArr = new byte[i4];
                interfaceC56108Rw8.Cgq(bArr, 0, i4);
                if (iA09 == 65534 && i4 == 24) {
                    C6OJ c6ojA0P = AbstractC50865Og0.A0P(bArr);
                    c6ojA0P.A09();
                    int iA095 = c6ojA0P.A09();
                    if (iA095 == 0 || iA095 == iA094) {
                        int iA082 = c6ojA0P.A08();
                        if ((iA082 >> 18) != 0) {
                            sbA0k = AnonymousClass001.A0k();
                            str = "invalid channel mask ";
                        } else if (iA082 == 0 || (iBitCount = Integer.bitCount(iA082)) == iA092) {
                            iA09 = c6ojA0P.A09();
                            byte[] bArr2 = new byte[14];
                            c6ojA0P.A0a(bArr2, 0, 14);
                            if (!Arrays.equals(bArr2, AbstractC53839Qh4.A01) && !Arrays.equals(bArr2, AbstractC53839Qh4.A00)) {
                                string = "invalid wav format extension guid";
                            }
                        } else {
                            sbA0k = AnonymousClass001.A0k();
                            sbA0k.append("invalid number of channels (");
                            sbA0k.append(iBitCount);
                            str = ") in channel mask ";
                        }
                        sbA0k.append(str);
                        sbA0k.append(iA082);
                    } else {
                        sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("validBits ( ");
                        sbA0k.append(iA095);
                        sbA0k.append(")  != bitsPerSample( ");
                        sbA0k.append(iA094);
                        sbA0k.append(") are not supported");
                    }
                    string = sbA0k.toString();
                }
                throw C152217Ae.A01(string);
            }
            bArr = Util.A07;
            interfaceC56108Rw8.DB5((int) (interfaceC56108Rw8.B55() - interfaceC56108Rw8.B6d()));
            PrC prC = new PrC();
            prC.A03 = iA092;
            prC.A02 = iA08;
            prC.A01 = iA093;
            prC.A00 = iA094;
            prC.A04 = bArr;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            if (iA09 == 17) {
                InterfaceC56085Rva interfaceC56085Rva2 = this.A04;
                InterfaceC56102Rvs interfaceC56102Rvs2 = this.A05;
                RJK rjk = new RJK();
                rjk.A04 = interfaceC56085Rva2;
                rjk.A05 = interfaceC56102Rvs2;
                rjk.A06 = prC;
                int iMax = Math.max(1, iA08 / 10);
                rjk.A01 = iMax;
                C6OJ c6ojA0P2 = AbstractC50865Og0.A0P(bArr);
                c6ojA0P2.A09();
                int iA096 = c6ojA0P2.A09();
                rjk.A00 = iA096;
                int i5 = (((iA093 - (iA092 * 4)) * 8) / (iA094 * iA092)) + 1;
                if (iA096 != i5) {
                    strA0C = AbstractC10760Rg.A0C(i5, iA096, "Expected frames per block: ", "; got: ");
                    throw C152217Ae.A00(strA0C);
                }
                int i6 = ((iMax + iA096) - 1) / iA096;
                rjk.A07 = new byte[iA093 * i6];
                rjk.A03 = AbstractC50863Ofy.A0R(i6 * iA096 * 2 * iA092);
                int i7 = ((iA08 * iA093) * 8) / iA096;
                C133136No c133136NoA0M = AbstractC50863Ofy.A0M();
                c133136NoA0M.A02("audio/raw");
                c133136NoA0M.A03 = i7;
                c133136NoA0M.A0G = i7;
                c133136NoA0M.A0C = iMax * 2 * iA092;
                c133136NoA0M.A04 = iA092;
                c133136NoA0M.A0J = iA08;
                c133136NoA0M.A0F = 2;
                rjk.A02 = AbstractC50863Ofy.A0O(c133136NoA0M);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                rjj = rjk;
            } else {
                if (iA09 == 6) {
                    interfaceC56085Rva = this.A04;
                    interfaceC56102Rvs = this.A05;
                    str2 = "audio/g711-alaw";
                } else if (iA09 == 7) {
                    interfaceC56085Rva = this.A04;
                    interfaceC56102Rvs = this.A05;
                    str2 = "audio/g711-mlaw";
                } else {
                    if (iA09 != 1) {
                        if (iA09 != 3) {
                            if (iA09 == 65534) {
                            }
                        } else if (iA094 == 32) {
                            iA05 = 4;
                            interfaceC56085Rva = this.A04;
                            interfaceC56102Rvs = this.A05;
                            str2 = "audio/raw";
                            rjj = new RJJ(interfaceC56085Rva, interfaceC56102Rvs, prC, str2, iA05);
                        }
                        sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("Unsupported WAV format type: ");
                        sbA0k.append(iA09);
                        string = sbA0k.toString();
                        throw C152217Ae.A01(string);
                    }
                    iA05 = Util.A05(ByteOrder.LITTLE_ENDIAN, iA094);
                }
                iA05 = -1;
                rjj = new RJJ(interfaceC56085Rva, interfaceC56102Rvs, prC, str2, iA05);
            }
            this.A06 = rjj;
            i = 3;
        } else {
            if (i2 != 3) {
                long j2 = this.A02;
                AbstractC116205dI.A06(AnonymousClass001.A1N((j2 > (-1L) ? 1 : (j2 == (-1L) ? 0 : -1))));
                long jB6d = j2 - interfaceC56108Rw8.B6d();
                InterfaceC55895Rrw interfaceC55895Rrw = this.A06;
                AbstractC116205dI.A01(interfaceC55895Rrw);
                return interfaceC55895Rrw.CtN(interfaceC56108Rw8, jB6d) ? -1 : 0;
            }
            interfaceC56108Rw8.Cs1();
            QIB qibA002 = AbstractC53839Qh4.A00(AbstractC50863Ofy.A0R(8), interfaceC56108Rw8, 1684108385);
            interfaceC56108Rw8.DB5(8);
            Pair pairCreate = Pair.create(Long.valueOf(interfaceC56108Rw8.B6d()), Long.valueOf(qibA002.A01));
            int iA07 = AbstractC50864Ofz.A07(pairCreate);
            this.A00 = iA07;
            long jA07 = AnonymousClass001.A07(pairCreate.second);
            long j3 = this.A03;
            if (j3 != -1 && jA07 == KeyPairVersion.UINT32MAX) {
                jA07 = j3;
            }
            long j4 = iA07 + jA07;
            this.A02 = j4;
            long length = interfaceC56108Rw8.getLength();
            if (length != -1 && j4 > length) {
                AbstractC116545dq.A04("WavExtractor", AbstractC10760Rg.A0j("Data exceeds input length: ", ", ", j4, length));
                this.A02 = length;
            }
            InterfaceC55895Rrw interfaceC55895Rrw2 = this.A06;
            AbstractC116205dI.A01(interfaceC55895Rrw2);
            interfaceC55895Rrw2.BTD(this.A00, this.A02);
            i = 4;
        }
        this.A01 = i;
        return 0;
    }

    @Override // p000X.InterfaceC55963RtL
    public void CuT(long j, long j2) {
        this.A01 = j == 0 ? 0 : 4;
        InterfaceC55895Rrw interfaceC55895Rrw = this.A06;
        if (interfaceC55895Rrw != null) {
            interfaceC55895Rrw.Crp(j2);
        }
    }

    @Override // p000X.InterfaceC55963RtL
    public boolean DBG(InterfaceC56108Rw8 interfaceC56108Rw8) {
        return AbstractC53839Qh4.A01(interfaceC56108Rw8);
    }

    @Override // p000X.InterfaceC55963RtL
    public void release() {
    }
}
