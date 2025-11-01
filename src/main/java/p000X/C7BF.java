package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import java.io.Closeable;
import java.io.EOFException;
import java.util.Arrays;

/* renamed from: X.7BF */
/* loaded from: classes4.dex */
public abstract class C7BF implements Closeable {
    public static final String[] A04;
    public int A00;
    public int[] A02 = new int[32];
    public String[] A03 = new String[32];
    public int[] A01 = new int[32];

    static {
        String[] strArr = new String[128];
        A04 = strArr;
        int i = 0;
        do {
            strArr[i] = String.format("\\u%04x", AnonymousClass001.A1Z(i));
            i++;
        } while (i <= 31);
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
    }

    public static int A07(C111855Mc c111855Mc) {
        int i = c111855Mc.A00;
        return i == 0 ? C111855Mc.A01(c111855Mc) : i;
    }

    public static C160117ex A08(C7BF c7bf, String str) {
        return new C160117ex(AbstractC10760Rg.A0x(str, AbstractC52911PvZ.A00(c7bf.A0E()), " at path ", c7bf.A0H()));
    }

    public static C160117ex A09(C7BF c7bf, String str) {
        return new C160117ex(AbstractC10760Rg.A0x(str, AbstractC52911PvZ.A00(c7bf.A0E()), " at path ", c7bf.A0H()));
    }

    public static void A0A(C111855Mc c111855Mc) {
        c111855Mc.A00 = 0;
        int[] iArr = ((C7BF) c111855Mc).A01;
        int i = ((C7BF) c111855Mc).A00 - 1;
        iArr[i] = iArr[i] + 1;
    }

    public double A0B() throws NumberFormatException, C155077Mc {
        String strA03;
        C111865Md c111865Md;
        double d;
        C111855Mc c111855Mc = (C111855Mc) this;
        int iA07 = A07(c111855Mc);
        if (iA07 == 16) {
            A0A(c111855Mc);
            return c111855Mc.A02;
        }
        String strA00 = AbstractC50862Ofx.A00(157);
        try {
            if (iA07 == 17) {
                strA03 = C5MX.A00(AbstractC111845Mb.A00, c111855Mc.A04, c111855Mc.A01);
            } else {
                if (iA07 == 9) {
                    c111865Md = C111855Mc.A06;
                } else if (iA07 == 8) {
                    c111865Md = C111855Mc.A07;
                } else {
                    if (iA07 != 10) {
                        if (iA07 != 11) {
                            throw A08(c111855Mc, strA00);
                        }
                        c111855Mc.A00 = 11;
                        d = Double.parseDouble(c111855Mc.A03);
                        if (Double.isNaN(d) && !Double.isInfinite(d)) {
                            c111855Mc.A03 = null;
                            A0A(c111855Mc);
                            return d;
                        }
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append(AbstractC165597oP.A00(64));
                        sbA0k.append(d);
                        sbA0k.append(" at path ");
                        throw new C155077Mc(AnonymousClass001.A0e(c111855Mc.A0H(), sbA0k));
                    }
                    strA03 = C111855Mc.A03(c111855Mc);
                }
                strA03 = C111855Mc.A04(c111855Mc, c111865Md);
            }
            d = Double.parseDouble(c111855Mc.A03);
            if (Double.isNaN(d)) {
            }
            StringBuilder sbA0k2 = AnonymousClass001.A0k();
            sbA0k2.append(AbstractC165597oP.A00(64));
            sbA0k2.append(d);
            sbA0k2.append(" at path ");
            throw new C155077Mc(AnonymousClass001.A0e(c111855Mc.A0H(), sbA0k2));
        } catch (NumberFormatException unused) {
            throw new C160117ex(AbstractC10760Rg.A0x(strA00, c111855Mc.A03, " at path ", c111855Mc.A0H()));
        }
        c111855Mc.A03 = strA03;
        c111855Mc.A00 = 11;
    }

    public int A0C() throws NumberFormatException {
        C111865Md c111865Md;
        C111855Mc c111855Mc = (C111855Mc) this;
        int iA07 = A07(c111855Mc);
        String strA00 = AbstractC50862Ofx.A00(159);
        if (iA07 == 16) {
            long j = c111855Mc.A02;
            int i = (int) j;
            if (j != i) {
                throw new C160117ex(AbstractC10760Rg.A0u(strA00, " at path ", c111855Mc.A0H(), j));
            }
            A0A(c111855Mc);
            return i;
        }
        if (iA07 == 17) {
            c111855Mc.A03 = C5MX.A00(AbstractC111845Mb.A00, c111855Mc.A04, c111855Mc.A01);
        } else {
            if (iA07 == 9) {
                c111865Md = C111855Mc.A06;
            } else if (iA07 == 8) {
                c111865Md = C111855Mc.A07;
            } else if (iA07 != 11) {
                throw A08(c111855Mc, strA00);
            }
            String strA04 = C111855Mc.A04(c111855Mc, c111865Md);
            c111855Mc.A03 = strA04;
            try {
                int i2 = Integer.parseInt(strA04);
                A0A(c111855Mc);
                return i2;
            } catch (NumberFormatException unused) {
            }
        }
        c111855Mc.A00 = 11;
        try {
            String str = c111855Mc.A03;
            double d = Double.parseDouble(str);
            int i3 = (int) d;
            if (i3 != d) {
                throw new C160117ex(AbstractC10760Rg.A0x(strA00, str, " at path ", c111855Mc.A0H()));
            }
            c111855Mc.A03 = null;
            A0A(c111855Mc);
            return i3;
        } catch (NumberFormatException unused2) {
            throw new C160117ex(AbstractC10760Rg.A0x(strA00, c111855Mc.A03, " at path ", c111855Mc.A0H()));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x0070, code lost:
    
        if (r9 == (-1)) goto L58;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int A0D(C111905Mh c111905Mh) {
        String str;
        int i;
        C111855Mc c111855Mc = (C111855Mc) this;
        int iA07 = A07(c111855Mc);
        if (iA07 >= 12 && iA07 <= 15) {
            if (iA07 == 15) {
                str = c111855Mc.A03;
                String[] strArr = c111905Mh.A01;
                int length = strArr.length;
                i = 0;
                while (i < length) {
                    if (str.equals(strArr[i])) {
                        c111855Mc.A00 = 0;
                    } else {
                        i++;
                    }
                }
            } else {
                int iCuh = c111855Mc.A05.Cuh(c111905Mh.A00);
                if (iCuh != -1) {
                    c111855Mc.A00 = 0;
                    ((C7BF) c111855Mc).A03[((C7BF) c111855Mc).A00 - 1] = c111905Mh.A01[iCuh];
                    return iCuh;
                }
                str = ((C7BF) c111855Mc).A03[((C7BF) c111855Mc).A00 - 1];
                String strA0F = c111855Mc.A0F();
                String[] strArr2 = c111905Mh.A01;
                int length2 = strArr2.length;
                i = 0;
                while (true) {
                    if (i >= length2) {
                        i = -1;
                        break;
                    }
                    if (strA0F.equals(strArr2[i])) {
                        c111855Mc.A00 = 0;
                        ((C7BF) c111855Mc).A03[((C7BF) c111855Mc).A00 - 1] = strA0F;
                    } else {
                        i++;
                    }
                }
                c111855Mc.A00 = 15;
                c111855Mc.A03 = strA0F;
            }
            ((C7BF) c111855Mc).A03[((C7BF) c111855Mc).A00 - 1] = str;
            return i;
        }
        return -1;
    }

    public Integer A0E() {
        switch (A07((C111855Mc) this)) {
            case 1:
                return C0RG.A0C;
            case 2:
                return C0RG.A0N;
            case 3:
                return C0RG.A00;
            case 4:
                return C0RG.A01;
            case 5:
            case 6:
                return C0RG.A15;
            case 7:
                return C0RG.A1G;
            case 8:
            case 9:
            case 10:
            case 11:
                return C0RG.A0j;
            case 12:
            case 13:
            case 14:
            case 15:
            default:
                return C0RG.A0Y;
            case 16:
            case 17:
                return C0RG.A0u;
            case 18:
                return C0RG.A1O;
        }
    }

    public String A0F() {
        String strA04;
        C111865Md c111865Md;
        C111855Mc c111855Mc = (C111855Mc) this;
        int iA07 = A07(c111855Mc);
        if (iA07 == 14) {
            strA04 = C111855Mc.A03(c111855Mc);
        } else {
            if (iA07 == 13) {
                c111865Md = C111855Mc.A06;
            } else if (iA07 == 12) {
                c111865Md = C111855Mc.A07;
            } else {
                if (iA07 != 15) {
                    throw A09(c111855Mc, "Expected a name but was ");
                }
                strA04 = c111855Mc.A03;
            }
            strA04 = C111855Mc.A04(c111855Mc, c111865Md);
        }
        c111855Mc.A00 = 0;
        ((C7BF) c111855Mc).A03[((C7BF) c111855Mc).A00 - 1] = strA04;
        return strA04;
    }

    public String A0G() {
        String strA00;
        C111865Md c111865Md;
        C111855Mc c111855Mc = (C111855Mc) this;
        int iA07 = A07(c111855Mc);
        if (iA07 == 10) {
            strA00 = C111855Mc.A03(c111855Mc);
        } else {
            if (iA07 == 9) {
                c111865Md = C111855Mc.A06;
            } else if (iA07 == 8) {
                c111865Md = C111855Mc.A07;
            } else if (iA07 == 11) {
                strA00 = c111855Mc.A03;
                c111855Mc.A03 = null;
            } else if (iA07 == 16) {
                strA00 = Long.toString(c111855Mc.A02);
            } else {
                if (iA07 != 17) {
                    throw A09(c111855Mc, AbstractC50862Ofx.A00(158));
                }
                strA00 = C5MX.A00(AbstractC111845Mb.A00, c111855Mc.A04, c111855Mc.A01);
            }
            strA00 = C111855Mc.A04(c111855Mc, c111865Md);
        }
        A0A(c111855Mc);
        return strA00;
    }

    public final String A0H() {
        int i = this.A00;
        int[] iArr = this.A02;
        String[] strArr = this.A03;
        int[] iArr2 = this.A01;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append('$');
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = iArr[i2];
            if (i3 == 1 || i3 == 2) {
                sbA0k.append('[');
                sbA0k.append(iArr2[i2]);
                sbA0k.append(']');
            } else if (i3 == 3 || i3 == 4 || i3 == 5) {
                sbA0k.append('.');
                String str = strArr[i2];
                if (str != null) {
                    sbA0k.append(str);
                }
            }
        }
        return sbA0k.toString();
    }

    public void A0I() {
        C111855Mc c111855Mc = (C111855Mc) this;
        if (A07(c111855Mc) != 3) {
            throw A09(c111855Mc, "Expected BEGIN_ARRAY but was ");
        }
        c111855Mc.A0O(1);
        ((C7BF) c111855Mc).A01[((C7BF) c111855Mc).A00 - 1] = 0;
        c111855Mc.A00 = 0;
    }

    public void A0J() {
        C111855Mc c111855Mc = (C111855Mc) this;
        if (A07(c111855Mc) != 1) {
            throw A09(c111855Mc, "Expected BEGIN_OBJECT but was ");
        }
        c111855Mc.A0O(3);
        c111855Mc.A00 = 0;
    }

    public void A0K() {
        C111855Mc c111855Mc = (C111855Mc) this;
        if (A07(c111855Mc) != 4) {
            throw A09(c111855Mc, "Expected END_ARRAY but was ");
        }
        int i = ((C7BF) c111855Mc).A00 - 1;
        ((C7BF) c111855Mc).A00 = i;
        int[] iArr = ((C7BF) c111855Mc).A01;
        int i2 = i - 1;
        iArr[i2] = iArr[i2] + 1;
        c111855Mc.A00 = 0;
    }

    public void A0L() {
        C111855Mc c111855Mc = (C111855Mc) this;
        if (A07(c111855Mc) != 2) {
            throw A09(c111855Mc, "Expected END_OBJECT but was ");
        }
        int i = ((C7BF) c111855Mc).A00 - 1;
        ((C7BF) c111855Mc).A00 = i;
        ((C7BF) c111855Mc).A03[i] = null;
        int[] iArr = ((C7BF) c111855Mc).A01;
        int i2 = i - 1;
        iArr[i2] = iArr[i2] + 1;
        c111855Mc.A00 = 0;
    }

    public void A0M() throws EOFException {
        C111865Md c111865Md;
        C111855Mc c111855Mc = (C111855Mc) this;
        int iA07 = A07(c111855Mc);
        if (iA07 == 14) {
            long jBTA = c111855Mc.A05.BTA(C111855Mc.A08);
            C5MX c5mx = c111855Mc.A04;
            if (jBTA == -1) {
                jBTA = c5mx.A00;
            }
            c5mx.DB2(jBTA);
        } else {
            if (iA07 == 13) {
                c111865Md = C111855Mc.A06;
            } else if (iA07 == 12) {
                c111865Md = C111855Mc.A07;
            } else if (iA07 != 15) {
                throw A09(c111855Mc, "Expected a name but was ");
            }
            C111855Mc.A05(c111855Mc, c111865Md);
        }
        c111855Mc.A00 = 0;
        ((C7BF) c111855Mc).A03[((C7BF) c111855Mc).A00 - 1] = StrictModeDI.empty;
    }

    public void A0N() throws EOFException {
        C111865Md c111865Md;
        C111855Mc c111855Mc = (C111855Mc) this;
        int i = 0;
        do {
            int iA07 = A07(c111855Mc);
            if (iA07 == 3) {
                c111855Mc.A0O(1);
            } else if (iA07 == 1) {
                c111855Mc.A0O(3);
            } else {
                if (iA07 == 4) {
                    i--;
                    if (i < 0) {
                        throw A08(c111855Mc, "Expected a value but was ");
                    }
                } else if (iA07 == 2) {
                    i--;
                    if (i < 0) {
                        throw A08(c111855Mc, "Expected a value but was ");
                    }
                } else {
                    if (iA07 == 14 || iA07 == 10) {
                        long jBTA = c111855Mc.A05.BTA(C111855Mc.A08);
                        C5MX c5mx = c111855Mc.A04;
                        if (jBTA == -1) {
                            jBTA = c5mx.A00;
                        }
                        c5mx.DB2(jBTA);
                    } else {
                        if (iA07 == 9 || iA07 == 13) {
                            c111865Md = C111855Mc.A06;
                        } else if (iA07 == 8 || iA07 == 12) {
                            c111865Md = C111855Mc.A07;
                        } else if (iA07 == 17) {
                            c111855Mc.A04.DB2(c111855Mc.A01);
                        } else if (iA07 == 18) {
                            throw A08(c111855Mc, "Expected a value but was ");
                        }
                        C111855Mc.A05(c111855Mc, c111865Md);
                    }
                    c111855Mc.A00 = 0;
                }
                ((C7BF) c111855Mc).A00--;
                c111855Mc.A00 = 0;
            }
            i++;
            c111855Mc.A00 = 0;
        } while (i != 0);
        int[] iArr = ((C7BF) c111855Mc).A01;
        int i2 = ((C7BF) c111855Mc).A00 - 1;
        iArr[i2] = iArr[i2] + 1;
        ((C7BF) c111855Mc).A03[i2] = StrictModeDI.empty;
    }

    public final void A0O(int i) {
        int i2 = this.A00;
        int[] iArr = this.A02;
        int length = iArr.length;
        if (i2 == length) {
            if (i2 == 256) {
                throw new C160117ex(AbstractC10760Rg.A0Z("Nesting too deep at ", A0H()));
            }
            this.A02 = Arrays.copyOf(iArr, length * 2);
            String[] strArr = this.A03;
            this.A03 = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
            int[] iArr2 = this.A01;
            this.A01 = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.A02;
        int i3 = this.A00;
        this.A00 = i3 + 1;
        iArr3[i3] = i;
    }

    public final void A0P(String str) throws C155077Mc {
        throw new C155077Mc(AbstractC10760Rg.A0k(str, " at path ", A0H()));
    }

    public boolean A0Q() {
        int iA07 = A07((C111855Mc) this);
        return (iA07 == 2 || iA07 == 4 || iA07 == 18) ? false : true;
    }

    public boolean A0R() {
        C111855Mc c111855Mc = (C111855Mc) this;
        int iA07 = A07(c111855Mc);
        if (iA07 == 5) {
            c111855Mc.A00 = 0;
            int[] iArr = ((C7BF) c111855Mc).A01;
            int i = ((C7BF) c111855Mc).A00 - 1;
            iArr[i] = iArr[i] + 1;
            return true;
        }
        if (iA07 != 6) {
            throw A09(c111855Mc, AbstractC50862Ofx.A00(156));
        }
        c111855Mc.A00 = 0;
        int[] iArr2 = ((C7BF) c111855Mc).A01;
        int i2 = ((C7BF) c111855Mc).A00 - 1;
        iArr2[i2] = iArr2[i2] + 1;
        return false;
    }
}
