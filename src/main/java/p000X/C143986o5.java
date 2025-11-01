package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.6o5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C143986o5 implements InterfaceC90574Ko {
    public final Context A00;
    public final FbUserSession A01;
    public final ThreadKey A02;

    public C143986o5(Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        this.A00 = context;
        this.A02 = threadKey;
        this.A01 = fbUserSession;
    }

    @Override // p000X.InterfaceC90574Ko
    public boolean isEnabled() {
        C273318u.A05(this.A00, 66215);
        C271918d c271918d = new C271918d(67134);
        if (!this.A02.A12()) {
            return false;
        }
        c271918d.get();
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36315060885202346L);
    }
}
