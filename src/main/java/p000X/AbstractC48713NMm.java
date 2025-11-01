package p000X;

import com.meta.mfa.credentials.GetCredentialRequest;
import java.util.Set;
import java.util.UUID;

/* renamed from: X.NMm, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC48713NMm {
    public static final AbstractC48713NMm $redex_init_class = null;

    static {
        char[] cArr;
        UUID uuidFromString = UUID.fromString("fdc39538-ce6c-421a-b0be-8d5558467a8f");
        C24750yX.A0C(uuidFromString);
        byte[] bArrA1Y = AbstractC44815L6u.A1Y(uuidFromString);
        C18670md c18670md = C18670md.A03;
        C24750yX.A0G(c18670md, 1);
        int length = bArrA1Y.length;
        AbstractC18550mR.A02(0, length, length);
        if (0 != length) {
            int[] iArr = c18670md.A02 ? AbstractC18850mx.A01 : AbstractC18850mx.A00;
            C18770mn c18770mn = c18670md.A00;
            if (!c18770mn.A07) {
                int i = c18770mn.A01;
                int i2 = c18770mn.A00;
                String str = c18770mn.A02;
                String str2 = c18770mn.A04;
                String str3 = c18770mn.A03;
                String str4 = c18770mn.A05;
                int length2 = str4.length();
                int length3 = str3.length();
                int length4 = str.length();
                int length5 = str2.length();
                int i3 = i;
                int i4 = (length - 1) / i;
                int i5 = (i - 1) / i2;
                int i6 = length % i;
                if (i6 != 0) {
                    i3 = i6;
                }
                int iA01 = AbstractC18850mx.A01(i4 + (((i5 * i4) + ((i3 - 1) / i2)) * length2) + (((r5 - i4) - r2) * length3) + (length * (length4 + 2 + length5)));
                cArr = new char[iA01];
                int i7 = 0;
                int iA02 = 0;
                int i8 = 0;
                int i9 = 0;
                do {
                    if (i8 == i) {
                        cArr[iA02] = '\n';
                        iA02++;
                        i8 = 0;
                    } else if (i9 == i2) {
                        iA02 = AbstractC18850mx.A02(str4, cArr, iA02);
                    } else {
                        if (i9 != 0) {
                            iA02 = AbstractC18850mx.A02(str3, cArr, iA02);
                        }
                        int iA022 = AbstractC18850mx.A02(str, cArr, iA02);
                        A02(bArrA1Y, cArr, iArr, i7, iA022);
                        iA02 = AbstractC18850mx.A02(str2, cArr, iA022 + 2);
                        i9++;
                        i8++;
                        i7++;
                    }
                    i9 = 0;
                    int iA0222 = AbstractC18850mx.A02(str, cArr, iA02);
                    A02(bArrA1Y, cArr, iArr, i7, iA0222);
                    iA02 = AbstractC18850mx.A02(str2, cArr, iA0222 + 2);
                    i9++;
                    i8++;
                    i7++;
                } while (i7 < length);
                if (iA02 != iA01) {
                    throw C18N.A0k();
                }
            } else if (!c18770mn.A08) {
                int i10 = 0;
                String str5 = c18770mn.A02;
                String str6 = c18770mn.A04;
                String str7 = c18770mn.A03;
                long length6 = str7.length();
                cArr = new char[AbstractC18850mx.A01((length * (((str5.length() + 2) + str6.length()) + length6)) - length6)];
                int iA023 = 0;
                while (true) {
                    int iA024 = AbstractC18850mx.A02(str5, cArr, iA023);
                    A02(bArrA1Y, cArr, iArr, i10, iA024);
                    int iA025 = AbstractC18850mx.A02(str6, cArr, iA024 + 2);
                    i10++;
                    if (i10 >= length) {
                        break;
                    } else {
                        iA023 = AbstractC18850mx.A02(str7, cArr, iA025);
                    }
                }
            } else {
                int i11 = 0;
                String str8 = c18770mn.A03;
                int length7 = str8.length();
                if (length7 > 1) {
                    throw AnonymousClass001.A0L("Failed requirement.");
                }
                int i12 = 0;
                if (length7 != 0) {
                    cArr = new char[AbstractC18850mx.A01((length * 3) - 1)];
                    char cCharAt = str8.charAt(0);
                    while (true) {
                        A02(bArrA1Y, cArr, iArr, i11, i12);
                        int i13 = i12 + 2;
                        i11++;
                        if (i11 >= length) {
                            break;
                        }
                        i12 = i13 + 1;
                        cArr[i13] = cCharAt;
                    }
                } else {
                    cArr = new char[AbstractC18850mx.A01(length * 2)];
                    do {
                        A02(bArrA1Y, cArr, iArr, i11, i12);
                        i12 += 2;
                        i11++;
                    } while (i11 < length);
                }
            }
            new String(cArr);
        }
    }

    public static final void A00(GetCredentialRequest getCredentialRequest) {
        C24750yX.A0G(getCredentialRequest, 0);
        String str = getCredentialRequest.publicKey.mediation;
        if (str != null) {
            A01(str, "NotAllowedError", AbstractC10760Rg.A0Z(str, " is not allowed for mediation option for GetPublicKeyCredentialRequest"), C18N.A13("immediate"));
        }
    }

    public static final void A01(Object obj, String str, String str2, Set set) {
        boolean zA0U = C24750yX.A0U(set, obj);
        if (!set.contains(obj)) {
            throw new MMG(str, str2, zA0U);
        }
    }

    public static void A02(byte[] bArr, char[] cArr, int[] iArr, int i, int i2) {
        int i3 = iArr[bArr[i] & 255];
        cArr[i2] = (char) (i3 >> 8);
        cArr[i2 + 1] = (char) (i3 & 255);
    }
}
