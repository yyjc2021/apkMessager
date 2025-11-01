package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;

/* renamed from: X.3xS */
/* loaded from: classes3.dex */
public abstract class AbstractC85093xS extends AbstractC878046y {
    public static final C85123xV A00() {
        C49082Ek c49082Ek = (C49082Ek) C272118f.A01(65635);
        C85103xT c85103xT = new InterfaceC12750aj() { // from class: X.3xT
            @Override // p000X.InterfaceC12750aj
            public /* bridge */ /* synthetic */ Object get() {
                return AbstractC272018e.A05(65724);
            }
        };
        C32061Xv c32061Xv = (C32061Xv) C272118f.A01(65987);
        C85113xU c85113xU = (C85113xU) AbstractC272018e.A05(32896);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return new C85123xV(c49082Ek, c85113xU, C1CO.A08(), c32061Xv, c85103xT);
    }
}
