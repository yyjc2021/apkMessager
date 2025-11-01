package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;

/* renamed from: X.1BZ */
/* loaded from: classes2.dex */
public final class C1BZ {
    public final C273418w A00;
    public final Context A01;
    public final Context A02;

    public C1BZ() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A01 = contextA00;
        Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA002);
        this.A02 = contextA002;
        this.A00 = C27791Ba.A00(contextA002, 131196);
    }
}
