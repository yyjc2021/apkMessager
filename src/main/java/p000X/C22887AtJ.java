package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;

/* renamed from: X.AtJ */
/* loaded from: classes6.dex */
public final class C22887AtJ extends AbstractC88894Cm {
    public C41681s6 A00;
    public C22886AtI A01;
    public final BitSet A02;
    public final String[] A03;

    public C22887AtJ(C41681s6 c41681s6, C22886AtI c22886AtI) {
        super(c22886AtI, c41681s6, 0, 0);
        this.A03 = new String[]{"colorScheme", "fbUserSession", "text", "textColor", "textStyle"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(5);
        this.A02 = bitSetA1D;
        this.A01 = c22886AtI;
        this.A00 = c41681s6;
        bitSetA1D.clear();
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C22886AtI A2N() {
        AbstractC88894Cm.A04(this.A02, this.A03);
        C18Q.A0O(this);
        return this.A01;
    }

    public void A2P(FbUserSession fbUserSession) {
        this.A01.A02 = fbUserSession;
        this.A02.set(1);
    }

    public void A2Q(U9Q u9q) {
        this.A01.A03 = u9q;
        this.A02.set(3);
    }

    public void A2R(C29T c29t) {
        this.A01.A04 = c29t;
        this.A02.set(4);
    }

    public void A2S(MigColorScheme migColorScheme) {
        this.A01.A05 = migColorScheme;
        this.A02.set(0);
    }

    public void A2T(CharSequence charSequence) {
        this.A01.A06 = charSequence;
        this.A02.set(2);
    }
}
