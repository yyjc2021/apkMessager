package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.Map;
import java.util.Set;

/* loaded from: classes7.dex */
public final class EJZ implements InterfaceC76223ei {
    public final FbUserSession A00;
    public final EH2 A01;
    public final boolean A02;

    public EJZ(FbUserSession fbUserSession, EH2 eh2, boolean z) {
        this.A00 = fbUserSession;
        this.A02 = z;
        this.A01 = eh2;
    }

    @Override // p000X.InterfaceC76223ei
    public void CXC(Set set) {
        C24750yX.A0G(set, 0);
        if (set.contains("orca_fetch_stories")) {
            this.A01.A06(this.A00, this.A02);
        }
    }

    @Override // p000X.InterfaceC76223ei
    public /* synthetic */ void CXD(Set set, Map map) {
    }
}
