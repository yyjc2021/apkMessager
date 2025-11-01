package p000X;

import android.content.Context;

/* renamed from: X.1as, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C32851as {
    public static final C32851as A01 = new C32851as();
    public C32861at A00 = null;

    public static C32861at A00(Context context) {
        C32861at c32861at;
        C32851as c32851as = A01;
        synchronized (c32851as) {
            c32861at = c32851as.A00;
            if (c32861at == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                c32861at = new C32861at(context);
                c32851as.A00 = c32861at;
            }
        }
        return c32861at;
    }
}
