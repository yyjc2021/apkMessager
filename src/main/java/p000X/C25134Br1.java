package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;

/* renamed from: X.Br1 */
/* loaded from: classes6.dex */
public final class C25134Br1 extends C1H4 {
    public final FbUserSession A00;
    public final C1GB A01;
    public final C29X A02;
    public final MFO A03;
    public final EAL A04;
    public final MigColorScheme A05;
    public final InterfaceC78183kB A06;
    public final CharSequence A07;
    public final CharSequence A08;
    public final CharSequence A09;
    public final CharSequence A0A;
    public final CharSequence A0B;
    public final boolean A0C;
    public final boolean A0D;

    public C25134Br1(FbUserSession fbUserSession, C1GB c1gb, C29X c29x, MFO mfo, EAL eal, MigColorScheme migColorScheme, InterfaceC78183kB interfaceC78183kB, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, CharSequence charSequence5, boolean z, boolean z2) {
        C18P.A1I(fbUserSession, migColorScheme);
        this.A00 = fbUserSession;
        this.A05 = migColorScheme;
        this.A08 = charSequence;
        this.A01 = c1gb;
        this.A0B = charSequence2;
        this.A06 = interfaceC78183kB;
        this.A07 = charSequence3;
        this.A09 = charSequence4;
        this.A0A = charSequence5;
        this.A0C = z;
        this.A0D = z2;
        this.A04 = eal;
        this.A03 = mfo;
        this.A02 = c29x;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        BYM bymA05 = C25424BwO.A05(AbstractC22352AkD.A0N(c479229a));
        FbUserSession fbUserSession = this.A00;
        C25424BwO c25424BwO = bymA05.A01;
        c25424BwO.A00 = fbUserSession;
        BitSet bitSet = bymA05.A02;
        bitSet.set(1);
        c25424BwO.A04 = this.A05;
        bitSet.set(0);
        c25424BwO.A07 = this.A08;
        c25424BwO.A01 = AbstractC165627oS.A0U(this.A01);
        CharSequence charSequence = this.A0B;
        C25424BwO c25424BwO2 = bymA05.A01;
        c25424BwO2.A0A = charSequence;
        c25424BwO2.A05 = this.A06;
        c25424BwO2.A06 = this.A07;
        c25424BwO2.A08 = this.A09;
        c25424BwO2.A09 = this.A0A;
        c25424BwO2.A0B = this.A0C;
        c25424BwO2.A0C = this.A0D;
        c25424BwO2.A03 = this.A04;
        c25424BwO2.A02 = this.A03;
        AbstractC49322Fi.A00(bymA05, this.A02);
        AbstractC88894Cm.A00(bymA05.A02, bymA05.A03);
        bymA05.A0D();
        C25424BwO c25424BwO3 = bymA05.A01;
        C24750yX.A0C(c25424BwO3);
        return c25424BwO3;
    }
}
