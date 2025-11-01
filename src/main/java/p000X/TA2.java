package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TA2 {
    public final C57224SjA A00;

    public TA2(Context context, View view, C0X0 c0x0, FbUserSession fbUserSession, InterfaceC875145m interfaceC875145m, C27620Cyl c27620Cyl, String str) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        C57224SjA c57224SjA = new C57224SjA();
        c57224SjA.A04 = C1Y9.A02;
        c57224SjA.A0M = C1YE.A01;
        c57224SjA.A00 = context;
        c57224SjA.A03 = fbUserSession;
        c57224SjA.A05 = interfaceC875145m;
        c57224SjA.A02 = c0x0;
        c57224SjA.A01 = view;
        c57224SjA.A0C = c27620Cyl;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c57224SjA;
    }
}
