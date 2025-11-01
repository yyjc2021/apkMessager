package p000X;

/* renamed from: X.Q9u, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53268Q9u {
    public static String A00(RKQ rkq) {
        String str;
        StringBuilder sbA0l = AnonymousClass001.A0l(rkq.A01());
        for (int i = 0; i < rkq.A01(); i++) {
            PMI pmi = (PMI) rkq;
            boolean z = pmi instanceof PML;
            PMI pmi2 = pmi;
            if (z) {
                PML pml = (PML) pmi;
                int i2 = pml.zzc;
                pmi2 = pml;
                if (((i2 - (i + 1)) | i) < 0) {
                    if (i < 0) {
                        throw AbstractC50866Og1.A0e(i);
                    }
                    throw AbstractC50866Og1.A0f(i, i2);
                }
            }
            int i3 = pmi2.zza[i];
            if (i3 == 34) {
                str = "\\\"";
            } else if (i3 == 39) {
                str = "\\'";
            } else if (i3 != 92) {
                switch (i3) {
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
                        if (i3 < 32 || i3 > 126) {
                            AbstractC50867Og2.A13(sbA0l, i3);
                            i3 = (i3 & 7) + 48;
                        }
                        sbA0l.append((char) i3);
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
