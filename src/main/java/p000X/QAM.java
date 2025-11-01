package p000X;

/* loaded from: classes10.dex */
public abstract class QAM {
    public static String A00(final RKS input) {
        int i;
        String str;
        StringBuilder sbA0l = AnonymousClass001.A0l(input.A02());
        for (int i2 = 0; i2 < input.A02(); i2++) {
            C51997PRm c51997PRm = (C51997PRm) input;
            if (c51997PRm instanceof C51996PRl) {
                C51996PRl c51996PRl = (C51996PRl) c51997PRm;
                int i3 = c51996PRl.bytesLength;
                if (((i3 - (i2 + 1)) | i2) < 0) {
                    if (i2 < 0) {
                        throw AbstractC50866Og1.A0e(i2);
                    }
                    throw AbstractC50866Og1.A0f(i2, i3);
                }
                i = c51996PRl.bytes[c51996PRl.bytesOffset + i2];
            } else {
                i = c51997PRm.bytes[i2];
            }
            if (i == 34) {
                str = "\\\"";
            } else if (i == 39) {
                str = "\\'";
            } else if (i != 92) {
                switch (i) {
                    case 7:
                        str = "\\a";
                        break;
                    case 8:
                        str = "\\b";
                        break;
                    case 9:
                        str = "\\t";
                        break;
                    case 10:
                        str = "\\n";
                        break;
                    case 11:
                        str = "\\v";
                        break;
                    case 12:
                        str = "\\f";
                        break;
                    case 13:
                        str = "\\r";
                        break;
                    default:
                        if (i < 32 || i > 126) {
                            AbstractC50867Og2.A13(sbA0l, i);
                            i = (i & 7) + 48;
                        }
                        sbA0l.append((char) i);
                        continue;
                        break;
                }
            } else {
                str = "\\\\";
            }
            sbA0l.append(str);
        }
        return sbA0l.toString();
    }
}
