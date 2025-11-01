package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;

/* renamed from: X.Au2 */
/* loaded from: classes6.dex */
public final class C22930Au2 extends AbstractC88894Cm {
    public C41681s6 A00;
    public C22932Au4 A01;
    public final BitSet A02;
    public final String[] A03;

    public C22930Au2(C41681s6 c41681s6, C22932Au4 c22932Au4) {
        super(c22932Au4, c41681s6, 0, 0);
        this.A03 = new String[]{"checked", "colorScheme", "fbUserSession"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        this.A02 = bitSetA1D;
        this.A01 = c22932Au4;
        this.A00 = c41681s6;
        bitSetA1D.clear();
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C22932Au4 A2N() {
        AbstractC88894Cm.A03(this.A02, this.A03);
        C18Q.A0O(this);
        return this.A01;
    }

    public void A2P(FbUserSession fbUserSession) {
        this.A01.A01 = fbUserSession;
        this.A02.set(2);
    }

    public void A2Q(MigColorScheme migColorScheme) {
        this.A01.A03 = migColorScheme;
        this.A02.set(1);
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2R */
    public void A2L(CharSequence charSequence) {
        super.A2L(charSequence);
        this.A01.A04 = charSequence;
    }

    public void A2S(boolean z) {
        this.A01.A05 = z;
        this.A02.set(0);
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2T */
    public void A2M(boolean z) {
        super.A2M(z);
        this.A01.A06 = z;
    }
}
