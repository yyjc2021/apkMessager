package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;

/* renamed from: X.AsO */
/* loaded from: classes6.dex */
public final class C22830AsO extends AbstractC88894Cm {
    public C41681s6 A00;
    public C22831AsP A01;
    public final BitSet A02;
    public final String[] A03;

    public C22830AsO(C41681s6 c41681s6, C22831AsP c22831AsP) {
        super(c22831AsP, c41681s6, 0, 0);
        this.A03 = new String[]{"colorScheme", "fbUserSession", "normalColor", "normalTextColor", "text"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(5);
        this.A02 = bitSetA1D;
        this.A01 = c22831AsP;
        this.A00 = c41681s6;
        bitSetA1D.clear();
    }

    public static C22830AsO A06(C41681s6 c41681s6) {
        return new C22830AsO(c41681s6, new C22831AsP());
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C22831AsP A2N() {
        AbstractC88894Cm.A04(this.A02, this.A03);
        C18Q.A0O(this);
        return this.A01;
    }

    public void A2P(FbUserSession fbUserSession) {
        this.A01.A04 = fbUserSession;
        this.A02.set(1);
    }

    public void A2Q(U9Q u9q) {
        this.A01.A08 = u9q;
        this.A02.set(2);
    }

    public void A2R(U9Q u9q) {
        this.A01.A09 = u9q;
        this.A02.set(3);
    }

    public void A2S(MigColorScheme migColorScheme) {
        this.A01.A0D = migColorScheme;
        this.A02.set(0);
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2T */
    public void A2L(CharSequence charSequence) {
        super.A2L(charSequence);
        this.A01.A0E = charSequence;
    }

    public void A2U(CharSequence charSequence) {
        this.A01.A0F = charSequence;
        this.A02.set(4);
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2V */
    public void A2M(boolean z) {
        super.A2M(z);
        this.A01.A0G = z;
    }
}
