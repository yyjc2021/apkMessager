package p000X;

/* renamed from: X.Q9z */
/* loaded from: classes10.dex */
public abstract class AbstractC53273Q9z {
    public static String A00(RKT rkt) {
        String str;
        StringBuilder sbA0l = AnonymousClass001.A0l(rkt.A05());
        for (int i = 0; i < rkt.A05(); i++) {
            int iA02 = rkt.A02(i);
            if (iA02 == 34) {
                str = "\\\"";
            } else if (iA02 == 39) {
                str = "\\'";
            } else if (iA02 != 92) {
                switch (iA02) {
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
                        if (iA02 < 32 || iA02 > 126) {
                            AbstractC50867Og2.A13(sbA0l, iA02);
                            iA02 = (iA02 & 7) + 48;
                        }
                        sbA0l.append((char) iA02);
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
