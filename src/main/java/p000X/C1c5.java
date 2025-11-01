package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;

/* renamed from: X.1c5 */
/* loaded from: classes2.dex */
public final class C1c5 {
    public boolean A00;

    public void A00() {
        if (this.A00) {
            return;
        }
        C33481c7.A01((C4E0) C272118f.A01(114701));
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        AbstractC33491c8.A04 = new C63492u8(interfaceC90164IoA08, 5);
        AbstractC33491c8.A02 = new C63492u8(interfaceC90164IoA08, 6);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552));
        InterfaceC90164Io interfaceC90164IoA082 = C1CO.A08();
        AbstractC33551cE.A00 = new C63492u8(interfaceC90164IoA082, 2);
        AbstractC33551cE.A02 = new C63492u8(interfaceC90164IoA082, 3);
        AbstractC33551cE.A01 = new C63492u8(interfaceC90164IoA082, 4);
        this.A00 = true;
    }
}
