package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Bf5, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24394Bf5 extends C1H4 {
    public C22571Anq A00;
    public MigColorScheme A01;
    public Function1 A02;
    public boolean A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        List list = (List) C2J4.A00(c479229a, C22415AlF.A00(this, 42), new Object[]{this.A00});
        Function1 function1A01 = AbstractC76923hg.A01(c479229a, C22597AoG.A00(this, 19));
        BZY bzyA05 = C25498Bxa.A05(c479229a.A06);
        MigColorScheme migColorScheme = this.A01;
        bzyA05.A2P(migColorScheme);
        bzyA05.A2Q(list);
        bzyA05.A01.A05 = new C28951DjR(function1A01);
        C29Y c29y = C29X.A02;
        AbstractC49322Fi.A00(bzyA05, C80U.A00(AbstractC22355AkG.A0L(AbstractC22362AkN.A0m(migColorScheme)), C0RG.A1O, Double.doubleToRawLongBits(this.A03 ? 2.0d : 0.0d)));
        return bzyA05.A2N();
    }
}
