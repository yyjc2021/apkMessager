package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes7.dex */
public final class H6H implements InterfaceC30531Og {
    public final Context A00;
    public final LifecycleOwner A01;
    public final FbUserSession A02;
    public final ThreadKey A03;

    @NeverInline
    public H6H(Context context, LifecycleOwner lifecycleOwner, FbUserSession fbUserSession, ThreadKey threadKey) {
        C18Q.A0W(fbUserSession, context, threadKey);
        this.A02 = fbUserSession;
        this.A00 = context;
        this.A03 = threadKey;
        this.A01 = lifecycleOwner;
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0G(str, 1);
        if (!str.equals(AbstractC93724aA.A00(321))) {
            throw C18P.A0c(str);
        }
        AbstractC22359AkK.A0Z().AU7(this.A03).observe(this.A01, new C34559GbW(C273518x.A00(68484), this, 0));
    }
}
