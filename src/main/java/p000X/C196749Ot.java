package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;

/* renamed from: X.9Ot, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C196749Ot extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC22008Ae5 A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A04;

    public C196749Ot() {
        super("OfferItemShareComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        String str = this.A04;
        String str2 = this.A03;
        MigColorScheme migColorScheme = this.A01;
        InterfaceC22008Ae5 interfaceC22008Ae5 = this.A02;
        C24750yX.A0G(c41681s6, 0);
        AnonymousClass837 anonymousClass837A05 = AnonymousClass835.A05(c41681s6);
        C24750yX.A0F(migColorScheme);
        anonymousClass837A05.A2R(migColorScheme);
        AnonymousClass835 anonymousClass835 = anonymousClass837A05.A01;
        anonymousClass835.A0P = str;
        anonymousClass835.A0O = str2;
        anonymousClass835.A0F = C83J.A00(EnumC34131dQ.A32, EnumC41021qm.A0H, C29V.A09);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (interfaceC22008Ae5 != null) {
            arrayListA0t.add(AnonymousClass833.A01(interfaceC22008Ae5, AbstractC165607oQ.A09(c41681s6).getString(2132032754)));
        }
        anonymousClass835.A0V = arrayListA0t;
        return anonymousClass837A05.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A00, this.A02, this.A03, this.A04};
    }
}
