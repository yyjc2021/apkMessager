package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bmq, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24875Bmq extends C1H4 {
    public MigColorScheme A00;

    public C24875Bmq(MigColorScheme migColorScheme) {
        this.A00 = migColorScheme;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C78993ln c78993lnA05 = C78983lm.A05(AbstractC165617oR.A0I(c479229a));
        c78993lnA05.A2R(this.A00.AWr());
        c78993lnA05.A2T(2132344837);
        c78993lnA05.A1z(AnonymousClass277.END, C01882._name_removed__res_0x7f190065);
        c78993lnA05.A1z(AnonymousClass277.START, C01882._name_removed__res_0x7f190065);
        return c78993lnA05.A2O();
    }
}
