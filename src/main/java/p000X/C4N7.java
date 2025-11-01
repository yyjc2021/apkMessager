package p000X;

import com.facebook.common.dextricks.StringTreeSet;
import java.io.IOException;
import java.io.Writer;
import java.math.BigDecimal;

/* renamed from: X.4N7, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C4N7 extends C4MK {
    public static final int A06 = (EnumC38481lV.WRITE_NUMBERS_AS_STRINGS._mask | EnumC38481lV.ESCAPE_NON_ASCII._mask) | EnumC38481lV.STRICT_DUPLICATE_DETECTION._mask;
    public int A00;
    public AbstractC91914Qt A01;
    public C83073tD A02;
    public boolean A03;
    public boolean A04;
    public final C39321nI A05;

    public C4N7(AbstractC91914Qt abstractC91914Qt, C39321nI c39321nI, int i) {
        this.A00 = i;
        this.A01 = abstractC91914Qt;
        this.A05 = c39321nI;
        this.A02 = new C83073tD(EnumC38481lV.STRICT_DUPLICATE_DETECTION.A00(i) ? new C111185Jg(this) : null, null, 0);
        this.A03 = EnumC38481lV.WRITE_NUMBERS_AS_STRINGS.A00(i);
    }

    @Override // p000X.C4MK
    public void A0T(EnumC38481lV enumC38481lV) {
        this.A00 &= enumC38481lV._mask ^ (-1);
    }

    public String A1K(BigDecimal bigDecimal) throws C91924Qw {
        if (!EnumC38481lV.WRITE_BIGDECIMAL_AS_PLAIN.A00(this.A00)) {
            return bigDecimal.toString();
        }
        int iScale = bigDecimal.scale();
        if (iScale >= -9999 && iScale <= 9999) {
            return bigDecimal.toPlainString();
        }
        A0a(String.format(C18M.A00(677), Integer.valueOf(iScale), 9999, 9999));
        throw C0RU.createAndThrow();
    }

    public void A1L(int i, int i2) {
        C111185Jg c111185Jg;
        if ((A06 & i2) != 0) {
            this.A03 = EnumC38481lV.WRITE_NUMBERS_AS_STRINGS.A00(i);
            EnumC38481lV enumC38481lV = EnumC38481lV.ESCAPE_NON_ASCII;
            if (enumC38481lV.A00(i2)) {
                int i3 = enumC38481lV.A00(i) ? StringTreeSet.OFFSET_BASE_ENCODING : 0;
                if (this instanceof C4N6) {
                    ((C4N6) this).A00 = i3;
                }
            }
            EnumC38481lV enumC38481lV2 = EnumC38481lV.STRICT_DUPLICATE_DETECTION;
            if (enumC38481lV2.A00(i2)) {
                boolean zA00 = enumC38481lV2.A00(i);
                C83073tD c83073tD = this.A02;
                if (!zA00) {
                    c111185Jg = null;
                } else if (c83073tD.A00 != null) {
                    return;
                } else {
                    c111185Jg = new C111185Jg(this);
                }
                c83073tD.A00 = c111185Jg;
                this.A02 = c83073tD;
            }
        }
    }

    public void A1M(String str) {
        char c;
        C83053tB c83053tB = (C83053tB) this;
        int iA06 = ((C4N7) c83053tB).A02.A06();
        if (((C4MK) c83053tB).A00 != null) {
            c83053tB.A1Q(str, iA06);
            return;
        }
        if (iA06 == 1) {
            c = ',';
        } else {
            if (iA06 != 2) {
                if (iA06 != 3) {
                    if (iA06 == 5) {
                        c83053tB.A1P(str);
                        throw C0RU.createAndThrow();
                    }
                    return;
                } else {
                    AnonymousClass447 anonymousClass447 = ((C4N6) c83053tB).A01;
                    if (anonymousClass447 != null) {
                        c83053tB.A18(((C38491lW) anonymousClass447)._value);
                        return;
                    }
                    return;
                }
            }
            c = ':';
        }
        C4MK.A0E(c83053tB, c83053tB.A03);
        C4MK.A0D(c83053tB, c);
    }

    public void A1N(byte[] bArr, int i, int i2) throws C91924Qw {
        String str;
        if (bArr == null) {
            str = "Invalid `byte[]` argument: `null`";
        } else {
            int length = bArr.length;
            int i3 = i + i2;
            if (((length - i3) | i | i2 | i3) >= 0) {
                return;
            } else {
                str = String.format("Invalid 'offset' (%d) and/or 'len' (%d) arguments for `byte[]` of length %d", C18O.A1a(Integer.valueOf(i), Integer.valueOf(i2), length));
            }
        }
        A0a(str);
        throw C0RU.createAndThrow();
    }

    public void A1O(char[] cArr, int i) {
        int length = cArr.length;
        if (((length - i) | i | i) < 0) {
            A0a(String.format("Invalid 'offset' (%d) and/or 'len' (%d) arguments for `char[]` of length %d", C18O.A1a(0, Integer.valueOf(i), length)));
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.C4MK, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.A04) {
            return;
        }
        C39321nI c39321nI = this.A05;
        if (c39321nI != null) {
            c39321nI.close();
        }
        this.A04 = true;
    }

    @Override // p000X.C4MK, java.io.Flushable
    public void flush() throws IOException {
        C83053tB c83053tB = (C83053tB) this;
        C83053tB.A03(c83053tB);
        Writer writer = c83053tB.A06;
        if (writer == null || !c83053tB.A0d(EnumC38481lV.FLUSH_PASSED_TO_STREAM)) {
            return;
        }
        writer.flush();
    }

    public C4N7(AbstractC91914Qt abstractC91914Qt, C39321nI c39321nI, C83073tD c83073tD, int i) {
        this.A00 = i;
        this.A01 = abstractC91914Qt;
        this.A05 = c39321nI;
        this.A02 = null;
        this.A03 = EnumC38481lV.WRITE_NUMBERS_AS_STRINGS.A00(i);
    }
}
