package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes7.dex */
public final class Go0 implements InterfaceC36418HRy {
    public C4G2 A00;
    public C0M4 A01;
    public C0M4 A02;
    public InterfaceC76673fl A03;
    public C36051h5 A04;
    public C36021h2 A05;

    @Override // p000X.C4EX
    public void AEA() {
        C36051h5 c36051h5 = this.A04;
        if (c36051h5 != null) {
            c36051h5.AEA();
        }
    }

    @Override // p000X.C4EX
    public void Cwp(C4G2 c4g2) {
        C06D.A02(c4g2);
        this.A00 = c4g2;
    }

    @Override // p000X.C4EX
    public /* bridge */ /* synthetic */ void DCN(Object obj) {
        C32797Fc5 c32797Fc5 = (C32797Fc5) obj;
        Bundle bundle = c32797Fc5.A00;
        int i = (bundle == null || !bundle.containsKey("max_friends_to_load_key")) ? 30 : bundle.getInt("max_friends_to_load_key");
        FbUserSession fbUserSessionA0F = ECI.A0F(this.A03);
        C36051h5 c36051h5A01 = C36021h2.A01(i);
        this.A04 = c36051h5A01;
        c36051h5A01.A01 = new C34695Gdn(1, fbUserSessionA0F, c32797Fc5, this);
        c36051h5A01.A0A();
    }
}
