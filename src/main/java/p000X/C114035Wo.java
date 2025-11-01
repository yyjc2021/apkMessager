package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;

/* renamed from: X.5Wo */
/* loaded from: classes4.dex */
public final class C114035Wo extends AbstractC88894Cm {
    public C41681s6 A00;
    public C114025Wn A01;
    public final BitSet A02;
    public final String[] A03;

    public C114035Wo(C41681s6 c41681s6, C114025Wn c114025Wn) {
        super(c114025Wn, c41681s6, 0, 0);
        this.A03 = new String[]{"colorScheme", "fbUserSession", "text"};
        BitSet bitSet = new BitSet(3);
        this.A02 = bitSet;
        this.A01 = c114025Wn;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C114025Wn A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 3);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return this.A01;
    }

    public void A2P(int i) {
        this.A01.A08 = super.A02.A0C(i);
        this.A02.set(2);
    }

    public void A2Q(FbUserSession fbUserSession) {
        this.A01.A02 = fbUserSession;
        this.A02.set(1);
    }

    public void A2R(MigColorScheme migColorScheme) {
        this.A01.A06 = migColorScheme;
        this.A02.set(0);
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2S */
    public void A2L(CharSequence charSequence) {
        super.A2L(charSequence);
        this.A01.A07 = charSequence;
    }

    public void A2T(CharSequence charSequence) {
        this.A01.A08 = charSequence;
        this.A02.set(2);
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2U */
    public void A2M(boolean z) {
        super.A2M(z);
        this.A01.A09 = z;
    }
}
