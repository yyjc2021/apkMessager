package p000X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.GBy */
/* loaded from: classes7.dex */
public final class C34195GBy {
    public final Map A00 = C18N.A10();

    public C34029G0w A00(LifecycleOwner lifecycleOwner, Function1 function1) {
        C54192Qy0 c54192Qy0 = new C54192Qy0(function1, this, 3);
        this.A00.put(function1, new BTS(31, 42, lifecycleOwner, c54192Qy0));
        lifecycleOwner.getLifecycle().addObserver(c54192Qy0);
        return new C34029G0w(this, function1);
    }

    public void A01(Function1 function1) {
        LifecycleObserver lifecycleObserver;
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        Map map = this.A00;
        BTS bts = (BTS) map.get(function1);
        if (bts != null && (lifecycleObserver = (LifecycleObserver) bts.A00) != null && (lifecycleOwner = (LifecycleOwner) bts.A01) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(lifecycleObserver);
        }
        map.remove(function1);
    }
}
