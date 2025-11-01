package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;

/* renamed from: X.6UI, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6UI extends C79Z implements InterfaceC162567iw {
    public final InterfaceC163717ku A00;
    public final InterfaceC1519378y A01;

    public C6UI(InterfaceC163717ku interfaceC163717ku, InterfaceC1519378y interfaceC1519378y) {
        this.A00 = interfaceC163717ku;
        this.A01 = interfaceC1519378y;
    }

    @Override // p000X.InterfaceC162567iw
    public void DAk(Context context, FbUserSession fbUserSession, User user) {
        ((C34424GQq) AbstractC272018e.A07(context, 99573)).A06(this.A00.getChildFragmentManager(), fbUserSession, InterfaceC1519378y.A00(this.A01), FNA.A0G, null, user, false);
    }
}
