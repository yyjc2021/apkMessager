package p000X;

import java.io.IOException;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public class Pd1 extends IOException {
    public int reason;

    public Pd1(Throwable th, int i) {
        super(th);
        this.reason = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static boolean A01(IOException iOException) {
        for (IOException cause = iOException; cause != null; cause = cause.getCause()) {
            if ((cause instanceof Pd1) && ((Pd1) cause).reason == 2008) {
                return true;
            }
        }
        return false;
    }
}
