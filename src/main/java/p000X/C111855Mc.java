package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import java.io.EOFException;

/* renamed from: X.5Mc */
/* loaded from: classes4.dex */
public final class C111855Mc extends C7BF {
    public int A00 = 0;
    public int A01;
    public long A02;
    public String A03;
    public final C5MX A04;
    public final InterfaceC56221RyP A05;
    public static final C111865Md A07 = C111865Md.A03("'\\");
    public static final C111865Md A06 = C111865Md.A03("\"\\");
    public static final C111865Md A08 = C111865Md.A03("{}[]:, \n\t\r\f/\\;#=");
    public static final C111865Md A0A = C111865Md.A03("\n\r");
    public static final C111865Md A09 = C111865Md.A03("*/");

    public C111855Mc(InterfaceC56221RyP interfaceC56221RyP) {
        this.A05 = interfaceC56221RyP;
        this.A04 = interfaceC56221RyP.ACN();
        A0O(6);
    }

    private char A00() throws C155077Mc, EOFException {
        String strA00;
        StringBuilder sbA0k;
        int i;
        int i2;
        InterfaceC56221RyP interfaceC56221RyP = this.A05;
        if (interfaceC56221RyP.Cr7(1L)) {
            C5MX c5mx = this.A04;
            byte b = c5mx.readByte();
            if (b == 10 || b == 34 || b == 39 || b == 47 || b == 92) {
                return (char) b;
            }
            if (b == 98) {
                return '\b';
            }
            if (b == 102) {
                return '\f';
            }
            if (b == 110) {
                return '\n';
            }
            if (b == 114) {
                return '\r';
            }
            if (b == 116) {
                return '\t';
            }
            if (b == 117) {
                if (!interfaceC56221RyP.Cr7(4L)) {
                    throw new EOFException(AbstractC10760Rg.A0Z("Unterminated escape sequence at path ", A0H()));
                }
                int i3 = 0;
                char c = 0;
                do {
                    byte bA01 = c5mx.A01(i3);
                    char c2 = (char) (c << 4);
                    if (bA01 >= 48) {
                        if (bA01 <= 57) {
                            i2 = bA01 - 48;
                        } else if (bA01 >= 97) {
                            if (bA01 <= 102) {
                                i = bA01 - 97;
                                i2 = i + 10;
                            }
                        } else if (bA01 >= 65 && bA01 <= 70) {
                            i = bA01 - 65;
                            i2 = i + 10;
                        }
                        c = (char) (c2 + i2);
                        i3++;
                    }
                    sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("\\u");
                    sbA0k.append(C5MX.A00(AbstractC111845Mb.A00, c5mx, 4L));
                } while (i3 < 4);
                c5mx.DB2(4L);
                return c;
            }
            sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Invalid escape sequence: \\");
            sbA0k.append((char) b);
            strA00 = sbA0k.toString();
        } else {
            strA00 = AbstractC50862Ofx.A00(177);
        }
        A0P(strA00);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Code restructure failed: missing block: B:302:0x013b, code lost:
    
        if (r18 == false) goto L303;
     */
    /* JADX WARN: Code restructure failed: missing block: B:311:0x0150, code lost:
    
        if (r12 != 7) goto L313;
     */
    /* JADX WARN: Code restructure failed: missing block: B:314:0x015f, code lost:
    
        if (r20.A06(r4.A01(0)) != false) goto L371;
     */
    /* JADX WARN: Code restructure failed: missing block: B:315:0x0161, code lost:
    
        r1 = "Expected value";
     */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x01e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int A01(C111855Mc c111855Mc) throws C155077Mc, EOFException {
        String str;
        int i;
        String str2;
        String str3;
        char cA01;
        int i2;
        char c;
        int[] iArr = ((C7BF) c111855Mc).A02;
        int i3 = ((C7BF) c111855Mc).A00 - 1;
        int i4 = iArr[i3];
        int i5 = 2;
        if (i4 != 1) {
            if (i4 == 2) {
                int iA02 = c111855Mc.A02(true);
                c111855Mc.A04.readByte();
                if (iA02 != 44) {
                    if (iA02 != 59) {
                        if (iA02 != 93) {
                            str = "Unterminated array";
                            c111855Mc.A0P(str);
                        }
                        c111855Mc.A00 = 4;
                        return 4;
                    }
                    c111855Mc.A0P("Use JsonReader.setLenient(true) to accept malformed JSON");
                }
            } else if (i4 == 3 || i4 == 5) {
                iArr[i3] = 4;
                if (i4 == 5) {
                    int iA022 = c111855Mc.A02(true);
                    c111855Mc.A04.readByte();
                    if (iA022 == 44) {
                        int iA023 = c111855Mc.A02(true);
                        if (iA023 != 34) {
                            if (iA023 != 39) {
                                str = "Expected name";
                                if (iA023 == 125) {
                                    if (i4 != 5) {
                                        c111855Mc.A04.readByte();
                                    }
                                    c111855Mc.A0P(str);
                                }
                            } else {
                                c111855Mc.A04.readByte();
                            }
                            c111855Mc.A0P("Use JsonReader.setLenient(true) to accept malformed JSON");
                        } else {
                            c111855Mc.A04.readByte();
                            i5 = 13;
                        }
                        c111855Mc.A00 = i5;
                        return i5;
                    }
                    if (iA022 != 59) {
                        if (iA022 != 125) {
                            str = "Unterminated object";
                            c111855Mc.A0P(str);
                        }
                        c111855Mc.A00 = i5;
                        return i5;
                    }
                    c111855Mc.A0P("Use JsonReader.setLenient(true) to accept malformed JSON");
                }
            } else if (i4 == 4) {
                iArr[i3] = 5;
                int iA024 = c111855Mc.A02(true);
                c111855Mc.A04.readByte();
                if (iA024 != 58) {
                    if (iA024 != 61) {
                        str = "Expected ':'";
                        c111855Mc.A0P(str);
                    }
                    c111855Mc.A0P("Use JsonReader.setLenient(true) to accept malformed JSON");
                }
            } else if (i4 == 6) {
                iArr[i3] = 7;
            } else if (i4 == 7) {
                if (c111855Mc.A02(false) == -1) {
                    i5 = 18;
                    c111855Mc.A00 = i5;
                    return i5;
                }
                c111855Mc.A0P("Use JsonReader.setLenient(true) to accept malformed JSON");
            } else if (i4 == 8) {
                throw AnonymousClass001.A0P(AbstractC50862Ofx.A00(165));
            }
            throw C0RU.createAndThrow();
        }
        iArr[i3] = 2;
        int iA025 = c111855Mc.A02(true);
        if (iA025 == 34) {
            c111855Mc.A04.readByte();
            i5 = 9;
            c111855Mc.A00 = i5;
            return i5;
        }
        if (iA025 != 39) {
            if (iA025 != 44 && iA025 != 59) {
                if (iA025 == 91) {
                    c111855Mc.A04.readByte();
                    c111855Mc.A00 = 3;
                    return 3;
                }
                if (iA025 != 93) {
                    if (iA025 == 123) {
                        c111855Mc.A04.readByte();
                        c111855Mc.A00 = 1;
                        return 1;
                    }
                    C5MX c5mx = c111855Mc.A04;
                    byte bA01 = c5mx.A01(0L);
                    if (bA01 == 116 || bA01 == 84) {
                        i = 5;
                        str3 = "TRUE";
                        str2 = "true";
                    } else {
                        if (bA01 != 102 && bA01 != 70) {
                            if (bA01 == 110 || bA01 == 78) {
                                i = 7;
                                str3 = "NULL";
                                str2 = StrictModeDI.empty;
                            }
                            long j = 0;
                            c = 0;
                            boolean z = true;
                            boolean z2 = false;
                            for (i2 = 0; c111855Mc.A05.Cr7(i2 + 1); i2++) {
                                byte bA012 = c5mx.A01(i2);
                                if (bA012 == 43) {
                                    if (c != 5) {
                                        break;
                                    }
                                    c = 6;
                                } else if (bA012 == 69 || bA012 == 101) {
                                    if (c != 2 && c != 4) {
                                        break;
                                    }
                                    c = 5;
                                } else {
                                    if (bA012 != 45) {
                                        if (bA012 == 46) {
                                            if (c != 2) {
                                                break;
                                            }
                                            c = 3;
                                        } else if (bA012 < 48 || bA012 > 57) {
                                            if (!c111855Mc.A06(bA012)) {
                                                if (c == 2) {
                                                    if (z && (j != Long.MIN_VALUE || z2)) {
                                                        if (j != 0) {
                                                            if (!z2) {
                                                            }
                                                            c111855Mc.A02 = j;
                                                            c5mx.DB2(i2);
                                                            i = 16;
                                                        }
                                                        j = -j;
                                                        c111855Mc.A02 = j;
                                                        c5mx.DB2(i2);
                                                        i = 16;
                                                    }
                                                    c111855Mc.A00 = i;
                                                    return i;
                                                }
                                                if (c != 4) {
                                                }
                                                c111855Mc.A01 = i2;
                                                i = 17;
                                                c111855Mc.A00 = i;
                                                return i;
                                            }
                                        } else if (c == 1 || c == 0) {
                                            j = -(bA012 - 48);
                                            c = 2;
                                        } else if (c == 2) {
                                            if (j == 0) {
                                                break;
                                            }
                                            long j2 = (10 * j) - (bA012 - 48);
                                            z &= j > -922337203685477580L || (j == -922337203685477580L && j2 < j);
                                            j = j2;
                                        } else if (c == 3) {
                                            c = 4;
                                        } else if (c == 5 || c == 6) {
                                            c = 7;
                                        }
                                    } else if (c == 0) {
                                        c = 1;
                                        z2 = true;
                                    }
                                }
                            }
                            if (c == 2) {
                            }
                            c111855Mc.A01 = i2;
                            i = 17;
                            c111855Mc.A00 = i;
                            return i;
                        }
                        i = 6;
                        str3 = "FALSE";
                        str2 = "false";
                    }
                    int length = str2.length();
                    int i6 = 1;
                    while (true) {
                        InterfaceC56221RyP interfaceC56221RyP = c111855Mc.A05;
                        if (i6 < length) {
                            if (!interfaceC56221RyP.Cr7(i6 + 1) || ((cA01 = c5mx.A01(i6)) != str2.charAt(i6) && cA01 != str3.charAt(i6))) {
                                break;
                            }
                            i6++;
                        } else if (!interfaceC56221RyP.Cr7(length + 1) || !c111855Mc.A06(c5mx.A01(length))) {
                            c5mx.DB2(length);
                        }
                    }
                    long j3 = 0;
                    c = 0;
                    boolean z3 = true;
                    boolean z22 = false;
                    while (c111855Mc.A05.Cr7(i2 + 1)) {
                    }
                    if (c == 2) {
                    }
                    c111855Mc.A01 = i2;
                    i = 17;
                    c111855Mc.A00 = i;
                    return i;
                }
                if (i4 == 1) {
                    c111855Mc.A04.readByte();
                    c111855Mc.A00 = 4;
                    return 4;
                }
                if (i4 != 1) {
                    str = "Unexpected value";
                    c111855Mc.A0P(str);
                }
            } else if (i4 != 1 && i4 != 2) {
                str = "Unexpected value";
                c111855Mc.A0P(str);
            }
            throw C0RU.createAndThrow();
        }
        c111855Mc.A0P("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw C0RU.createAndThrow();
    }

    private int A02(boolean z) throws C155077Mc, EOFException {
        int i = 0;
        while (true) {
            InterfaceC56221RyP interfaceC56221RyP = this.A05;
            if (!interfaceC56221RyP.Cr7(i + 1)) {
                if (z) {
                    throw new EOFException(AbstractC50862Ofx.A00(154));
                }
                return -1;
            }
            C5MX c5mx = this.A04;
            int i2 = i + 1;
            byte bA01 = c5mx.A01(i);
            if (bA01 != 10 && bA01 != 32 && bA01 != 13 && bA01 != 9) {
                c5mx.DB2(i2 - 1);
                if (bA01 != 47 ? bA01 != 35 : !interfaceC56221RyP.Cr7(2L)) {
                    return bA01;
                }
                A0P("Use JsonReader.setLenient(true) to accept malformed JSON");
                throw C0RU.createAndThrow();
            }
            i = i2;
        }
    }

    public static String A03(C111855Mc c111855Mc) {
        long jBTA = c111855Mc.A05.BTA(A08);
        if (jBTA == -1) {
            return c111855Mc.A04.A06();
        }
        return C5MX.A00(AbstractC111845Mb.A00, c111855Mc.A04, jBTA);
    }

    public static String A04(C111855Mc c111855Mc, C111865Md c111865Md) {
        StringBuilder sbA0k = null;
        while (true) {
            long jBTA = c111855Mc.A05.BTA(c111865Md);
            if (jBTA == -1) {
                c111855Mc.A0P("Unterminated string");
                throw C0RU.createAndThrow();
            }
            C5MX c5mx = c111855Mc.A04;
            if (c5mx.A01(jBTA) != 92) {
                String strA00 = C5MX.A00(AbstractC111845Mb.A00, c5mx, jBTA);
                if (sbA0k == null) {
                    c5mx.readByte();
                    return strA00;
                }
                sbA0k.append(strA00);
                c5mx.readByte();
                return sbA0k.toString();
            }
            if (sbA0k == null) {
                sbA0k = AnonymousClass001.A0k();
            }
            sbA0k.append(C5MX.A00(AbstractC111845Mb.A00, c5mx, jBTA));
            c5mx.readByte();
            sbA0k.append(c111855Mc.A00());
        }
    }

    public static void A05(C111855Mc c111855Mc, C111865Md c111865Md) {
        while (true) {
            long jBTA = c111855Mc.A05.BTA(c111865Md);
            if (jBTA == -1) {
                c111855Mc.A0P("Unterminated string");
                throw C0RU.createAndThrow();
            }
            C5MX c5mx = c111855Mc.A04;
            byte bA01 = c5mx.A01(jBTA);
            long j = jBTA + 1;
            if (bA01 != 92) {
                c5mx.DB2(j);
                return;
            } else {
                c5mx.DB2(j);
                c111855Mc.A00();
            }
        }
    }

    private boolean A06(int i) throws C155077Mc {
        if (i == 9 || i == 10 || i == 12 || i == 13 || i == 32) {
            return false;
        }
        if (i != 35) {
            if (i == 44) {
                return false;
            }
            if (i != 47 && i != 61) {
                if (i == 123 || i == 125 || i == 58) {
                    return false;
                }
                if (i != 59) {
                    switch (i) {
                        case 91:
                        case 93:
                            return false;
                        case 92:
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        A0P("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw C0RU.createAndThrow();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.A00 = 0;
        super.A02[0] = 8;
        super.A00 = 1;
        this.A04.A0A();
        this.A05.close();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("JsonReader(");
        sbA0k.append(this.A05);
        return AnonymousClass001.A0e(")", sbA0k);
    }
}
