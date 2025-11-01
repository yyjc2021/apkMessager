package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes5.dex */
public final class AB2 implements C0M4 {
    public AnonymousClass984 A00;
    public final /* synthetic */ C25245Bsy A01;

    public AB2(C25245Bsy c25245Bsy) {
        this.A01 = c25245Bsy;
    }

    @Override // p000X.C0M4, p000X.InterfaceC12750aj
    /* renamed from: A00 */
    public AnonymousClass984 get() {
        AnonymousClass984 anonymousClass984 = this.A00;
        if (anonymousClass984 != null) {
            return anonymousClass984;
        }
        C25245Bsy c25245Bsy = this.A01;
        String strA01 = C8J1.A01(c25245Bsy);
        FbUserSession fbUserSessionA01 = AbstractC175878It.A01(c25245Bsy, "ScreenSharingDrawerPluginView");
        Context context = c25245Bsy.getContext();
        if (context == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        AnonymousClass984 anonymousClass9842 = new AnonymousClass984(context, fbUserSessionA01, strA01);
        this.A00 = anonymousClass9842;
        return anonymousClass9842;
    }
}
