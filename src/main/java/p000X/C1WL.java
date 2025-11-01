package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.1WL */
/* loaded from: classes2.dex */
public final class C1WL {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final List A0B;
    public final List A0C;

    public C1WL() {
        C273418w c273418wA00 = C273518x.A00(67814);
        this.A00 = c273418wA00;
        this.A07 = C273518x.A00(67599);
        this.A02 = C273518x.A00(67349);
        this.A05 = C273518x.A00(67350);
        this.A08 = C273518x.A00(67601);
        this.A0B = AbstractC16250gj.A1H((AbstractC63092tJ) c273418wA00.A00.get(), (AbstractC63092tJ) this.A02.A00.get(), (AbstractC63092tJ) this.A05.A00.get(), (AbstractC63092tJ) this.A08.A00.get(), (AbstractC63092tJ) this.A07.A00.get());
        C273418w c273418wA002 = C273518x.A00(67600);
        this.A09 = c273418wA002;
        this.A01 = C273518x.A00(67199);
        this.A03 = C273518x.A00(67200);
        this.A0A = C273518x.A00(68510);
        this.A06 = C273518x.A00(67201);
        this.A0C = AbstractC16250gj.A1H((AbstractC63092tJ) c273418wA002.A00.get(), (AbstractC63092tJ) this.A01.A00.get(), (AbstractC63092tJ) this.A03.A00.get(), (AbstractC63092tJ) this.A0A.A00.get(), (AbstractC63092tJ) this.A06.A00.get());
        this.A04 = C273518x.A00(67818);
    }

    public final void A00(FbUserSession fbUserSession, String str) {
        C24750yX.A0G(fbUserSession, 0);
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323702358626881L)) {
            return;
        }
        Iterator it = this.A0B.iterator();
        while (it.hasNext()) {
            ((AbstractC63092tJ) it.next()).A0F(str);
        }
        ((AbstractC63092tJ) this.A04.A00.get()).A0F(str);
    }

    public final void A01(String str) {
        Iterator it = AbstractC12100Xa.A0e(this.A0C, this.A0B).iterator();
        while (it.hasNext()) {
            ((AbstractC63092tJ) it.next()).A0F(str);
        }
        ((AbstractC63092tJ) this.A04.A00.get()).A0F(str);
    }
}
