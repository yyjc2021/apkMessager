package p000X;

import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.smartcapture.logging.C0251MC;
import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Arrays;

/* renamed from: X.3sV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C82673sV extends AbstractC39331nJ {
    public int A00;
    public int A01;
    public int A02;
    public boolean A03;
    public byte[] A04;
    public int[] A05;
    public InputStream A06;
    public boolean A07;
    public final C38521lZ A08;

    public C82673sV(AbstractC91914Qt abstractC91914Qt, C39321nI c39321nI, C38521lZ c38521lZ, InputStream inputStream, byte[] bArr, int i, int i2, int i3, int i4, boolean z) {
        super(c39321nI, i);
        ((AbstractC39331nJ) this).A00 = abstractC91914Qt;
        this.A05 = new int[16];
        this.A06 = inputStream;
        this.A08 = c38521lZ;
        this.A04 = bArr;
        super.A05 = i2;
        super.A04 = i3;
        ((AbstractC90564Kn) this).A03 = i2 - i4;
        this.A0I = (-i2) + i4;
        this.A07 = z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0024, code lost:
    
        if (r6 == 58) goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003a A[PHI: r0 r6
      0x003a: PHI (r0v3 int) = (r0v2 int), (r0v6 int) binds: [B:11:0x002c, B:15:0x0038] A[DONT_GENERATE, DONT_INLINE]
      0x003a: PHI (r6v3 byte) = (r6v2 byte), (r6v4 byte) binds: [B:11:0x002c, B:15:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final int A00() {
        int i = super.A05;
        if (i + 4 < super.A04) {
            byte[] bArr = this.A04;
            byte b = bArr[i];
            if (b != 58) {
                if (b == 32 || b == 9) {
                    i++;
                    super.A05 = i;
                    b = bArr[i];
                }
            }
            int i2 = i + 1;
            super.A05 = i2;
            byte b2 = bArr[i2];
            if (b2 > 32) {
                if (b2 != 47 && b2 != 35) {
                    super.A05 = i2 + 1;
                    return b2;
                }
            } else if (b2 == 32 || b2 == 9) {
                i2++;
                super.A05 = i2;
                b2 = bArr[i2];
                if (b2 > 32) {
                }
            }
            return A09(true);
        }
        return A09(false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0037, code lost:
    
        if (r3.A05 < r3.A04) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x003d, code lost:
    
        if (A0p() != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0055, code lost:
    
        throw A18(p000X.AbstractC10760Rg.A0k(p000X.C18M.A00(870), r3.A0B.A04(), " entries"));
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0056, code lost:
    
        r2 = r3.A04;
        r0 = r3.A05;
        r1 = r0 + 1;
        r3.A05 = r1;
        r2 = r2[r0] & 255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0064, code lost:
    
        if (r2 <= 32) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0068, code lost:
    
        if (r2 != 47) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006a, code lost:
    
        A0Y();
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0070, code lost:
    
        if (r2 != 35) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0077, code lost:
    
        if ((((p000X.AbstractC78133k5) r3).A00 & p000X.AbstractC39331nJ.A04) == 0) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0079, code lost:
    
        A0Z();
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x007d, code lost:
    
        if (r2 == 32) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0081, code lost:
    
        if (r2 != 10) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0083, code lost:
    
        A0i(r3, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0089, code lost:
    
        if (r2 != 13) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x008b, code lost:
    
        A0X();
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0091, code lost:
    
        if (r2 == 9) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0093, code lost:
    
        A2I(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00a3, code lost:
    
        return r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final int A01() throws C79393mV {
        while (true) {
            int i = super.A05;
            if (i >= super.A04) {
                break;
            }
            byte[] bArr = this.A04;
            int i2 = i + 1;
            super.A05 = i2;
            int i3 = bArr[i] & 255;
            if (i3 > 32) {
                if (i3 != 47 && i3 != 35) {
                    return i3;
                }
                super.A05 = i2 - 1;
            } else if (i3 != 32) {
                if (i3 == 10) {
                    A0i(this, i2);
                } else if (i3 == 13) {
                    A0X();
                } else if (i3 != 9) {
                    A2I(i3);
                    break;
                }
            }
        }
        throw C0RU.createAndThrow();
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Path cross not found for [B:63:?, B:14:0x0030], limit reached: 85 */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x005d A[EDGE_INSN: B:56:0x005d->B:84:? BREAK  A[LOOP:0: B:16:0x0035->B:60:0x0035], SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0051 -> B:16:0x0035). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x00a4 -> B:16:0x0035). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final int A02() throws p000X.C79393mV {
        /*
            r9 = this;
            int r1 = r9.A05
            int r0 = r9.A04
            if (r1 < r0) goto L14
            boolean r0 = r9.A0p()
            if (r0 != 0) goto L14
            X.1nO r0 = r9.A0B
            int r0 = r0.A02
            if (r0 != 0) goto Lae
        L12:
            r0 = -1
        L13:
            return r0
        L14:
            byte[] r2 = r9.A04
            int r0 = r9.A05
            int r1 = r0 + 1
            r9.A05 = r1
            r0 = r2[r0]
            r0 = r0 & 255(0xff, float:3.57E-43)
            r8 = 35
            r7 = 47
            r6 = 32
            if (r0 > r6) goto L55
            r5 = 9
            r4 = 13
            r3 = 10
            if (r0 == r6) goto L35
            if (r0 != r3) goto L4f
            A0i(r9, r1)
        L35:
            int r2 = r9.A05
            int r0 = r9.A04
            if (r2 >= r0) goto L5d
            byte[] r0 = r9.A04
            int r1 = r2 + 1
            r9.A05 = r1
            r0 = r0[r2]
            r0 = r0 & 255(0xff, float:3.57E-43)
            if (r0 > r6) goto L55
            if (r0 == r6) goto L35
            if (r0 != r3) goto L4f
            A0i(r9, r1)
            goto L35
        L4f:
            if (r0 != r4) goto La4
            r9.A0X()
            goto L35
        L55:
            if (r0 == r7) goto L59
            if (r0 != r8) goto L13
        L59:
            int r0 = r1 + (-1)
            r9.A05 = r0
        L5d:
            int r1 = r9.A05
            int r0 = r9.A04
            if (r1 < r0) goto L69
            boolean r0 = r9.A0p()
            if (r0 == 0) goto Lae
        L69:
            byte[] r2 = r9.A04
            int r0 = r9.A05
            int r1 = r0 + 1
            r9.A05 = r1
            r0 = r2[r0]
            r2 = r0 & 255(0xff, float:3.57E-43)
            if (r2 <= r6) goto L8a
            if (r2 != r7) goto L7d
            r9.A0Y()
            goto L5d
        L7d:
            if (r2 != r8) goto Lb3
            int r1 = r9.A00
            int r0 = p000X.AbstractC39331nJ.A04
            r1 = r1 & r0
            if (r1 == 0) goto Lb3
            r9.A0Z()
            goto L5d
        L8a:
            if (r2 == r6) goto L5d
            r0 = 10
            if (r2 != r0) goto L94
            A0i(r9, r1)
            goto L5d
        L94:
            r0 = 13
            if (r2 != r0) goto L9c
            r9.A0X()
            goto L5d
        L9c:
            r0 = 9
            if (r2 == r0) goto L5d
            r9.A2I(r2)
            goto La9
        La4:
            if (r0 == r5) goto L35
            r9.A2I(r0)
        La9:
            X.0RU r0 = p000X.C0RU.createAndThrow()
            throw r0
        Lae:
            r9.A2G()
            goto L12
        Lb3:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p000X.C82673sV.A02():int");
    }

    private final int A03() throws C79393mV {
        if (super.A05 < super.A04 || A0p()) {
            byte[] bArr = this.A04;
            int i = super.A05;
            int i2 = bArr[i] & 255;
            if (i2 >= 48 && i2 <= 57) {
                if ((((AbstractC78133k5) this).A00 & AbstractC39331nJ.A05) == 0) {
                    throw A18(AbstractC10760Rg.A0Z(C18M.A00(766), C18M.A00(772)));
                }
                int i3 = i + 1;
                super.A05 = i3;
                if (i2 == 48) {
                    do {
                        if (i3 >= super.A04 && !A0p()) {
                            break;
                        }
                        byte[] bArr2 = this.A04;
                        int i4 = super.A05;
                        i2 = bArr2[i4] & 255;
                        if (i2 >= 48 && i2 <= 57) {
                            i3 = i4 + 1;
                            super.A05 = i3;
                        }
                    } while (i2 == 48);
                }
                return i2;
            }
        }
        return 48;
    }

    private int A04(int i) throws C79393mV {
        int i2;
        char c;
        int i3 = i & 255;
        if (i3 > 127) {
            if ((i3 & 224) == 192) {
                i2 = i3 & 31;
                c = 1;
            } else if ((i3 & 240) == 224) {
                i2 = i3 & 15;
                c = 2;
            } else {
                if ((i3 & 248) != 240) {
                    A0e(i3 & 255);
                    throw C0RU.createAndThrow();
                }
                i2 = i3 & 7;
                c = 3;
            }
            A0j(this);
            byte[] bArr = this.A04;
            int i4 = super.A05;
            int i5 = i4 + 1;
            super.A05 = i5;
            int iA08 = bArr[i4] & 255;
            if ((iA08 & 192) == 128) {
                i3 = (i2 << 6) | (iA08 & 63);
                if (c > 1) {
                    A0k(this, i5);
                    byte[] bArr2 = this.A04;
                    int i6 = super.A05;
                    int i7 = i6 + 1;
                    super.A05 = i7;
                    iA08 = bArr2[i6] & 255;
                    if ((iA08 & 192) == 128) {
                        i3 = (i3 << 6) | (iA08 & 63);
                        if (c > 2) {
                            A0k(this, i7);
                            iA08 = A08(this);
                            if ((iA08 & 192) == 128) {
                                return (i3 << 6) | (iA08 & 63);
                            }
                        }
                    }
                }
            }
            A0f(iA08 & 255);
            throw C0RU.createAndThrow();
        }
        return i3;
    }

    private final int A05(int i) throws C79393mV {
        A0j(this);
        int i2 = i & 15;
        byte[] bArr = this.A04;
        int i3 = super.A05;
        int i4 = i3 + 1;
        super.A05 = i4;
        byte b = bArr[i3];
        if ((b & 192) != 128) {
            A0h(b & 255, i4);
        } else {
            int i5 = (i2 << 6) | (b & 63);
            A0k(this, i4);
            byte[] bArr2 = this.A04;
            int i6 = super.A05;
            int i7 = i6 + 1;
            super.A05 = i7;
            byte b2 = bArr2[i6];
            if ((b2 & 192) == 128) {
                return (i5 << 6) | (b2 & 63);
            }
            A0h(b2 & 255, i7);
        }
        throw C0RU.createAndThrow();
    }

    private final int A06(int i) throws C79393mV {
        int i2 = i & 15;
        byte[] bArr = this.A04;
        int i3 = super.A05;
        int i4 = i3 + 1;
        super.A05 = i4;
        byte b = bArr[i3];
        if ((b & 192) != 128) {
            A0h(b & 255, i4);
        } else {
            int i5 = (i2 << 6) | (b & 63);
            int i6 = i4 + 1;
            super.A05 = i6;
            byte b2 = bArr[i4];
            if ((b2 & 192) == 128) {
                return (i5 << 6) | (b2 & 63);
            }
            A0h(b2 & 255, i6);
        }
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x004b A[PHI: r1 r5
      0x004b: PHI (r1v2 byte) = (r1v1 byte), (r1v4 byte) binds: [B:3:0x0011, B:5:0x0029] A[DONT_GENERATE, DONT_INLINE]
      0x004b: PHI (r5v1 int) = (r5v0 int), (r5v2 int) binds: [B:3:0x0011, B:5:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final int A07(int i) throws C79393mV {
        A0j(this);
        byte[] bArr = this.A04;
        int i2 = super.A05;
        int i3 = i2 + 1;
        super.A05 = i3;
        byte b = bArr[i2];
        if ((b & 192) == 128) {
            int i4 = ((i & 7) << 6) | (b & 63);
            A0k(this, i3);
            byte[] bArr2 = this.A04;
            int i5 = super.A05;
            i3 = i5 + 1;
            super.A05 = i3;
            b = bArr2[i5];
            if ((b & 192) == 128) {
                int i6 = (i4 << 6) | (b & 63);
                A0k(this, i3);
                byte[] bArr3 = this.A04;
                int i7 = super.A05;
                int i8 = i7 + 1;
                super.A05 = i8;
                byte b2 = bArr3[i7];
                if ((b2 & 192) == 128) {
                    return ((i6 << 6) | (b2 & 63)) - 65536;
                }
                A0h(b2 & 255, i8);
            } else {
                A0h(b & 255, i3);
            }
        }
        throw C0RU.createAndThrow();
    }

    @NeverInline
    public static int A08(C82673sV c82673sV) {
        byte[] bArr = c82673sV.A04;
        int i = ((AbstractC90564Kn) c82673sV).A05;
        ((AbstractC90564Kn) c82673sV).A05 = i + 1;
        return bArr[i] & 255;
    }

    private final int A09(boolean z) throws C79393mV {
        while (true) {
            if (super.A05 >= super.A04 && !A0p()) {
                A2M(null, AbstractC10760Rg.A0k(C18M.A00(628), this.A0B.A04(), " entries"));
                break;
            }
            byte[] bArr = this.A04;
            int i = super.A05;
            int i2 = i + 1;
            super.A05 = i2;
            int i3 = bArr[i] & 255;
            if (i3 > 32) {
                if (i3 == 47) {
                    A0Y();
                } else if (i3 == 35 && (((AbstractC78133k5) this).A00 & AbstractC39331nJ.A04) != 0) {
                    A0Z();
                } else {
                    if (z) {
                        return i3;
                    }
                    if (i3 != 58) {
                        A2J(i3, C18M.A00(2234));
                        break;
                    }
                    z = true;
                }
            } else if (i3 == 32) {
                continue;
            } else if (i3 == 10) {
                A0i(this, i2);
            } else if (i3 == 13) {
                A0X();
            } else if (i3 != 9) {
                A2I(i3);
                break;
            }
        }
        throw C0RU.createAndThrow();
    }

    private final EnumC39391nP A0A() throws C79403mW {
        this.A0F = false;
        EnumC39391nP enumC39391nP = this.A0K;
        this.A0K = null;
        if (enumC39391nP == EnumC39391nP.A05) {
            A2f(this.A09, super.A08);
        } else if (enumC39391nP == EnumC39391nP.A06) {
            A2g(this.A09, super.A08);
        }
        A2L(enumC39391nP);
        return enumC39391nP;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x001b, code lost:
    
        if (r15 != 44) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x005d, code lost:
    
        if (((p000X.C47o) r14.A0B).A02 == 1) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0063, code lost:
    
        if (((p000X.C47o) r14.A0B).A02 == 0) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x006a, code lost:
    
        if ((((p000X.AbstractC78133k5) r14).A00 & p000X.AbstractC39331nJ.A01) == 0) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x006c, code lost:
    
        r14.A05--;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0073, code lost:
    
        return p000X.EnumC39391nP.A09;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private EnumC39391nP A0B(int i) throws C79393mV {
        int iA2Q;
        String strA0Z;
        String str;
        int i2;
        double d;
        if (i != 39) {
            if (i == 73) {
                str = "Infinity";
                A0l("Infinity", 1);
                if ((((AbstractC78133k5) this).A00 & AbstractC39331nJ.A09) != 0) {
                    d = Double.POSITIVE_INFINITY;
                    return A2W(str, d);
                }
                i2 = 810;
                throw A18(C18M.A00(i2));
            }
            if (i == 78) {
                str = "NaN";
                A0l("NaN", 1);
                if ((((AbstractC78133k5) this).A00 & AbstractC39331nJ.A09) != 0) {
                    d = Double.NaN;
                    return A2W(str, d);
                }
                i2 = 811;
                throw A18(C18M.A00(i2));
            }
            if (i != 93) {
                if (i != 125) {
                    if (i == 43) {
                        if (super.A05 < super.A04 || A0p()) {
                            return A0E(A08(this), false);
                        }
                        A2M(EnumC39391nP.A0B, " in a Number value");
                    }
                }
                strA0Z = C18M.A00(1263);
                A2J(i, strA0Z);
            }
        } else if ((((AbstractC78133k5) this).A00 & AbstractC39331nJ.A02) != 0) {
            C96504fY c96504fY = this.A0Q;
            char[] cArrA0F = c96504fY.A0F();
            int[] iArr = AbstractC39331nJ.A07;
            byte[] bArr = this.A04;
            int i3 = 0;
            while (true) {
                A0j(this);
                if (i3 >= cArrA0F.length) {
                    cArrA0F = c96504fY.A0G();
                    i3 = 0;
                }
                int i4 = super.A04;
                int i5 = super.A05;
                int length = cArrA0F.length;
                int i6 = (length - i3) + i5;
                if (i6 < i4) {
                    i4 = i6;
                }
                while (true) {
                    if (i5 < i4) {
                        int i7 = i5;
                        i5++;
                        super.A05 = i5;
                        int i8 = bArr[i7] & 255;
                        if (i8 == 39) {
                            c96504fY.A00 = i3;
                            return EnumC39391nP.A0C;
                        }
                        int i9 = iArr[i8];
                        if (i9 == 0 || i8 == 34) {
                            cArrA0F[i3] = (char) i8;
                            i3++;
                        } else {
                            if (i9 == 1) {
                                iA2Q = A2Q();
                            } else if (i9 == 2) {
                                A0j(this);
                                byte[] bArr2 = this.A04;
                                int i10 = super.A05;
                                int i11 = i10 + 1;
                                super.A05 = i11;
                                byte b = bArr2[i10];
                                if ((b & 192) != 128) {
                                    A0h(b & 255, i11);
                                    break;
                                }
                                iA2Q = ((i8 & 31) << 6) | (b & 63);
                            } else if (i9 == 3) {
                                iA2Q = i4 - i5 >= 2 ? A06(i8) : A05(i8);
                            } else if (i9 == 4) {
                                int iA07 = A07(i8);
                                int i12 = i3 + 1;
                                cArrA0F[i3] = (char) ((iA07 >> 10) | 55296);
                                if (i12 >= length) {
                                    cArrA0F = c96504fY.A0G();
                                    i3 = 0;
                                } else {
                                    i3 = i12;
                                }
                                iA2Q = 56320 | (iA07 & 1023);
                            } else if (i8 < 32) {
                                A2h(i8, "string value");
                                A2I(i8);
                            } else {
                                A0e(i8);
                            }
                            if (i3 >= cArrA0F.length) {
                                cArrA0F = c96504fY.A0G();
                                i3 = 0;
                            }
                            cArrA0F[i3] = (char) iA2Q;
                            i3++;
                        }
                    }
                }
            }
        } else if (Character.isJavaIdentifierStart(i)) {
            A0n(AbstractC10760Rg.A0M("", (char) i), A2Z());
        } else {
            strA0Z = AbstractC10760Rg.A0Z(C18M.A00(1262), A2Z());
            A2J(i, strA0Z);
        }
        throw C0RU.createAndThrow();
    }

    private EnumC39391nP A0C(int i) throws C79393mV {
        C96504fY c96504fY = this.A0Q;
        char[] cArrA0F = c96504fY.A0F();
        if (i == 48) {
            i = A03();
        }
        cArrA0F[0] = (char) i;
        int i2 = super.A04;
        int i3 = super.A05;
        int iMin = Math.min(i2, (cArrA0F.length + i3) - 1);
        int i4 = 1;
        int i5 = 1;
        while (i3 < iMin) {
            byte[] bArr = this.A04;
            int i6 = i3;
            i3++;
            super.A05 = i3;
            int i7 = bArr[i6] & 255;
            if (i7 < 48) {
                if (i7 != 46) {
                }
                return A0H(cArrA0F, i4, i7, i5, false);
            }
            if (i7 <= 57) {
                i5++;
                cArrA0F[i4] = (char) i7;
                i4++;
            }
            if ((i7 | 32) != 101) {
                super.A05 = i3 - 1;
                c96504fY.A00 = i4;
                if (((C47o) this.A0B).A02 == 0) {
                    A0g(i7);
                }
                return A2V(i5, false);
            }
            return A0H(cArrA0F, i4, i7, i5, false);
        }
        return A0I(cArrA0F, i4, i5, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final EnumC39391nP A0D(int i) throws C79403mW, C79393mV {
        EnumC39391nP enumC39391nPA0G;
        if (i == 34) {
            this.A03 = true;
            enumC39391nPA0G = EnumC39391nP.A0C;
        } else if (i != 43) {
            if (i == 91) {
                A2f(this.A09, super.A08);
                enumC39391nPA0G = EnumC39391nP.A05;
            } else if (i == 102) {
                A0T();
                enumC39391nPA0G = EnumC39391nP.A08;
            } else if (i == 110) {
                A0U();
                enumC39391nPA0G = EnumC39391nP.A09;
            } else if (i == 116) {
                A0V();
                enumC39391nPA0G = EnumC39391nP.A0D;
            } else if (i == 123) {
                A2g(this.A09, super.A08);
                enumC39391nPA0G = EnumC39391nP.A06;
            } else if (i == 45) {
                enumC39391nPA0G = A0G(true);
            } else if (i != 46) {
                switch (i) {
                    case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                    case 49:
                    case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                    case 51:
                    case 52:
                    case 53:
                    case 54:
                    case 55:
                    case C0251MC.android_payment.__CONFIG__ /* 56 */:
                    case 57:
                        enumC39391nPA0G = A0C(i);
                        break;
                    default:
                        enumC39391nPA0G = A0B(i);
                        break;
                }
            } else {
                enumC39391nPA0G = A0F(false);
            }
        } else if (A1a(C39S.A02._mappedFeature)) {
            enumC39391nPA0G = A0G(false);
        }
        A2L(enumC39391nPA0G);
        return enumC39391nPA0G;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private EnumC39391nP A0E(int i, boolean z) throws C79393mV {
        int i2;
        String str;
        if (i != 73) {
            if (A1a(C39S.A02._mappedFeature)) {
                if (z) {
                    i2 = 1265;
                } else {
                    i = 43;
                    i2 = 769;
                }
                A2P(C18M.A00(i2), i);
            } else {
                if (!z) {
                    i2 = 1264;
                }
                A2P(C18M.A00(i2), i);
            }
        } else {
            if (super.A05 < super.A04 || A0p()) {
                byte[] bArr = this.A04;
                int i3 = super.A05;
                super.A05 = i3 + 1;
                i = bArr[i3];
                if (i == 78) {
                    str = z ? "-INF" : "+INF";
                } else {
                    if (i == 110) {
                        str = z ? "-Infinity" : "+Infinity";
                    }
                    if (A1a(C39S.A02._mappedFeature)) {
                    }
                }
                A0l(str, 3);
                if ((((AbstractC78133k5) this).A00 & AbstractC39331nJ.A09) != 0) {
                    return A2W(str, z ? Double.NEGATIVE_INFINITY : Double.POSITIVE_INFINITY);
                }
                throw A17(str, "Non-standard token '%s': enable `JsonReadFeature.ALLOW_NON_NUMERIC_NUMBERS` to allow");
            }
            A2M(EnumC39391nP.A0A, " in a Number value");
        }
        throw C0RU.createAndThrow();
    }

    private final EnumC39391nP A0F(boolean z) throws C79393mV {
        int i;
        if (!A1a(C39S.A01._mappedFeature)) {
            A0B(46);
            throw C0RU.createAndThrow();
        }
        char[] cArrA0F = this.A0Q.A0F();
        if (z) {
            cArrA0F[0] = '-';
            i = 1;
        } else {
            i = 0;
        }
        return A0H(cArrA0F, i, 46, 0, z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002b, code lost:
    
        if (r0 > 57) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final EnumC39391nP A0G(boolean z) throws C79393mV {
        C96504fY c96504fY = this.A0Q;
        char[] cArrA0F = c96504fY.A0F();
        int i = 0;
        if (z) {
            cArrA0F[0] = '-';
            i = 1;
        }
        A0j(this);
        int iA08 = A08(this);
        if (iA08 <= 48) {
            if (iA08 != 48) {
                if (iA08 == 46) {
                    return A0F(z);
                }
                return A0E(iA08, z);
            }
            iA08 = A03();
            int i2 = i + 1;
            cArrA0F[i] = (char) iA08;
            int i3 = super.A04;
            int i4 = super.A05;
            int iMin = Math.min(i3, (cArrA0F.length + i4) - i2);
            int i5 = i2;
            int i6 = 1;
            while (i4 < iMin) {
                byte[] bArr = this.A04;
                int i7 = i4;
                i4++;
                super.A05 = i4;
                int i8 = bArr[i7] & 255;
                if (i8 < 48) {
                    if (i8 != 46) {
                    }
                    return A0H(cArrA0F, i2, i8, i6, z);
                }
                if (i8 <= 57) {
                    i6++;
                    i2++;
                    cArrA0F[i5] = (char) i8;
                    i5 = i2;
                }
                if ((i8 | 32) != 101) {
                    super.A05 = i4 - 1;
                    c96504fY.A00 = i2;
                    if (((C47o) this.A0B).A02 == 0) {
                        A0g(i8);
                    }
                    return A2V(i6, z);
                }
                return A0H(cArrA0F, i2, i8, i6, z);
            }
            return A0I(cArrA0F, i2, i6, z);
        }
    }

    private final EnumC39391nP A0H(char[] cArr, int i, int i2, int i3, boolean z) throws C79393mV {
        int i4;
        boolean z2;
        int i5;
        int i6 = 0;
        if (i2 == 46) {
            if (i >= cArr.length) {
                cArr = this.A0Q.A0G();
                i = 0;
            }
            int i7 = i + 1;
            cArr[i] = '.';
            i = i7;
            i4 = 0;
            while (true) {
                if (super.A05 >= super.A04 && !A0p()) {
                    z2 = true;
                    break;
                }
                i2 = A08(this);
                if (i2 < 48 || i2 > 57) {
                    break;
                }
                i4++;
                if (i7 >= cArr.length) {
                    cArr = this.A0Q.A0G();
                    i = 0;
                }
                i7 = i + 1;
                cArr[i] = (char) i2;
                i = i7;
            }
            z2 = false;
            if (i4 == 0 && !A1a(C39S.A03._mappedFeature)) {
                i5 = 700;
            }
            A2P(C18M.A00(i5), i2);
            throw C0RU.createAndThrow();
        }
        i4 = 0;
        z2 = false;
        if ((i2 | 32) == 101) {
            if (i >= cArr.length) {
                cArr = this.A0Q.A0G();
                i = 0;
            }
            int i8 = i + 1;
            cArr[i] = (char) i2;
            A0j(this);
            byte[] bArr = this.A04;
            int i9 = super.A05;
            int i10 = i9 + 1;
            super.A05 = i10;
            i2 = bArr[i9] & 255;
            if (i2 == 45 || i2 == 43) {
                if (i8 >= cArr.length) {
                    cArr = this.A0Q.A0G();
                    i8 = 0;
                }
                int i11 = i8 + 1;
                cArr[i8] = (char) i2;
                A0k(this, i10);
                byte[] bArr2 = this.A04;
                int i12 = super.A05;
                i10 = i12 + 1;
                super.A05 = i10;
                i2 = bArr2[i12] & 255;
                i8 = i11;
            }
            i6 = 0;
            while (i2 >= 48 && i2 <= 57) {
                i6++;
                if (i8 >= cArr.length) {
                    cArr = this.A0Q.A0G();
                    i8 = 0;
                }
                i = i8 + 1;
                cArr[i8] = (char) i2;
                if (i10 >= super.A04 && !A0p()) {
                    z2 = true;
                    break;
                }
                byte[] bArr3 = this.A04;
                int i13 = super.A05;
                i10 = i13 + 1;
                super.A05 = i10;
                i2 = bArr3[i13] & 255;
                i8 = i;
            }
            i = i8;
            if (i6 == 0) {
                i5 = 718;
                A2P(C18M.A00(i5), i2);
                throw C0RU.createAndThrow();
            }
        }
        if (!z2) {
            super.A05--;
            if (((C47o) this.A0B).A02 == 0) {
                A0g(i2);
            }
        }
        this.A0Q.A00 = i;
        return A2U(i3, i4, i6, z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
    
        if ((r7 | 32) == 101) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0038, code lost:
    
        r1 = r3 - 1;
        r10.A05 = r1;
        r10.A0Q.A00 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0044, code lost:
    
        if (((p000X.C47o) r10.A0B).A02 != 0) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0046, code lost:
    
        A0g(r2[r1] & 255);
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0019, code lost:
    
        return A2V(r8, r14);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final EnumC39391nP A0I(char[] cArr, int i, int i2, boolean z) throws C79393mV {
        int i3;
        int i4 = i2;
        int i5 = i;
        char[] cArrA0G = cArr;
        while (true) {
            if (super.A05 >= super.A04 && !A0p()) {
                this.A0Q.A00 = i5;
                break;
            }
            byte[] bArr = this.A04;
            int i6 = super.A05;
            int i7 = i6 + 1;
            super.A05 = i7;
            i3 = bArr[i6] & 255;
            if (i3 > 57) {
                break;
            }
            if (i3 >= 48) {
                if (i5 >= cArrA0G.length) {
                    cArrA0G = this.A0Q.A0G();
                    i5 = 0;
                }
                cArrA0G[i5] = (char) i3;
                i4++;
                i5++;
            } else if (i3 != 46) {
                break;
            }
        }
        return A0H(cArrA0G, i5, i3, i4, z);
    }

    private String A0J() throws C79393mV {
        int i = super.A05;
        if (i >= super.A04) {
            A0P();
            i = super.A05;
        }
        C96504fY c96504fY = this.A0Q;
        char[] cArrA0F = c96504fY.A0F();
        int[] iArr = AbstractC39331nJ.A07;
        int iMin = Math.min(super.A04, cArrA0F.length + i);
        byte[] bArr = this.A04;
        int i2 = 0;
        while (true) {
            if (i >= iMin) {
                break;
            }
            int i3 = bArr[i] & 255;
            if (iArr[i3] == 0) {
                i++;
                cArrA0F[i2] = (char) i3;
                i2++;
            } else if (i3 == 34) {
                super.A05 = i + 1;
                return c96504fY.A08(i2);
            }
        }
        super.A05 = i;
        A0o(cArrA0F, i2);
        return c96504fY.A07();
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:241:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:246:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0119  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final String A0K(int i) throws C79403mW, C79393mV {
        int iA08;
        int i2;
        int i3;
        int i4;
        int i5;
        String strA06;
        String str;
        int[] iArrA2j;
        int i6;
        int i7;
        int i8;
        int i9 = i;
        if (i9 == 34) {
            int i10 = super.A05;
            int i11 = i10 + 13;
            int i12 = super.A04;
            if (i11 <= i12) {
                byte[] bArr = this.A04;
                int[] iArr = AbstractC39331nJ.A06;
                int i13 = i10 + 1;
                super.A05 = i13;
                iA08 = bArr[i10] & 255;
                if (iArr[iA08] == 0) {
                    int i14 = i13 + 1;
                    super.A05 = i14;
                    int i15 = bArr[i13] & 255;
                    if (iArr[i15] == 0) {
                        iA08 = (iA08 << 8) | i15;
                        int i16 = i14 + 1;
                        super.A05 = i16;
                        i15 = bArr[i14] & 255;
                        if (iArr[i15] == 0) {
                            iA08 = (iA08 << 8) | i15;
                            int i17 = i16 + 1;
                            super.A05 = i17;
                            i15 = bArr[i16] & 255;
                            if (iArr[i15] == 0) {
                                int i18 = (iA08 << 8) | i15;
                                int i19 = i17 + 1;
                                super.A05 = i19;
                                int i20 = bArr[i17] & 255;
                                if (iArr[i20] != 0) {
                                    if (i20 != 34) {
                                        return A0N(this.A05, 0, i18, i20, 4);
                                    }
                                    String strA05 = this.A08.A05(i18);
                                    if (strA05 != null) {
                                        return strA05;
                                    }
                                    int[] iArr2 = this.A05;
                                    iArr2[0] = i18;
                                    return A0L(iArr2, 1, 4);
                                }
                                int i21 = i19 + 1;
                                super.A05 = i21;
                                int i22 = bArr[i19] & 255;
                                if (iArr[i22] != 0) {
                                    i5 = 1;
                                } else {
                                    i20 = (i20 << 8) | i22;
                                    int i23 = i21 + 1;
                                    super.A05 = i23;
                                    i22 = bArr[i21] & 255;
                                    if (iArr[i22] != 0) {
                                        i5 = 2;
                                    } else {
                                        i20 = (i20 << 8) | i22;
                                        int i24 = i23 + 1;
                                        super.A05 = i24;
                                        i22 = bArr[i23] & 255;
                                        if (iArr[i22] == 0) {
                                            i3 = (i20 << 8) | i22;
                                            int i25 = i24 + 1;
                                            super.A05 = i25;
                                            int i26 = bArr[i24] & 255;
                                            if (iArr[i26] != 0) {
                                                if (i26 != 34) {
                                                    int[] iArr3 = this.A05;
                                                    iArr3[0] = i18;
                                                    return A0N(iArr3, 1, i3, i26, 4);
                                                }
                                                i5 = 4;
                                                strA06 = this.A08.A06(i18, i3);
                                                if (strA06 == null) {
                                                    return strA06;
                                                }
                                                int[] iArr4 = this.A05;
                                                iArr4[0] = i18;
                                                iArr4[1] = i3;
                                                return A0L(iArr4, 2, i5);
                                            }
                                            int i27 = i25 + 1;
                                            super.A05 = i27;
                                            int i28 = bArr[i25] & 255;
                                            if (iArr[i28] == 0) {
                                                i26 = (i26 << 8) | i28;
                                                int i29 = i27 + 1;
                                                super.A05 = i29;
                                                int i30 = bArr[i27] & 255;
                                                if (iArr[i30] == 0) {
                                                    i26 = (i26 << 8) | i30;
                                                    int i31 = i29 + 1;
                                                    super.A05 = i31;
                                                    int i32 = bArr[i29] & 255;
                                                    if (iArr[i32] == 0) {
                                                        int i33 = (i26 << 8) | i32;
                                                        super.A05 = i31 + 1;
                                                        int i34 = bArr[i31] & 255;
                                                        if (iArr[i34] != 0) {
                                                            if (i34 != 34) {
                                                                int[] iArr5 = this.A05;
                                                                iArr5[0] = i18;
                                                                iArr5[1] = i3;
                                                                return A0N(iArr5, 2, i33, i34, 4);
                                                            }
                                                            String strA07 = this.A08.A07(i18, i3, i33);
                                                            if (strA07 != null) {
                                                                return strA07;
                                                            }
                                                            int[] iArr6 = this.A05;
                                                            iArr6[0] = i18;
                                                            iArr6[1] = i3;
                                                            iArr6[2] = i33;
                                                            return A0L(iArr6, 3, 4);
                                                        }
                                                        int[] iArrA2j2 = this.A05;
                                                        iArrA2j2[0] = i18;
                                                        iArrA2j2[1] = i3;
                                                        iArrA2j2[2] = i33;
                                                        int i35 = 3;
                                                        while (true) {
                                                            int i36 = super.A05;
                                                            if (i36 + 4 > super.A04) {
                                                                return A0N(iArrA2j2, i35, 0, i34, 0);
                                                            }
                                                            int i37 = i36 + 1;
                                                            super.A05 = i37;
                                                            int i38 = bArr[i36] & 255;
                                                            if (iArr[i38] != 0) {
                                                                return i38 == 34 ? A0M(iArrA2j2, i35, i34, 1) : A0N(iArrA2j2, i35, i34, i38, 1);
                                                            }
                                                            int i39 = (i34 << 8) | i38;
                                                            int i40 = i37 + 1;
                                                            super.A05 = i40;
                                                            int i41 = bArr[i37] & 255;
                                                            if (iArr[i41] != 0) {
                                                                return i41 == 34 ? A0M(iArrA2j2, i35, i39, 2) : A0N(iArrA2j2, i35, i39, i41, 2);
                                                            }
                                                            int i42 = (i39 << 8) | i41;
                                                            int i43 = i40 + 1;
                                                            super.A05 = i43;
                                                            int i44 = bArr[i40] & 255;
                                                            if (iArr[i44] != 0) {
                                                                return i44 == 34 ? A0M(iArrA2j2, i35, i42, 3) : A0N(iArrA2j2, i35, i42, i44, 3);
                                                            }
                                                            int i45 = (i42 << 8) | i44;
                                                            super.A05 = i43 + 1;
                                                            i34 = bArr[i43] & 255;
                                                            if (iArr[i34] != 0) {
                                                                return i34 == 34 ? A0M(iArrA2j2, i35, i45, 4) : A0N(iArrA2j2, i35, i45, i34, 4);
                                                            }
                                                            if (i35 >= iArrA2j2.length) {
                                                                iArrA2j2 = A2j(iArrA2j2, i35);
                                                                this.A05 = iArrA2j2;
                                                            }
                                                            iArrA2j2[i35] = i45;
                                                            i35++;
                                                        }
                                                    } else {
                                                        if (i32 != 34) {
                                                            int[] iArr7 = this.A05;
                                                            iArr7[0] = i18;
                                                            iArr7[1] = i3;
                                                            return A0N(iArr7, 2, i26, i32, 3);
                                                        }
                                                        i4 = 3;
                                                    }
                                                } else {
                                                    if (i30 != 34) {
                                                        int[] iArr8 = this.A05;
                                                        iArr8[0] = i18;
                                                        iArr8[1] = i3;
                                                        return A0N(iArr8, 2, i26, i30, 2);
                                                    }
                                                    i4 = 2;
                                                }
                                            } else {
                                                if (i28 != 34) {
                                                    int[] iArr9 = this.A05;
                                                    iArr9[0] = i18;
                                                    iArr9[1] = i3;
                                                    return A0N(iArr9, 2, i26, i28, 1);
                                                }
                                                i4 = 1;
                                            }
                                            int i46 = (-1) << (i4 << 3);
                                            int i47 = i26 | i46;
                                            String strA072 = this.A08.A07(i18, i3, i47);
                                            if (strA072 != null) {
                                                return strA072;
                                            }
                                            int[] iArr10 = this.A05;
                                            iArr10[0] = i18;
                                            iArr10[1] = i3;
                                            iArr10[2] = i47 | i46;
                                            return A0L(iArr10, 3, i4);
                                        }
                                        i5 = 3;
                                    }
                                }
                                if (i22 != 34) {
                                    int[] iArr11 = this.A05;
                                    iArr11[0] = i18;
                                    return A0N(iArr11, 1, i20, i22, i5);
                                }
                                i3 = i20 | ((-1) << (i5 << 3));
                                strA06 = this.A08.A06(i18, i3);
                                if (strA06 == null) {
                                }
                            } else {
                                i2 = 3;
                            }
                        } else {
                            i2 = 2;
                        }
                    } else {
                        i2 = 1;
                    }
                    if (i15 != 34) {
                        return A0N(this.A05, 0, iA08, i15, i2);
                    }
                    int i48 = iA08 | ((-1) << (i2 << 3));
                    String strA052 = this.A08.A05(i48);
                    if (strA052 != null) {
                        return strA052;
                    }
                    int[] iArr12 = this.A05;
                    iArr12[0] = i48;
                    return A0L(iArr12, 1, i2);
                }
            } else if (i10 < i12 || A0p()) {
                iA08 = A08(this);
            } else {
                str = ": was expecting closing '\"' for name";
            }
            return iA08 != 34 ? A0N(this.A05, 0, 0, iA08, 0) : "";
        }
        if (i9 != 39 || (((AbstractC78133k5) this).A00 & AbstractC39331nJ.A02) == 0) {
            if ((((AbstractC78133k5) this).A00 & AbstractC39331nJ.A03) == 0) {
                A2J((char) A04(i9), C18M.A00(2235));
            } else {
                int[] iArr13 = C38511lY.A06;
                if (iArr13[i] == 0) {
                    iArrA2j = this.A05;
                    i6 = 0;
                    i7 = 0;
                    int i49 = 0;
                    loop1: while (true) {
                        i6++;
                        i49 = i9 | (i49 << 8);
                        while (true) {
                            if (super.A05 >= super.A04 && !A0p()) {
                                break loop1;
                            }
                            byte[] bArr2 = this.A04;
                            int i50 = super.A05;
                            i9 = bArr2[i50] & 255;
                            if (iArr13[i9] == 0) {
                                super.A05 = i50 + 1;
                                if (i6 >= 4) {
                                    int length = iArrA2j.length;
                                    if (i7 >= length) {
                                        iArrA2j = A2j(iArrA2j, length);
                                        this.A05 = iArrA2j;
                                    }
                                    iArrA2j[i7] = i49;
                                    i49 = i9;
                                    i7++;
                                    i6 = 1;
                                }
                            } else if (i6 > 0) {
                                int length2 = iArrA2j.length;
                                if (i7 >= length2) {
                                    iArrA2j = A2j(iArrA2j, length2);
                                    this.A05 = iArrA2j;
                                }
                                iArrA2j[i7] = i49;
                                i7++;
                            }
                        }
                    }
                    String strA09 = this.A08.A09(iArrA2j, i7);
                    return strA09 != null ? A0L(iArrA2j, i7, i6) : strA09;
                }
                A2J(i9, C18M.A00(2237));
            }
            throw C0RU.createAndThrow();
        }
        if (super.A05 < super.A04 || A0p()) {
            int iA082 = A08(this);
            if (iA082 == 39) {
                return "";
            }
            iArrA2j = this.A05;
            int[] iArr14 = AbstractC39331nJ.A06;
            i6 = 0;
            i7 = 0;
            int i51 = 0;
            while (iA082 != 39) {
                if (iArr14[iA082] != 0 && iA082 != 34) {
                    if (iA082 != 92) {
                        A2h(iA082, "name");
                    } else {
                        iA082 = A2Q();
                    }
                    if (iA082 > 127) {
                        if (i6 >= 4) {
                            int length3 = iArrA2j.length;
                            if (i7 >= length3) {
                                iArrA2j = A2j(iArrA2j, length3);
                                this.A05 = iArrA2j;
                            }
                            iArrA2j[i7] = i51;
                            i7++;
                            i6 = 0;
                            i51 = 0;
                        }
                        int i52 = i51 << 8;
                        if (iA082 < 2048) {
                            i8 = (iA082 >> 6) | 192;
                        } else {
                            int i53 = i52 | (iA082 >> 12) | 224;
                            i6++;
                            if (i6 >= 4) {
                                int length4 = iArrA2j.length;
                                if (i7 >= length4) {
                                    iArrA2j = A2j(iArrA2j, length4);
                                    this.A05 = iArrA2j;
                                }
                                iArrA2j[i7] = i53;
                                i7++;
                                i6 = 0;
                                i53 = 0;
                            }
                            i52 = i53 << 8;
                            i8 = ((iA082 >> 6) & 63) | 128;
                        }
                        i51 = i52 | i8;
                        i6++;
                        iA082 = (iA082 & 63) | 128;
                    }
                }
                if (i6 < 4) {
                    i6++;
                    i51 = iA082 | (i51 << 8);
                } else {
                    int length5 = iArrA2j.length;
                    if (i7 >= length5) {
                        iArrA2j = A2j(iArrA2j, length5);
                        this.A05 = iArrA2j;
                    }
                    iArrA2j[i7] = i51;
                    i51 = iA082;
                    i7++;
                    i6 = 1;
                }
                if (super.A05 < super.A04 || A0p()) {
                    iA082 = A08(this);
                } else {
                    str = " in field name";
                }
            }
            if (i6 > 0) {
                int length6 = iArrA2j.length;
                if (i7 >= length6) {
                    iArrA2j = A2j(iArrA2j, length6);
                    this.A05 = iArrA2j;
                }
                int i54 = i7 + 1;
                if (i6 != 4) {
                    i51 |= (-1) << (i6 << 3);
                }
                iArrA2j[i7] = i51;
                i7 = i54;
            }
            String strA092 = this.A08.A09(iArrA2j, i7);
            if (strA092 != null) {
            }
        } else {
            str = ": was expecting closing ''' for field name";
        }
        A2M(EnumC39391nP.A03, str);
        throw C0RU.createAndThrow();
    }

    private final String A0L(int[] iArr, int i, int i2) throws C79403mW, C79393mV {
        int i3;
        int i4;
        int i5;
        int i6 = ((i << 2) - 4) + i2;
        C38551lc c38551lc = ((C4HR) this).A02;
        if (i6 > c38551lc._maxNameLen) {
            c38551lc.A04(i6);
        }
        if (i2 < 4) {
            int i7 = i - 1;
            i3 = iArr[i7];
            iArr[i7] = i3 << ((4 - i2) << 3);
        } else {
            i3 = 0;
        }
        C96504fY c96504fY = this.A0Q;
        char[] cArrA0F = c96504fY.A0F();
        int i8 = 0;
        int i9 = 0;
        while (i8 < i6) {
            int i10 = (iArr[i8 >> 2] >> ((3 - (i8 & 3)) << 3)) & 255;
            i8++;
            if (i10 > 127) {
                if ((i10 & 224) == 192) {
                    i4 = i10 & 31;
                    i5 = 1;
                } else if ((i10 & 240) == 224) {
                    i4 = i10 & 15;
                    i5 = 2;
                } else {
                    if ((i10 & 248) != 240) {
                        A0e(i10);
                        throw C0RU.createAndThrow();
                    }
                    i4 = i10 & 7;
                    i5 = 3;
                }
                if (i8 + i5 > i6) {
                    A2M(EnumC39391nP.A03, " in field name");
                } else {
                    int i11 = iArr[i8 >> 2] >> ((3 - (i8 & 3)) << 3);
                    i8++;
                    if ((i11 & 192) != 128) {
                        A0f(i11);
                    } else {
                        i10 = (i11 & 63) | (i4 << 6);
                        if (i5 > 1) {
                            int i12 = iArr[i8 >> 2] >> ((3 - (i8 & 3)) << 3);
                            i8++;
                            if ((i12 & 192) == 128) {
                                i10 = (i10 << 6) | (i12 & 63);
                                if (i5 > 2) {
                                    int i13 = iArr[i8 >> 2] >> ((3 - (i8 & 3)) << 3);
                                    i8++;
                                    if ((i13 & 192) != 128) {
                                        i12 = i13 & 255;
                                    } else {
                                        int i14 = ((i10 << 6) | (i13 & 63)) - 65536;
                                        if (i9 >= cArrA0F.length) {
                                            char[] cArr = c96504fY.A07;
                                            int length = cArr.length;
                                            int i15 = (length >> 1) + length;
                                            if (i15 > 65536) {
                                                i15 = (length >> 2) + length;
                                            }
                                            cArrA0F = Arrays.copyOf(cArr, i15);
                                            c96504fY.A07 = cArrA0F;
                                        }
                                        cArrA0F[i9] = (char) ((i14 >> 10) + 55296);
                                        i10 = (i14 & 1023) | 56320;
                                        i9++;
                                    }
                                }
                            }
                            A0f(i12);
                        }
                    }
                }
                throw C0RU.createAndThrow();
            }
            if (i9 >= cArrA0F.length) {
                char[] cArr2 = c96504fY.A07;
                int length2 = cArr2.length;
                int i16 = (length2 >> 1) + length2;
                if (i16 > 65536) {
                    i16 = (length2 >> 2) + length2;
                }
                cArrA0F = Arrays.copyOf(cArr2, i16);
                c96504fY.A07 = cArrA0F;
            }
            cArrA0F[i9] = (char) i10;
            i9++;
        }
        String str = new String(cArrA0F, 0, i9);
        if (i2 < 4) {
            iArr[i - 1] = i3;
        }
        return this.A08.A08(str, iArr, i);
    }

    private final String A0M(int[] iArr, int i, int i2, int i3) throws C79403mW {
        int length = iArr.length;
        if (i >= length) {
            iArr = A2j(iArr, length);
            this.A05 = iArr;
        }
        int i4 = i + 1;
        if (i3 != 4) {
            i2 |= (-1) << (i3 << 3);
        }
        iArr[i] = i2;
        String strA09 = this.A08.A09(iArr, i4);
        return strA09 == null ? A0L(iArr, i4, i3) : strA09;
    }

    private final String A0N(int[] iArr, int i, int i2, int i3, int i4) throws C79403mW, C79393mV {
        int i5;
        int[] iArr2 = AbstractC39331nJ.A06;
        while (true) {
            if (iArr2[i3] != 0) {
                if (i3 == 34) {
                    if (i4 > 0) {
                        int length = iArr.length;
                        if (i >= length) {
                            iArr = A2j(iArr, length);
                            this.A05 = iArr;
                        }
                        int i6 = i + 1;
                        if (i4 != 4) {
                            i2 |= (-1) << (i4 << 3);
                        }
                        iArr[i] = i2;
                        i = i6;
                    }
                    String strA09 = this.A08.A09(iArr, i);
                    return strA09 == null ? A0L(iArr, i, i4) : strA09;
                }
                if (i3 != 92) {
                    A2h(i3, "name");
                } else {
                    i3 = A2Q();
                }
                if (i3 > 127) {
                    int i7 = 0;
                    if (i4 >= 4) {
                        if (i >= iArr.length) {
                            iArr = A2j(iArr, iArr.length);
                            this.A05 = iArr;
                        }
                        iArr[i] = i2;
                        i++;
                        i2 = 0;
                        i4 = 0;
                    }
                    int i8 = i2 << 8;
                    if (i3 < 2048) {
                        i5 = (i3 >> 6) | 192;
                    } else {
                        int i9 = i8 | (i3 >> 12) | 224;
                        i4++;
                        if (i4 >= 4) {
                            int length2 = iArr.length;
                            if (i >= length2) {
                                iArr = A2j(iArr, length2);
                                this.A05 = iArr;
                            }
                            iArr[i] = i9;
                            i++;
                            i4 = 0;
                        } else {
                            i7 = i9;
                        }
                        i8 = i7 << 8;
                        i5 = ((i3 >> 6) & 63) | 128;
                    }
                    i2 = i8 | i5;
                    i4++;
                    i3 = (i3 & 63) | 128;
                }
            }
            if (i4 < 4) {
                i4++;
                i2 = (i2 << 8) | i3;
            } else {
                int length3 = iArr.length;
                if (i >= length3) {
                    iArr = A2j(iArr, length3);
                    this.A05 = iArr;
                }
                iArr[i] = i2;
                i2 = i3;
                i++;
                i4 = 1;
            }
            if (super.A05 >= super.A04 && !A0p()) {
                A2M(EnumC39391nP.A03, " in field name");
                throw C0RU.createAndThrow();
            }
            i3 = A08(this);
        }
    }

    private void A0O() throws C79393mV {
        int i = super.A05;
        if (i >= super.A04) {
            A0P();
            i = super.A05;
        }
        C96504fY c96504fY = this.A0Q;
        char[] cArrA0F = c96504fY.A0F();
        int[] iArr = AbstractC39331nJ.A07;
        int iMin = Math.min(super.A04, cArrA0F.length + i);
        byte[] bArr = this.A04;
        int i2 = 0;
        while (true) {
            if (i >= iMin) {
                break;
            }
            int i3 = bArr[i] & 255;
            if (iArr[i3] == 0) {
                i++;
                cArrA0F[i2] = (char) i3;
                i2++;
            } else if (i3 == 34) {
                super.A05 = i + 1;
                c96504fY.A00 = i2;
                return;
            }
        }
        super.A05 = i;
        A0o(cArrA0F, i2);
    }

    @NeverInline
    private void A0P() throws C91854Qn {
        if (A0p()) {
            return;
        }
        A2H();
        throw C0RU.createAndThrow();
    }

    private void A0Q() throws C79393mV {
        this.A03 = false;
        int[] iArr = AbstractC39331nJ.A07;
        byte[] bArr = this.A04;
        while (true) {
            int i = super.A05;
            int i2 = super.A04;
            if (i >= i2) {
                A0P();
                i = super.A05;
                i2 = super.A04;
            }
            while (true) {
                if (i >= i2) {
                    super.A05 = i;
                    break;
                }
                int i3 = i + 1;
                int i4 = bArr[i] & 255;
                int i5 = iArr[i4];
                if (i5 != 0) {
                    super.A05 = i3;
                    if (i4 == 34) {
                        return;
                    }
                    if (i5 == 1) {
                        A2Q();
                    } else if (i5 == 2) {
                        A0a();
                    } else if (i5 == 3) {
                        A0b();
                    } else if (i5 == 4) {
                        A0c();
                    } else {
                        if (i4 >= 32) {
                            A0e(i4);
                            throw C0RU.createAndThrow();
                        }
                        A2h(i4, "string value");
                    }
                } else {
                    i = i3;
                }
            }
        }
    }

    @NeverInline
    private final void A0R() throws C79393mV {
        A0d();
        C39381nO c39381nO = this.A0B;
        if (((C47o) c39381nO).A02 != 1) {
            A2e(93, '}');
            throw C0RU.createAndThrow();
        }
        c39381nO.A04 = null;
        this.A0B = c39381nO.A06;
    }

    private final void A0S() throws C79393mV {
        A0d();
        C39381nO c39381nO = this.A0B;
        if (((C47o) c39381nO).A02 != 2) {
            A2e(AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS, ']');
            throw C0RU.createAndThrow();
        }
        c39381nO.A04 = null;
        this.A0B = c39381nO.A06;
    }

    private final void A0T() throws C79393mV {
        int i;
        int i2 = super.A05;
        if (i2 + 4 < super.A04) {
            byte[] bArr = this.A04;
            int i3 = i2 + 1;
            if (bArr[i2] == 97) {
                int i4 = i3 + 1;
                if (bArr[i3] == 108) {
                    int i5 = i4 + 1;
                    if (bArr[i4] == 115) {
                        int i6 = i5 + 1;
                        if (bArr[i5] == 101 && ((i = bArr[i6] & 255) < 48 || (i | 32) == 125)) {
                            super.A05 = i6;
                            return;
                        }
                    }
                }
            }
        }
        A0m("false", 1);
    }

    private final void A0U() throws C79393mV {
        int i;
        int i2 = super.A05;
        if (i2 + 3 < super.A04) {
            byte[] bArr = this.A04;
            int i3 = i2 + 1;
            if (bArr[i2] == 117) {
                int i4 = i3 + 1;
                if (bArr[i3] == 108) {
                    int i5 = i4 + 1;
                    if (bArr[i4] == 108 && ((i = bArr[i5] & 255) < 48 || (i | 32) == 125)) {
                        super.A05 = i5;
                        return;
                    }
                }
            }
        }
        A0m(StrictModeDI.empty, 1);
    }

    private final void A0V() throws C79393mV {
        int i;
        int i2 = super.A05;
        if (i2 + 3 < super.A04) {
            byte[] bArr = this.A04;
            int i3 = i2 + 1;
            if (bArr[i2] == 114) {
                int i4 = i3 + 1;
                if (bArr[i3] == 117) {
                    int i5 = i4 + 1;
                    if (bArr[i4] == 101 && ((i = bArr[i5] & 255) < 48 || (i | 32) == 125)) {
                        super.A05 = i5;
                        return;
                    }
                }
            }
        }
        A0m("true", 1);
    }

    @NeverInline
    private final void A0X() {
        if (super.A05 < super.A04 || A0p()) {
            byte[] bArr = this.A04;
            int i = super.A05;
            if (bArr[i] == 10) {
                super.A05 = i + 1;
            }
        }
        ((AbstractC90564Kn) this).A02++;
        ((AbstractC90564Kn) this).A03 = super.A05;
    }

    private final void A0Y() throws C79393mV {
        if ((((AbstractC78133k5) this).A00 & AbstractC39331nJ.A08) == 0) {
            A2J(47, C18M.A00(1521));
        } else if (super.A05 < super.A04 || A0p()) {
            int iA08 = A08(this);
            if (iA08 == 47) {
                A0Z();
                return;
            }
            if (iA08 == 42) {
                int[] iArr = C38511lY.A03;
                while (true) {
                    if (super.A05 >= super.A04 && !A0p()) {
                        break;
                    }
                    byte[] bArr = this.A04;
                    int i = super.A05;
                    int i2 = i + 1;
                    super.A05 = i2;
                    int i3 = bArr[i] & 255;
                    int i4 = iArr[i3];
                    if (i4 != 0) {
                        if (i4 == 2) {
                            A0a();
                        } else if (i4 == 3) {
                            A0b();
                        } else if (i4 == 4) {
                            A0c();
                        } else if (i4 == 10) {
                            A0i(this, i2);
                        } else if (i4 == 13) {
                            A0X();
                        } else if (i4 == 42) {
                            if (i2 >= super.A04 && !A0p()) {
                                break;
                            }
                            byte[] bArr2 = this.A04;
                            int i5 = super.A05;
                            if (bArr2[i5] == 47) {
                                super.A05 = i5 + 1;
                                return;
                            }
                        } else if (i3 < 32) {
                            A2I(i3);
                        } else {
                            A0e(i3);
                        }
                    }
                }
            } else {
                A2J(iA08, C18M.A00(2236));
            }
        } else {
            A2M(null, C18M.A00(621));
        }
        throw C0RU.createAndThrow();
    }

    private final void A0Z() throws C79393mV {
        int[] iArr = C38511lY.A03;
        while (true) {
            if (super.A05 >= super.A04 && !A0p()) {
                return;
            }
            byte[] bArr = this.A04;
            int i = super.A05;
            int i2 = i + 1;
            super.A05 = i2;
            int i3 = bArr[i] & 255;
            int i4 = iArr[i3];
            if (i4 != 0) {
                if (i4 == 2) {
                    A0a();
                } else if (i4 == 3) {
                    A0b();
                } else if (i4 == 4) {
                    A0c();
                } else {
                    if (i4 == 10) {
                        A0i(this, i2);
                        return;
                    }
                    if (i4 == 13) {
                        A0X();
                        return;
                    } else if (i4 != 42 && i4 < 0) {
                        if (i3 < 32) {
                            A2I(i3);
                        } else {
                            A0e(i3);
                        }
                        throw C0RU.createAndThrow();
                    }
                }
            }
        }
    }

    private final void A0a() throws C79393mV {
        A0j(this);
        byte[] bArr = this.A04;
        int i = super.A05;
        int i2 = i + 1;
        super.A05 = i2;
        byte b = bArr[i];
        if ((b & 192) != 128) {
            A0h(b & 255, i2);
            throw C0RU.createAndThrow();
        }
    }

    private final void A0b() throws C79393mV {
        A0j(this);
        byte[] bArr = this.A04;
        int i = super.A05;
        int i2 = i + 1;
        super.A05 = i2;
        byte b = bArr[i];
        if ((b & 192) == 128) {
            A0k(this, i2);
            byte[] bArr2 = this.A04;
            int i3 = super.A05;
            i2 = i3 + 1;
            super.A05 = i2;
            b = bArr2[i3];
            if ((b & 192) == 128) {
                return;
            }
        }
        A0h(b & 255, i2);
        throw C0RU.createAndThrow();
    }

    private final void A0c() throws C79393mV {
        A0j(this);
        byte[] bArr = this.A04;
        int i = super.A05;
        int i2 = i + 1;
        super.A05 = i2;
        byte b = bArr[i];
        if ((b & 192) == 128) {
            A0k(this, i2);
            byte[] bArr2 = this.A04;
            int i3 = super.A05;
            i2 = i3 + 1;
            super.A05 = i2;
            b = bArr2[i3];
            if ((b & 192) == 128) {
                A0k(this, i2);
                byte[] bArr3 = this.A04;
                int i4 = super.A05;
                i2 = i4 + 1;
                super.A05 = i2;
                b = bArr3[i4];
                if ((b & 192) == 128) {
                    return;
                }
            }
        }
        A0h(b & 255, i2);
        throw C0RU.createAndThrow();
    }

    private final void A0d() {
        this.A09 = ((AbstractC90564Kn) this).A02;
        int i = super.A05;
        this.A0J = this.A0I + i;
        super.A08 = i - ((AbstractC90564Kn) this).A03;
    }

    private void A0e(int i) throws C79393mV {
        throw A18(AbstractC10760Rg.A0Z(AbstractC93724aA.A00(736), Integer.toHexString(i)));
    }

    private void A0f(int i) throws C79393mV {
        throw A18(AbstractC10760Rg.A0Z("Invalid UTF-8 middle byte 0x", Integer.toHexString(i)));
    }

    private final void A0g(int i) throws C79393mV {
        int i2 = super.A05 + 1;
        super.A05 = i2;
        if (i != 9) {
            if (i == 10) {
                A0i(this, i2);
            } else if (i == 13) {
                super.A05 = i2 - 1;
            } else if (i != 32) {
                A2J(i, C18M.A00(717));
                throw C0RU.createAndThrow();
            }
        }
    }

    private void A0h(int i, int i2) throws C79393mV {
        super.A05 = i2;
        A0f(i);
        throw C0RU.createAndThrow();
    }

    @NeverInline
    public static void A0i(AbstractC90564Kn abstractC90564Kn, int i) {
        abstractC90564Kn.A02++;
        abstractC90564Kn.A03 = i;
    }

    public static void A0j(C82673sV c82673sV) throws C91854Qn {
        if (((AbstractC90564Kn) c82673sV).A05 >= ((AbstractC90564Kn) c82673sV).A04) {
            c82673sV.A0P();
        }
    }

    public static void A0k(C82673sV c82673sV, int i) throws C91854Qn {
        if (i >= ((AbstractC90564Kn) c82673sV).A04) {
            c82673sV.A0P();
        }
    }

    private final void A0l(String str, int i) throws C79393mV {
        int length = str.length();
        int i2 = super.A05;
        if (i2 + length >= super.A04) {
            A0m(str, i);
            return;
        }
        while (true) {
            if (this.A04[i2] != str.charAt(i)) {
                break;
            }
            i2 = super.A05 + 1;
            super.A05 = i2;
            i++;
            if (i >= length) {
                int i3 = this.A04[i2] & 255;
                if (i3 < 48 || i3 == 93 || i3 == 125 || !Character.isJavaIdentifierPart((char) A04(i3))) {
                    return;
                }
            }
        }
        A0n(str.substring(0, i), A2Z());
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0050, code lost:
    
        A0n(r4.substring(0, r5), A2Z());
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0060, code lost:
    
        throw p000X.C0RU.createAndThrow();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A0m(String str, int i) throws C79393mV {
        int i2;
        int length = str.length();
        while (true) {
            if ((super.A05 >= super.A04 && !A0p()) || this.A04[super.A05] != str.charAt(i)) {
                break;
            }
            int i3 = super.A05 + 1;
            super.A05 = i3;
            i++;
            if (i >= length) {
                if ((i3 >= super.A04 && !A0p()) || (i2 = this.A04[super.A05] & 255) < 48 || i2 == 93 || i2 == 125 || !Character.isJavaIdentifierPart((char) A04(i2))) {
                    return;
                }
            }
        }
    }

    private void A0n(String str, String str2) throws C79393mV {
        StringBuilder sb = new StringBuilder(str);
        while (true) {
            if (super.A05 >= super.A04 && !A0p()) {
                break;
            }
            byte[] bArr = this.A04;
            int i = super.A05;
            super.A05 = i + 1;
            char cA04 = (char) A04(bArr[i]);
            if (!Character.isJavaIdentifierPart(cA04)) {
                break;
            }
            sb.append(cA04);
            if (sb.length() >= this.A0R.A09._maxErrorTokenLength) {
                sb.append("...");
                break;
            }
        }
        throw A18(String.format(C18M.A00(875), sb, str2));
    }

    private final void A0o(char[] cArr, int i) throws C79393mV {
        int[] iArr = AbstractC39331nJ.A07;
        byte[] bArr = this.A04;
        while (true) {
            int i2 = super.A05;
            if (i2 >= super.A04) {
                A0P();
                i2 = super.A05;
            }
            int i3 = 0;
            if (i >= cArr.length) {
                cArr = this.A0Q.A0G();
                i = 0;
            }
            int i4 = super.A04;
            int length = cArr.length;
            int iMin = Math.min(i4, (length - i) + i2);
            while (true) {
                if (i2 >= iMin) {
                    super.A05 = i2;
                    break;
                }
                int i5 = i2 + 1;
                int iA2Q = bArr[i2] & 255;
                int i6 = iArr[iA2Q];
                if (i6 != 0) {
                    super.A05 = i5;
                    if (iA2Q == 34) {
                        this.A0Q.A00 = i;
                        return;
                    }
                    if (i6 == 1) {
                        iA2Q = A2Q();
                    } else if (i6 == 2) {
                        A0j(this);
                        byte[] bArr2 = this.A04;
                        int i7 = super.A05;
                        int i8 = i7 + 1;
                        super.A05 = i8;
                        byte b = bArr2[i7];
                        if ((b & 192) != 128) {
                            A0h(b & 255, i8);
                            break;
                        }
                        iA2Q = ((iA2Q & 31) << 6) | (b & 63);
                    } else if (i6 == 3) {
                        iA2Q = i4 - i5 >= 2 ? A06(iA2Q) : A05(iA2Q);
                    } else if (i6 == 4) {
                        int iA07 = A07(iA2Q);
                        int i9 = i + 1;
                        cArr[i] = (char) ((iA07 >> 10) | 55296);
                        if (i9 >= length) {
                            cArr = this.A0Q.A0G();
                            i = 0;
                        } else {
                            i = i9;
                        }
                        iA2Q = (iA07 & 1023) | 56320;
                    } else {
                        if (iA2Q >= 32) {
                            A0e(iA2Q);
                            break;
                        }
                        A2h(iA2Q, "string value");
                    }
                    if (i >= cArr.length) {
                        cArr = this.A0Q.A0G();
                    } else {
                        i3 = i;
                    }
                    i = i3 + 1;
                    cArr[i3] = (char) iA2Q;
                } else {
                    cArr[i] = (char) iA2Q;
                    i2 = i5;
                    i++;
                }
            }
        }
        throw C0RU.createAndThrow();
    }

    private final boolean A0p() throws IOException {
        byte[] bArr;
        int length;
        InputStream inputStream = this.A06;
        if (inputStream != null && (length = (bArr = this.A04).length) != 0) {
            int i = super.A04;
            long j = this.A0I + i;
            this.A0I = j;
            ((AbstractC90564Kn) this).A03 -= i;
            ((C4HR) this).A02.A06(j);
            int i2 = inputStream.read(bArr, 0, length);
            if (i2 > 0) {
                this.A01 -= i;
                super.A05 = 0;
                super.A04 = i2;
                return true;
            }
            super.A04 = 0;
            super.A05 = 0;
            A2c();
            if (i2 == 0) {
                throw new IOException(AbstractC10760Rg.A0i(AbstractC93724aA.A00(732), " bytes", this.A04.length));
            }
        }
        return false;
    }

    @Override // p000X.AbstractC78133k5
    public int A1w() throws C79393mV {
        EnumC39391nP enumC39391nP = ((C4HR) this).A01;
        if (enumC39391nP == null) {
            return 0;
        }
        int i = enumC39391nP._id;
        if (i == 5) {
            return this.A0B.A05.length();
        }
        if (i != 6) {
            if (i != 7 && i != 8) {
                return enumC39391nP._serializedChars.length;
            }
        } else if (this.A03) {
            this.A03 = false;
            A0O();
        }
        return this.A0Q.A05();
    }

    @Override // p000X.AbstractC78133k5
    public int A1x() throws C79393mV {
        EnumC39391nP enumC39391nP = ((C4HR) this).A01;
        if (enumC39391nP != null) {
            int i = enumC39391nP._id;
            if (i != 6) {
                if (i == 7 || i == 8) {
                }
            } else if (this.A03) {
                this.A03 = false;
                A0O();
            }
            int i2 = this.A0Q.A02;
            if (i2 >= 0) {
                return i2;
            }
        }
        return 0;
    }

    @Override // p000X.AbstractC78133k5
    public int A1y() {
        EnumC39391nP enumC39391nP = ((C4HR) this).A01;
        if (enumC39391nP != EnumC39391nP.A0B && enumC39391nP != EnumC39391nP.A0A) {
            return super.A2D();
        }
        int i = super.A06;
        if ((i & 1) == 0) {
            if (i == 0) {
                return A2R();
            }
            A2a();
        }
        return super.A07;
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x00c1, code lost:
    
        if (r20._paddingReadBehaviour == p000X.EnumC38311lE.PADDING_REQUIRED) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00c3, code lost:
    
        r19.A05 = r11 - 1;
        A2i(r20);
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0132, code lost:
    
        r19.A03 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0134, code lost:
    
        if (r6 <= 0) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0136, code lost:
    
        r8 = r8 + r6;
        r21.write(r3, 0, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x013f, code lost:
    
        return r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:?, code lost:
    
        throw p000X.C0RU.createAndThrow();
     */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a5 A[Catch: all -> 0x0140, TryCatch #0 {all -> 0x0140, blocks: (B:7:0x0016, B:8:0x001c, B:12:0x002b, B:17:0x0037, B:65:0x0132, B:67:0x0136, B:21:0x0040, B:22:0x0047, B:24:0x0050, B:28:0x0059, B:29:0x005d, B:31:0x0072, B:37:0x0081, B:48:0x00c3, B:57:0x00f9, B:50:0x00ce, B:52:0x00d6, B:54:0x00e1, B:56:0x00e7, B:58:0x00fa, B:40:0x0090, B:42:0x00a5, B:46:0x00af, B:61:0x0108, B:62:0x0118, B:59:0x0102), top: B:75:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0102 A[Catch: all -> 0x0140, TryCatch #0 {all -> 0x0140, blocks: (B:7:0x0016, B:8:0x001c, B:12:0x002b, B:17:0x0037, B:65:0x0132, B:67:0x0136, B:21:0x0040, B:22:0x0047, B:24:0x0050, B:28:0x0059, B:29:0x005d, B:31:0x0072, B:37:0x0081, B:48:0x00c3, B:57:0x00f9, B:50:0x00ce, B:52:0x00d6, B:54:0x00e1, B:56:0x00e7, B:58:0x00fa, B:40:0x0090, B:42:0x00a5, B:46:0x00af, B:61:0x0108, B:62:0x0118, B:59:0x0102), top: B:75:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0108 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0118 A[SYNTHETIC] */
    @Override // p000X.AbstractC78133k5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int A1z(C38301lD c38301lD, OutputStream outputStream) throws IOException {
        int i;
        int iA2T;
        int i2;
        if (!this.A03 || ((C4HR) this).A01 != EnumC39391nP.A0C) {
            byte[] bArrA29 = A29(c38301lD);
            outputStream.write(bArrA29);
            return bArrA29.length;
        }
        C39321nI c39321nI = this.A0R;
        byte[] bArrA05 = c39321nI.A05();
        try {
            int length = bArrA05.length - 3;
            int i3 = 0;
            int i4 = 0;
            while (true) {
                A0j(this);
                int iA08 = A08(this);
                if (iA08 > 32) {
                    int iA2T2 = iA08 <= 127 ? c38301lD.A01[iA08] : -1;
                    if (iA2T2 < 0) {
                        if (iA08 == 34) {
                            break;
                        }
                        iA2T2 = A2T(c38301lD, iA08, 0);
                        if (iA2T2 < 0) {
                        }
                    }
                    if (i3 > length) {
                        i4 += i3;
                        outputStream.write(bArrA05, 0, i3);
                        i3 = 0;
                    }
                    A0j(this);
                    int iA082 = A08(this);
                    int iA2T3 = iA082 <= 127 ? c38301lD.A01[iA082] : -1;
                    if (iA2T3 < 0) {
                        iA2T3 = A2T(c38301lD, iA082, 1);
                    }
                    int i5 = (iA2T2 << 6) | iA2T3;
                    A0j(this);
                    byte[] bArr = this.A04;
                    int i6 = super.A05;
                    int i7 = i6 + 1;
                    super.A05 = i7;
                    int i8 = bArr[i6] & 255;
                    int iA2T4 = i8 <= 127 ? c38301lD.A01[i8] : -1;
                    if (iA2T4 >= 0) {
                        int i9 = (i5 << 6) | iA2T4;
                        A0j(this);
                        byte[] bArr2 = this.A04;
                        int i10 = super.A05;
                        i7 = i10 + 1;
                        super.A05 = i7;
                        i = bArr2[i10] & 255;
                        if (i > 127) {
                            iA2T = A2T(c38301lD, i, 3);
                            if (iA2T != -2) {
                                int i11 = i9 >> 2;
                                int i12 = i3 + 1;
                                bArrA05[i3] = (byte) (i11 >> 8);
                                i3 = i12 + 1;
                                bArrA05[i12] = (byte) i11;
                            } else {
                                int i13 = (i9 << 6) | iA2T;
                                int i14 = i3 + 1;
                                bArrA05[i3] = (byte) (i13 >> 16);
                                int i15 = i14 + 1;
                                bArrA05[i14] = (byte) (i13 >> 8);
                                i2 = i15 + 1;
                                bArrA05[i15] = (byte) i13;
                                i3 = i2;
                            }
                        } else {
                            iA2T = c38301lD.A01[i];
                            if (iA2T >= 0) {
                                int i132 = (i9 << 6) | iA2T;
                                int i142 = i3 + 1;
                                bArrA05[i3] = (byte) (i132 >> 16);
                                int i152 = i142 + 1;
                                bArrA05[i142] = (byte) (i132 >> 8);
                                i2 = i152 + 1;
                                bArrA05[i152] = (byte) i132;
                                i3 = i2;
                            } else if (iA2T == -2) {
                                int i112 = i9 >> 2;
                                int i122 = i3 + 1;
                                bArrA05[i3] = (byte) (i112 >> 8);
                                i3 = i122 + 1;
                                bArrA05[i122] = (byte) i112;
                            } else {
                                if (i == 34) {
                                    int i16 = i9 >> 2;
                                    int i17 = i3 + 1;
                                    bArrA05[i3] = (byte) (i16 >> 8);
                                    i3 = i17 + 1;
                                    bArrA05[i17] = (byte) i16;
                                }
                                iA2T = A2T(c38301lD, i, 3);
                                if (iA2T != -2) {
                                }
                            }
                        }
                    } else {
                        if (iA2T4 != -2) {
                            if (i8 == 34) {
                                int i18 = i3 + 1;
                                bArrA05[i3] = (byte) (i5 >> 4);
                                if (c38301lD._paddingReadBehaviour != EnumC38311lE.PADDING_REQUIRED) {
                                    i3 = i18;
                                }
                            } else {
                                iA2T4 = A2T(c38301lD, i8, 2);
                                if (iA2T4 == -2) {
                                }
                                int i92 = (i5 << 6) | iA2T4;
                                A0j(this);
                                byte[] bArr22 = this.A04;
                                int i102 = super.A05;
                                i7 = i102 + 1;
                                super.A05 = i7;
                                i = bArr22[i102] & 255;
                                if (i > 127) {
                                }
                            }
                        }
                        A0j(this);
                        int iA083 = A08(this);
                        if (iA083 != c38301lD._paddingChar && A2T(c38301lD, iA083, 3) != -2) {
                            throw AbstractC90564Kn.A0v(c38301lD, AbstractC10760Rg.A0b(C18M.A00(408), "'", c38301lD._paddingChar), iA083, 3);
                        }
                        i2 = i3 + 1;
                        bArrA05[i3] = (byte) (i5 >> 4);
                        i3 = i2;
                    }
                }
            }
        } finally {
            c39321nI.A01(bArrA05);
        }
    }

    @Override // p000X.AbstractC78133k5
    public C83703uc A20() {
        int i = super.A05;
        return new C83703uc(A2X(), ((AbstractC90564Kn) this).A02, (i - ((AbstractC90564Kn) this).A03) + 1, this.A0I + i, -1L);
    }

    @Override // p000X.AbstractC78133k5
    public C83703uc A21() {
        C39281nE c39281nEA2X;
        long j;
        int i;
        int i2;
        if (((C4HR) this).A01 == EnumC39391nP.A03) {
            j = this.A0I + (this.A01 - 1);
            c39281nEA2X = A2X();
            i = this.A02;
            i2 = this.A00;
        } else {
            c39281nEA2X = A2X();
            j = this.A0J - 1;
            i = this.A09;
            i2 = super.A08;
        }
        return new C83703uc(c39281nEA2X, i, i2, j, -1L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0066, code lost:
    
        if (r4 == 125) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c9  */
    @Override // p000X.AbstractC78133k5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public EnumC39391nP A22() throws C79403mW, C79393mV {
        EnumC39391nP enumC39391nP;
        EnumC39391nP enumC39391nPA0G;
        EnumC39391nP enumC39391nP2 = ((C4HR) this).A01;
        EnumC39391nP enumC39391nP3 = EnumC39391nP.A03;
        if (enumC39391nP2 == enumC39391nP3) {
            return A0A();
        }
        super.A06 = 0;
        if (this.A03) {
            A0Q();
        }
        int iA02 = A02();
        if (iA02 < 0) {
            close();
            ((C4HR) this).A01 = null;
            return null;
        }
        this.A0O = null;
        if (iA02 == 93) {
            A0R();
            enumC39391nP = EnumC39391nP.A01;
        } else {
            if (iA02 != 125) {
                C39381nO c39381nO = this.A0B;
                int i = ((C47o) c39381nO).A00 + 1;
                ((C47o) c39381nO).A00 = i;
                if (((C47o) c39381nO).A02 != 0 && i > 0) {
                    if (iA02 != 44) {
                        A2J(iA02, AbstractC10760Rg.A0k("was expecting comma to separate ", c39381nO.A04(), " entries"));
                        throw C0RU.createAndThrow();
                    }
                    iA02 = A01();
                    if ((((AbstractC78133k5) this).A00 & AbstractC39331nJ.A0A) != 0) {
                        if (iA02 != 93) {
                        }
                        A0R();
                        enumC39391nP = EnumC39391nP.A01;
                    }
                }
                if (((C47o) this.A0B).A02 != 2) {
                    A0d();
                    return A0D(iA02);
                }
                this.A02 = ((AbstractC90564Kn) this).A02;
                int i2 = super.A05;
                this.A01 = i2;
                this.A00 = i2 - ((AbstractC90564Kn) this).A03;
                this.A0B.A06(A0K(iA02));
                A2L(enumC39391nP3);
                int iA00 = A00();
                A0d();
                if (iA00 == 34) {
                    this.A03 = true;
                    enumC39391nPA0G = EnumC39391nP.A0C;
                } else if (iA00 != 43) {
                    if (iA00 == 91) {
                        enumC39391nPA0G = EnumC39391nP.A05;
                    } else if (iA00 == 102) {
                        A0T();
                        enumC39391nPA0G = EnumC39391nP.A08;
                    } else if (iA00 == 110) {
                        A0U();
                        enumC39391nPA0G = EnumC39391nP.A09;
                    } else if (iA00 == 116) {
                        A0V();
                        enumC39391nPA0G = EnumC39391nP.A0D;
                    } else if (iA00 == 123) {
                        enumC39391nPA0G = EnumC39391nP.A06;
                    } else if (iA00 == 45) {
                        enumC39391nPA0G = A0G(true);
                    } else if (iA00 != 46) {
                        switch (iA00) {
                            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                            case 49:
                            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                            case 51:
                            case 52:
                            case 53:
                            case 54:
                            case 55:
                            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                            case 57:
                                enumC39391nPA0G = A0C(iA00);
                                break;
                            default:
                                enumC39391nPA0G = A0B(iA00);
                                break;
                        }
                    } else {
                        enumC39391nPA0G = A0F(false);
                    }
                } else if (A1a(C39S.A02._mappedFeature)) {
                    enumC39391nPA0G = A0G(false);
                }
                this.A0K = enumC39391nPA0G;
                return ((C4HR) this).A01;
            }
            A0S();
            enumC39391nP = EnumC39391nP.A02;
        }
        A2L(enumC39391nP);
        return enumC39391nP;
    }

    @Override // p000X.AbstractC78133k5
    public Object A23() {
        return this.A06;
    }

    @Override // p000X.AbstractC78133k5
    public String A24() {
        EnumC39391nP enumC39391nP = ((C4HR) this).A01;
        if (enumC39391nP == EnumC39391nP.A0C) {
            if (this.A03) {
                this.A03 = false;
                return A0J();
            }
        } else {
            if (enumC39391nP == null) {
                return null;
            }
            int i = enumC39391nP._id;
            if (i == 5) {
                return this.A0B.A05;
            }
            if (i != 6 && i != 7 && i != 8) {
                return enumC39391nP._serialized;
            }
        }
        return this.A0Q.A07();
    }

    @Override // p000X.AbstractC78133k5
    public String A25() {
        EnumC39391nP enumC39391nP = ((C4HR) this).A01;
        if (enumC39391nP != EnumC39391nP.A0C) {
            return enumC39391nP == EnumC39391nP.A03 ? A1p() : super.A2F();
        }
        if (!this.A03) {
            return this.A0Q.A07();
        }
        this.A03 = false;
        return A0J();
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x00d7  */
    @Override // p000X.AbstractC78133k5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String A26() throws C79403mW, C79393mV {
        EnumC39391nP enumC39391nPA0G;
        EnumC39391nP enumC39391nP;
        super.A06 = 0;
        EnumC39391nP enumC39391nP2 = ((C4HR) this).A01;
        EnumC39391nP enumC39391nP3 = EnumC39391nP.A03;
        if (enumC39391nP2 == enumC39391nP3) {
            A0A();
            return null;
        }
        if (this.A03) {
            A0Q();
        }
        int iA02 = A02();
        if (iA02 < 0) {
            close();
            ((C4HR) this).A01 = null;
            return null;
        }
        this.A0O = null;
        if (iA02 == 93) {
            A0R();
            A2L(EnumC39391nP.A01);
            return null;
        }
        if (iA02 == 125) {
            A0S();
            A2L(EnumC39391nP.A02);
            return null;
        }
        C39381nO c39381nO = this.A0B;
        int i = ((C47o) c39381nO).A00 + 1;
        ((C47o) c39381nO).A00 = i;
        if (((C47o) c39381nO).A02 != 0 && i > 0) {
            if (iA02 != 44) {
                A2J(iA02, AbstractC10760Rg.A0k("was expecting comma to separate ", c39381nO.A04(), " entries"));
                throw C0RU.createAndThrow();
            }
            iA02 = A01();
            if ((((AbstractC78133k5) this).A00 & AbstractC39331nJ.A0A) != 0) {
                if (iA02 == 93) {
                    A0R();
                    enumC39391nP = EnumC39391nP.A01;
                } else if (iA02 == 125) {
                    A0S();
                    enumC39391nP = EnumC39391nP.A02;
                }
                A2L(enumC39391nP);
                return null;
            }
        }
        if (((C47o) this.A0B).A02 != 2) {
            A0d();
            A0D(iA02);
            return null;
        }
        this.A02 = ((AbstractC90564Kn) this).A02;
        int i2 = super.A05;
        this.A01 = i2;
        this.A00 = i2 - ((AbstractC90564Kn) this).A03;
        String strA0K = A0K(iA02);
        this.A0B.A06(strA0K);
        A2L(enumC39391nP3);
        int iA00 = A00();
        A0d();
        if (iA00 == 34) {
            this.A03 = true;
            this.A0K = EnumC39391nP.A0C;
            return strA0K;
        }
        if (iA00 != 43) {
            if (iA00 == 91) {
                enumC39391nPA0G = EnumC39391nP.A05;
            } else if (iA00 == 102) {
                A0T();
                enumC39391nPA0G = EnumC39391nP.A08;
            } else if (iA00 == 110) {
                A0U();
                enumC39391nPA0G = EnumC39391nP.A09;
            } else if (iA00 == 116) {
                A0V();
                enumC39391nPA0G = EnumC39391nP.A0D;
            } else if (iA00 == 123) {
                enumC39391nPA0G = EnumC39391nP.A06;
            } else if (iA00 == 45) {
                enumC39391nPA0G = A0G(true);
            } else if (iA00 != 46) {
                switch (iA00) {
                    case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                    case 49:
                    case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                    case 51:
                    case 52:
                    case 53:
                    case 54:
                    case 55:
                    case C0251MC.android_payment.__CONFIG__ /* 56 */:
                    case 57:
                        enumC39391nPA0G = A0C(iA00);
                        break;
                    default:
                        enumC39391nPA0G = A0B(iA00);
                        break;
                }
            } else {
                enumC39391nPA0G = A0F(false);
            }
        } else if (A1a(C39S.A02._mappedFeature)) {
            enumC39391nPA0G = A0G(false);
        }
        this.A0K = enumC39391nPA0G;
        return strA0K;
    }

    @Override // p000X.AbstractC78133k5
    public String A27() throws C79403mW {
        if (((C4HR) this).A01 == EnumC39391nP.A03) {
            this.A0F = false;
            EnumC39391nP enumC39391nP = this.A0K;
            this.A0K = null;
            A2L(enumC39391nP);
            if (enumC39391nP == EnumC39391nP.A0C) {
                if (!this.A03) {
                    return this.A0Q.A07();
                }
                this.A03 = false;
                return A0J();
            }
            if (enumC39391nP == EnumC39391nP.A05) {
                A2f(this.A09, super.A08);
                return null;
            }
            if (enumC39391nP == EnumC39391nP.A06) {
                A2g(this.A09, super.A08);
                return null;
            }
        } else if (A22() == EnumC39391nP.A0C) {
            return A24();
        }
        return null;
    }

    @Override // p000X.AbstractC78133k5
    public void A28(OutputStream outputStream) throws IOException {
        int i = super.A04;
        int i2 = super.A05;
        int i3 = i - i2;
        if (i3 >= 1) {
            super.A05 = i2 + i3;
            outputStream.write(this.A04, i2, i3);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x00bd, code lost:
    
        if (r13._paddingReadBehaviour != p000X.EnumC38311lE.PADDING_REQUIRED) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00bf, code lost:
    
        r12.A05 = r6 - 1;
        A2i(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0110, code lost:
    
        r1 = r5.A05();
        r12.A0O = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0150, code lost:
    
        r12.A03 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:?, code lost:
    
        throw p000X.C0RU.createAndThrow();
     */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b3  */
    @Override // p000X.AbstractC78133k5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public byte[] A29(C38301lD c38301lD) throws C79393mV {
        byte[] bArrA05;
        int iA2T;
        EnumC39391nP enumC39391nP = ((C4HR) this).A01;
        if (enumC39391nP != EnumC39391nP.A0C && (enumC39391nP != EnumC39391nP.A07 || this.A0O == null)) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append(AbstractC93724aA.A00(111));
            sbA0k.append(enumC39391nP);
            throw A18(AnonymousClass001.A0e(C18M.A00(639), sbA0k));
        }
        if (this.A03) {
            try {
                C8R0 c8r0A2Y = A2Y();
                while (true) {
                    A0j(this);
                    int iA08 = A08(this);
                    if (iA08 > 32) {
                        int iA2T2 = iA08 <= 127 ? c38301lD.A01[iA08] : -1;
                        if (iA2T2 < 0) {
                            if (iA08 == 34) {
                                break;
                            }
                            iA2T2 = A2T(c38301lD, iA08, 0);
                            if (iA2T2 < 0) {
                            }
                        }
                        A0j(this);
                        int iA082 = A08(this);
                        int iA2T3 = iA082 <= 127 ? c38301lD.A01[iA082] : -1;
                        if (iA2T3 < 0) {
                            iA2T3 = A2T(c38301lD, iA082, 1);
                        }
                        int i = (iA2T2 << 6) | iA2T3;
                        A0j(this);
                        byte[] bArr = this.A04;
                        int i2 = super.A05;
                        int i3 = i2 + 1;
                        super.A05 = i3;
                        int i4 = bArr[i2] & 255;
                        int iA2T4 = i4 <= 127 ? c38301lD.A01[i4] : -1;
                        if (iA2T4 < 0) {
                            if (iA2T4 != -2) {
                                if (i4 == 34) {
                                    c8r0A2Y.A02(i >> 4);
                                    break;
                                }
                                iA2T4 = A2T(c38301lD, i4, 2);
                                if (iA2T4 == -2) {
                                }
                            }
                            A0j(this);
                            int iA083 = A08(this);
                            if (iA083 != c38301lD._paddingChar && A2T(c38301lD, iA083, 3) != -2) {
                                throw AbstractC90564Kn.A0v(c38301lD, AbstractC10760Rg.A0b(C18M.A00(408), "'", c38301lD._paddingChar), iA083, 3);
                            }
                            c8r0A2Y.A02(i >> 4);
                        }
                        int i5 = (i << 6) | iA2T4;
                        A0j(this);
                        byte[] bArr2 = this.A04;
                        int i6 = super.A05;
                        i3 = i6 + 1;
                        super.A05 = i3;
                        int i7 = bArr2[i6] & 255;
                        if (i7 <= 127) {
                            iA2T = c38301lD.A01[i7];
                            if (iA2T >= 0) {
                                c8r0A2Y.A03((i5 << 6) | iA2T);
                            } else {
                                if (iA2T != -2) {
                                }
                                c8r0A2Y.A04(i5 >> 2);
                            }
                        } else {
                            if (i7 == 34) {
                                c8r0A2Y.A04(i5 >> 2);
                                break;
                            }
                            iA2T = A2T(c38301lD, i7, 3);
                            if (iA2T == -2) {
                                c8r0A2Y.A04(i5 >> 2);
                            } else {
                                c8r0A2Y.A03((i5 << 6) | iA2T);
                            }
                        }
                    }
                }
            } catch (IllegalArgumentException e) {
                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                sbA0k2.append(C18M.A00(730));
                sbA0k2.append(c38301lD);
                sbA0k2.append("): ");
                throw A18(AnonymousClass001.A0e(e.getMessage(), sbA0k2));
            }
        } else {
            bArrA05 = this.A0O;
            if (bArrA05 == null) {
                C8R0 c8r0A2Y2 = A2Y();
                A2K(c38301lD, c8r0A2Y2, A24());
                byte[] bArrA052 = c8r0A2Y2.A05();
                this.A0O = bArrA052;
                return bArrA052;
            }
        }
        return bArrA05;
    }

    @Override // p000X.AbstractC78133k5
    public char[] A2A() throws C79393mV {
        EnumC39391nP enumC39391nP = ((C4HR) this).A01;
        if (enumC39391nP == null) {
            return null;
        }
        int i = enumC39391nP._id;
        if (i != 5) {
            if (i != 6) {
                if (i != 7 && i != 8) {
                    return enumC39391nP._serializedChars;
                }
            } else if (this.A03) {
                this.A03 = false;
                A0O();
            }
            return this.A0Q.A0I();
        }
        if (!this.A0F) {
            String str = this.A0B.A05;
            int length = str.length();
            char[] cArrA03 = this.A0P;
            if (cArrA03 == null) {
                C39321nI c39321nI = this.A0R;
                C39321nI.A00(c39321nI.A04);
                cArrA03 = c39321nI.A0D.A03(3, length);
                c39321nI.A04 = cArrA03;
            } else {
                if (cArrA03.length < length) {
                    cArrA03 = new char[length];
                }
                str.getChars(0, length, cArrA03, 0);
                this.A0F = true;
            }
            this.A0P = cArrA03;
            str.getChars(0, length, cArrA03, 0);
            this.A0F = true;
        }
        return this.A0P;
    }

    @Override // p000X.C4HR
    public int A2D() {
        EnumC39391nP enumC39391nP = ((C4HR) this).A01;
        if (enumC39391nP != EnumC39391nP.A0B && enumC39391nP != EnumC39391nP.A0A) {
            return super.A2D();
        }
        int i = super.A06;
        if ((i & 1) == 0) {
            if (i == 0) {
                return A2R();
            }
            A2a();
        }
        return super.A07;
    }

    @Override // p000X.C4HR
    public C83703uc A2E() {
        int i = super.A05 - 1;
        return new C83703uc(A2X(), ((AbstractC90564Kn) this).A02, (i - ((AbstractC90564Kn) this).A03) + 1, this.A0I + i, -1L);
    }

    @Override // p000X.C4HR
    public String A2F() {
        EnumC39391nP enumC39391nP = ((C4HR) this).A01;
        if (enumC39391nP != EnumC39391nP.A0C) {
            return enumC39391nP == EnumC39391nP.A03 ? A1p() : super.A2F();
        }
        if (!this.A03) {
            return this.A0Q.A07();
        }
        this.A03 = false;
        return A0J();
    }

    @Override // p000X.AbstractC90564Kn
    public char A2Q() throws C79393mV {
        if (super.A05 < super.A04 || A0p()) {
            byte[] bArr = this.A04;
            int i = super.A05;
            int i2 = i + 1;
            super.A05 = i2;
            int i3 = bArr[i];
            if (i3 != 34 && i3 != 47 && i3 != 92) {
                if (i3 == 98) {
                    return '\b';
                }
                if (i3 == 102) {
                    return '\f';
                }
                if (i3 == 110) {
                    return '\n';
                }
                if (i3 == 114) {
                    return '\r';
                }
                if (i3 == 116) {
                    return '\t';
                }
                if (i3 != 117) {
                    char cA04 = (char) A04(i3);
                    A2d(cA04);
                    return cA04;
                }
                int i4 = 0;
                i3 = 0;
                do {
                    if (i2 < super.A04 || A0p()) {
                        byte[] bArr2 = this.A04;
                        int i5 = super.A05;
                        i2 = i5 + 1;
                        super.A05 = i2;
                        int i6 = bArr2[i5] & 255;
                        int i7 = C38511lY.A01[i6];
                        if (i7 < 0) {
                            A2J(i6, C18M.A00(1261));
                        } else {
                            i3 = (i3 << 4) | i7;
                            i4++;
                        }
                    } else {
                        A2M(EnumC39391nP.A0C, " in character escape sequence");
                    }
                } while (i4 < 4);
            }
            return (char) i3;
        }
        A2M(EnumC39391nP.A0C, " in character escape sequence");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC90564Kn
    public void A2b() {
        byte[] bArr;
        byte[] bArr2;
        super.A2b();
        this.A08.A0A();
        if (!this.A07 || (bArr = this.A04) == null || bArr == (bArr2 = C4HR.A0C)) {
            return;
        }
        this.A04 = bArr2;
        this.A0R.A02(bArr);
    }

    @Override // p000X.AbstractC90564Kn
    public void A2c() throws IOException {
        InputStream inputStream = this.A06;
        if (inputStream != null) {
            if (this.A0R.A0E || A1a(EnumC38461lT.AUTO_CLOSE_SOURCE)) {
                inputStream.close();
            }
            this.A06 = null;
        }
    }
}
