package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;

/* renamed from: X.2ZG */
/* loaded from: classes2.dex */
public final class C2ZG extends AbstractC88894Cm {
    public C41681s6 A00;
    public C2ZF A01;
    public final BitSet A02;
    public final String[] A03;

    public C2ZG(C41681s6 c41681s6, C2ZF c2zf) {
        super(c2zf, c41681s6, 0, 0);
        this.A03 = new String[]{"colorScheme", "fbUserSession", "snippetText", "textColor", "textStyle"};
        BitSet bitSet = new BitSet(5);
        this.A02 = bitSet;
        this.A01 = c2zf;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C2ZF A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 5);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return this.A01;
    }

    public void A2P(FbUserSession fbUserSession) {
        this.A01.A01 = fbUserSession;
        this.A02.set(1);
    }

    public void A2Q(U9Q u9q) {
        this.A01.A02 = u9q;
        this.A02.set(3);
    }

    public void A2R(C29T c29t) {
        this.A01.A03 = c29t;
        this.A02.set(4);
    }

    public void A2S(MigColorScheme migColorScheme) {
        this.A01.A04 = migColorScheme;
        this.A02.set(0);
    }

    public void A2T(CharSequence charSequence) {
        this.A01.A05 = charSequence;
        this.A02.set(2);
    }
}
