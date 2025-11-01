package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;

/* renamed from: X.IJa */
/* loaded from: classes8.dex */
public final class C38377IJa extends AbstractC88894Cm {
    public IUP A00;
    public C41681s6 A01;
    public BitSet A02;
    public String[] A03;

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC88894Cm.A00(this.A02, this.A03);
        A0D();
        return this.A00;
    }

    public void A2O(int i) {
        this.A00.A01 = i;
        this.A02.set(1);
    }

    public void A2P(FbUserSession fbUserSession) {
        this.A00.A02 = fbUserSession;
        this.A02.set(0);
    }
}
