package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;

/* loaded from: classes6.dex */
public final class BZE extends AbstractC88894Cm {
    public C41681s6 A00;
    public C25384Bvk A01;
    public BitSet A02;
    public String[] A03;

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C25384Bvk A2N() {
        AbstractC88894Cm.A00(this.A02, this.A03);
        A0D();
        return this.A01;
    }

    public void A2P(FbUserSession fbUserSession) {
        this.A01.A01 = fbUserSession;
        this.A02.set(0);
    }

    public void A2Q(C27315CsV c27315CsV) {
        this.A01.A02 = c27315CsV;
        this.A02.set(1);
    }
}
