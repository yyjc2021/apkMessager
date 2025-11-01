package p000X;

import android.content.ComponentName;
import android.os.IBinder;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.1sj */
/* loaded from: classes2.dex */
public final class C42021sj {
    public IBinder A00;
    public boolean A01;
    public final ServiceConnectionC42031sm A02;
    public final Set A03 = new HashSet();
    public final ComponentName A04;

    public C42021sj(ComponentName componentName, ServiceConnectionC42031sm serviceConnectionC42031sm) {
        this.A04 = componentName;
        this.A02 = serviceConnectionC42031sm;
    }
}
