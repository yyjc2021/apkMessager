package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.1oO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C39781oO implements InterfaceC90574Ko {
    public final C273418w A00;
    public final Context A01;
    public final FbUserSession A02;

    public C39781oO(FbUserSession fbUserSession, Context context) {
        this.A02 = fbUserSession;
        this.A01 = context;
        this.A00 = C273318u.A01(context, 82453);
    }

    @Override // p000X.InterfaceC90574Ko
    @NeverInline
    public boolean isEnabled() {
        return !((C120075lL) this.A00.A00.get()).A01() && C18N.A1X(C1CO.A03(), 72340434815095823L);
    }
}
