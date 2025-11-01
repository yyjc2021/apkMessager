package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.2U5 */
/* loaded from: classes2.dex */
public final class C2U5 {
    public final FbUserSession A00;
    public final C2U7 A02;
    public final Set A03;
    public final Object[] A04 = new Object[0];
    public final C0M4 A01 = new C271818c(32873);

    public C2U5(FbUserSession fbUserSession) {
        C271918d c271918d = new C271918d(16931);
        this.A00 = fbUserSession;
        C4MP c4mp = (C4MP) c271918d.get();
        C0Js c0Js = (C0Js) C272118f.A01(65750);
        AbstractC272018e.A0F(c4mp);
        try {
            C2U7 c2u7 = new C2U7(c0Js);
            AbstractC272018e.A0D();
            this.A02 = c2u7;
            this.A03 = new HashSet();
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }
}
