package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;

/* renamed from: X.BqS */
/* loaded from: classes6.dex */
public final class C25099BqS extends C1H4 {
    public final FbUserSession A00;
    public final E8S A01;
    public final MigColorScheme A02;
    public final InterfaceC78183kB A03;
    public final CharSequence A04;
    public final CharSequence A05;
    public final CharSequence A06;
    public final List A07;
    public final boolean A08;
    public final boolean A09;

    public C25099BqS(FbUserSession fbUserSession, E8S e8s, MigColorScheme migColorScheme, InterfaceC78183kB interfaceC78183kB, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, List list) {
        C24750yX.A0H(fbUserSession, 1, migColorScheme);
        this.A00 = fbUserSession;
        this.A02 = migColorScheme;
        this.A05 = charSequence;
        this.A06 = charSequence2;
        this.A03 = interfaceC78183kB;
        this.A04 = charSequence3;
        this.A07 = list;
        this.A08 = true;
        this.A01 = e8s;
        this.A09 = true;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        BZQ bzqA06 = C25494BxW.A06(AbstractC22352AkD.A0N(c479229a));
        bzqA06.A2P(this.A00);
        bzqA06.A2Q(this.A02);
        CharSequence charSequence = this.A05;
        C25494BxW c25494BxW = bzqA06.A01;
        c25494BxW.A07 = charSequence;
        c25494BxW.A02 = null;
        c25494BxW.A08 = this.A06;
        c25494BxW.A05 = this.A03;
        c25494BxW.A06 = this.A04;
        c25494BxW.A00 = null;
        bzqA06.A2R(this.A07);
        C25494BxW c25494BxW2 = bzqA06.A01;
        c25494BxW2.A0A = this.A08;
        c25494BxW2.A03 = this.A01;
        c25494BxW2.A0B = this.A09;
        c25494BxW2.A0C = false;
        c25494BxW2.A0D = false;
        C25494BxW c25494BxWA2N = bzqA06.A2N();
        C24750yX.A0C(c25494BxWA2N);
        return c25494BxWA2N;
    }
}
