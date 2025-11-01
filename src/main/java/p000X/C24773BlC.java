package p000X;

import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BlC, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24773BlC extends C1H4 {
    public Parcelable A00;
    public FbUserSession A01;
    public ThreadKey A02;
    public C26999CnB A03;
    public MigColorScheme A04;
    public String A05;
    public String A06;
    public String A07;
    public boolean A08;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C45761zk c45761zkA0K = AbstractC22360AkL.A0K(c479229a, 0);
        C29Y c29y = C29X.A02;
        long jA0E = AbstractC165627oS.A0E();
        long jA06 = AbstractC165617oR.A06();
        C29X c29xA0V = AbstractC22360AkL.A0V(AbstractC165637oT.A0K(C61682qx.A00(null, C0RG.A06, 0, jA06), AbstractC22353AkE.A0l(0, jA0E), 0, jA06), C22540AnK.A01(this, 24));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (this.A08) {
            C2GG c2ggA0K = AbstractC22353AkE.A0K(c2h4A0V);
            AbstractC165617oR.A16(c2ggA0K, EnumC34131dQ.A1t, c45761zkA0K);
            c2ggA0K.A2P(this.A04.AWt());
            c2ggA0K.A2O();
            c2ggA0K.A00.A03 = AbstractC480029j.A08(c2h4A0V, 2132033050);
            c2ggA0K.A0R();
            c2ggA0K.A1v(AnonymousClass277.START, 0.0f);
            AbstractC165617oR.A1L(c2ggA0K, C22540AnK.A01(this, 25));
            AbstractC165617oR.A17(c2ggA0K, c2h4A0V);
        }
        Parcelable parcelable = this.A00;
        if (parcelable != null) {
            c2h4A0V.A00(new C9OG(this.A01, this.A04, EnumC190538yA.A02, this.A07, this.A05, AbstractC210049yz.A00(AbstractC480329m.A00(c2h4A0V), parcelable), true));
        }
        ThreadKey threadKey = this.A02;
        boolean zA15 = threadKey != null ? threadKey.A15() : false;
        MigColorScheme migColorScheme = this.A04;
        C24072BZt c24072BZtA05 = C25503Bxf.A05(AbstractC22352AkD.A0M(new C24915BnU(migColorScheme, C22605AoO.A01(this, 16), zA15), c2h4A0V));
        c24072BZtA05.A2S(migColorScheme);
        C24072BZt.A07(c24072BZtA05, c2h4A0V, 2132021114);
        c24072BZtA05.A01.A0M = AbstractC480029j.A09(c2h4A0V, this.A06, 2132021113);
        c24072BZtA05.A01.A09 = C22538AnI.A00(c2h4A0V, this, 36);
        C24072BZt.A08(c24072BZtA05, C22540AnK.A01(this, 26));
        c24072BZtA05.A0s(16.0f);
        c2h4A0V.A00(c24072BZtA05.A2N());
        return AbstractC165607oQ.A0Y(new C25080Bq9(AbstractC165607oQ.A0b(C22540AnK.A01(this, 27)), C61682qx.A00(AbstractC165637oT.A0T(null, C0RG.A0D, "create-button"), C0RG.A0A, 0, jA06), EnumC112645Ps.A03, EnumC94054aj.A02, migColorScheme, AbstractC480029j.A08(c2h4A0V, 2132021112), null, AbstractC22353AkE.A1Z(AbstractC93744aC.A0r(this.A05))), c41681s6, c2h4A0V, c29xA0V);
    }
}
