package p000X;

import android.widget.ImageView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Bfo, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24439Bfo extends C1H4 {
    public MigColorScheme A00;
    public String A01;
    public String A02;
    public Function0 A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C41681s6 c41681s6 = c479229a.A06;
        C29X c29xA0P = AbstractC22361AkM.A0P(AbstractC22355AkG.A0L(new C123305rI(c41681s6, EnumC51922Rv.LOCAL, this.A01)), C22663ApP.A01(this, 33));
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        C41681s6 c41681s62 = c2h4A0V.A00;
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s62, zA1b ? 1 : 0);
        AbstractC22353AkE.A1D(EnumC34131dQ.A5o, c45761zkA0O, c49312FhA05, this.A00.B7S());
        c49312FhA05.A0p(30.0f);
        c49312FhA05.A0a(30.0f);
        c49312FhA05.A2T(ImageView.ScaleType.FIT_END);
        c49312FhA05.A0G();
        AbstractC165607oQ.A1Q(c2h4A0V, c49312FhA05);
        C2HE c2heA05 = C2H9.A05(c41681s62, zA1b ? 1 : 0);
        c2heA05.A2q(this.A02);
        c2heA05.A2p(this.A00);
        c2heA05.A2o(C29T.A0A);
        c2heA05.A2U();
        AbstractC93744aC.A1H(c2h4A0V, c2heA05);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0P);
    }
}
