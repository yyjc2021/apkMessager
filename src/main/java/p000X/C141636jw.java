package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadNoLongerVisible;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadVisible;

/* renamed from: X.6jw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C141636jw implements InterfaceC30531Og {
    public final C273418w A00;
    public final Context A01;
    public final FbUserSession A02;

    public C141636jw(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A01 = context;
        this.A02 = fbUserSession;
        this.A00 = AbstractC29061Hl.A02(fbUserSession, 68840);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0G(interfaceC872644c, 0);
        C24750yX.A0G(str, 1);
        if (str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadVisible")) {
            OnThreadVisible onThreadVisible = (OnThreadVisible) interfaceC872644c;
            C24750yX.A0G(onThreadVisible, 0);
            C141646jx c141646jx = (C141646jx) this.A00.A00.get();
            c141646jx.A00.D60(onThreadVisible.A00);
            return;
        }
        if (!str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadNoLongerVisible")) {
            throw C18P.A0c(str);
        }
        OnThreadNoLongerVisible onThreadNoLongerVisible = (OnThreadNoLongerVisible) interfaceC872644c;
        C24750yX.A0G(onThreadNoLongerVisible, 0);
        C141646jx c141646jx2 = (C141646jx) this.A00.A00.get();
        ThreadKey threadKey = onThreadNoLongerVisible.A00;
        C0WC c0wc = c141646jx2.A00;
        if (C24750yX.areEqual(c0wc.getValue(), threadKey)) {
            c0wc.D60(null);
        }
    }
}
