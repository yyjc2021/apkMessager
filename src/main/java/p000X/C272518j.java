package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;

/* renamed from: X.18j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C272518j extends AnonymousClass477 {
    public static volatile C272518j A00;

    public static C272518j A01() {
        if (A00 == null) {
            synchronized (C272518j.class) {
                if (A00 == null) {
                    A00 = new C272518j(FbInjector.get(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02));
                }
            }
        }
        return A00;
    }

    @Override // p000X.InterfaceC90134Il
    public C272318h ARv() {
        AtA().A00.add(this);
        return AtA();
    }

    @Override // p000X.InterfaceC90134Il
    public void ASm(Object obj) {
        ((C272318h) obj).A01();
    }

    @Override // p000X.InterfaceC76673fl
    public Context At9() {
        return FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
    }
}
