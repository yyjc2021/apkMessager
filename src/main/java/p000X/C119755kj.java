package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.5kj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C119755kj implements InterfaceC30531Og {
    public final FbUserSession A00;
    public final C119785km A01;
    public final InterfaceC76223ei A02 = new C187388rh(this, 1);
    public final Context A03;

    @NeverInline
    public C119755kj(FbUserSession fbUserSession, Context context) {
        this.A00 = fbUserSession;
        this.A03 = context;
        this.A01 = (C119785km) C1C7.A02(null, fbUserSession, 82959);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0G(interfaceC872644c, 0);
        C24750yX.A0G(str, 1);
        if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnCreate")) {
            ((C23K) AbstractC29061Hl.A06(this.A00, 66145)).A00(this.A02);
        } else {
            if (!str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnDestroy")) {
                throw C18P.A0c(str);
            }
            ((C23K) AbstractC29061Hl.A06(this.A00, 66145)).A01(this.A02);
        }
    }
}
