package p000X;

import com.facebook.privacy.e2ee.KeyPairVersion;

/* renamed from: X.2H6 */
/* loaded from: classes2.dex */
public final class C2H6 {
    public final long A00;

    public /* synthetic */ C2H6(long j) {
        this.A00 = j;
    }

    public static final int A00(C41731sB c41731sB, long j) {
        C24750yX.A0G(c41731sB, 1);
        if ((j & 9221120237041090560L) != 9221120237041090560L) {
            return c41731sB.A01((float) Double.longBitsToDouble(j));
        }
        if ((j & 9221401712017801216L) == 9221401712017801216L) {
            return (int) (j & KeyPairVersion.UINT32MAX);
        }
        if ((j & 9221683186994511872L) == 9221683186994511872L) {
            return c41731sB.A02(Float.intBitsToFloat((int) (j & KeyPairVersion.UINT32MAX)));
        }
        throw AbstractC10760Rg.A04("Got unexpected NaN: ", Long.toHexString(j));
    }

    public static final long A01(float f, long j) {
        double dLongBitsToDouble;
        int iFloatToRawIntBits;
        if ((j & 9221120237041090560L) == 9221120237041090560L) {
            long j2 = 9221401712017801216L;
            if ((j & 9221401712017801216L) == 9221401712017801216L) {
                iFloatToRawIntBits = (int) (((int) (j & KeyPairVersion.UINT32MAX)) * f);
            } else {
                j2 = 9221683186994511872L;
                if ((j & 9221683186994511872L) == 9221683186994511872L) {
                    iFloatToRawIntBits = Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & KeyPairVersion.UINT32MAX)) * f);
                } else {
                    dLongBitsToDouble = Double.NaN;
                }
            }
            return iFloatToRawIntBits | j2;
        }
        dLongBitsToDouble = Double.longBitsToDouble(j) * f;
        return Double.doubleToRawLongBits(dLongBitsToDouble);
    }

    public static final long A02(long j, int i) {
        double dLongBitsToDouble;
        int iFloatToRawIntBits;
        if ((j & 9221120237041090560L) == 9221120237041090560L) {
            long j2 = 9221401712017801216L;
            if ((j & 9221401712017801216L) == 9221401712017801216L) {
                iFloatToRawIntBits = ((int) (j & KeyPairVersion.UINT32MAX)) / i;
            } else {
                j2 = 9221683186994511872L;
                if ((j & 9221683186994511872L) == 9221683186994511872L) {
                    iFloatToRawIntBits = Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & KeyPairVersion.UINT32MAX)) / i);
                } else {
                    dLongBitsToDouble = Double.NaN;
                }
            }
            return iFloatToRawIntBits | j2;
        }
        dLongBitsToDouble = Double.longBitsToDouble(j) / i;
        return Double.doubleToRawLongBits(dLongBitsToDouble);
    }

    public static final long A03(long j, int i) {
        double dLongBitsToDouble;
        int iFloatToRawIntBits;
        if ((j & 9221120237041090560L) == 9221120237041090560L) {
            long j2 = 9221401712017801216L;
            if ((j & 9221401712017801216L) == 9221401712017801216L) {
                iFloatToRawIntBits = ((int) (j & KeyPairVersion.UINT32MAX)) * i;
            } else {
                j2 = 9221683186994511872L;
                if ((j & 9221683186994511872L) == 9221683186994511872L) {
                    iFloatToRawIntBits = Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & KeyPairVersion.UINT32MAX)) * i);
                } else {
                    dLongBitsToDouble = Double.NaN;
                }
            }
            return iFloatToRawIntBits | j2;
        }
        dLongBitsToDouble = Double.longBitsToDouble(j) * i;
        return Double.doubleToRawLongBits(dLongBitsToDouble);
    }

    public static String A04(long j) {
        StringBuilder sbA0k;
        String str;
        if ((j & 9221120237041090560L) != 9221120237041090560L) {
            sbA0k = AnonymousClass001.A0k();
            sbA0k.append((float) Double.longBitsToDouble(j));
            str = " dp";
        } else if ((j & 9221401712017801216L) == 9221401712017801216L) {
            sbA0k = AnonymousClass001.A0k();
            sbA0k.append((int) (j & KeyPairVersion.UINT32MAX));
            str = " px";
        } else {
            if ((j & 9221683186994511872L) != 9221683186994511872L) {
                return "NaN";
            }
            sbA0k = AnonymousClass001.A0k();
            sbA0k.append(Float.intBitsToFloat((int) (j & KeyPairVersion.UINT32MAX)));
            str = " sp";
        }
        return AnonymousClass001.A0e(str, sbA0k);
    }

    public boolean equals(Object obj) {
        return (obj instanceof C2H6) && this.A00 == ((C2H6) obj).A00;
    }

    public int hashCode() {
        return C18O.A00(this.A00);
    }

    public String toString() {
        return A04(this.A00);
    }
}
