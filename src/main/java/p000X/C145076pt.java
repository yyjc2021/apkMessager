package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.6pt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C145076pt implements InterfaceC30531Og {
    public final LifecycleOwner A00;
    public final C273418w A01;
    public final Context A02;
    public final FbUserSession A03;

    public C145076pt(Context context, LifecycleOwner lifecycleOwner, FbUserSession fbUserSession) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A02 = context;
        this.A03 = fbUserSession;
        this.A00 = lifecycleOwner;
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 67785);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C141246jD c141246jD;
        C186608qJ c186608qJ;
        C24750yX.A0G(interfaceC872644c, 0);
        C24750yX.A0G(str, 1);
        if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnCreate")) {
            c141246jD = (C141246jD) this.A01.A00.get();
            c186608qJ = new C186608qJ(this, 31);
        } else {
            if (!str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnDestroy")) {
                throw C18P.A0c(str);
            }
            c141246jD = (C141246jD) this.A01.A00.get();
            c186608qJ = null;
        }
        c141246jD.A00 = c186608qJ;
    }
}
