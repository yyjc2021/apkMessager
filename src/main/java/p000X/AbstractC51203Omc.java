package p000X;

/* renamed from: X.Omc */
/* loaded from: classes10.dex */
public abstract class AbstractC51203Omc {
    public static final QQO A00;

    static {
        A00 = (C51188OmG.A04 && C51188OmG.A05 && (AbstractC53337QCt.A00 == null || AbstractC53337QCt.A01)) ? new PaA() : new Pa9();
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
                                throw new C52321Pkc(i, length2);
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
