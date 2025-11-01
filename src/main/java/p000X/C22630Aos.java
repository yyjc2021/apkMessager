package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.lang.ref.WeakReference;

/* renamed from: X.Aos */
/* loaded from: classes6.dex */
public final class C22630Aos {
    public final FbUserSession A00;
    public final WeakReference A01;

    public C22630Aos(FbUserSession fbUserSession, WeakReference weakReference) {
        this.A00 = fbUserSession;
        this.A01 = weakReference;
    }

    public void A00(Op1 op1, Boolean bool, String str) {
        AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A01.get();
        if (anonymousClass473 == null || C24750yX.areEqual(bool, false) || str == null || op1.A07.isEmpty()) {
            return;
        }
        ((C6XZ) C1C7.A02(null, anonymousClass473, 81974)).CeL(EnumC135576Xf.FB_GENERIC, op1, new C51268Op2(op1, str), null, str, !C24750yX.areEqual(bool, false));
    }
}
