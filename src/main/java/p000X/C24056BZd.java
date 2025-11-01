package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;

/* renamed from: X.BZd, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24056BZd extends AbstractC88894Cm {
    public C41681s6 A00;
    public C25489BxR A01;
    public BitSet A02;
    public String[] A03;

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O, reason: merged with bridge method [inline-methods] */
    public C25489BxR A2N() {
        AbstractC88894Cm.A04(this.A02, this.A03);
        C25489BxR c25489BxR = this.A01;
        C52052Sj c52052SjNewEventTrigger = c25489BxR.A05;
        if (c52052SjNewEventTrigger == null) {
            c52052SjNewEventTrigger = C1GB.newEventTrigger(this.A00, c25489BxR, 512529611);
        }
        this.A01.A05 = c52052SjNewEventTrigger;
        A0D();
        return this.A01;
    }

    public void A2P(C0X0 c0x0) {
        this.A01.A01 = c0x0;
        this.A02.set(2);
    }

    public void A2Q(FbUserSession fbUserSession) {
        this.A01.A02 = fbUserSession;
        this.A02.set(1);
    }

    public void A2R(MigColorScheme migColorScheme) {
        this.A01.A07 = migColorScheme;
        this.A02.set(0);
    }

    public void A2S(CharSequence charSequence) {
        this.A01.A09 = charSequence;
        this.A02.set(3);
    }

    public void A2T(String str) {
        this.A01.A0A = str;
        this.A02.set(4);
    }
}
