package p000X;

import android.app.ActivityManager;
import android.content.Context;
import com.facebook.inject.FbInjector;
import java.lang.reflect.Method;

/* renamed from: X.5c1 */
/* loaded from: classes4.dex */
public final class C115535c1 {
    public Context A00;
    public Method A01;
    public final ActivityManager A02;
    public final C0M4 A03;

    public C115535c1() {
        Context contextA00 = FbInjector.A00();
        this.A00 = contextA00;
        this.A02 = (ActivityManager) C28231Dh.A01(contextA00, 131196);
        this.A03 = AbstractC93744aC.A0G();
        this.A01 = null;
    }
}
