package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.1oI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C39721oI implements InterfaceC90574Ko {
    public final FbUserSession A00;
    public final Context A01;

    public C39721oI(FbUserSession fbUserSession, Context context) {
        this.A01 = context;
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC90574Ko
    public boolean isEnabled() {
        return AbstractC119995lC.A01(this.A00);
    }
}
