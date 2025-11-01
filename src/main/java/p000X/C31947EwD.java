package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.EwD, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31947EwD extends C1H4 {
    public int A00;
    public C0X0 A01;
    public C0X0 A02;
    public FbUserSession A03;
    public C33782Fvd A04;
    public C209189wx A05;
    public FhA A06;
    public G0K A07;
    public MigColorScheme A08;
    public Capabilities A09;
    public boolean A0A;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        FhC fhC = (FhC) AbstractC22355AkG.A0q(c479229a, 98803);
        C186188pa c186188pa = (C186188pa) AbstractC272018e.A05(163);
        Context contextA00 = AbstractC480329m.A00(c479229a);
        FbUserSession fbUserSession = this.A03;
        C6T5 c6t5A07 = c186188pa.A07(contextA00, fbUserSession);
        FhA fhA = this.A06;
        ThreadSummary threadSummary = fhA.A01;
        C41681s6 c41681s6 = c479229a.A06;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (threadSummary == null) {
            return C2H5.A03(c41681s6, new C2H4(c41681s6, arrayListA0t));
        }
        C2H4 c2h4 = new C2H4(c41681s6, arrayListA0t);
        MigColorScheme migColorScheme = this.A08;
        C33782Fvd c33782Fvd = this.A04;
        String strA03 = fhC.A03(fbUserSession, threadSummary);
        int i = C25006Box.A05;
        GwU gwUA00 = GwU.A00(c33782Fvd, 16);
        if (strA03 == null) {
            strA03 = "";
        }
        C18O.A1N(fbUserSession, 1, migColorScheme);
        C25006Box c25006Box = new C25006Box();
        c25006Box.A00 = fbUserSession;
        c25006Box.A01 = threadSummary;
        c25006Box.A03 = gwUA00;
        c25006Box.A04 = strA03;
        c25006Box.A02 = migColorScheme;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4.A00(c25006Box);
        boolean z = this.A0A;
        C41681s6 c41681s62 = c2h4.A00;
        C9PL c9pl = new C9PL();
        C31799Eta c31799Eta = new C31799Eta(c9pl, c41681s62, 0, 0);
        String[] strArr = {"colorScheme", "fbUserSession", "isBannerVisible"};
        c31799Eta.A03 = strArr;
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        c31799Eta.A02 = bitSetA1D;
        c31799Eta.A01 = c9pl;
        c31799Eta.A00 = c41681s62;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c9pl.A01 = fbUserSession;
        bitSetA1D.set(1);
        c9pl.A02 = migColorScheme;
        bitSetA1D.set(0);
        c9pl.A03 = z;
        bitSetA1D.set(2);
        c9pl.A00 = ViewOnClickListenerC34510Gai.A00(c33782Fvd, 53);
        AbstractC88894Cm.A05(bitSetA1D, strArr, 3);
        c31799Eta.A0D();
        C9PL c9pl2 = c31799Eta.A01;
        C24750yX.A0C(c9pl2);
        c2h4.A00(c9pl2);
        C209109wp c209109wp = fhA.A00;
        C24750yX.A0C(c209109wp);
        ImmutableList immutableList = fhA.A02;
        C24750yX.A0C(immutableList);
        C209189wx c209189wx = this.A05;
        G0K g0k = this.A07;
        int i2 = this.A00;
        Capabilities capabilities = this.A09;
        C0X0 c0x0 = this.A02;
        C0X0 c0x02 = this.A01;
        C24750yX.A0F(c6t5A07);
        C32224F6d c32224F6d = new C32224F6d(c33782Fvd);
        C33783Fve c33783Fve = new C33783Fve(c33782Fvd);
        C33784Fvf c33784Fvf = new C33784Fvf(c33782Fvd);
        C181628gl c181628glA03 = C181628gl.A03(AbstractC480329m.A00(c2h4), null, c0x0, c0x02, fbUserSession, threadSummary.A0i, threadSummary, null, new C35553GuG(), c6t5A07, c32224F6d, new C35555GuI(), new C35558GuL(), null, null, capabilities);
        AbstractC22352AkD.A1I(c41681s62);
        C32111EzB c32111EzB = new C32111EzB();
        c32111EzB.A01 = fbUserSession;
        c32111EzB.A0A = immutableList;
        C6T9 c6t9 = c209189wx.A00;
        if (c6t9 == null) {
            C24750yX.A0O("_messageListComponentBinder");
            throw C0RU.createAndThrow();
        }
        c32111EzB.A07 = c6t9;
        c32111EzB.A08 = c181628glA03;
        c32111EzB.A06 = c32224F6d;
        c32111EzB.A02 = c209189wx.A02;
        c32111EzB.A09 = migColorScheme;
        boolean z2 = true;
        c32111EzB.A04 = c33783Fve;
        c32111EzB.A03 = c209109wp;
        c32111EzB.A00 = i2;
        c32111EzB.A05 = c33784Fvf;
        C2Sd c2SdA05 = C2SV.A05(c41681s62);
        AbstractC22353AkE.A1G(c2SdA05, migColorScheme);
        c2SdA05.A0K();
        c2SdA05.A2a(true);
        c2SdA05.A2R(new C30470EOx(c33782Fvd, g0k));
        c2SdA05.A2W(c32111EzB);
        c2h4.A00(c2SdA05.A2N());
        Gw3 gw3 = new Gw3(c33782Fvd, 3);
        if (!fhA.A05 && !fhA.A02.isEmpty()) {
            z2 = false;
        }
        int iA00 = fhA.A00();
        C31915Evh c31915Evh = new C31915Evh();
        c31915Evh.A01 = fbUserSession;
        c31915Evh.A04 = !z2;
        c31915Evh.A03 = migColorScheme;
        c31915Evh.A02 = gw3;
        c31915Evh.A00 = iA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC165617oR.A0H(c31915Evh, c41681s6, c2h4);
    }
}
