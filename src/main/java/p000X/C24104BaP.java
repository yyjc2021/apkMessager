package p000X;

import android.view.ViewOutlineProvider;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BaP, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24104BaP extends C1H4 {
    public C27217Cqm A00;
    public MigColorScheme A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0W = AbstractC22362AkN.A0W(null, AbstractC165607oQ.A0s(C0RG.A06, zA1b ? 1 : 0, AbstractC165617oR.A06()), zA1b ? 1 : 0, AbstractC165627oS.A0E());
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2HE c2heA05 = C2H9.A05(c41681s62, zA1b ? 1 : 0);
        MigColorScheme migColorScheme = this.A01;
        c2heA05.A2p(migColorScheme);
        c2heA05.A2h(2132018950);
        c2heA05.A2T();
        c2heA05.A2Y();
        c2heA05.A2Q();
        ViewOutlineProvider viewOutlineProvider = ViewOutlineProvider.BOUNDS;
        c2heA05.A1T(viewOutlineProvider);
        AbstractC165617oR.A1S(c2heA05, C29960E3b.A00(this, 47));
        C2HE c2heA0Y = AbstractC22361AkM.A0Y(c41681s62, c2h4A0V, migColorScheme, c2heA05, zA1b ? 1 : 0);
        c2heA0Y.A2h(2132018964);
        c2heA0Y.A2T();
        c2heA0Y.A2Y();
        c2heA0Y.A2Q();
        c2heA0Y.A1T(viewOutlineProvider);
        AbstractC22361AkM.A1H(c2h4A0V, c2heA0Y, C29960E3b.A00(this, 48));
        return C2H5.A0b(c41681s6, c2h4A0V, c29xA0W);
    }
}
