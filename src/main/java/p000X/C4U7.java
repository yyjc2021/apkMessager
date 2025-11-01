package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import redex.C$StoreFenceHelper;

/* renamed from: X.4U7 */
/* loaded from: classes3.dex */
public final class C4U7 {
    public Context A00;
    public C0M4 A01;
    public InterfaceC76673fl A02;

    public static final C4U7 A00(C45U c45u) {
        C4U7 c4u7 = new C4U7();
        c4u7.A01 = new C271918d((InterfaceC76673fl) null, 67056);
        c4u7.A00 = FbInjector.A00();
        c4u7.A02 = c45u.BBz();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c4u7;
    }
}
