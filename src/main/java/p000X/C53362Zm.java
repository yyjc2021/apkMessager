package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;

/* renamed from: X.2Zm */
/* loaded from: classes2.dex */
public final class C53362Zm extends AbstractC88894Cm {
    public C41681s6 A00;
    public C53352Zl A01;
    public final BitSet A02;
    public final String[] A03;

    public C53362Zm(C41681s6 c41681s6, C53352Zl c53352Zl) {
        super(c53352Zl, c41681s6, 0, 0);
        this.A03 = new String[]{"colorScheme", "fbUserSession", "userKeys"};
        BitSet bitSet = new BitSet(3);
        this.A02 = bitSet;
        this.A01 = c53352Zl;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C53352Zl A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 3);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return this.A01;
    }

    public void A2P(FbUserSession fbUserSession) {
        this.A01.A01 = fbUserSession;
        this.A02.set(1);
    }

    public void A2Q(MigColorScheme migColorScheme) {
        this.A01.A0A = migColorScheme;
        this.A02.set(0);
    }

    public void A2R(ImmutableList immutableList) {
        this.A01.A0E = immutableList;
        this.A02.set(2);
    }
}
