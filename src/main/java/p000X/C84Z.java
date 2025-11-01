package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;

/* renamed from: X.84Z, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C84Z extends AbstractC88894Cm {
    public C41681s6 A00;
    public C84Y A01;
    public final BitSet A02;
    public final String[] A03;

    public C84Z(C41681s6 c41681s6, C84Y c84y) {
        super(c84y, c41681s6, 0, 0);
        this.A03 = new String[]{"colorScheme", "fbUserSession"};
        BitSet bitSet = new BitSet(2);
        this.A02 = bitSet;
        this.A01 = c84y;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    public static C84Z A06(FbUserSession fbUserSession, C41681s6 c41681s6, MigColorScheme migColorScheme) {
        C84Z c84z = new C84Z(c41681s6, new C84Y());
        c84z.A2P(fbUserSession);
        c84z.A2Q(migColorScheme);
        return c84z;
    }

    public static C84Z A07(C41681s6 c41681s6) {
        return new C84Z(c41681s6, new C84Y());
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O, reason: merged with bridge method [inline-methods] */
    public C84Y A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 2);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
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
}
