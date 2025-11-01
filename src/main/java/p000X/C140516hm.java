package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;

/* renamed from: X.6hm */
/* loaded from: classes4.dex */
public final class C140516hm extends AbstractC88894Cm {
    public C41681s6 A00;
    public C140506hl A01;
    public final BitSet A02;
    public final String[] A03;

    public C140516hm(C41681s6 c41681s6, C140506hl c140506hl) {
        super(c140506hl, c41681s6, 0, 0);
        this.A03 = new String[]{"colorScheme", "fbUserSession", "glyphFavicon"};
        BitSet bitSet = new BitSet(3);
        this.A02 = bitSet;
        this.A01 = c140506hl;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C140506hl A2N() {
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

    public void A2Q(C83K c83k) {
        this.A01.A02 = c83k;
        this.A02.set(2);
    }

    public void A2R(MigColorScheme migColorScheme) {
        this.A01.A03 = migColorScheme;
        this.A02.set(0);
    }
}
