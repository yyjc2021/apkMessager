package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import java.util.List;

/* renamed from: X.BZn */
/* loaded from: classes6.dex */
public final class C24066BZn extends AbstractC88894Cm {
    public C41681s6 A00;
    public C25481BxJ A01;
    public BitSet A02;
    public String[] A03;

    public static C25481BxJ A06(C24066BZn c24066BZn) {
        AbstractC88894Cm.A02(c24066BZn.A02, c24066BZn.A03);
        c24066BZn.A0D();
        return c24066BZn.A01;
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        return A06(this);
    }

    public void A2O(FbUserSession fbUserSession) {
        this.A01.A01 = fbUserSession;
        this.A02.set(2);
    }

    public void A2P(E7X e7x) {
        this.A01.A03 = e7x;
        this.A02.set(3);
    }

    public void A2Q(MigColorScheme migColorScheme) {
        this.A01.A08 = migColorScheme;
        this.A02.set(0);
    }

    public void A2R(List list) {
        this.A01.A0D = list;
        this.A02.set(1);
    }
}
