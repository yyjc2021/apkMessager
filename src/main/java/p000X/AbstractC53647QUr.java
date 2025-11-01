package p000X;

/* renamed from: X.QUr */
/* loaded from: classes10.dex */
public abstract class AbstractC53647QUr {
    public static final AbstractC52840PuJ A00;

    static {
        A00 = (C54078Qo3.A03 && C54078Qo3.A04 && (AbstractC53329QCl.A00 == null || AbstractC53329QCl.A01)) ? new C51977PQm() : new C51976PQl();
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
                                throw new C52319Pka(i, length2);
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
