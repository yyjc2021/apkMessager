package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;

/* loaded from: classes7.dex */
public final class Ev1 extends AbstractC88894Cm {
    public C41681s6 A00;
    public C32060EyK A01;
    public BitSet A02;
    public String[] A03;

    public static C32060EyK A06(Ev1 ev1) {
        AbstractC88894Cm.A02(ev1.A02, ev1.A03);
        ev1.A0D();
        return ev1.A01;
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        return A06(this);
    }

    public void A2O(int i) {
        this.A01.A00 = i;
        this.A02.set(3);
    }

    public void A2P(FbUserSession fbUserSession) {
        this.A01.A02 = fbUserSession;
        this.A02.set(1);
    }

    public void A2Q(MigColorScheme migColorScheme) {
        this.A01.A09 = migColorScheme;
        this.A02.set(0);
    }

    public void A2R(boolean z) {
        this.A01.A0C = z;
        this.A02.set(2);
    }
}
