package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;

/* renamed from: X.8l9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C183978l9 implements InterfaceC22208Ahj {
    public final InterfaceC187048r6 A00;
    public final C84583wT A01;

    public C183978l9(InterfaceC187048r6 interfaceC187048r6, C84583wT c84583wT) {
        C24750yX.A0G(c84583wT, 1);
        this.A01 = c84583wT;
        this.A00 = interfaceC187048r6;
    }

    @Override // p000X.InterfaceC22208Ahj
    public int B8j(Context context) {
        return 0;
    }

    @Override // p000X.InterfaceC22208Ahj
    public int B8n(Context context, Integer num, boolean z) {
        int i;
        InterfaceC187048r6 interfaceC187048r6 = this.A00;
        ThreadThemeInfo threadThemeInfoBIk = interfaceC187048r6.BIk();
        return (threadThemeInfoBIk == null || (i = threadThemeInfoBIk.A0L) == 0) ? interfaceC187048r6.B6y(C0RG.A01) : i;
    }

    @Override // p000X.InterfaceC22208Ahj
    public int B8o(Context context) {
        return this.A00.BJE();
    }

    @Override // p000X.InterfaceC22208Ahj
    public int B8p(Context context, FbUserSession fbUserSession, Integer num, boolean z) {
        return 0;
    }
}
