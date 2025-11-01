package p000X;

import java.io.IOException;

/* renamed from: X.7Mi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C155127Mi extends IOException {
    public static boolean A00(IOException iOException) {
        boolean zContains;
        if (iOException instanceof C127345zI) {
            String str = ((C127345zI) iOException).responseMessage;
            if (str == null) {
                return false;
            }
            zContains = str.contains("FailoverStreamDryException");
        } else {
            if (iOException.getCause() == null) {
                return false;
            }
            zContains = iOException.getCause() instanceof C155127Mi;
        }
        return zContains;
    }
}
