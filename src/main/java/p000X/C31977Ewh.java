package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.StringLocaleUtil;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebookpay.offsite.models.message.MessageAvailabilityResponseId$Companion;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Ewh */
/* loaded from: classes7.dex */
public final class C31977Ewh extends C1H4 {
    public final FbUserSession A00;
    public final AbstractC89334Eq A01;
    public final C52082Sn A02;
    public final InterfaceC44603KzN A03;
    public final EJ3 A04;
    public final C22648ApA A05;
    public final EDp A06;
    public final EnumC32435FKc A07;
    public final EAG A08;
    public final C23916BQt A09;
    public final InterfaceC36406HRg A0A;
    public final EE0 A0B;
    public final C31766EsG A0C;
    public final MigColorScheme A0D;
    public final InterfaceC36356HPh A0E;
    public final ImmutableList A0F;
    public final boolean A0G;

    public C31977Ewh(AbstractC89334Eq abstractC89334Eq, FbUserSession fbUserSession, C52082Sn c52082Sn, InterfaceC44603KzN interfaceC44603KzN, EJ3 ej3, C22648ApA c22648ApA, EDp eDp, EnumC32435FKc enumC32435FKc, EAG eag, C23916BQt c23916BQt, InterfaceC36406HRg interfaceC36406HRg, EE0 ee0, C31766EsG c31766EsG, MigColorScheme migColorScheme, InterfaceC36356HPh interfaceC36356HPh, ImmutableList immutableList, boolean z) {
        C24750yX.A0G(migColorScheme, 1);
        AbstractC22363AkO.A1V(ee0, enumC32435FKc, c31766EsG, interfaceC36406HRg, immutableList);
        AbstractC22362AkN.A1U(eDp, c52082Sn, interfaceC44603KzN);
        C24750yX.A0G(c22648ApA, 11);
        C24750yX.A0G(ej3, 12);
        C24750yX.A0G(fbUserSession, 14);
        C24750yX.A0G(c23916BQt, 16);
        C24750yX.A0G(eag, 17);
        this.A0D = migColorScheme;
        this.A0B = ee0;
        this.A07 = enumC32435FKc;
        this.A0C = c31766EsG;
        this.A0A = interfaceC36406HRg;
        this.A0F = immutableList;
        this.A06 = eDp;
        this.A02 = c52082Sn;
        this.A03 = interfaceC44603KzN;
        this.A01 = abstractC89334Eq;
        this.A05 = c22648ApA;
        this.A04 = ej3;
        this.A0G = z;
        this.A00 = fbUserSession;
        this.A0E = interfaceC36356HPh;
        this.A09 = c23916BQt;
        this.A08 = eag;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        String str;
        String str2;
        Object[] objArrA1a;
        String str3;
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C2Sd c2SdA05 = C2SV.A05(c41681s6A0N);
        c2SdA05.A2Y(this.A03);
        AbstractC22352AkD.A1I(c41681s6A0N);
        C32103Ez1 c32103Ez1 = new C32103Ez1();
        c32103Ez1.A00 = this.A00;
        MigColorScheme migColorScheme = this.A0D;
        c32103Ez1.A0A = migColorScheme;
        c32103Ez1.A09 = this.A0C;
        c32103Ez1.A07 = this.A0A;
        EE0 ee0 = this.A0B;
        c32103Ez1.A08 = ee0;
        c32103Ez1.A0B = this.A0E;
        EnumC32435FKc enumC32435FKc = this.A07;
        c32103Ez1.A04 = enumC32435FKc;
        ImmutableList immutableList = this.A0F;
        c32103Ez1.A0C = immutableList;
        EDp eDp = this.A06;
        c32103Ez1.A03 = eDp;
        c32103Ez1.A02 = this.A05;
        c32103Ez1.A01 = this.A04;
        c32103Ez1.A06 = this.A09;
        c32103Ez1.A05 = this.A08;
        c2SdA05.A2W(c32103Ez1);
        int iB7L = migColorScheme.B7L();
        C2SV c2sv = c2SdA05.A01;
        c2sv.A05 = iB7L;
        c2sv.A0P = Integer.valueOf(migColorScheme.AeB());
        c2SdA05.A2X(this.A02);
        c2SdA05.A2R(this.A01);
        boolean z = this.A0G;
        c2SdA05.A2a(z);
        boolean z2 = !immutableList.isEmpty();
        int iOrdinal = enumC32435FKc.ordinal();
        switch ((iOrdinal != 1 ? iOrdinal != 2 ? C0RG.A00 : C0RG.A0N : z2 ? C0RG.A0C : C0RG.A01).intValue()) {
            case 0:
                str = "LOADING";
                break;
            case 1:
                str = "LOADED_NO_INVENTORY";
                break;
            case 2:
                str = "LOADED_WITH_INVENTORY";
                break;
            default:
                str = MessageAvailabilityResponseId$Companion.NOT_AVAILABLE;
                break;
        }
        int iOrdinal2 = ee0.ordinal();
        switch ((iOrdinal2 != 1 ? iOrdinal2 != 2 ? C0RG.A00 : C0RG.A01 : C0RG.A0C).intValue()) {
            case 0:
                str2 = "LOADING";
                break;
            case 1:
                str2 = "LOADED_NO_INVENTORY";
                break;
            default:
                str2 = "LOADED_WITH_INVENTORY";
                break;
        }
        c2SdA05.A29(AbstractC10760Rg.A0Z(str, str2));
        AbstractC22355AkG.A1H(c2SdA05, new C29706Dwz(15, c479229a, this));
        if (!z) {
            C2SV c2svA2N = c2SdA05.A2N();
            C24750yX.A0F(c2svA2N);
            return c2svA2N;
        }
        if (immutableList.isEmpty()) {
            objArrA1a = new Object[]{AbstractC480029j.A08(c479229a, 2132022937)};
            str3 = "%s";
        } else {
            objArrA1a = AnonymousClass001.A1a(AbstractC480029j.A08(c479229a, 2132022937), immutableList.size());
            str3 = "%s (%d)";
        }
        String strA00 = StringLocaleUtil.A00(str3, objArrA1a);
        C2H4 c2h4A00 = C1GB.A00(c41681s6A0N);
        c2h4A00.A00(new C25126Bqt(null, migColorScheme, EnumC93924aW.A02, EnumC34121dP.A02, GwU.A00(eDp, 9), null, strA00, null, 0, true, false, false, true));
        return AbstractC165617oR.A0H(c2SdA05.A2N(), c41681s6A0N, c2h4A00);
    }
}
