package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;

/* renamed from: X.2ge */
/* loaded from: classes2.dex */
public final class C56842ge extends AbstractC88894Cm {
    public C41681s6 A00;
    public C56832gd A01;
    public final BitSet A02;
    public final String[] A03;

    public C56842ge(C41681s6 c41681s6, C56832gd c56832gd) {
        super(c56832gd, c41681s6, 0, 0);
        this.A03 = new String[]{"colorScheme", "fbUserSession", "userTileListModel"};
        BitSet bitSet = new BitSet(3);
        this.A02 = bitSet;
        this.A01 = c56832gd;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C56832gd A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 3);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return this.A01;
    }

    public void A2P(float f) {
        this.A01.A03 = super.A02.A01(f);
    }

    public void A2Q(float f) {
        this.A01.A04 = super.A02.A01(f);
    }

    public void A2R(float f) {
        this.A01.A05 = super.A02.A01(f);
    }

    public void A2S(int i) {
        this.A01.A02 = i;
    }

    public void A2T(FbUserSession fbUserSession) {
        this.A01.A06 = fbUserSession;
        this.A02.set(1);
    }

    public void A2U(MigColorScheme migColorScheme) {
        this.A01.A07 = migColorScheme;
        this.A02.set(0);
    }

    public void A2V(C56812gb c56812gb) {
        this.A01.A08 = c56812gb;
        this.A02.set(2);
    }

    public void A2W(boolean z) {
        this.A01.A0A = z;
    }
}
