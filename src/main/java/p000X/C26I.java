package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.26I */
/* loaded from: classes2.dex */
public final class C26I {
    public final Context A00;
    public final C273418w A01 = C273518x.A00(131160);
    public final Map A02;

    public C26I() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A00 = contextA00;
        this.A02 = new LinkedHashMap();
    }
}
