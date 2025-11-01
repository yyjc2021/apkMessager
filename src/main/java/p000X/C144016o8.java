package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.6o8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C144016o8 implements InterfaceC90574Ko {
    public final Context A00;
    public final FbUserSession A01;
    public final ThreadKey A02;

    public C144016o8(Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A02 = threadKey;
    }

    @Override // p000X.InterfaceC90574Ko
    @NeverInline
    public boolean isEnabled() {
        if (this.A02.A15()) {
            return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36321082428572933L);
        }
        return false;
    }
}
