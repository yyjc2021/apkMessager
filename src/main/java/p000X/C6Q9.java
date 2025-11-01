package p000X;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;
import java.util.Random;

/* renamed from: X.6Q9 */
/* loaded from: classes4.dex */
public final class C6Q9 extends AbstractC56263RzF implements InterfaceC162237iP {
    public byte[] A00;
    public C6QK[] A01;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void A03(C6Q5 c6q5, C6Q6 c6q6, String[] strArr) {
        C58364TBq[] c58364TBqArr;
        List list;
        AbstractC57168Sha[] abstractC57168ShaArr;
        List list2;
        int iA00;
        C6QK[] c6qkArr = this.A01;
        if (c6qkArr != null && strArr != null) {
            for (C6QK c6qk : c6qkArr) {
                byte[] bArr = c6qk.A0B;
                if (bArr != null) {
                    ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
                    byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
                    int iPosition = byteBufferWrap.position();
                    int i = byteBufferWrap.getInt(iPosition) + iPosition;
                    String str = strArr[c6qk.A02];
                    switch (str.hashCode()) {
                        case -1202599304:
                            if (str.equals("RandomSubdocument") && (iA00 = C6Q8.A00(byteBufferWrap, i, 0)) != 0) {
                                int i2 = byteBufferWrap.getInt(byteBufferWrap.getInt(iA00) + iA00);
                                int i3 = iA00 + byteBufferWrap.getInt(iA00) + 4;
                                int[] iArr = new int[i2];
                                for (int i4 = 0; i4 < i2; i4++) {
                                    iArr[i4] = byteBufferWrap.getInt((i4 * 4) + i3);
                                }
                                c6qk.A03 = iArr[new Random().nextInt(i2)];
                                break;
                            }
                            break;
                        case 80074991:
                            if (str.equals("Sound")) {
                                c6qk.A0C = C6Q8.A04(byteBufferWrap, i, 0);
                                c6qk.A0D = (C6QC[]) C6Q8.A06(C6QC.class, byteBufferWrap, i, 1);
                                break;
                            }
                            break;
                        case 339512554:
                            if (str.equals("LayerTags")) {
                                c6qk.A0E = C6Q8.A07(byteBufferWrap, i, 0);
                                c6qk.A0C = C6Q8.A04(byteBufferWrap, i, 0);
                                c6qk.A0D = (C6QC[]) C6Q8.A06(C6QC.class, byteBufferWrap, i, 1);
                                break;
                            }
                            break;
                        case 1572589447:
                            if (str.equals("TrimPath")) {
                                c6qk.A0A = (C6QC) C6Q8.A01(C6QC.class, byteBufferWrap, i, 0);
                                c6qk.A08 = (C6QC) C6Q8.A01(C6QC.class, byteBufferWrap, i, 1);
                                c6qk.A09 = (C6QC) C6Q8.A01(C6QC.class, byteBufferWrap, i, 2);
                                c6qk.A05 = (C6QD) C6Q8.A01(C6QD.class, byteBufferWrap, i, 3);
                                c6qk.A04 = (C6QH) C6Q8.A01(C6QH.class, byteBufferWrap, i, 4);
                                c6qk.A07 = (C6QC) C6Q8.A01(C6QC.class, byteBufferWrap, i, 5);
                                int iA002 = C6Q8.A00(byteBufferWrap, i, 6);
                                c6qk.A00 = iA002 != 0 ? byteBufferWrap.get(iA002) : (byte) 0;
                                int iA003 = C6Q8.A00(byteBufferWrap, i, 7);
                                c6qk.A01 = iA003 != 0 ? byteBufferWrap.get(iA003) : (byte) 0;
                                c6qk.A06 = (C6QC) C6Q8.A01(C6QC.class, byteBufferWrap, i, 8);
                                break;
                            }
                            break;
                    }
                }
                String str2 = strArr[c6qk.A02];
                switch (str2.hashCode()) {
                    case -1202599304:
                        if (str2.equals("RandomSubdocument")) {
                            this.A0N = c6qk.A03;
                        } else {
                            continue;
                        }
                    case 80074991:
                        if (!str2.equals("Sound")) {
                        }
                        break;
                    case 339512554:
                        if (str2.equals("LayerTags")) {
                            this.A0z = c6qk.A0E;
                            break;
                        }
                    case 1572589447:
                        if (str2.equals("TrimPath")) {
                            C6QC c6qc = c6qk.A0A;
                            if (c6qc != null) {
                                float f = c6qc.A00;
                                if (f == -1.0f) {
                                    f = 0.0f;
                                }
                                this.A0H = f;
                                if (((C7JE) c6qc).A00 != null) {
                                    this.A0o = c6qc;
                                }
                            }
                            C6QC c6qc2 = c6qk.A08;
                            if (c6qc2 != null) {
                                float f2 = c6qc2.A00;
                                if (f2 == -1.0f) {
                                    f2 = 0.0f;
                                }
                                this.A0F = f2;
                                if (((C7JE) c6qc2).A00 != null) {
                                    this.A0m = c6qc2;
                                }
                            }
                            C6QC c6qc3 = c6qk.A09;
                            if (c6qc3 != null) {
                                float f3 = c6qc3.A00;
                                this.A0G = f3 != -1.0f ? f3 : 0.0f;
                                if (((C7JE) c6qc3).A00 != null) {
                                    this.A0n = c6qc3;
                                }
                            }
                            C6QD c6qd = c6qk.A05;
                            if (c6qd != null) {
                                this.A0f = (C158697cP) ((C79T) c6qd).A00;
                                if (((C7JD) c6qd).A00 != null) {
                                    this.A0a = c6qd;
                                }
                                C6QH c6qh = c6qk.A04;
                                if (c6qh != null) {
                                    this.A0T = (C58929TfC) ((C79T) c6qh).A00;
                                    if (((C7JD) c6qh).A00 != null) {
                                        this.A0d = c6qh;
                                    }
                                }
                                C6QC c6qc4 = c6qk.A07;
                                if (c6qc4 != null) {
                                    this.A09 = c6qc4.A00;
                                    if (((C7JE) c6qc4).A00 != null) {
                                        this.A0l = c6qc4;
                                    }
                                }
                                super.A00 = c6qk.A00;
                                super.A01 = c6qk.A01;
                                C6QC c6qc5 = c6qk.A06;
                                if (c6qc5 != null) {
                                    this.A05 = c6qc5.A00;
                                    if (((C7JE) c6qc5).A00 != null) {
                                        this.A0i = c6qc5;
                                    }
                                }
                            }
                        } else {
                            continue;
                        }
                    default:
                }
                this.A00 = c6qk.A0C;
                C6QC[] c6qcArr = c6qk.A0D;
                if (c6qcArr != null) {
                    this.A0w = new float[]{c6qc.A00, c6qc.A00};
                    C6QC c6qc6 = c6qcArr[0];
                    C6QC c6qc7 = c6qcArr[1];
                    if (((C7JE) c6qc6).A00 != null && ((C7JE) c6qc7).A00 != null) {
                        this.A0y = new C7JE[]{c6qc6, c6qcArr[1]};
                    }
                }
            }
        }
        int i5 = this.A0N;
        if (i5 != -1 && (abstractC57168ShaArr = c6q6.A01) != null && (list2 = c6q5.A01) != null) {
            this.A0N = list2.indexOf(abstractC57168ShaArr[i5]);
        }
        int i6 = this.A0L;
        if (i6 != -1 && (c58364TBqArr = c6q6.A00) != null && (list = c6q5.A00) != null) {
            this.A0L = list.indexOf(c58364TBqArr[i6]);
        }
        AbstractC56263RzF[] abstractC56263RzFArr = this.A0x;
        if (abstractC56263RzFArr != null) {
            for (AbstractC56263RzF abstractC56263RzF : abstractC56263RzFArr) {
                ((C6Q9) abstractC56263RzF).A03(c6q5, c6q6, strArr);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC162237iP
    public void AMd(int i, ByteBuffer byteBuffer) {
        C58929TfC c58929TfC;
        Sf3 sf3;
        int iA00 = C6Q8.A00(byteBuffer, i, 0);
        this.A0M = iA00 != 0 ? byteBuffer.getInt(iA00) : 0;
        this.A0x = (AbstractC56263RzF[]) C6Q8.A06(C6Q9.class, byteBuffer, i, 1);
        int iA002 = C6Q8.A00(byteBuffer, i, 2);
        this.A04 = iA002 != 0 ? byteBuffer.getFloat(iA002) : 0.0f;
        int iA003 = C6Q8.A00(byteBuffer, i, 3);
        this.A0E = iA003 != 0 ? byteBuffer.getFloat(iA003) : 1.0f;
        C79T c79t = (C79T) C6Q8.A01(C6QA.class, byteBuffer, i, 4);
        if (c79t != null) {
            this.A0g = (C158687cO) c79t.A00;
            if (((C7JD) c79t).A00 != null) {
                this.A0X = c79t;
            }
        }
        C6QC c6qc = (C6QC) C6Q8.A01(C6QC.class, byteBuffer, i, 5);
        if (c6qc != null) {
            float f = c6qc.A00;
            if (f == -1.0f) {
                f = 0.0f;
            }
            this.A0I = f;
            if (((C7JE) c6qc).A00 != null) {
                this.A0p = c6qc;
            }
        }
        C6QC c6qc2 = (C6QC) C6Q8.A01(C6QC.class, byteBuffer, i, 6);
        if (c6qc2 != null) {
            float f2 = c6qc2.A00;
            if (f2 == -1.0f) {
                f2 = 0.0f;
            }
            this.A0J = f2;
            if (((C7JE) c6qc2).A00 != null) {
                this.A0q = c6qc2;
            }
        }
        C6QC c6qc3 = (C6QC) C6Q8.A01(C6QC.class, byteBuffer, i, 7);
        if (c6qc3 != null) {
            float f3 = c6qc3.A00;
            if (f3 == -1.0f) {
                f3 = 0.0f;
            }
            this.A08 = f3;
            if (((C7JE) c6qc3).A00 != null) {
                this.A0k = c6qc3;
            }
        }
        C79T c79t2 = (C79T) C6Q8.A01(C6QA.class, byteBuffer, i, 8);
        if (c79t2 != null) {
            this.A0h = (C158687cO) c79t2.A00;
            if (((C7JD) c79t2).A00 != null) {
                this.A0c = c79t2;
            }
        }
        C79T c79t3 = (C79T) C6Q8.A01(C6QD.class, byteBuffer, i, 9);
        if (c79t3 != null) {
            this.A0f = (C158697cP) c79t3.A00;
            if (((C7JD) c79t3).A00 != null) {
                this.A0a = c79t3;
            }
        }
        C6QC c6qc4 = (C6QC) C6Q8.A01(C6QC.class, byteBuffer, i, 10);
        if (c6qc4 != null) {
            float f4 = c6qc4.A00;
            if (f4 == -1.0f) {
                f4 = 0.0f;
            }
            this.A06 = f4;
            if (((C7JE) c6qc4).A00 != null) {
                this.A0j = c6qc4;
            }
        } else {
            this.A06 = 1.0f;
        }
        C79T c79t4 = (C79T) C6Q8.A01(C6QH.class, byteBuffer, i, 11);
        if (c79t4 != null) {
            this.A0S = (C58929TfC) c79t4.A00;
            if (((C7JD) c79t4).A00 != null) {
                this.A0Z = c79t4;
            }
        }
        C79T c79t5 = (C79T) C6Q8.A01(C6QH.class, byteBuffer, i, 12);
        if (c79t5 != null) {
            this.A0T = (C58929TfC) c79t5.A00;
            if (((C7JD) c79t5).A00 != null) {
                this.A0d = c79t5;
            }
        }
        C6QC c6qc5 = (C6QC) C6Q8.A01(C6QC.class, byteBuffer, i, 13);
        if (c6qc5 != null) {
            float f5 = c6qc5.A00;
            if (f5 == -1.0f) {
                f5 = 0.0f;
            }
            this.A09 = f5;
            if (((C7JE) c6qc5).A00 != null) {
                this.A0l = c6qc5;
            }
        }
        int iA004 = C6Q8.A00(byteBuffer, i, 14);
        super.A00 = iA004 != 0 ? byteBuffer.get(iA004) : (byte) 0;
        this.A0V = (C7Se) C6Q8.A01(C6QJ.class, byteBuffer, i, 15);
        int iA005 = C6Q8.A00(byteBuffer, i, 16);
        super.A01 = iA005 != 0 ? byteBuffer.get(iA005) : (byte) 0;
        C6QC c6qc6 = (C6QC) C6Q8.A01(C6QC.class, byteBuffer, i, 17);
        if (c6qc6 != null) {
            this.A05 = c6qc6.A00;
            if (((C7JE) c6qc6).A00 != null) {
                this.A0i = c6qc6;
            }
        } else {
            this.A05 = -1.0f;
        }
        int iA006 = C6Q8.A00(byteBuffer, i, 18);
        this.A0L = iA006 != 0 ? byteBuffer.getInt(iA006) : -1;
        this.A0K = -1;
        int iA007 = C6Q8.A00(byteBuffer, i, 19);
        this.A0N = iA007 != 0 ? byteBuffer.getInt(iA007) : -1;
        this.A01 = (C6QK[]) C6Q8.A06(C6QK.class, byteBuffer, i, 20);
        int iA008 = C6Q8.A00(byteBuffer, i, 21);
        this.A07 = iA008 != 0 ? byteBuffer.getFloat(iA008) : 0.0f;
        C79T c79t6 = (C79T) C6Q8.A01(C6QD.class, byteBuffer, i, 22);
        if (c79t6 != null) {
            this.A0e = (C158697cP) c79t6.A00;
            if (((C7JD) c79t6).A00 != null) {
                this.A0Y = c79t6;
            }
        }
        this.A0b = (C7JD) C6Q8.A01(C6QD.class, byteBuffer, i, 23);
        boolean z = false;
        int iA009 = C6Q8.A00(byteBuffer, i, 24);
        if (iA009 != 0) {
            z = true;
            if (byteBuffer.get(iA009) != 1) {
                z = false;
            }
        }
        this.A0u = z;
        int iA0010 = C6Q8.A00(byteBuffer, i, 25);
        this.A02 = iA0010 != 0 ? byteBuffer.get(iA0010) : (byte) 0;
        int iA0011 = C6Q8.A00(byteBuffer, i, 26);
        this.A03 = iA0011 != 0 ? byteBuffer.get(iA0011) : (byte) 0;
        this.A0t = true;
        this.A0s = C6Q8.A03(byteBuffer, i, 27);
        C6Q8.A03(byteBuffer, i, 28);
        int iA0012 = C6Q8.A00(byteBuffer, i, 29);
        this.A0C = iA0012 != 0 ? byteBuffer.getFloat(iA0012) : 0.0f;
        int iA0013 = C6Q8.A00(byteBuffer, i, 30);
        if (iA0013 != 0) {
            InterfaceC162237iP interfaceC162237iP = (InterfaceC162237iP) C6QI.class.newInstance();
            interfaceC162237iP.AMd(iA0013, byteBuffer);
            c58929TfC = interfaceC162237iP;
        } else {
            c58929TfC = null;
        }
        this.A0U = c58929TfC;
        int iA0014 = C6Q8.A00(byteBuffer, i, 31);
        this.A0A = iA0014 != 0 ? byteBuffer.getFloat(iA0014) : 0.0f;
        int iA0015 = C6Q8.A00(byteBuffer, i, 32);
        if (iA0015 != 0) {
            byteBuffer.getFloat(iA0015);
        }
        int iA0016 = C6Q8.A00(byteBuffer, i, 33);
        this.A0D = iA0016 != 0 ? byteBuffer.getFloat(iA0016) : 0.0f;
        int iA0017 = C6Q8.A00(byteBuffer, i, 34);
        this.A0B = iA0017 != 0 ? byteBuffer.getFloat(iA0017) : 0.0f;
        boolean z2 = false;
        int iA0018 = C6Q8.A00(byteBuffer, i, 35);
        if (iA0018 != 0) {
            z2 = true;
            if (byteBuffer.get(iA0018) != 1) {
                z2 = false;
            }
        }
        this.A0v = z2;
        int iA0019 = C6Q8.A00(byteBuffer, i, 37);
        if (iA0019 != 0) {
            InterfaceC162237iP interfaceC162237iP2 = (InterfaceC162237iP) C6Q7.class.newInstance();
            interfaceC162237iP2.AMd(iA0019, byteBuffer);
            sf3 = interfaceC162237iP2;
        } else {
            sf3 = null;
        }
        this.A0r = sf3;
    }
}
