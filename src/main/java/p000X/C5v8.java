package p000X;

import android.app.ActivityManager;
import android.content.Context;
import com.facebook.inject.FbInjector;

/* renamed from: X.5v8 */
/* loaded from: classes4.dex */
public final class C5v8 {
    public final C273418w A00;
    public final Context A01;

    public C5v8() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A01 = contextA00;
        this.A00 = C27791Ba.A00(contextA00, 131196);
    }

    public final int A00(int i, int i2) {
        if (i >= i2) {
            throw C18N.A0k();
        }
        int memoryClass = ((ActivityManager) this.A00.A00.get()).getMemoryClass();
        return memoryClass <= 16 ? i : memoryClass >= 128 ? i2 : ((int) ((memoryClass / 112.0d) * (i2 - i))) + i;
    }
}
