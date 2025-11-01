package p000X;

import java.util.UUID;
import redex.C$StoreFenceHelper;

/* renamed from: X.QAn */
/* loaded from: classes10.dex */
public abstract class AbstractC53286QAn {
    public static C52623PqU A00(byte[] bArr) {
        UUID[] uuidArr;
        StringBuilder sbA0k;
        String str;
        C6OJ c6ojA0P = AbstractC50865Og0.A0P(bArr);
        if (c6ojA0P.A00 < 32) {
            return null;
        }
        c6ojA0P.A0X(0);
        int iA05 = c6ojA0P.A05();
        int iA06 = c6ojA0P.A06();
        if (iA06 != iA05) {
            sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Advertised atom size (");
            sbA0k.append(iA06);
            str = ") does not match buffer size: ";
        } else {
            iA05 = c6ojA0P.A06();
            if (iA05 != 1886614376) {
                sbA0k = AnonymousClass001.A0k();
                str = "Atom type is not pssh: ";
            } else {
                int iA062 = c6ojA0P.A06();
                byte[] bArr2 = AbstractC54027QmX.A00;
                iA05 = (iA062 >> 24) & 255;
                if (iA05 <= 1) {
                    UUID uuid = new UUID(c6ojA0P.A0K(), c6ojA0P.A0K());
                    if (iA05 == 1) {
                        int iA0E = c6ojA0P.A0E();
                        uuidArr = new UUID[iA0E];
                        for (int i = 0; i < iA0E; i++) {
                            uuidArr[i] = new UUID(c6ojA0P.A0K(), c6ojA0P.A0K());
                        }
                    } else {
                        uuidArr = null;
                    }
                    int iA0E2 = c6ojA0P.A0E();
                    int iA052 = c6ojA0P.A05();
                    if (iA0E2 != iA052) {
                        AbstractC116545dq.A04("PsshAtomUtil", AbstractC10760Rg.A0C(iA0E2, iA052, "Atom data size (", ") does not match the bytes left: "));
                        return null;
                    }
                    byte[] bArr3 = new byte[iA0E2];
                    c6ojA0P.A0a(bArr3, 0, iA0E2);
                    C52623PqU c52623PqU = new C52623PqU();
                    c52623PqU.A01 = uuid;
                    c52623PqU.A00 = iA05;
                    c52623PqU.A02 = bArr3;
                    c52623PqU.A03 = uuidArr;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c52623PqU;
                }
                sbA0k = AnonymousClass001.A0k();
                str = "Unsupported pssh version: ";
            }
        }
        sbA0k.append(str);
        AbstractC116545dq.A04("PsshAtomUtil", AbstractC93734aB.A1A(sbA0k, iA05));
        return null;
    }
}
