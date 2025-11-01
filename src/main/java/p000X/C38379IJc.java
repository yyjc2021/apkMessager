package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;

/* renamed from: X.IJc */
/* loaded from: classes8.dex */
public final class C38379IJc extends AbstractC88894Cm {
    public IVR A00;
    public C41681s6 A01;
    public BitSet A02;
    public String[] A03;

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public IVR A2N() {
        AbstractC88894Cm.A01(this.A02, this.A03);
        A0D();
        return this.A00;
    }

    public void A2P(FbUserSession fbUserSession) {
        this.A00.A07 = fbUserSession;
        this.A02.set(0);
    }
}
