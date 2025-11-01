package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.8k9 */
/* loaded from: classes5.dex */
public final class C183408k9 {
    public final C273418w A00;
    public final C273418w A01;
    public final C0K4 A02;

    public C183408k9(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 2);
        this.A01 = C273318u.A00(65674);
        this.A00 = C273518x.A00(131160);
        this.A02 = AnonymousClass016.A00(C0RG.A00, new C186688qS(16, fbUserSession, this));
    }

    public final synchronized EnumC183418kA A00() {
        EnumC183418kA enumC183418kA;
        C0K4 c0k4 = this.A02;
        String string = ((InterfaceC056402f) c0k4.getValue()).getString("active_forward_limits_forward_rate_limit_reason_key", "");
        C24750yX.A0F(string);
        C24750yX.A0G(string, 0);
        EnumC183418kA enumC183418kAValueOf = null;
        try {
            enumC183418kAValueOf = EnumC183418kA.valueOf(string);
        } catch (IllegalArgumentException | NullPointerException unused) {
        }
        enumC183418kA = null;
        if (enumC183418kAValueOf != null) {
            if (((InterfaceC056402f) c0k4.getValue()).getLong("active_forward_limits_forward_rate_limit_reason_expiration_key", 0L) <= C273418w.A00(this.A00)) {
                enumC183418kAValueOf = null;
            }
            enumC183418kA = enumC183418kAValueOf;
        }
        return enumC183418kA;
    }
}
