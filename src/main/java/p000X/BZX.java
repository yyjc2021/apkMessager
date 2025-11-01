package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;

/* loaded from: classes6.dex */
public final class BZX extends AbstractC88894Cm {
    public C41681s6 A00;
    public C25455Bwt A01;
    public BitSet A02;
    public String[] A03;

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC88894Cm.A04(this.A02, this.A03);
        A0D();
        return this.A01;
    }

    public void A2O(FbUserSession fbUserSession) {
        this.A01.A01 = fbUserSession;
        this.A02.set(2);
    }

    public void A2P(MigColorScheme migColorScheme) {
        this.A01.A02 = migColorScheme;
        this.A02.set(0);
    }

    public void A2Q(CharSequence charSequence) {
        this.A01.A03 = charSequence;
        this.A02.set(1);
    }

    public void A2R(CharSequence charSequence) {
        this.A01.A04 = charSequence;
        this.A02.set(4);
    }

    public void A2S(boolean z) {
        this.A01.A05 = z;
        this.A02.set(3);
    }
}
