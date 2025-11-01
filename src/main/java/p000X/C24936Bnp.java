package p000X;

import android.content.Context;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bnp */
/* loaded from: classes6.dex */
public final class C24936Bnp extends C1H4 {
    public final C29X A00;
    public final U9Q A01;
    public final MigColorScheme A02;
    public final Float A03;

    public C24936Bnp(C29X c29x, U9Q u9q, MigColorScheme migColorScheme, Float f) {
        C18P.A1J(migColorScheme, u9q);
        this.A02 = migColorScheme;
        this.A03 = f;
        this.A01 = u9q;
        this.A00 = c29x;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        Context contextA00 = C41681s6.A00(c41681s6A0N);
        Float f = this.A03;
        int iA00 = C0CS.A00(contextA00, f != null ? f.floatValue() : 50.0f);
        C1071951t c1071951tA05 = C1071851s.A05(c41681s6A0N, 0);
        c1071951tA05.A2P(this.A02.CsG(this.A01));
        c1071951tA05.A0L();
        c1071951tA05.A0G();
        c1071951tA05.A1J(iA00);
        c1071951tA05.A19(iA00);
        AbstractC49322Fi.A00(c1071951tA05, this.A00);
        c1071951tA05.A0D();
        C1071851s c1071851s = c1071951tA05.A01;
        C24750yX.A0C(c1071851s);
        return c1071851s;
    }
}
