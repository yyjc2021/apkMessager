package p000X;

import com.facebook.messaging.database.threads.switchaccountcacher.ThreadsDbCacherDEKConfigureSetter;
import java.util.Arrays;

/* renamed from: X.N5t */
/* loaded from: classes9.dex */
public final class C48453N5t {
    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r3v0 X.N5t) */
    public static final synchronized void A00(C48453N5t c48453N5t) {
        synchronized (c48453N5t) {
            byte[] bArr = ThreadsDbCacherDEKConfigureSetter.A01;
            int length = bArr.length;
            if (length != 0) {
                Arrays.fill(bArr, 0, length, (byte) 0);
            }
            ThreadsDbCacherDEKConfigureSetter.A01 = new byte[0];
        }
    }
}
