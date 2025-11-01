package p000X;

import com.google.common.base.Ascii;
import com.meta.wearable.warp.core.utils.proto.snappmanager.SnAppManagerProtos;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public class Pbu extends Pd1 {
    public C53717QYy dataSpec;
    public int type;

    public static Pbu A00(C53717QYy c53717QYy, IOException iOException, int i) {
        int i2;
        Pbu pbs;
        String message = iOException.getMessage();
        if (iOException instanceof SocketTimeoutException) {
            i2 = 2002;
        } else if (iOException instanceof InterruptedIOException) {
            i2 = 1004;
        } else {
            if (message != null && Ascii.toLowerCase(message).matches("cleartext.*not permitted.*")) {
                i = 1;
                pbs = new Pbs("Cleartext HTTP traffic not permitted. See https://developer.android.com/guide/topics/media/issues/cleartext-not-permitted", iOException);
                pbs.reason = 2007;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                pbs.dataSpec = c53717QYy;
                pbs.type = i;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return pbs;
            }
            i2 = SnAppManagerProtos.SNAPP_START_RESPONSE_MSGTYPE;
        }
        if (i2 == 2000 && i == 1) {
            i2 = SnAppManagerProtos.SNAPP_START_RESPONSE_MSGTYPE;
        }
        pbs = new Pbu(iOException, i2);
        pbs.dataSpec = c53717QYy;
        pbs.type = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return pbs;
    }
}
