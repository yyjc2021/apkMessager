package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;

/* renamed from: X.BZe */
/* loaded from: classes6.dex */
public final class C24057BZe extends AbstractC88894Cm {
    public C41681s6 A00;
    public C25490BxS A01;
    public BitSet A02;
    public String[] A03;

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C25490BxS A2N() {
        AbstractC88894Cm.A04(this.A02, this.A03);
        C25490BxS c25490BxS = this.A01;
        C52052Sj c52052SjNewEventTrigger = c25490BxS.A06;
        if (c52052SjNewEventTrigger == null) {
            c52052SjNewEventTrigger = C1GB.newEventTrigger(this.A00, c25490BxS, 1490785800);
        }
        this.A01.A06 = c52052SjNewEventTrigger;
        A0D();
        return this.A01;
    }

    public void A2P(C0X0 c0x0) {
        this.A01.A02 = c0x0;
        this.A02.set(2);
    }

    public void A2Q(FbUserSession fbUserSession) {
        this.A01.A03 = fbUserSession;
        this.A02.set(1);
    }

    public void A2R(MigColorScheme migColorScheme) {
        this.A01.A0A = migColorScheme;
        this.A02.set(0);
    }

    public void A2S(CharSequence charSequence) {
        this.A01.A0E = charSequence;
        this.A02.set(3);
    }

    public void A2T(String str) {
        this.A01.A0I = str;
        this.A02.set(4);
    }
}
