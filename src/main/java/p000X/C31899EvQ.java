package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;

/* renamed from: X.EvQ */
/* loaded from: classes7.dex */
public final class C31899EvQ extends C1H4 {
    public FbUserSession A00;
    public C1GB A01;
    public FX8 A02;
    public MigColorScheme A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        ImmutableList immutableListA01 = this.A02.A01;
        if (immutableListA01 == null) {
            MigColorScheme migColorScheme = this.A03;
            ImmutableList.Builder builder = ImmutableList.builder();
            FX8 fx8 = this.A02;
            builder.addAll(fx8.A02);
            ImmutableList immutableList = fx8.A00;
            if (immutableList != null && !immutableList.isEmpty()) {
                String strA08 = AbstractC480029j.A08(c479229a, 2132026212);
                C27789D4g c27789D4g = new C27789D4g();
                c27789D4g.A00 = strA08.hashCode();
                c27789D4g.A06 = strA08;
                c27789D4g.A03 = migColorScheme;
                builder.add((Object) c27789D4g.A01());
                builder.addAll(immutableList);
            }
            immutableListA01 = C1C4.A01(builder);
        }
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        c2h4A00.A00(this.A01);
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61672qw.A00(null, C0RG.A01, 1.0f, 1);
        C41681s6 c41681s62 = c2h4A00.A00;
        C2H4 c2h4A002 = C1GB.A00(c41681s62);
        C31881Euy c31881EuyA05 = C32014Exa.A05(c2h4A002.A00);
        c31881EuyA05.A2R(this.A00);
        c31881EuyA05.A0Y(1.0f);
        c31881EuyA05.A2S(immutableListA01);
        AbstractC165627oS.A1I(c31881EuyA05.A2N(), c41681s62, c2h4A002, c2h4A00, c29xA00);
        return C2H5.A03(c41681s6, c2h4A00);
    }
}
