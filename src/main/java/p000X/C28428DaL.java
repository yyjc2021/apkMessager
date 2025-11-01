package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadVisible;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.DaL, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28428DaL implements InterfaceC30531Og {
    public final Context A00;
    public final FbUserSession A01;
    public final C28404DZp A02;

    @NeverInline
    public C28428DaL(Context context, FbUserSession fbUserSession, C28404DZp c28404DZp) {
        C18P.A1I(context, fbUserSession);
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A02 = c28404DZp;
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0I(interfaceC872644c, str);
        if (!str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadVisible")) {
            throw C18P.A0c(str);
        }
        OnThreadVisible onThreadVisible = (OnThreadVisible) interfaceC872644c;
        C24750yX.A0G(onThreadVisible, 0);
        C22494AmY.A02(((HTL) AbstractC93744aC.A0a(771)).A0O(this.A00, this.A01, onThreadVisible.A00), AbstractC93754aD.A10(), 31);
    }
}
