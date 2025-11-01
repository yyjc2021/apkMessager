package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bdz, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24326Bdz extends C1H4 {
    public C45761zk A00;
    public MigColorScheme A01;
    public Function0 A02;
    public Function1 A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0I = AbstractC165617oR.A0I(c479229a);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0I);
        MigColorScheme migColorScheme = this.A01;
        C45761zk c45761zk = this.A00;
        Function0 function0 = this.A02;
        C18P.A1I(migColorScheme, c45761zk);
        C24750yX.A0G(function0, 3);
        C24179Bbc c24179Bbc = new C24179Bbc();
        c24179Bbc.A01 = migColorScheme;
        c24179Bbc.A00 = c45761zk;
        c24179Bbc.A02 = function0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c24179Bbc);
        Function1 function1 = this.A03;
        EnumC25938CKk enumC25938CKk = EnumC25938CKk.A02;
        C24750yX.A0G(function1, 3);
        C24178Bbb c24178Bbb = new C24178Bbb();
        c24178Bbb.A01 = migColorScheme;
        c24178Bbb.A00 = enumC25938CKk;
        c24178Bbb.A02 = function1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC165617oR.A0H(c24178Bbb, c41681s6A0I, c2h4A0V);
    }
}
