package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import java.util.List;

/* renamed from: X.Euz */
/* loaded from: classes7.dex */
public final class C31882Euz extends AbstractC88894Cm {
    public C41681s6 A00;
    public C32057EyH A01;
    public BitSet A02;
    public String[] A03;

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ void A2M(boolean z) {
        super.A2M(z);
        this.A01.A0A = z;
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C32057EyH A2N() {
        AbstractC88894Cm.A03(this.A02, this.A03);
        A0D();
        return this.A01;
    }

    public void A2P(FbUserSession fbUserSession) {
        this.A01.A03 = fbUserSession;
        this.A02.set(1);
    }

    public void A2Q(MigColorScheme migColorScheme) {
        this.A01.A06 = migColorScheme;
        this.A02.set(0);
    }

    public void A2R(List list) {
        this.A01.A09 = list;
        this.A02.set(2);
    }
}
