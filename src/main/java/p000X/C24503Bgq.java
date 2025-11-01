package p000X;

import android.content.Context;
import android.text.SpannableString;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01892;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bgq, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24503Bgq extends C1H4 {
    public FbUserSession A00;
    public C27572Cxq A01;
    public MigColorScheme A02;
    public EFW A03;
    public boolean A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        int iBHB = this.A02.BHB();
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC22361AkM.A0d(num, iBHB));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132024764);
        String strA09 = AbstractC480029j.A09(c2h4A0V, strA08, this.A04 ? 2132024762 : 2132024761);
        EFW efw = this.A03;
        Context contextA09 = AbstractC22353AkE.A09(c2h4A0V);
        SpannableString spannableStringA09 = AbstractC22364AkP.A09(AbstractC22361AkM.A0D(contextA09, strA09), efw.A01(contextA09, DFI.A01(c2h4A0V, this, 35), this.A02, num), strA08);
        BT7 bt7 = new BT7(DFI.A01(c2h4A0V, this, 34), null, AbstractC480029j.A08(c2h4A0V, 2132024763), null);
        String strA082 = AbstractC480029j.A08(c2h4A0V, 2132024767);
        CAT cat = new CAT();
        cat.A00 = C01892.live_location_epd_nux_illustration;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC165607oQ.A0Y(new C25014Bp5(null, CJ9.A02, new BW5(bt7, cat, AbstractC480029j.A08(c2h4A0V, 2132024765), spannableStringA09, strA082, null, true, true), null, this.A02, zA1b), c41681s6, c2h4A0V, c29xA0d);
    }
}
