package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;

/* loaded from: classes6.dex */
public final class BZU extends AbstractC88894Cm {
    public C41681s6 A00;
    public C25388Bvo A01;
    public BitSet A02;
    public String[] A03;

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C25388Bvo A2N() {
        AbstractC88894Cm.A02(this.A02, this.A03);
        A0D();
        return this.A01;
    }

    public void A2P(int i) {
        this.A01.A03 = AbstractC22352AkD.A0p(this, i);
        this.A02.set(3);
    }

    public void A2Q(FbUserSession fbUserSession) {
        this.A01.A00 = fbUserSession;
        this.A02.set(2);
    }

    public void A2R(MigColorScheme migColorScheme) {
        this.A01.A01 = migColorScheme;
        this.A02.set(0);
    }

    public void A2S(String str) {
        this.A01.A02 = str;
        this.A02.set(1);
    }
}
