package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.8fe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C181118fe implements InterfaceC30531Og {
    public final C273418w A00;
    public final InterfaceC163717ku A01;
    public final Context A02;
    public final FbUserSession A03;

    public C181118fe(Context context, FbUserSession fbUserSession, InterfaceC163717ku interfaceC163717ku) {
        C24750yX.A0G(interfaceC163717ku, 3);
        this.A02 = context;
        this.A03 = fbUserSession;
        this.A01 = interfaceC163717ku;
        this.A00 = AbstractC29061Hl.A02(fbUserSession, 67785);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C141246jD c141246jD;
        C186608qJ c186608qJ;
        C24750yX.A0G(interfaceC872644c, 0);
        C24750yX.A0G(str, 1);
        if (str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadVisible")) {
            c141246jD = (C141246jD) this.A00.A00.get();
            c186608qJ = new C186608qJ(this, 32);
        } else {
            if (!str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadNoLongerVisible")) {
                throw C18P.A0c(str);
            }
            c141246jD = (C141246jD) this.A00.A00.get();
            c186608qJ = null;
        }
        c141246jD.A00 = c186608qJ;
    }
}
