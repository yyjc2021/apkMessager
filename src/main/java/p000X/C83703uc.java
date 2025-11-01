package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import java.io.Serializable;
import java.nio.charset.StandardCharsets;

/* renamed from: X.3uc */
/* loaded from: classes3.dex */
public final class C83703uc implements Serializable {
    public static final C83703uc A01 = new C83703uc(C39281nE.A02, -1, -1, -1, -1);
    public static final long serialVersionUID = 2;
    public transient String A00;
    public final int _columnNr;
    public final C39281nE _contentReference;
    public final int _lineNr;
    public final long _totalBytes;
    public final long _totalChars;

    public C83703uc(C39281nE c39281nE, int i, int i2, long j, long j2) {
        this._contentReference = c39281nE == null ? C39281nE.A02 : c39281nE;
        this._totalBytes = j;
        this._totalChars = j2;
        this._lineNr = i;
        this._columnNr = i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String A00() {
        String str;
        String str2;
        int length;
        int i;
        int i2;
        String str3 = this.A00;
        if (str3 != null) {
            return str3;
        }
        C39281nE c39281nE = this._contentReference;
        StringBuilder sb = new StringBuilder(200);
        Object obj = c39281nE.A00;
        if (obj != null) {
            Class<?> cls = obj instanceof Class ? (Class) obj : obj.getClass();
            String name = cls.getName();
            if (name.startsWith("java.")) {
                name = cls.getSimpleName();
            } else if (obj instanceof byte[]) {
                name = "byte[]";
            } else if (obj instanceof char[]) {
                name = "char[]";
            }
            sb.append('(');
            sb.append(name);
            sb.append(')');
            if (c39281nE._isContentTextual) {
                int i3 = c39281nE._maxRawContentLength;
                int[] iArr = {c39281nE._offset, c39281nE._length};
                String str4 = " chars";
                if (obj instanceof CharSequence) {
                    CharSequence charSequence = (CharSequence) obj;
                    C39281nE.A00(iArr, charSequence.length());
                    int i4 = iArr[0];
                    str2 = charSequence.subSequence(i4, Math.min(iArr[1], i3) + i4).toString();
                    if (str2 != null) {
                        sb.append('\"');
                        length = str2.length();
                        for (i = 0; i < length; i++) {
                            char cCharAt = str2.charAt(i);
                            if (!Character.isISOControl(cCharAt) || cCharAt == '\r' || cCharAt == '\n') {
                                sb.append(cCharAt);
                            } else {
                                sb.append('\\');
                                sb.append('u');
                                char[] cArr = C38511lY.A00;
                                sb.append(cArr[(cCharAt >> '\f') & 15]);
                                sb.append(cArr[(cCharAt >> '\b') & 15]);
                                sb.append(cArr[(cCharAt >> 4) & 15]);
                                sb.append(cArr[cCharAt & 15]);
                            }
                        }
                        sb.append('\"');
                        i2 = iArr[1];
                        if (i2 > i3) {
                            sb.append("[truncated ");
                            sb.append(i2 - i3);
                            sb.append(str4);
                            sb.append(']');
                        }
                    }
                } else {
                    if (obj instanceof char[]) {
                        char[] cArr2 = (char[]) obj;
                        C39281nE.A00(iArr, cArr2.length);
                        str2 = AbstractC76803hP.A0J(cArr2, iArr[0], Math.min(iArr[1], i3));
                    } else if (obj instanceof byte[]) {
                        byte[] bArr = (byte[]) obj;
                        C39281nE.A00(iArr, bArr.length);
                        str2 = new String(bArr, iArr[0], Math.min(iArr[1], i3), StandardCharsets.UTF_8);
                        str4 = " bytes";
                    }
                    sb.append('\"');
                    length = str2.length();
                    while (i < length) {
                    }
                    sb.append('\"');
                    i2 = iArr[1];
                    if (i2 > i3) {
                    }
                }
            } else if (obj instanceof byte[]) {
                int length2 = c39281nE._length;
                if (length2 < 0) {
                    length2 = ((byte[]) obj).length;
                }
                sb.append('[');
                sb.append(length2);
                str = " bytes]";
            }
            String string = sb.toString();
            this.A00 = string;
            return string;
        }
        str = c39281nE == C39281nE.A01 ? "REDACTED (`StreamReadFeature.INCLUDE_SOURCE_IN_LOCATION` disabled)" : OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
        sb.append(str);
        String string2 = sb.toString();
        this.A00 = string2;
        return string2;
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj != null && (obj instanceof C83703uc)) {
                C83703uc c83703uc = (C83703uc) obj;
                C39281nE c39281nE = this._contentReference;
                C39281nE c39281nE2 = c83703uc._contentReference;
                if (c39281nE == null) {
                    if (c39281nE2 == null) {
                    }
                } else if (!c39281nE.equals(c39281nE2)) {
                    return false;
                }
                if (this._lineNr != c83703uc._lineNr || this._columnNr != c83703uc._columnNr || this._totalChars != c83703uc._totalChars || this._totalBytes != c83703uc._totalBytes) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((this._contentReference == null ? 1 : 2) ^ this._lineNr) + this._columnNr) ^ ((int) this._totalChars)) + ((int) this._totalBytes);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        int i;
        String strA00 = A00();
        StringBuilder sb = new StringBuilder(strA00.length() + 40);
        sb.append("[Source: ");
        sb.append(strA00);
        sb.append("; ");
        if (this._contentReference._isContentTextual) {
            sb.append("line: ");
            int i2 = this._lineNr;
            if (i2 >= 0) {
                sb.append(i2);
            } else {
                sb.append(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID);
            }
            sb.append(", column: ");
            i = this._columnNr;
            if (i >= 0) {
                sb.append(i);
            } else {
                sb.append(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID);
            }
        } else {
            int i3 = this._lineNr;
            if (i3 > 0) {
                sb.append("line: ");
                sb.append(i3);
                i = this._columnNr;
                if (i > 0) {
                    sb.append(", column: ");
                    sb.append(i);
                }
            } else {
                sb.append("byte offset: #");
                long j = this._totalBytes;
                if (j >= 0) {
                    sb.append(j);
                }
            }
        }
        sb.append(']');
        return sb.toString();
    }
}
