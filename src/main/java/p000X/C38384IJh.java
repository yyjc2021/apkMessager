package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;

/* renamed from: X.IJh */
/* loaded from: classes8.dex */
public final class C38384IJh extends AbstractC88894Cm {
    public C41681s6 A00;
    public IV2 A01;
    public BitSet A02;
    public String[] A03;

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public IV2 A2N() {
        AbstractC88894Cm.A00(this.A02, this.A03);
        A0D();
        return this.A01;
    }

    public void A2P(FbUserSession fbUserSession) {
        this.A01.A01 = fbUserSession;
        this.A02.set(1);
    }

    public void A2Q(MigColorScheme migColorScheme) {
        this.A01.A03 = migColorScheme;
        this.A02.set(0);
    }
}
