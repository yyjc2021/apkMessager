package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;

/* renamed from: X.BiX, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24608BiX extends C1H4 {
    public FbUserSession A00;
    public C26889ClD A01;
    public MigColorScheme A02;
    public String A03;
    public String A04;
    public String A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) throws Resources.NotFoundException {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        Resources resourcesA09 = AbstractC165607oQ.A09(c2h4A0V.A00);
        String str = this.A05;
        String quantityString = resourcesA09.getQuantityString(R.plurals._name_removed__res_0x7f1200fc, Integer.parseInt(str), str);
        String strA0t = AbstractC22356AkH.A0t(c2h4A0V, this.A04, this.A03, 2132032624);
        return AbstractC165617oR.A0H(new C25014Bp5(null, CJ9.A02, new BW5(new BT7(DFH.A01(this, 8), null, AbstractC480029j.A08(c2h4A0V, android.R.string.ok), null), CAZ.A00(COA.A0A, null), strA0t, null, quantityString, null, true, true), null, this.A02, false), c41681s6A0N, c2h4A0V);
    }
}
