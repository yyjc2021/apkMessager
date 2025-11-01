package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;

/* renamed from: X.5GJ */
/* loaded from: classes4.dex */
public final class C5GJ extends AbstractC88894Cm {
    public C41681s6 A00;
    public C5GI A01;
    public final BitSet A02;
    public final String[] A03;

    public C5GJ(C41681s6 c41681s6, C5GI c5gi) {
        super(c5gi, c41681s6, 0, 0);
        this.A03 = new String[]{"badgeBorderSizeDp", "badgeSizeDp", "badgeType", "colorScheme", "containerSizeDp", "fbUserSession"};
        BitSet bitSet = new BitSet(6);
        this.A02 = bitSet;
        this.A01 = c5gi;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C5GI A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 6);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return this.A01;
    }

    public void A2P(float f) {
        this.A01.A00 = f;
        this.A02.set(0);
    }

    public void A2Q(int i) {
        this.A01.A01 = i;
        this.A02.set(1);
    }

    public void A2R(int i) {
        this.A01.A02 = i;
        this.A02.set(4);
    }

    public void A2S(FbUserSession fbUserSession) {
        this.A01.A03 = fbUserSession;
        this.A02.set(5);
    }

    public void A2T(EnumC53342Zk enumC53342Zk) {
        this.A01.A04 = enumC53342Zk;
        this.A02.set(2);
    }

    public void A2U(MigColorScheme migColorScheme) {
        this.A01.A05 = migColorScheme;
        this.A02.set(3);
    }
}
