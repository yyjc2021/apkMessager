package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8I1 */
/* loaded from: classes5.dex */
public final class C8I1 extends AbstractC191418ze {
    public final C273418w A00;
    public final C8I3 A01;
    public final Set A02;
    public final Function1 A03;
    public final Function1 A04;

    /* JADX WARN: Illegal instructions before constructor call */
    public C8I1() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        super(contextA00);
        this.A00 = C273318u.A00(67992);
        this.A02 = Collections.newSetFromMap(new ConcurrentHashMap());
        this.A04 = new C186608qJ(this, 0);
        this.A03 = C8I2.A00;
        this.A01 = C8I3.TOUCH_UP;
    }
}
