package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.81v */
/* loaded from: classes5.dex */
public final class C81v implements InterfaceC30531Og {
    public final Context A00;
    public final LifecycleOwner A01;
    public final FbUserSession A02;
    public final ThreadKey A03;

    @NeverInline
    public C81v(Context context, LifecycleOwner lifecycleOwner, FbUserSession fbUserSession, ThreadKey threadKey) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(threadKey, 2);
        C24750yX.A0G(fbUserSession, 3);
        this.A00 = context;
        this.A03 = threadKey;
        this.A02 = fbUserSession;
        this.A01 = lifecycleOwner;
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0G(str, 1);
        if (!str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadClosed")) {
            throw C18P.A0c(str);
        }
        ((E9N) C272118f.A01(65894)).AU7(this.A03).observe(this.A01, new C188818v8(C273318u.A00(67335), this, 0));
    }
}
