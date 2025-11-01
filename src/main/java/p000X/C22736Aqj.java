package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;

/* renamed from: X.Aqj */
/* loaded from: classes6.dex */
public final class C22736Aqj extends AbstractC88894Cm {
    public C41681s6 A00;
    public C22735Aqi A01;
    public final BitSet A02;
    public final String[] A03;

    public C22736Aqj(C41681s6 c41681s6, C22735Aqi c22735Aqi) {
        super(c22735Aqi, c41681s6, 0, 0);
        this.A03 = new String[]{"badgeInfo", "colorScheme", "content", "fbUserSession", "size"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(5);
        this.A02 = bitSetA1D;
        this.A01 = c22735Aqi;
        this.A00 = c41681s6;
        bitSetA1D.clear();
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C22735Aqi A2N() {
        AbstractC88894Cm.A04(this.A02, this.A03);
        C18Q.A0O(this);
        return this.A01;
    }

    public void A2P(float f) {
        this.A01.A01 = AbstractC22352AkD.A01(this, f);
    }

    public void A2Q(float f) {
        this.A01.A02 = AbstractC22352AkD.A01(this, f);
        this.A02.set(4);
    }

    public void A2R(FbUserSession fbUserSession) {
        this.A01.A03 = fbUserSession;
        this.A02.set(3);
    }

    public void A2S(C1GB c1gb) {
        this.A01.A04 = c1gb.makeShallowCopy();
        this.A02.set(2);
    }

    public void A2T(C42271tO c42271tO) {
        this.A01.A06 = c42271tO;
        this.A02.set(0);
    }

    public void A2U(MigColorScheme migColorScheme) {
        this.A01.A07 = migColorScheme;
        this.A02.set(1);
    }
}
