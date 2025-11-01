package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import java.math.BigDecimal;
import java.math.BigInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.4HR */
/* loaded from: classes3.dex */
public abstract class C4HR extends AbstractC78133k5 {
    public static final BigDecimal A04;
    public static final BigDecimal A05;
    public static final BigDecimal A06;
    public static final BigDecimal A07;
    public static final BigInteger A08;
    public static final BigInteger A09;
    public static final BigInteger A0A;
    public static final BigInteger A0B;
    public static final byte[] A0C = new byte[0];
    public static final int[] A0D = new int[0];
    public long A00;
    public EnumC39391nP A01;
    public final C38551lc A02;
    public final boolean A03;

    static {
        BigInteger bigIntegerValueOf = BigInteger.valueOf(-2147483648L);
        A0A = bigIntegerValueOf;
        BigInteger bigIntegerValueOf2 = BigInteger.valueOf(2147483647L);
        A08 = bigIntegerValueOf2;
        BigInteger bigIntegerValueOf3 = BigInteger.valueOf(Long.MIN_VALUE);
        A0B = bigIntegerValueOf3;
        BigInteger bigIntegerValueOf4 = BigInteger.valueOf(Long.MAX_VALUE);
        A09 = bigIntegerValueOf4;
        A07 = new BigDecimal(bigIntegerValueOf3);
        A05 = new BigDecimal(bigIntegerValueOf4);
        A06 = new BigDecimal(bigIntegerValueOf);
        A04 = new BigDecimal(bigIntegerValueOf2);
    }

    public C4HR(C38551lc c38551lc) {
        c38551lc = c38551lc == null ? C38551lc.A00 : c38551lc;
        this.A02 = c38551lc;
        this.A03 = c38551lc._maxTokenCount > 0;
    }

    public static final String A0q(int i) {
        StringBuilder sbA0n;
        char c = (char) i;
        if (!Character.isISOControl(c)) {
            sbA0n = AnonymousClass001.A0n("'");
            sbA0n.append(c);
            sbA0n.append("' (code ");
            if (i > 255) {
                sbA0n.append(i);
                sbA0n.append(" / 0x");
                C18N.A1Q(sbA0n, i);
            }
            return AnonymousClass001.A0e(")", sbA0n);
        }
        sbA0n = AnonymousClass001.A0k();
        sbA0n.append("(CTRL-CHAR, code ");
        sbA0n.append(i);
        return AnonymousClass001.A0e(")", sbA0n);
    }

    public static String A0r(String str) {
        int length = str.length();
        if (length < 1000) {
            return str;
        }
        if (str.startsWith("-")) {
            length--;
        }
        return String.format("[number with %d characters]", AnonymousClass001.A1Z(length));
    }

    public static final void A0s() {
        throw AnonymousClass001.A0T("Internal error: this code path should never get executed");
    }

    @Override // p000X.AbstractC78133k5
    public AbstractC78133k5 A2B() throws C79393mV {
        EnumC39391nP enumC39391nP = this.A01;
        if (enumC39391nP != EnumC39391nP.A06 && enumC39391nP != EnumC39391nP.A05) {
            return this;
        }
        int i = 1;
        while (true) {
            EnumC39391nP enumC39391nPA22 = A22();
            if (enumC39391nPA22 == null) {
                A2G();
                return this;
            }
            if (enumC39391nPA22._isStructStart) {
                i++;
            } else if (enumC39391nPA22._isStructEnd) {
                i--;
                if (i == 0) {
                    return this;
                }
            } else if (enumC39391nPA22 == EnumC39391nP.A04) {
                throw A17(AnonymousClass001.A0Y(this), "Not enough content available for `skipChildren()`: non-blocking parser? (%s)");
            }
        }
    }

    @Override // p000X.AbstractC78133k5
    public EnumC39391nP A2C() {
        return this.A01;
    }

    public int A2D() {
        EnumC39391nP enumC39391nP = this.A01;
        if (enumC39391nP == EnumC39391nP.A0B || enumC39391nP == EnumC39391nP.A0A) {
            return A1f();
        }
        if (enumC39391nP != null) {
            int i = enumC39391nP._id;
            if (i != 6) {
                switch (i) {
                    case 9:
                        return 1;
                    case 12:
                        Object objA1o = A1o();
                        if (objA1o instanceof Number) {
                            return AnonymousClass001.A01(objA1o);
                        }
                    case 10:
                    case 11:
                    default:
                        return 0;
                }
            } else {
                String strA24 = A24();
                if (!StrictModeDI.empty.equals(strA24)) {
                    return C83213tU.A04(strA24, 0);
                }
            }
        }
        return 0;
    }

    public C83703uc A2E() {
        return A20();
    }

    public String A2F() {
        EnumC39391nP enumC39391nP = this.A01;
        if (enumC39391nP != EnumC39391nP.A0C) {
            if (enumC39391nP == EnumC39391nP.A03) {
                return A1p();
            }
            if (enumC39391nP == null || enumC39391nP == EnumC39391nP.A09 || !enumC39391nP._isScalar) {
                return null;
            }
        }
        return A24();
    }

    public void A2G() throws C91854Qn {
        if (this instanceof AbstractC90564Kn) {
            AbstractC90564Kn abstractC90564Kn = (AbstractC90564Kn) this;
            C39381nO c39381nO = abstractC90564Kn.A0B;
            int i = ((C47o) c39381nO).A02;
            if (i == 0) {
                return;
            } else {
                abstractC90564Kn.A2M(null, String.format(": expected close marker for %s (start marker at %s)", i == 1 ? "Array" : "Object", new C83703uc(abstractC90564Kn.A2X(), c39381nO.A01, c39381nO.A00, -1L, -1L)));
            }
        } else {
            A0s();
        }
        throw C0RU.createAndThrow();
    }

    public void A2H() throws C91854Qn {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(" in ");
        A2M(this.A01, AnonymousClass001.A0b(this.A01, sbA0k));
        throw C0RU.createAndThrow();
    }

    public void A2I(int i) throws C79393mV {
        throw A18(AbstractC10760Rg.A0k("Illegal character (", A0q((char) i), "): only regular white space (\\r, \\n, \\t) is allowed between tokens"));
    }

    public void A2J(int i, String str) throws C79393mV {
        if (i < 0) {
            A2H();
            throw C0RU.createAndThrow();
        }
        String strA0k = String.format("Unexpected character (%s)", A0q(i));
        if (str != null) {
            strA0k = AbstractC10760Rg.A0k(strA0k, ": ", str);
        }
        throw AbstractC78133k5.A0W(this, strA0k);
    }

    public void A2K(C38301lD c38301lD, C8R0 c8r0, String str) {
        try {
            c38301lD.A07(c8r0, str);
        } catch (IllegalArgumentException e) {
            throw A18(e.getMessage());
        }
    }

    public final void A2L(EnumC39391nP enumC39391nP) {
        this.A01 = enumC39391nP;
        if (this.A03) {
            C38551lc c38551lc = this.A02;
            long j = this.A00 + 1;
            this.A00 = j;
            c38551lc.A07(j);
        }
    }

    public void A2M(EnumC39391nP enumC39391nP, String str) throws C91854Qn {
        C91854Qn c91854Qn = new C91854Qn(this, AbstractC10760Rg.A0Z(C18M.A00(869), str));
        c91854Qn._token = enumC39391nP;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        throw c91854Qn;
    }

    public void A2N(EnumC39391nP enumC39391nP, String str) {
        int length = str.length();
        if (length >= 1000) {
            if (str.startsWith("-")) {
                length--;
            }
            str = String.format("[Integer with %d digits]", AnonymousClass001.A1Z(length));
        }
        throw new C4Qv(this, enumC39391nP, Integer.TYPE, String.format("Numeric value (%s) out of range of int (%d - %s)", C18O.A1a(str, Integer.MIN_VALUE, Integer.MAX_VALUE)));
    }

    public void A2O(String str) {
        EnumC39391nP enumC39391nP = this.A01;
        int length = str.length();
        if (length >= 1000) {
            if (str.startsWith("-")) {
                length--;
            }
            str = String.format("[Integer with %d digits]", AnonymousClass001.A1Z(length));
        }
        throw new C4Qv(this, enumC39391nP, Long.TYPE, String.format("Numeric value (%s) out of range of long (%d - %s)", str, Long.MIN_VALUE, Long.MAX_VALUE));
    }

    public void A2P(String str, int i) throws C79393mV {
        throw AbstractC78133k5.A0W(this, AbstractC10760Rg.A0k(String.format("Unexpected character (%s) in numeric value", A0q(i)), ": ", str));
    }

    @Override // p000X.AbstractC78133k5, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        C4Qu c4Qu = (C4Qu) this;
        if (c4Qu.A02) {
            return;
        }
        c4Qu.A02 = true;
        c4Qu.A01 = null;
        ((C4HR) c4Qu).A01 = null;
    }

    public C4HR(C38551lc c38551lc, int i) {
        super.A00 = i;
        c38551lc = c38551lc == null ? C38551lc.A00 : c38551lc;
        this.A02 = c38551lc;
        this.A03 = c38551lc._maxTokenCount > 0;
    }

    @Deprecated
    public C4HR() {
        C38551lc c38551lc = C38551lc.A00;
        this.A02 = c38551lc;
        this.A03 = C18O.A1T((c38551lc._maxTokenCount > 0L ? 1 : (c38551lc._maxTokenCount == 0L ? 0 : -1)));
    }
}
