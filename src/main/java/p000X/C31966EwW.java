package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function1;

/* renamed from: X.EwW, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31966EwW extends C1H4 {
    public final InterfaceC36278HMe A00;
    public final InterfaceC36279HMf A01;
    public final MigColorScheme A02;
    public final FbUserSession A03;
    public final C45761zk A04;
    public final boolean A05;

    public C31966EwW(FbUserSession fbUserSession, C45761zk c45761zk, InterfaceC36278HMe interfaceC36278HMe, InterfaceC36279HMf interfaceC36279HMf, MigColorScheme migColorScheme, boolean z) {
        C18Q.A0W(fbUserSession, c45761zk, migColorScheme);
        this.A03 = fbUserSession;
        this.A04 = c45761zk;
        this.A02 = migColorScheme;
        this.A05 = z;
        this.A00 = interfaceC36278HMe;
        this.A01 = interfaceC36279HMf;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        Function1 c29961E3c;
        C24750yX.A0G(c479229a, 0);
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.FLEX_END;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        boolean z = this.A05;
        C45761zk c45761zk = this.A04;
        C2GG c2ggA05 = C2GF.A05(c2h4A00.A00);
        if (z) {
            AbstractC165617oR.A16(c2ggA05, EnumC34131dQ.A2l, c45761zk);
            c2ggA05.A0p(28.0f);
            c2ggA05.A0a(28.0f);
            c2ggA05.A2P(this.A02.AWt());
            c2ggA05.A2L(AbstractC480029j.A08(c2h4A00, 2132024542));
            c29961E3c = new HK5(this);
        } else {
            c2ggA05.A2S(c45761zk.A00());
            c2ggA05.A0p(28.0f);
            c2ggA05.A0a(28.0f);
            c2ggA05.A2P(this.A02.B7S());
            c2ggA05.A2L(AbstractC480029j.A08(c2h4A00, 2132024541));
            c29961E3c = new C29961E3c(this, 1);
        }
        AbstractC165617oR.A1L(c2ggA05, c29961E3c);
        c2h4A00.A00(AbstractC165617oR.A0C(c2ggA05));
        return C2H5.A0p(c41681s6, c2h4A00, enumC49622Gn);
    }
}
