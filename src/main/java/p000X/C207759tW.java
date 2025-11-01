package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import redex.C$StoreFenceHelper;

/* renamed from: X.9tW */
/* loaded from: classes5.dex */
public final class C207759tW {
    public C0M4 A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;

    public static final C207759tW A00(Object obj) {
        AnonymousClass473 anonymousClass473 = (AnonymousClass473) obj;
        C207759tW c207759tW = new C207759tW();
        Context contextA00 = FbInjector.A00();
        Integer num = C1C7.A00;
        c207759tW.A01 = new C29931Lm(contextA00, anonymousClass473, 68128);
        c207759tW.A00 = new C29931Lm(contextA00, anonymousClass473, 68166);
        c207759tW.A02 = new C29931Lm(contextA00, anonymousClass473, 68124);
        c207759tW.A03 = new C29931Lm(contextA00, anonymousClass473, 68460);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c207759tW;
    }
}
