package p000X;

import java.util.Calendar;

/* renamed from: X.FlI, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33181FlI {
    public static final String A00() {
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(1);
        int i2 = calendar.get(2) + 1;
        int i3 = calendar.get(5);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(i);
        sbA0k.append('/');
        sbA0k.append(i2);
        sbA0k.append('/');
        return AbstractC93734aB.A1A(sbA0k, i3);
    }
}
