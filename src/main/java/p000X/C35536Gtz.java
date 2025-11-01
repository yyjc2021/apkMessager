package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.base.Preconditions;

/* renamed from: X.Gtz, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35536Gtz implements HO2 {
    public FbUserSession A00;
    public InterfaceC875145m A01;
    public C0M4 A02;

    @Override // p000X.HO2
    public void DAf(ThreadKey threadKey, int i, boolean z) {
        Preconditions.checkNotNull(threadKey);
        InterfaceC875145m interfaceC875145m = this.A01;
        if (interfaceC875145m.Baj()) {
            interfaceC875145m.DA6(((G8D) this.A02.get()).A00(threadKey, null, i), C0RG.A0u, "thread_settings_fragment");
        }
    }
}
