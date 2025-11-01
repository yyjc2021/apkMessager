package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;

/* renamed from: X.9Jf */
/* loaded from: classes5.dex */
public final class C195329Jf extends AbstractC88894Cm {
    public C41681s6 A00;
    public C196999Ps A01;
    public BitSet A02;
    public String[] A03;

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C196999Ps A2N() {
        AbstractC88894Cm.A02(this.A02, this.A03);
        A0D();
        return this.A01;
    }

    public void A2P(int i) {
        this.A01.A00 = super.A02.A0A(i);
        this.A02.set(2);
    }

    public void A2Q(int i) {
        this.A01.A05 = super.A02.A0C(i);
        this.A02.set(3);
    }

    public void A2R(FbUserSession fbUserSession) {
        this.A01.A01 = fbUserSession;
        this.A02.set(1);
    }

    public void A2S(MigColorScheme migColorScheme) {
        this.A01.A02 = migColorScheme;
        this.A02.set(0);
    }
}
