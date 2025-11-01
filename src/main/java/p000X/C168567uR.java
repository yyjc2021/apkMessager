package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.7uR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C168567uR implements InterfaceC30531Og {
    public final FbUserSession A00;
    public final C273418w A01;
    public final ThreadKey A02;
    public final Context A03;

    public C168567uR(Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        C24750yX.A0G(threadKey, 3);
        this.A03 = context;
        this.A00 = fbUserSession;
        this.A02 = threadKey;
        this.A01 = C273318u.A01(context, 99300);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0G(interfaceC872644c, 0);
        C24750yX.A0G(str, 1);
        if (!str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened")) {
            throw C18P.A0c(str);
        }
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326451137567855L)) {
            C113085Ry c113085RyA02 = ((C5Rw) this.A01.A00.get()).A02(this.A02);
            c113085RyA02.A02 = true;
            c113085RyA02.A03(new C8s4(this, 6));
        }
    }
}
