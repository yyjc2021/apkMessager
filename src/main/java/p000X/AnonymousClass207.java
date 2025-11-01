package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;

/* renamed from: X.207 */
/* loaded from: classes2.dex */
public final class AnonymousClass207 extends AbstractC88894Cm {
    public C41681s6 A00;
    public AnonymousClass206 A01;
    public final BitSet A02;
    public final String[] A03;

    public AnonymousClass207(C41681s6 c41681s6, AnonymousClass206 anonymousClass206) {
        super(anonymousClass206, c41681s6, 0, 0);
        this.A03 = new String[]{"colorScheme", "fbUserSession", "longClickListener", "title"};
        BitSet bitSet = new BitSet(4);
        this.A02 = bitSet;
        this.A01 = anonymousClass206;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public AnonymousClass206 A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 4);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return this.A01;
    }

    public void A2P(FbUserSession fbUserSession) {
        this.A01.A00 = fbUserSession;
        this.A02.set(1);
    }

    public void A2Q(C4D7 c4d7) {
        this.A01.A02 = c4d7;
        this.A02.set(2);
    }

    public void A2R(MigColorScheme migColorScheme) {
        this.A01.A03 = migColorScheme;
        this.A02.set(0);
    }

    public void A2S(String str) {
        this.A01.A04 = str;
        this.A02.set(3);
    }
}
