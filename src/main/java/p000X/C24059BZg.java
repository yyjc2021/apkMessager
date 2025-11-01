package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;

/* renamed from: X.BZg */
/* loaded from: classes6.dex */
public final class C24059BZg extends AbstractC88894Cm {
    public C41681s6 A00;
    public C25400Bw0 A01;
    public BitSet A02;
    public String[] A03;

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C25400Bw0 A2N() {
        AbstractC88894Cm.A00(this.A02, this.A03);
        A0D();
        return this.A01;
    }

    public void A2P(FbUserSession fbUserSession) {
        this.A01.A00 = fbUserSession;
        this.A02.set(1);
    }

    public void A2Q(MigColorScheme migColorScheme) {
        this.A01.A02 = migColorScheme;
        this.A02.set(0);
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2R */
    public void A2E(boolean z) {
        super.A2E(z);
        this.A01.A06 = z;
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2S */
    public void A2M(boolean z) {
        super.A2M(z);
        this.A01.A07 = z;
    }
}
