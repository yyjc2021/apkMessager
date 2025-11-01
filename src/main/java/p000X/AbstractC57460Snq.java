package p000X;

import android.util.Pair;
import redex.C$StoreFenceHelper;

/* renamed from: X.Snq, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57460Snq {
    /* JADX WARN: Removed duplicated region for block: B:22:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ad A[PHI: r10
      0x00ad: PHI (r10v1 float) = (r10v0 float), (r10v3 float) binds: [B:51:0x00aa, B:46:0x007a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b6 A[PHI: r14
      0x00b6: PHI (r14v1 float) = (r14v0 float), (r14v3 float) binds: [B:56:0x00b2, B:18:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C57219Sj4 A00(Pair pair, Pair pair2, Pair pair3, Pair pair4, Pair pair5, Pair pair6, String str, boolean z) {
        float fFloatValue;
        float fFloatValue2;
        String str2;
        String str3;
        float fFloatValue3;
        float fFloatValue4;
        Number number;
        Number number2;
        Number number3;
        Number number4;
        String str4;
        Number number5;
        Number number6;
        Number number7;
        int iIntValue = -1;
        long jIntValue = (pair2 == null || (number7 = (Number) pair2.first) == null) ? -1 : number7.intValue();
        long jIntValue2 = (pair2 == null || (number6 = (Number) pair2.second) == null) ? -1 : number6.intValue();
        if (pair3 == null || (number5 = (Number) pair3.first) == null) {
            fFloatValue = 0.0f;
            if (pair3 == null) {
                fFloatValue2 = 0.0f;
            }
            str2 = pair4 != null ? (String) pair4.first : null;
            str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            if (pair4 != null && (str4 = (String) pair4.second) != null) {
                str3 = str4;
            }
            long jIntValue3 = (pair5 != null || (number4 = (Number) pair5.first) == null) ? -1 : number4.intValue();
            if (pair5 != null && (number3 = (Number) pair5.second) != null) {
                iIntValue = number3.intValue();
            }
            long j = iIntValue;
            if (pair6 != null || (number2 = (Number) pair6.first) == null) {
                fFloatValue3 = 0.0f;
                if (pair6 == null) {
                    fFloatValue4 = 0.0f;
                }
                C57219Sj4 c57219Sj4 = new C57219Sj4();
                c57219Sj4.A0C = z;
                c57219Sj4.A08 = pair;
                c57219Sj4.A0B = str;
                c57219Sj4.A07 = jIntValue;
                c57219Sj4.A06 = jIntValue2;
                c57219Sj4.A03 = fFloatValue;
                c57219Sj4.A02 = fFloatValue2;
                c57219Sj4.A0A = str2;
                c57219Sj4.A09 = str3;
                c57219Sj4.A05 = jIntValue3;
                c57219Sj4.A04 = j;
                c57219Sj4.A01 = fFloatValue3;
                c57219Sj4.A00 = fFloatValue4;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c57219Sj4;
            }
            fFloatValue3 = number2.floatValue();
            number = (Number) pair6.second;
            if (number == null) {
                fFloatValue4 = number.floatValue();
            }
            C57219Sj4 c57219Sj42 = new C57219Sj4();
            c57219Sj42.A0C = z;
            c57219Sj42.A08 = pair;
            c57219Sj42.A0B = str;
            c57219Sj42.A07 = jIntValue;
            c57219Sj42.A06 = jIntValue2;
            c57219Sj42.A03 = fFloatValue;
            c57219Sj42.A02 = fFloatValue2;
            c57219Sj42.A0A = str2;
            c57219Sj42.A09 = str3;
            c57219Sj42.A05 = jIntValue3;
            c57219Sj42.A04 = j;
            c57219Sj42.A01 = fFloatValue3;
            c57219Sj42.A00 = fFloatValue4;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c57219Sj42;
        }
        fFloatValue = number5.floatValue();
        Number number8 = (Number) pair3.second;
        if (number8 != null) {
            fFloatValue2 = number8.floatValue();
        }
        if (pair4 != null) {
        }
        str3 = "";
        if (str2 == null) {
        }
        if (pair4 != null) {
            str3 = str4;
        }
        long jIntValue32 = (pair5 != null || (number4 = (Number) pair5.first) == null) ? -1 : number4.intValue();
        if (pair5 != null) {
            iIntValue = number3.intValue();
        }
        long j2 = iIntValue;
        if (pair6 != null) {
            fFloatValue3 = 0.0f;
            if (pair6 == null) {
                number = (Number) pair6.second;
                if (number == null) {
                }
            }
        }
        C57219Sj4 c57219Sj422 = new C57219Sj4();
        c57219Sj422.A0C = z;
        c57219Sj422.A08 = pair;
        c57219Sj422.A0B = str;
        c57219Sj422.A07 = jIntValue;
        c57219Sj422.A06 = jIntValue2;
        c57219Sj422.A03 = fFloatValue;
        c57219Sj422.A02 = fFloatValue2;
        c57219Sj422.A0A = str2;
        c57219Sj422.A09 = str3;
        c57219Sj422.A05 = jIntValue32;
        c57219Sj422.A04 = j2;
        c57219Sj422.A01 = fFloatValue3;
        c57219Sj422.A00 = fFloatValue4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c57219Sj422;
    }
}
