package p000X;

import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.CEh */
/* loaded from: classes6.dex */
public final class C25819CEh extends AbstractC201729hk {
    public FbUserSession A00;

    @NeverInline
    public C25819CEh(FbUserSession fbUserSession) {
        this.A00 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.AbstractC201729hk
    public boolean A01() {
        return true;
    }

    @Override // p000X.AbstractC201729hk
    @NeverInline
    public boolean A02() {
        return C18N.A1X(C1CO.A03(), 72341341052541753L);
    }

    @Override // p000X.AbstractC201729hk
    public boolean A04() {
        return true;
    }
}
