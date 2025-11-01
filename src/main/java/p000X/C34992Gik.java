package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Gik */
/* loaded from: classes7.dex */
public final class C34992Gik implements HMX {
    public final /* synthetic */ EW1 A00;

    public C34992Gik(EW1 ew1) {
        this.A00 = ew1;
    }

    @Override // p000X.HMX
    public void CAN(C31734ErZ c31734ErZ, int i) {
        EW1 ew1 = this.A00;
        FbUserSession fbUserSession = ew1.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        Integer num = C0RG.A0N;
        Context contextRequireContext = ew1.requireContext();
        C0X0 c0x0 = ew1.mFragmentManager;
        C24750yX.A0C(c0x0);
        AbstractC33052Fj9.A00(contextRequireContext, ew1.A01, c0x0, fbUserSession, c31734ErZ, num, i);
    }
}
