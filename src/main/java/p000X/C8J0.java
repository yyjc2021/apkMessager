package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.8J0 */
/* loaded from: classes5.dex */
public final class C8J0 {
    public final FbUserSession A00;
    public final C0K4 A01;

    public C8J0(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A01 = AnonymousClass016.A00(C0RG.A0C, new C186648qN(this, 42));
    }

    @NeverInline
    public static boolean A00(C273418w c273418w) {
        return ((C8J0) c273418w.A00.get()).A06();
    }

    public final float A01() {
        return (float) ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A01.getValue())).AkJ(37170519585915696L);
    }

    public final float A02() {
        return (float) ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A01.getValue())).AkJ(37170519585784623L);
    }

    public final int A03() {
        return C18N.A08((InterfaceC90164Io) this.A01.getValue(), 36607569632567549L);
    }

    public final int A04() {
        return C18N.A08((InterfaceC90164Io) this.A01.getValue(), 36607569632436476L);
    }

    public final boolean A05() {
        return ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A01.getValue())).Ac4(36326094655478703L);
    }

    public final boolean A06() {
        return C18N.A1X((InterfaceC90164Io) this.A01.getValue(), 36326094655282093L);
    }
}
