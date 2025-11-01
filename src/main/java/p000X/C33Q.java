package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;

/* renamed from: X.33Q */
/* loaded from: classes2.dex */
public final class C33Q extends C1H4 {
    public final int A00;
    public final FbUserSession A01;
    public final C89744Gn A02;
    public final C29X A03;
    public final C53292Zf A04;
    public final EnumC53302Zg A05;
    public final EnumC53302Zg A06;
    public final EnumC53342Zk A07;
    public final EnumC53342Zk A08;
    public final MigColorScheme A09;
    public final ImmutableList A0A;
    public final ImmutableList A0B;
    public final boolean A0C;
    public final boolean A0D;

    public C33Q(FbUserSession fbUserSession, C89744Gn c89744Gn, C29X c29x, C53292Zf c53292Zf, EnumC53302Zg enumC53302Zg, EnumC53302Zg enumC53302Zg2, EnumC53342Zk enumC53342Zk, EnumC53342Zk enumC53342Zk2, MigColorScheme migColorScheme, ImmutableList immutableList, ImmutableList immutableList2, int i, boolean z, boolean z2) {
        C18Q.A0W(fbUserSession, immutableList, migColorScheme);
        C18O.A1O(c53292Zf, 5, enumC53342Zk);
        this.A01 = fbUserSession;
        this.A0B = immutableList;
        this.A09 = migColorScheme;
        this.A0A = immutableList2;
        this.A04 = c53292Zf;
        this.A07 = enumC53342Zk;
        this.A00 = i;
        this.A02 = c89744Gn;
        this.A06 = enumC53302Zg;
        this.A05 = enumC53302Zg2;
        this.A08 = enumC53342Zk2;
        this.A0D = z;
        this.A0C = z2;
        this.A03 = c29x;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C53362Zm c53362ZmA06 = C53352Zl.A06(c479229a.A06);
        c53362ZmA06.A2P(this.A01);
        c53362ZmA06.A2R(this.A0B);
        c53362ZmA06.A2Q(this.A09);
        ImmutableList immutableList = this.A0A;
        C53352Zl c53352Zl = c53362ZmA06.A01;
        c53352Zl.A0D = immutableList;
        c53352Zl.A05 = this.A04;
        c53352Zl.A08 = this.A07;
        c53352Zl.A00 = this.A00;
        c53352Zl.A04 = null;
        c53352Zl.A0G = null;
        c53352Zl.A0C = null;
        c53352Zl.A0B = null;
        c53352Zl.A03 = this.A02;
        c53352Zl.A02 = null;
        c53352Zl.A07 = this.A06;
        c53352Zl.A06 = this.A05;
        c53352Zl.A09 = this.A08;
        c53352Zl.A0I = this.A0D;
        c53352Zl.A0H = this.A0C;
        AbstractC49322Fi.A00(c53362ZmA06, this.A03);
        return c53362ZmA06.A2N();
    }
}
