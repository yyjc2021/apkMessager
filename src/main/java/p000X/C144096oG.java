package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.6oG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C144096oG implements InterfaceC90574Ko {
    public final C273418w A00 = C273318u.A00(68577);
    public final FbUserSession A01;

    public C144096oG(FbUserSession fbUserSession) {
        this.A01 = fbUserSession;
    }

    @Override // p000X.InterfaceC90574Ko
    public boolean isEnabled() {
        this.A00.A00.get();
        return !C166507qN.A00() && ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341186433587825L);
    }
}
