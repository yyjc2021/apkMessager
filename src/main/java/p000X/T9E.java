package p000X;

import android.os.Build;
import android.util.Property;

/* loaded from: classes11.dex */
public abstract class T9E {
    public static final Property A00;
    public static final Property A01;
    public static final AbstractC57338Slc A02;

    static {
        A02 = Build.VERSION.SDK_INT >= 29 ? new S8y() : new S8z();
        A01 = new C56316S0k(7);
        A00 = new C56316S0k(8);
    }
}
