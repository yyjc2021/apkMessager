package p000X;

import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import java.util.BitSet;

/* renamed from: X.5Aq */
/* loaded from: classes4.dex */
public final class C109215Aq extends AbstractC88894Cm {
    public C41681s6 A00;
    public C109205Ap A01;
    public final BitSet A02;
    public final String[] A03;

    public C109215Aq(C41681s6 c41681s6, C109205Ap c109205Ap) {
        super(c109205Ap, c41681s6, 0, 0);
        this.A03 = new String[]{"fbUserSession", "model"};
        BitSet bitSet = new BitSet(2);
        this.A02 = bitSet;
        this.A01 = c109205Ap;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    @NeverInline
    /* renamed from: A2O */
    public C109205Ap A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 2);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return this.A01;
    }

    @NeverInline
    public void A2P(FbUserSession fbUserSession) {
        this.A01.A00 = fbUserSession;
        this.A02.set(0);
    }

    @NeverInline
    public void A2Q(InterfaceC162277iT interfaceC162277iT) {
        this.A01.A01 = interfaceC162277iT;
        this.A02.set(1);
    }
}
