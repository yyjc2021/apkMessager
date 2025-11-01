package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.admin.event.OnAdminTextVisibleEvent;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.8A6, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8A6 implements InterfaceC30531Og {
    public final FbUserSession A00;
    public final C273418w A01;
    public final ThreadKey A02;
    public final Context A03;

    @NeverInline
    public C8A6(Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        C24750yX.A0G(threadKey, 3);
        this.A03 = context;
        this.A00 = fbUserSession;
        this.A02 = threadKey;
        this.A01 = C273318u.A00(69325);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0G(interfaceC872644c, 0);
        C24750yX.A0G(str, 1);
        if (!str.equals("com.facebook.xapp.messaging.admin.event.OnAdminTextVisibleEvent")) {
            throw C18P.A0c(str);
        }
        OnAdminTextVisibleEvent onAdminTextVisibleEvent = (OnAdminTextVisibleEvent) interfaceC872644c;
        C24750yX.A0G(onAdminTextVisibleEvent, 0);
        if (onAdminTextVisibleEvent.A01 == EnumC130866Dq.A0K) {
            C112715Pz c112715Pz = (C112715Pz) AbstractC29061Hl.A06(this.A00, 66406);
            ThreadKey threadKey = this.A02;
            if (!threadKey.A15()) {
                ((DAO) C273418w.A0D(this.A01)).A05(threadKey, null, C18O.A1W(onAdminTextVisibleEvent.A00.AX7(), C6FS.A1D));
            } else {
                C24750yX.A0F(c112715Pz.A01(new C187738sR(onAdminTextVisibleEvent, this, 23), threadKey.A01));
            }
        }
    }
}
