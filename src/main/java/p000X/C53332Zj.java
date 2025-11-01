package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;

/* renamed from: X.2Zj */
/* loaded from: classes2.dex */
public final class C53332Zj extends AbstractC88894Cm {
    public C41681s6 A00;
    public C53322Zi A01;
    public final BitSet A02;
    public final String[] A03;

    public C53332Zj(C41681s6 c41681s6, C53322Zi c53322Zi) {
        super(c53322Zi, c41681s6, 0, 0);
        this.A03 = new String[]{"colorScheme", "fbUserSession", "profileConfig", "threadTileViewData"};
        BitSet bitSet = new BitSet(4);
        this.A02 = bitSet;
        this.A01 = c53322Zi;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C53322Zi A2N() {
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

    public void A2Q(C53292Zf c53292Zf) {
        this.A01.A05 = c53292Zf;
        this.A02.set(2);
    }

    public void A2R(MigColorScheme migColorScheme) {
        this.A01.A08 = migColorScheme;
        this.A02.set(0);
    }

    public void A2S(InterfaceC78183kB interfaceC78183kB) {
        this.A01.A09 = interfaceC78183kB;
        this.A02.set(3);
    }
}
