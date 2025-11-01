package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.aibot.event.AiBotBlockingNuxAcceptedEvent;
import com.facebook.xapp.messaging.composer.aibot.event.AiBotBlockingNuxShownEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.HashSet;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DZ0 implements InterfaceC164527mK {
    public C2ON A00;
    public C143036mS A01;
    public InterfaceC30152EAm A02;
    public String A03;
    public HashSet A04;
    public boolean A05;

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A04;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSetA0y = AnonymousClass001.A0y(new Class[]{AiBotBlockingNuxShownEvent.class, AiBotBlockingNuxAcceptedEvent.class});
        this.A04 = hashSetA0y;
        return hashSetA0y;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "AiBotNuxPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        if (composerEvent instanceof AiBotBlockingNuxShownEvent) {
            if (!this.A05) {
                this.A05 = true;
            }
            InterfaceC30152EAm interfaceC30152EAm = this.A02;
            C2ON c2on = this.A00;
            BWG bwg = (BWG) InterfaceC1518978u.A00(interfaceC1518978u, BWG.class);
            C24750yX.A0G(bwg, 2);
            if (interfaceC30152EAm != null) {
                interfaceC30152EAm.Bs3();
            }
            if (bwg.A00.A02 instanceof C5X2) {
                C2J8.A0F(c2on, AbstractC22357AkI.A0d(AbstractC26669Chd.A00), 15);
                return;
            }
            return;
        }
        if (composerEvent instanceof AiBotBlockingNuxAcceptedEvent) {
            if (!this.A05) {
                this.A05 = true;
            }
            C143036mS c143036mS = this.A01;
            InterfaceC30152EAm interfaceC30152EAm2 = this.A02;
            String str = this.A03;
            C2ON c2on2 = this.A00;
            BWG bwg2 = (BWG) InterfaceC1518978u.A00(interfaceC1518978u, BWG.class);
            C24750yX.A0G(c137236bs, 0);
            C18O.A1O(c143036mS, 1, bwg2);
            C23947BRy c23947BRy = bwg2.A00;
            CQ1 cq1 = (CQ1) c23947BRy.A02;
            FbUserSession fbUserSessionA02 = C1BN.A02();
            Context context = c137236bs.A00;
            EnumC25928CKa enumC25928CKa = EnumC25928CKa.A0M;
            boolean z = c23947BRy.A05;
            c143036mS.A0P(context, fbUserSessionA02, enumC25928CKa, cq1, z, false);
            C45401z8 c45401z8A04 = C143036mS.A04(c143036mS);
            AbstractC22360AkL.A1K(C45401z8.A02(c45401z8A04), C45401z8.A05(c45401z8A04), C45401z8.A06(), true);
            if (interfaceC30152EAm2 != null) {
                interfaceC30152EAm2.Bs2();
            }
            if (cq1 instanceof C5X2) {
                C2J8.A08(c2on2, null, AbstractC22357AkI.A0d(AbstractC26669Chd.A00), null, "ok", 15);
            }
            CharSequence charSequence = (CharSequence) c23947BRy.A00;
            CQ1 cq12 = (CQ1) c23947BRy.A02;
            C24750yX.A0H(charSequence, 1, cq12);
            C23947BRy c23947BRy2 = new C23947BRy(cq12, charSequence, true, z);
            BWG bwg3 = new BWG();
            bwg3.A00 = c23947BRy2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            interfaceC1518978u.Cvj(bwg3);
            if (str != null) {
                C113905Vz c113905Vz = new C113905Vz();
                c113905Vz.A02 = str;
                AbstractC167517se.A02(c137236bs, AbstractC1519979g.A00(c113905Vz, AbstractC147366u7.A00(C0RG.A00), null));
            }
        }
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z || this.A05) {
            return;
        }
        this.A05 = true;
    }
}
