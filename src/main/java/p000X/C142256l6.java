package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.6l6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C142256l6 extends AbstractC57229SjG {
    public final /* synthetic */ Object A00;

    public C142256l6(Object obj) {
        this.A00 = obj;
    }

    @Override // p000X.AbstractC57229SjG
    public boolean A00() {
        Object obj = this.A00;
        if (obj == null) {
            return false;
        }
        if ((obj instanceof FbUserSession) || (obj instanceof AnonymousClass473)) {
            return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322980804382339L);
        }
        return false;
    }
}
