package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.1oK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C39741oK implements InterfaceC90574Ko, C4CS {
    public final C273418w A00 = C273518x.A00(67814);
    public final FbUserSession A01;

    public C39741oK(FbUserSession fbUserSession) {
        this.A01 = fbUserSession;
    }

    @Override // p000X.C4CS
    public void COy() {
        ((AbstractC63092tJ) this.A00.A00.get()).A0I("community_container_selective_sync_remediation_end");
    }

    @Override // p000X.C4CS
    public void COz() {
        ((AbstractC63092tJ) this.A00.A00.get()).A0I("community_container_selective_sync_remediation_start");
    }

    @Override // p000X.C4CS
    public boolean D8X() {
        return true;
    }

    @Override // p000X.InterfaceC90574Ko
    public /* synthetic */ boolean isEnabled() {
        return true;
    }
}
