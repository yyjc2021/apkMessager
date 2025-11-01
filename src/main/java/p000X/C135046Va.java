package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.6Va, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C135046Va implements InterfaceC90574Ko {
    public final C273418w A00 = C273318u.A00(99692);
    public final FbUserSession A01;

    public C135046Va(FbUserSession fbUserSession) {
        this.A01 = fbUserSession;
    }

    @Override // p000X.InterfaceC90574Ko
    @NeverInline
    public boolean isEnabled() {
        this.A00.A00.get();
        return ((MobileConfigUnsafeContext) C1CO.A03()).AcD(C1DO.A0A, 72340108397449479L);
    }
}
