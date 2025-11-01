package p000X;

import android.net.wifi.ScanResult;
import java.nio.BufferUnderflowException;
import java.util.Base64;

/* renamed from: X.97s, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class C97s {
    public static final String A00(ScanResult.InformationElement informationElement) {
        try {
            byte[] bArr = new byte[informationElement.getBytes().capacity()];
            informationElement.getBytes().get(bArr);
            String strEncodeToString = Base64.getEncoder().encodeToString(bArr);
            if (strEncodeToString != null) {
                return strEncodeToString;
            }
            C24750yX.A0F(strEncodeToString);
            return strEncodeToString;
        } catch (IllegalArgumentException unused) {
            return "Error: Illegal Argument";
        } catch (BufferUnderflowException unused2) {
            return "Error: Buffer Underflow";
        }
    }
}
