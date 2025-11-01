package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;

/* loaded from: classes6.dex */
public final class BZF extends AbstractC88894Cm {
    public C41681s6 A00;
    public C25484BxM A01;
    public BitSet A02;
    public String[] A03;

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C25484BxM A2N() {
        AbstractC88894Cm.A00(this.A02, this.A03);
        C25484BxM c25484BxM = this.A01;
        C52052Sj c52052SjNewEventTrigger = c25484BxM.A05;
        if (c52052SjNewEventTrigger == null) {
            c52052SjNewEventTrigger = C1GB.newEventTrigger(this.A00, c25484BxM, 1278368245);
        }
        C25484BxM c25484BxM2 = this.A01;
        c25484BxM2.A05 = c52052SjNewEventTrigger;
        C52052Sj c52052SjNewEventTrigger2 = c25484BxM2.A07;
        if (c52052SjNewEventTrigger2 == null) {
            c52052SjNewEventTrigger2 = C1GB.newEventTrigger(this.A00, c25484BxM2, -493367959);
        }
        C25484BxM c25484BxM3 = this.A01;
        c25484BxM3.A07 = c52052SjNewEventTrigger2;
        C52052Sj c52052SjNewEventTrigger3 = c25484BxM3.A06;
        if (c52052SjNewEventTrigger3 == null) {
            c52052SjNewEventTrigger3 = C1GB.newEventTrigger(this.A00, c25484BxM3, 739922575);
        }
        this.A01.A06 = c52052SjNewEventTrigger3;
        A0D();
        return this.A01;
    }

    public void A2P(FbUserSession fbUserSession) {
        this.A01.A00 = fbUserSession;
        this.A02.set(1);
    }

    public void A2Q(MigColorScheme migColorScheme) {
        this.A01.A08 = migColorScheme;
        this.A02.set(0);
    }
}
