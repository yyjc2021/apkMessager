package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bh0, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24513Bh0 extends C1H4 {
    public int A00;
    public FbUserSession A01;
    public MigColorScheme A02;
    public C4H5 A03;
    public boolean A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        Object objA00 = C2J4.A00(c479229a, C29395Drw.A00, AbstractC22355AkG.A1b(c479229a));
        MigColorScheme migColorScheme = this.A02;
        AbstractC93944aY abstractC93944aY = (AbstractC93944aY) C2J4.A00(c479229a, C22472AmC.A09(c479229a, this, objA00, 7), new Object[]{migColorScheme});
        C93934aX c93934aXA0l = AbstractC22354AkF.A0l(c479229a.A06, migColorScheme);
        c93934aXA0l.A2S(this.A00);
        boolean z = this.A04;
        c93934aXA0l.A2U(z ? EnumC34121dP.A04 : EnumC34121dP.A03);
        if (!z) {
            abstractC93944aY = null;
        }
        c93934aXA0l.A2W(abstractC93944aY);
        C28260DSg.A01(c93934aXA0l, this, 9);
        c93934aXA0l.A2a(true);
        return c93934aXA0l.A2N();
    }
}
