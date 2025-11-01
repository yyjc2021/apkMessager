package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;

/* renamed from: X.BZp */
/* loaded from: classes6.dex */
public final class C24068BZp extends AbstractC88894Cm {
    public C41681s6 A00;
    public C25458Bww A01;
    public BitSet A02;
    public String[] A03;

    public static C24068BZp A06(FbUserSession fbUserSession, C41681s6 c41681s6) {
        C24068BZp c24068BZpA05 = C25458Bww.A05(c41681s6);
        c24068BZpA05.A2Q(fbUserSession);
        return c24068BZpA05;
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C25458Bww A2N() {
        AbstractC88894Cm.A03(this.A02, this.A03);
        A0D();
        return this.A01;
    }

    public void A2P(int i) {
        this.A01.A09 = AbstractC22352AkD.A0p(this, i);
        this.A02.set(2);
    }

    public void A2Q(FbUserSession fbUserSession) {
        this.A01.A04 = fbUserSession;
        this.A02.set(1);
    }

    public void A2R(MigColorScheme migColorScheme) {
        this.A01.A07 = migColorScheme;
        this.A02.set(0);
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2S */
    public void A2L(CharSequence charSequence) {
        super.A2L(charSequence);
        this.A01.A08 = charSequence;
    }

    public void A2T(CharSequence charSequence) {
        this.A01.A09 = charSequence;
        this.A02.set(2);
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2U */
    public void A2M(boolean z) {
        super.A2M(z);
        this.A01.A0A = z;
    }
}
