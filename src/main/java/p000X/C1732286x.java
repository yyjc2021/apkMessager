package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;

/* renamed from: X.86x */
/* loaded from: classes5.dex */
public final class C1732286x extends AbstractC88894Cm {
    public C41681s6 A00;
    public C1732186w A01;
    public final BitSet A02;
    public final String[] A03;

    public C1732286x(C41681s6 c41681s6, C1732186w c1732186w) {
        super(c1732186w, c41681s6, 0, 0);
        this.A03 = new String[]{"colorScheme", "fbUserSession", "name", "profileUri"};
        BitSet bitSet = new BitSet(4);
        this.A02 = bitSet;
        this.A01 = c1732186w;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C1732186w A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 4);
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
        this.A01.A02 = migColorScheme;
        this.A02.set(0);
    }

    public void A2R(CharSequence charSequence) {
        this.A01.A04 = charSequence;
        this.A02.set(2);
    }

    public void A2S(String str) {
        this.A01.A05 = str;
        this.A02.set(3);
    }
}
