package p000X;

import java.io.Serializable;
import java.util.Arrays;

/* renamed from: X.1lD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C38301lD implements Serializable {
    public static final long serialVersionUID = 1;
    public final transient char[] A00;
    public final transient int[] A01;
    public final transient byte[] A02;
    public final int _maxLineLength;
    public final String _name;
    public final char _paddingChar;
    public final EnumC38311lE _paddingReadBehaviour;
    public final boolean _writePadding;

    public C38301lD(String str, String str2, char c, int i, boolean z) {
        int[] iArr;
        EnumC38311lE enumC38311lE;
        int[] iArr2 = new int[128];
        this.A01 = iArr2;
        char[] cArr = new char[64];
        this.A00 = cArr;
        this.A02 = new byte[64];
        this._name = str;
        this._writePadding = z;
        this._paddingChar = c;
        this._maxLineLength = i;
        int length = str2.length();
        if (length != 64) {
            throw AbstractC10760Rg.A05("Base64Alphabet length must be exactly 64 (was ", ")", length);
        }
        int i2 = 0;
        str2.getChars(0, length, cArr, 0);
        Arrays.fill(iArr2, -1);
        do {
            char c2 = this.A00[i2];
            this.A02[i2] = (byte) c2;
            iArr = this.A01;
            iArr[c2] = i2;
            i2++;
        } while (i2 < length);
        if (z) {
            iArr[c] = -2;
            enumC38311lE = EnumC38311lE.PADDING_REQUIRED;
        } else {
            enumC38311lE = EnumC38311lE.PADDING_FORBIDDEN;
        }
        this._paddingReadBehaviour = enumC38311lE;
    }

    private void A00(String str, char c, int i) {
        String str2;
        StringBuilder sbA0k;
        String str3;
        if (c <= ' ') {
            sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Illegal white space character (code 0x");
            C18N.A1Q(sbA0k, c);
            sbA0k.append(") as character #");
            sbA0k.append(i + 1);
            str2 = " of 4-char base64 unit: can only used between units";
        } else {
            char c2 = this._paddingChar;
            if (c == c2) {
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Unexpected padding character ('");
                sbA0k.append(c2);
                sbA0k.append("') as character #");
                sbA0k.append(i + 1);
                str2 = " of 4-char base64 unit: padding only legal as 3rd or 4th character";
            } else {
                str2 = ") in base64 content";
                if (!Character.isDefined(c) || Character.isISOControl(c)) {
                    sbA0k = AnonymousClass001.A0k();
                    str3 = "Illegal character (code 0x";
                } else {
                    sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("Illegal character '");
                    sbA0k.append(c);
                    str3 = "' (code 0x";
                }
                sbA0k.append(str3);
                C18N.A1Q(sbA0k, c);
            }
        }
        String strA0e = AnonymousClass001.A0e(str2, sbA0k);
        if (str != null) {
            strA0e = AbstractC10760Rg.A0k(strA0e, ": ", str);
        }
        throw AnonymousClass001.A0L(strA0e);
    }

    public int A01(char c) {
        if (c <= '\u007f') {
            return this.A01[c];
        }
        return -1;
    }

    public int A02(int i, byte[] bArr, int i2, int i3) {
        int i4 = i3 + 1;
        byte[] bArr2 = this.A02;
        bArr[i3] = bArr2[(i >> 18) & 63];
        int i5 = i4 + 1;
        bArr[i4] = bArr2[(i >> 12) & 63];
        if (!this._writePadding) {
            if (i2 != 2) {
                return i5;
            }
            int i6 = i5 + 1;
            bArr[i5] = bArr2[(i >> 6) & 63];
            return i6;
        }
        byte b = (byte) this._paddingChar;
        int i7 = i5 + 1;
        bArr[i5] = i2 == 2 ? bArr2[(i >> 6) & 63] : b;
        int i8 = i7 + 1;
        bArr[i7] = b;
        return i8;
    }

    public int A03(int i, char[] cArr, int i2) {
        int i3 = i2 + 1;
        char[] cArr2 = this.A00;
        cArr[i2] = cArr2[(i >> 18) & 63];
        int i4 = i3 + 1;
        cArr[i3] = cArr2[(i >> 12) & 63];
        int i5 = i4 + 1;
        cArr[i4] = cArr2[(i >> 6) & 63];
        int i6 = i5 + 1;
        cArr[i5] = cArr2[i & 63];
        return i6;
    }

    public int A04(byte[] bArr, int i, int i2) {
        int i3 = i2 + 1;
        byte[] bArr2 = this.A02;
        bArr[i2] = bArr2[(i >> 18) & 63];
        int i4 = i3 + 1;
        bArr[i3] = bArr2[(i >> 12) & 63];
        int i5 = i4 + 1;
        bArr[i4] = bArr2[(i >> 6) & 63];
        int i6 = i5 + 1;
        bArr[i5] = bArr2[i & 63];
        return i6;
    }

    public int A05(char[] cArr, int i, int i2, int i3) {
        int i4 = i3 + 1;
        char[] cArr2 = this.A00;
        cArr[i3] = cArr2[(i >> 18) & 63];
        int i5 = i4 + 1;
        cArr[i4] = cArr2[(i >> 12) & 63];
        if (this._writePadding) {
            int i6 = i5 + 1;
            cArr[i5] = i2 == 2 ? cArr2[(i >> 6) & 63] : this._paddingChar;
            int i7 = i6 + 1;
            cArr[i6] = this._paddingChar;
            return i7;
        }
        if (i2 != 2) {
            return i5;
        }
        int i8 = i5 + 1;
        cArr[i5] = cArr2[(i >> 6) & 63];
        return i8;
    }

    public String A06(byte[] bArr) {
        char c;
        int length = bArr.length;
        StringBuilder sbA0l = AnonymousClass001.A0l((length >> 2) + length + (length >> 3));
        int i = this._maxLineLength >> 2;
        int i2 = length - 3;
        int i3 = 0;
        while (i3 <= i2) {
            int i4 = i3 + 1;
            int i5 = i4 + 1;
            int i6 = ((bArr[i3] << 8) | (bArr[i4] & 255)) << 8;
            i3 = i5 + 1;
            int i7 = i6 | (bArr[i5] & 255);
            char[] cArr = this.A00;
            sbA0l.append(cArr[(i7 >> 18) & 63]);
            sbA0l.append(cArr[(i7 >> 12) & 63]);
            sbA0l.append(cArr[(i7 >> 6) & 63]);
            sbA0l.append(cArr[i7 & 63]);
            i--;
            if (i <= 0) {
                sbA0l.append('\\');
                sbA0l.append('n');
                i = i;
            }
        }
        int i8 = length - i3;
        if (i8 > 0) {
            int i9 = i3 + 1;
            int i10 = bArr[i3] << 16;
            if (i8 == 2) {
                i10 |= (bArr[i9] & 255) << 8;
            }
            char[] cArr2 = this.A00;
            sbA0l.append(cArr2[(i10 >> 18) & 63]);
            sbA0l.append(cArr2[(i10 >> 12) & 63]);
            if (this._writePadding) {
                sbA0l.append(i8 == 2 ? cArr2[(i10 >> 6) & 63] : this._paddingChar);
                c = this._paddingChar;
            } else if (i8 == 2) {
                c = cArr2[(i10 >> 6) & 63];
            }
            sbA0l.append(c);
        }
        return sbA0l.toString();
    }

    public void A07(C8R0 c8r0, String str) {
        int length = str.length();
        int i = 0;
        while (i < length) {
            int i2 = i + 1;
            char cCharAt = str.charAt(i);
            if (cCharAt > ' ') {
                int iA01 = A01(cCharAt);
                if (iA01 >= 0) {
                    if (i2 < length) {
                        int i3 = i2 + 1;
                        char cCharAt2 = str.charAt(i2);
                        int iA012 = A01(cCharAt2);
                        if (iA012 < 0) {
                            A00(null, cCharAt2, 1);
                        } else {
                            int i4 = (iA01 << 6) | iA012;
                            if (i3 < length) {
                                int i5 = i3 + 1;
                                char cCharAt3 = str.charAt(i3);
                                int iA013 = A01(cCharAt3);
                                if (iA013 >= 0) {
                                    int i6 = (i4 << 6) | iA013;
                                    if (i5 < length) {
                                        i2 = i5 + 1;
                                        char cCharAt4 = str.charAt(i5);
                                        int iA014 = A01(cCharAt4);
                                        if (iA014 >= 0) {
                                            c8r0.A03((i6 << 6) | iA014);
                                        } else if (iA014 != -2) {
                                            A00(null, cCharAt4, 3);
                                        } else {
                                            if (this._paddingReadBehaviour == EnumC38311lE.PADDING_FORBIDDEN) {
                                                throw C18O.A0T("Unexpected end of base64-encoded String: base64 variant '%s' expects no padding at the end while decoding. This Base64Variant might have been incorrectly configured", new Object[]{this._name});
                                            }
                                            c8r0.A04(i6 >> 2);
                                        }
                                    } else if (this._paddingReadBehaviour != EnumC38311lE.PADDING_REQUIRED) {
                                        c8r0.A04(i6 >> 2);
                                        return;
                                    }
                                } else if (iA013 != -2) {
                                    A00(null, cCharAt3, 2);
                                } else {
                                    if (this._paddingReadBehaviour == EnumC38311lE.PADDING_FORBIDDEN) {
                                        throw C18O.A0T("Unexpected end of base64-encoded String: base64 variant '%s' expects no padding at the end while decoding. This Base64Variant might have been incorrectly configured", new Object[]{this._name});
                                    }
                                    if (i5 < length) {
                                        i = i5 + 1;
                                        char cCharAt5 = str.charAt(i5);
                                        char c = this._paddingChar;
                                        if (cCharAt5 == c) {
                                            c8r0.A02(i4 >> 4);
                                        } else {
                                            A00(AbstractC10760Rg.A0b("expected padding character '", "'", c), cCharAt5, 3);
                                        }
                                    }
                                }
                            } else if (this._paddingReadBehaviour != EnumC38311lE.PADDING_REQUIRED) {
                                c8r0.A02(i4 >> 4);
                                return;
                            }
                        }
                    }
                    throw C18O.A0T("Unexpected end of base64-encoded String: base64 variant '%s' expects padding (one or more '%c' characters) at the end. This Base64Variant might have been incorrectly configured", new Object[]{this._name, Character.valueOf(this._paddingChar)});
                }
                A00(null, cCharAt, 0);
                throw C0RU.createAndThrow();
            }
            i = i2;
        }
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj != null && obj.getClass() == getClass()) {
                C38301lD c38301lD = (C38301lD) obj;
                if (c38301lD._paddingChar != this._paddingChar || c38301lD._maxLineLength != this._maxLineLength || c38301lD._writePadding != this._writePadding || c38301lD._paddingReadBehaviour != this._paddingReadBehaviour || !this._name.equals(c38301lD._name)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return this._name.hashCode();
    }

    public Object readResolve() {
        String str = this._name;
        C38301lD c38301lD = C38291lC.A00;
        if (!c38301lD._name.equals(str)) {
            c38301lD = C38291lC.A01;
            if (!c38301lD._name.equals(str)) {
                c38301lD = C38291lC.A03;
                if (!c38301lD._name.equals(str)) {
                    c38301lD = C38291lC.A02;
                    if (!c38301lD._name.equals(str)) {
                        throw AbstractC10760Rg.A04("No Base64Variant with name ", str == null ? "<null>" : AbstractC10760Rg.A0k("'", str, "'"));
                    }
                }
            }
        }
        boolean z = this._writePadding;
        if (z == c38301lD._writePadding && this._paddingChar == c38301lD._paddingChar && this._paddingReadBehaviour == c38301lD._paddingReadBehaviour && this._maxLineLength == c38301lD._maxLineLength) {
            return c38301lD;
        }
        return new C38301lD(this._paddingReadBehaviour, c38301lD, str, this._paddingChar, this._maxLineLength, z);
    }

    public String toString() {
        return this._name;
    }

    public C38301lD(EnumC38311lE enumC38311lE, C38301lD c38301lD, String str, char c, int i, boolean z) {
        int[] iArr = new int[128];
        this.A01 = iArr;
        char[] cArr = new char[64];
        this.A00 = cArr;
        byte[] bArr = new byte[64];
        this.A02 = bArr;
        this._name = str;
        System.arraycopy(c38301lD.A02, 0, bArr, 0, 64);
        System.arraycopy(c38301lD.A00, 0, cArr, 0, 64);
        System.arraycopy(c38301lD.A01, 0, iArr, 0, 128);
        this._writePadding = z;
        this._paddingChar = c;
        this._maxLineLength = i;
        this._paddingReadBehaviour = enumC38311lE;
    }
}
