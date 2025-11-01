package p000X;

import android.os.PowerManager;
import redex.C$StoreFenceHelper;

/* renamed from: X.9r7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C206679r7 {
    public static C206679r7 A01;
    public PowerManager A00;

    public static synchronized C206679r7 A00(PowerManager powerManager) {
        C206679r7 c206679r7;
        c206679r7 = A01;
        if (c206679r7 == null) {
            c206679r7 = new C206679r7();
            c206679r7.A00 = powerManager;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            A01 = c206679r7;
        }
        return c206679r7;
    }
}
