package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;

/* renamed from: X.Jk8 */
/* loaded from: classes8.dex */
public final class C41592Jk8 {
    public final float A00;
    public final Context A01;

    public C41592Jk8() {
        Context contextA00 = FbInjector.A00();
        this.A01 = contextA00;
        this.A00 = AbstractC36435HSq.A02(contextA00, 200.0f);
    }

    public static final C41592Jk8 A00() {
        return new C41592Jk8();
    }
}
