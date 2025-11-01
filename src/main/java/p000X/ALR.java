package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes5.dex */
public final class ALR implements InterfaceC22208Ahj {
    public MigColorScheme A00;

    @Override // p000X.InterfaceC22208Ahj
    public int B8j(Context context) {
        return this.A00.BCP();
    }

    @Override // p000X.InterfaceC22208Ahj
    public int B8n(Context context, Integer num, boolean z) {
        return this.A00.Ab7();
    }

    @Override // p000X.InterfaceC22208Ahj
    public int B8o(Context context) {
        return this.A00.BHB();
    }

    @Override // p000X.InterfaceC22208Ahj
    public int B8p(Context context, FbUserSession fbUserSession, Integer num, boolean z) {
        return this.A00.BCT();
    }
}
