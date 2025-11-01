package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.DZl, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28400DZl implements InterfaceC90574Ko {
    public FbUserSession A00;

    @Override // p000X.InterfaceC90574Ko
    public boolean isEnabled() {
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        return mobileConfigUnsafeContext.Ac4(2342164430944618071L) && mobileConfigUnsafeContext.AcD(C1DO.A0A, 36321421731120728L);
    }
}
