package p000X;

import com.google.common.base.Ascii;
import com.meta.wearable.warp.core.utils.proto.snappmanager.SnAppManagerProtos;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;

/* loaded from: classes10.dex */
public class OlL extends OlK {
    public final C6OB dataSpec;
    public final int type;

    public OlL(C6OB c6ob) {
        this.dataSpec = c6ob;
        this.type = 1;
    }

    public static OlL A00(C6OB c6ob, IOException iOException, int i) {
        int i2;
        String message = iOException.getMessage();
        if (iOException instanceof SocketTimeoutException) {
            i2 = 2002;
        } else if (iOException instanceof InterruptedIOException) {
            i2 = 1004;
        } else {
            if (message != null && Ascii.toLowerCase(message).matches("cleartext.*not permitted.*")) {
                return new C7C8(c6ob, iOException, "Cleartext HTTP traffic not permitted. See https://developer.android.com/guide/topics/media/issues/cleartext-not-permitted", 2007, 1);
            }
            i2 = SnAppManagerProtos.SNAPP_START_RESPONSE_MSGTYPE;
        }
        return new OlL(c6ob, iOException, i2, i);
    }

    public OlL(C6OB c6ob, String str, int i) {
        super(str, i == 1 ? SnAppManagerProtos.SNAPP_START_RESPONSE_MSGTYPE : 2000);
        this.dataSpec = c6ob;
        this.type = i;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public OlL(C6OB c6ob, IOException iOException, String str, int i, int i2) {
        if (i == 2000 && i2 == 1) {
            i = SnAppManagerProtos.SNAPP_START_RESPONSE_MSGTYPE;
        }
        super(str, iOException, i);
        this.dataSpec = c6ob;
        this.type = i2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public OlL(C6OB c6ob, IOException iOException, int i, int i2) {
        if (i == 2000 && i2 == 1) {
            i = SnAppManagerProtos.SNAPP_START_RESPONSE_MSGTYPE;
        }
        super(iOException, i);
        this.dataSpec = c6ob;
        this.type = i2;
    }
}
