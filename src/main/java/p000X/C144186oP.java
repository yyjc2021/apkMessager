package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.6oP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C144186oP implements InterfaceC90574Ko {
    public final Context A00;
    public final FbUserSession A01;
    public final ThreadKey A02;

    public C144186oP(Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A02 = threadKey;
    }

    @Override // p000X.InterfaceC90574Ko
    @NeverInline
    public boolean isEnabled() {
        return ((C1280861m) C272118f.A01(68555)).A01(this.A00, this.A01, this.A02);
    }
}
