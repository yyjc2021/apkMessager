package p000X;

import java.util.Calendar;

/* renamed from: X.7VB, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C7VB {
    public static final int A00(int i, int i2, int i3) {
        boolean zA1U;
        if (-1 <= i && i < 7) {
            synchronized (C105744xz.A02) {
                zA1U = AnonymousClass001.A1U(C105744xz.A01.invoke());
            }
            if (!zA1U) {
                return i;
            }
        }
        int i4 = Calendar.getInstance().get(11);
        return (i4 >= i2 || i4 <= i3) ? 1 : 3;
    }
}
