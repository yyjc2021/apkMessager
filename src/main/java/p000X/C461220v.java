package p000X;

import android.app.Activity;
import java.lang.ref.WeakReference;
import java.util.Comparator;

/* renamed from: X.20v */
/* loaded from: classes2.dex */
public final class C461220v {
    public static final Comparator A02 = new C62702se(1);
    public long A00 = Long.MIN_VALUE;
    public final WeakReference A01;

    public C461220v(Activity activity) {
        this.A01 = new WeakReference(activity);
    }
}
