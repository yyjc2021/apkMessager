package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.71P, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C71P implements InterfaceC30112E8y {
    public final C71Q A00;
    public final FbUserSession A01;

    public C71P(FbUserSession fbUserSession, Context context) {
        this.A01 = fbUserSession;
        this.A00 = new C71Q(fbUserSession, context);
    }

    @Override // p000X.InterfaceC30112E8y
    public /* bridge */ /* synthetic */ ListenableFuture DCL(Object obj) {
        return this.A00.DCL((String) obj);
    }
}
