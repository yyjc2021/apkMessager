package p000X;

import android.view.View;
import com.facebook.xapp.messaging.aibot.psi.event.OnPSIQueryResultShared;

/* renamed from: X.AEt */
/* loaded from: classes5.dex */
public final class C21264AEt implements InterfaceC22008Ae5 {

    /* renamed from: $t */
    public final int f792$t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;

    public C21264AEt(BTO bto, C21436AMq c21436AMq, String str, String str2, String str3, String str4, int i, long j) {
        this.f792$t = i;
        if (i != 0) {
            this.A02 = c21436AMq;
            this.A05 = str;
            this.A03 = str2;
            this.A01 = bto;
            this.A00 = j;
            this.A04 = str3;
        } else {
            this.A01 = bto;
            this.A02 = c21436AMq;
            this.A05 = str;
            this.A04 = str2;
            this.A00 = j;
            this.A03 = str3;
        }
        this.A06 = str4;
    }

    @Override // p000X.InterfaceC22008Ae5
    public final void Bus(View view, C41681s6 c41681s6, InterfaceC22121Ag3 interfaceC22121Ag3, AnonymousClass834 anonymousClass834) {
        InterfaceC875945w interfaceC875945w;
        OnPSIQueryResultShared onPSIQueryResultShared;
        if (this.f792$t != 0) {
            interfaceC875945w = ((C21436AMq) this.A02).A02;
            String str = this.A05;
            String str2 = this.A03;
            onPSIQueryResultShared = new OnPSIQueryResultShared((BTO) this.A01, str2, str, this.A04, this.A06, this.A00, false, true);
        } else {
            C24750yX.A0G(c41681s6, 0);
            C18Q.A0W(view, anonymousClass834, interfaceC22121Ag3);
            BTO bto = (BTO) this.A01;
            C08540Fu c08540FuA0E = C05A.A0E();
            String str3 = bto.A02;
            String str4 = bto.A01;
            C24750yX.A0G(str3, 0);
            C18P.A1I(c08540FuA0E, str4);
            BTO bto2 = new BTO(str3, str4, c08540FuA0E);
            interfaceC875945w = ((C21436AMq) this.A02).A02;
            String str5 = this.A05;
            onPSIQueryResultShared = new OnPSIQueryResultShared(bto2, this.A04, str5, this.A03, this.A06, this.A00, false, false);
        }
        interfaceC875945w.Cjl(onPSIQueryResultShared);
    }
}
