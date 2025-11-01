package p000X;

import com.google.protobuf.UnsafeUtil;

/* renamed from: X.QUt */
/* loaded from: classes10.dex */
public abstract class AbstractC53649QUt {
    public static final AbstractC52841PuK A00;

    static {
        A00 = (UnsafeUtil.A03 && UnsafeUtil.A04 && (AbstractC53333QCp.A00 == null || AbstractC53333QCp.A01)) ? new PTK() : new PTJ();
    }

    public static int A00(CharSequence sequence) {
        int length = sequence.length();
        int i = 0;
        while (i < length && sequence.charAt(i) < '\u0080') {
            i++;
        }
        int i2 = length;
        while (true) {
            if (i >= length) {
                break;
            }
            char cCharAt = sequence.charAt(i);
            if (cCharAt < '\u0800') {
                i2 += ('\u007f' - cCharAt) >>> 31;
                i++;
            } else {
                int length2 = sequence.length();
                int i3 = 0;
                while (i < length2) {
                    char cCharAt2 = sequence.charAt(i);
                    if (cCharAt2 < '\u0800') {
                        i3 += ('\u007f' - cCharAt2) >>> 31;
                    } else {
                        i3 += 2;
                        if ('\ud800' <= cCharAt2 && cCharAt2 <= '\udfff') {
                            if (Character.codePointAt(sequence, i) < 65536) {
                                throw new C52320Pkb(i, length2);
                            }
                            i++;
                        }
                    }
                    i++;
                }
                i2 += i3;
            }
        }
        if (i2 >= length) {
            return i2;
        }
        throw AbstractC93754aD.A0k("UTF-8 length does not fit in int: ", i2 + 4294967296L);
    }
}
