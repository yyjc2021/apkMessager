package p000X;

import com.facebook.common.stringformat.StringFormatUtil;

/* renamed from: X.FpB */
/* loaded from: classes7.dex */
public abstract class AbstractC33410FpB {
    public static final String A00(byte[] bArr) {
        StringBuilder sbA13 = ECI.A13(bArr);
        for (byte b : bArr) {
            sbA13.append(StringFormatUtil.formatStrLocaleSafe("%02X ", Byte.valueOf(b)));
        }
        return C24750yX.A03(sbA13);
    }
}
