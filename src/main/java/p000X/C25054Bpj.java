package p000X;

import androidx.fragment.app.Fragment;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bpj, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25054Bpj extends C1H4 {
    public final int A00;
    public final Fragment A01;
    public final JGO A02;
    public final EnumC39780Iun A03;
    public final AnonymousClass473 A04;
    public final Function1 A05;
    public final boolean A06;

    public C25054Bpj(Fragment fragment, JGO jgo, EnumC39780Iun enumC39780Iun, AnonymousClass473 anonymousClass473, Function1 function1, int i, boolean z) {
        C18P.A1I(anonymousClass473, function1);
        AbstractC165617oR.A1U(jgo, 5, enumC39780Iun);
        this.A04 = anonymousClass473;
        this.A05 = function1;
        this.A00 = i;
        this.A01 = fragment;
        this.A02 = jgo;
        this.A06 = z;
        this.A03 = enumC39780Iun;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        AnonymousClass473 anonymousClass473 = this.A04;
        Function1 function1 = this.A05;
        int i = this.A00;
        Fragment fragment = this.A01;
        JGO jgo = this.A02;
        boolean z = this.A06;
        EnumC39780Iun enumC39780Iun = this.A03;
        C29Y c29y = C29X.A02;
        C24750yX.A0G(anonymousClass473, 0);
        AbstractC93764aE.A0k(1, function1, fragment, jgo);
        AbstractC22360AkL.A1Q(enumC39780Iun, c29y);
        BtV btV = new BtV();
        btV.A04 = function1;
        btV.A00 = i;
        btV.A01 = fragment;
        btV.A05 = z;
        btV.A03 = enumC39780Iun;
        btV.A02 = c29y;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return btV;
    }
}
