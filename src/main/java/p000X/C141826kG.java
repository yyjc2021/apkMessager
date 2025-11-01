package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadVisible;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.6kG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C141826kG implements InterfaceC30531Og {
    public final Context A00;
    public final C273418w A01;
    public final FbUserSession A02;

    @NeverInline
    public C141826kG(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A00 = context;
        this.A02 = fbUserSession;
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 82575);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0G(interfaceC872644c, 0);
        C24750yX.A0G(str, 1);
        if (!str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadVisible")) {
            throw C18P.A0c(str);
        }
        OnThreadVisible onThreadVisible = (OnThreadVisible) interfaceC872644c;
        C24750yX.A0G(onThreadVisible, 0);
        ThreadKey threadKey = onThreadVisible.A00;
        if (AbstractC141836kH.A00.A00(this.A00, threadKey)) {
            String strA15 = AbstractC93734aB.A15(threadKey);
            AbstractC42681u7.A02(null, null, new C22550AnU(this, strA15, null, 20), AbstractC93754aD.A10(), 3);
        }
    }
}
