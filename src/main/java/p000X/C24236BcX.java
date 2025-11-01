package p000X;

import android.view.View;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BcX, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24236BcX extends C1H4 {
    public View.OnClickListener A00;
    public MigColorScheme A01;
    public CharSequence A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C29X c29xA0P = AbstractC22361AkM.A0P(AbstractC22362AkN.A0E(), C22383Akj.A0B(c479229a, this, 5));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A0V, 0);
        c2heA0p.A2p(this.A01);
        c2heA0p.A2q(this.A02);
        c2heA0p.A2U();
        AbstractC22352AkD.A1O(c2heA0p);
        c2heA0p.A0G();
        AbstractC93744aC.A1H(c2h4A0V, c2heA0p);
        return C2H5.A0a(c41681s6, c2h4A0V, c29xA0P);
    }
}
