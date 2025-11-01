package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;

/* renamed from: X.6GF */
/* loaded from: classes4.dex */
public final class C6GF extends AbstractC88894Cm {
    public C41681s6 A00;
    public C6GE A01;
    public final BitSet A02;
    public final String[] A03;

    public C6GF(C41681s6 c41681s6, C6GE c6ge) {
        super(c6ge, c41681s6, 0, 0);
        this.A03 = new String[]{"colorScheme", "fbUserSession", "text"};
        BitSet bitSet = new BitSet(3);
        this.A02 = bitSet;
        this.A01 = c6ge;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C6GE A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 3);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return this.A01;
    }

    public void A2P(FbUserSession fbUserSession) {
        this.A01.A00 = fbUserSession;
        this.A02.set(1);
    }

    public void A2Q(MigColorScheme migColorScheme) {
        this.A01.A04 = migColorScheme;
        this.A02.set(0);
    }

    public void A2R(CharSequence charSequence) {
        this.A01.A05 = charSequence;
        this.A02.set(2);
    }
}
