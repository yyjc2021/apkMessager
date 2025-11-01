package p000X;

import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.6yJ */
/* loaded from: classes4.dex */
public final class C149806yJ {
    public final C0X0 A00;
    public final FbUserSession A01;

    public C149806yJ(FbUserSession fbUserSession, C0X0 c0x0) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(c0x0, 2);
        this.A01 = fbUserSession;
        this.A00 = c0x0;
    }

    @NeverInline
    public final C136426aV A00() {
        C136426aV c136426aV = (C136426aV) this.A00.A0a("extension_container_fragment");
        if (c136426aV == null || !c136426aV.A1V()) {
            return null;
        }
        return c136426aV;
    }

    @NeverInline
    public final void A01(InterfaceC36288HMo interfaceC36288HMo, Integer num) {
        C24750yX.A0G(num, 0);
        C136426aV c136426aVA00 = A00();
        if (c136426aVA00 != null) {
            c136426aVA00.A1Y(new C35109Gkj(interfaceC36288HMo, c136426aVA00, this));
        } else if (interfaceC36288HMo != null) {
            interfaceC36288HMo.onSuccess();
        }
    }
}
