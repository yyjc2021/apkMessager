package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;

/* renamed from: X.BZm */
/* loaded from: classes6.dex */
public final class C24065BZm extends AbstractC88894Cm {
    public C41681s6 A00;
    public C25415BwF A01;
    public BitSet A02;
    public String[] A03;

    public static C25415BwF A06(C24065BZm c24065BZm) {
        AbstractC88894Cm.A02(c24065BZm.A02, c24065BZm.A03);
        c24065BZm.A0D();
        return c24065BZm.A01;
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        return A06(this);
    }

    public void A2O(FbUserSession fbUserSession) {
        this.A01.A00 = fbUserSession;
        this.A02.set(2);
    }

    public void A2P(C1GB c1gb) {
        this.A01.A01 = AbstractC165627oS.A0U(c1gb);
        this.A02.set(0);
    }

    public void A2Q(MigColorScheme migColorScheme) {
        this.A01.A03 = migColorScheme;
        this.A02.set(1);
    }
}
