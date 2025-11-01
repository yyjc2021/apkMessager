package p000X;

import android.content.Context;
import java.util.ArrayDeque;
import java.util.Queue;

/* renamed from: X.40y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C865140y {
    public static C865140y A04;
    public String A01 = null;
    public Boolean A02 = null;
    public Boolean A00 = null;
    public final Queue A03 = new ArrayDeque();

    public static synchronized C865140y A00() {
        C865140y c865140y;
        c865140y = A04;
        if (c865140y == null) {
            c865140y = new C865140y();
            A04 = c865140y;
        }
        return c865140y;
    }

    public final boolean A01(Context context) {
        Boolean boolValueOf = this.A02;
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0);
            this.A02 = boolValueOf;
        }
        return boolValueOf.booleanValue();
    }
}
