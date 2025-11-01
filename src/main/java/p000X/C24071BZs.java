package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;

/* renamed from: X.BZs */
/* loaded from: classes6.dex */
public final class C24071BZs extends AbstractC88894Cm {
    public C41681s6 A00;
    public C25487BxP A01;
    public BitSet A02;
    public String[] A03;

    public static void A06(C2H4 c2h4, C24071BZs c24071BZs, int i) {
        String strA0V = AbstractC10760Rg.A0V("attempt_", i);
        C25487BxP c25487BxPA2N = c24071BZs.A2N();
        C24750yX.A0C(c25487BxPA2N);
        AbstractC138016dJ.A01(c25487BxPA2N, strA0V);
        c2h4.A00(c25487BxPA2N);
    }

    public static void A07(C24071BZs c24071BZs, MigColorScheme migColorScheme) {
        c24071BZs.A2Q(migColorScheme);
        C25487BxP c25487BxP = c24071BZs.A01;
        c25487BxP.A03 = 6;
        c25487BxP.A01 = 8;
        c25487BxP.A0G = new String[]{"notApplicable"};
        c25487BxP.A0D = true;
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C25487BxP A2N() {
        AbstractC88894Cm.A00(this.A02, this.A03);
        C25487BxP c25487BxP = this.A01;
        C52052Sj c52052SjNewEventTrigger = c25487BxP.A08;
        if (c52052SjNewEventTrigger == null) {
            c52052SjNewEventTrigger = C1GB.newEventTrigger(this.A00, c25487BxP, -1401700402);
        }
        C25487BxP c25487BxP2 = this.A01;
        c25487BxP2.A08 = c52052SjNewEventTrigger;
        C52052Sj c52052SjNewEventTrigger2 = c25487BxP2.A09;
        if (c52052SjNewEventTrigger2 == null) {
            c52052SjNewEventTrigger2 = C1GB.newEventTrigger(this.A00, c25487BxP2, 83596249);
        }
        C25487BxP c25487BxP3 = this.A01;
        c25487BxP3.A09 = c52052SjNewEventTrigger2;
        C52052Sj c52052SjNewEventTrigger3 = c25487BxP3.A07;
        if (c52052SjNewEventTrigger3 == null) {
            c52052SjNewEventTrigger3 = C1GB.newEventTrigger(this.A00, c25487BxP3, 931961422);
        }
        this.A01.A07 = c52052SjNewEventTrigger3;
        A0D();
        return this.A01;
    }

    public void A2P(FbUserSession fbUserSession) {
        this.A01.A04 = fbUserSession;
        this.A02.set(1);
    }

    public void A2Q(MigColorScheme migColorScheme) {
        this.A01.A0A = migColorScheme;
        this.A02.set(0);
    }
}
