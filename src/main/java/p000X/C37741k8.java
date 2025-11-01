package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.1k8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C37741k8 {
    public final Context A00;
    public final C37751k9 A01;
    public final FbUserSession A02;

    public C37741k8(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A00 = context;
        this.A02 = fbUserSession;
        this.A01 = (C37751k9) C1C7.A01(context, null, fbUserSession, 65961);
    }

    public final void A00(LifecycleOwner lifecycleOwner) {
        C24750yX.A0G(lifecycleOwner, 0);
        this.A01.A00(null, "ALL_SURFACE").observe(lifecycleOwner, new ECN(new C61792r9(this, 11), 1));
    }

    public final void A01(LifecycleOwner lifecycleOwner, ThreadKey threadKey) {
        this.A01.A00(threadKey, "THREAD_VIEW").observe(lifecycleOwner, new ECN(new C61792r9(this, 13), 1));
    }
}
