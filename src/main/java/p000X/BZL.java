package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;

/* loaded from: classes6.dex */
public final class BZL extends AbstractC88894Cm {
    public C41681s6 A00;
    public C25456Bwu A01;
    public BitSet A02;
    public String[] A03;

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C25456Bwu A2N() {
        AbstractC88894Cm.A01(this.A02, this.A03);
        A0D();
        return this.A01;
    }

    public void A2P(int i) {
        this.A01.A04 = AbstractC22352AkD.A0p(this, i);
    }

    public void A2Q(FbUserSession fbUserSession) {
        this.A01.A01 = fbUserSession;
        this.A02.set(0);
    }

    public void A2R(EnumC46575MGc enumC46575MGc) {
        this.A01.A02 = enumC46575MGc;
    }
}
