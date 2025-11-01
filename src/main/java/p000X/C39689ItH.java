package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.ItH */
/* loaded from: classes8.dex */
public final class C39689ItH extends AbstractC40142J2g {
    public final EnumC40032Iyw A00;
    public final EnumC40033Iyx A01;
    public final EnumC40033Iyx A02;
    public final EnumC40024Iyo A03;
    public final Integer A04;
    public final Integer A05;
    public final String A06;
    public final Function0 A07;
    public final boolean A08;
    public final EnumC40025Iyp A09;
    public final EnumC40029Iyt A0A;
    public final EnumC40029Iyt A0B;
    public final EnumC40030Iyu A0C;
    public final EnumC40030Iyu A0D;

    public C39689ItH(EnumC40032Iyw enumC40032Iyw, EnumC40033Iyx enumC40033Iyx, EnumC40033Iyx enumC40033Iyx2, EnumC40024Iyo enumC40024Iyo, EnumC40025Iyp enumC40025Iyp, EnumC40029Iyt enumC40029Iyt, EnumC40029Iyt enumC40029Iyt2, EnumC40030Iyu enumC40030Iyu, EnumC40030Iyu enumC40030Iyu2, Integer num, Integer num2, String str, Function0 function0, boolean z) {
        AbstractC165637oT.A1P(enumC40032Iyw, function0, enumC40033Iyx);
        AbstractC165617oR.A1W(enumC40033Iyx2, 5, num);
        C24750yX.A0G(num2, 14);
        super.A00 = enumC40025Iyp;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = enumC40032Iyw;
        this.A07 = function0;
        this.A06 = str;
        this.A01 = enumC40033Iyx;
        this.A02 = enumC40033Iyx2;
        this.A03 = enumC40024Iyo;
        this.A0D = enumC40030Iyu;
        this.A0C = enumC40030Iyu2;
        this.A0B = enumC40029Iyt;
        this.A0A = enumC40029Iyt2;
        this.A09 = enumC40025Iyp;
        this.A05 = num;
        this.A08 = z;
        this.A04 = num2;
    }

    public static final C29X A00(InterfaceC44803L6i interfaceC44803L6i, C39689ItH c39689ItH) {
        long jA04 = AbstractC22352AkD.A04(interfaceC44803L6i.DBW(EnumC40030Iyu.A1j));
        C29Y c29y = C29X.A02;
        C29X c29xA0K = AbstractC165637oT.A0K(AbstractC22362AkN.A0W(C61682qx.A00(null, C0RG.A0C, 0, AbstractC22352AkD.A04(interfaceC44803L6i.DAv(c39689ItH.A0A))), AbstractC165607oQ.A0s(C0RG.A1G, 0, AbstractC22352AkD.A04(interfaceC44803L6i.DBW(c39689ItH.A0D))), 0, jA04), AbstractC165607oQ.A0s(C0RG.A02, 0, AbstractC22352AkD.A04(interfaceC44803L6i.DBW(c39689ItH.A0C))), 0, jA04);
        long jA042 = AbstractC22352AkD.A04(interfaceC44803L6i.DBW(EnumC40030Iyu.A1h));
        C29X c29xA0M = AbstractC165637oT.A0M(c29xA0K, AbstractC22354AkF.A0o(0, jA042), 0, AbstractC22352AkD.A04(interfaceC44803L6i.DBW(EnumC40030Iyu.A1g)));
        EnumC40029Iyt enumC40029Iyt = c39689ItH.A0B;
        if (enumC40029Iyt == null) {
            return c29xA0M;
        }
        return c29xA0M.A00(C61682qx.A00(null, C0RG.A00, 0, AbstractC22352AkD.A04(interfaceC44803L6i.DAv(enumC40029Iyt))));
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C39689ItH) {
                C39689ItH c39689ItH = (C39689ItH) obj;
                if (this.A00 != c39689ItH.A00 || !C24750yX.areEqual(this.A07, c39689ItH.A07) || !C24750yX.areEqual(this.A06, c39689ItH.A06) || this.A01 != c39689ItH.A01 || this.A02 != c39689ItH.A02 || this.A03 != c39689ItH.A03 || this.A0D != c39689ItH.A0D || this.A0C != c39689ItH.A0C || this.A0B != c39689ItH.A0B || this.A0A != c39689ItH.A0A || this.A09 != c39689ItH.A09 || this.A05 != c39689ItH.A05 || this.A08 != c39689ItH.A08 || this.A04 != c39689ItH.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = AnonymousClass002.A03(this.A09, AnonymousClass002.A03(this.A0A, (AnonymousClass002.A03(this.A0C, AnonymousClass002.A03(this.A0D, AnonymousClass002.A03(this.A03, AnonymousClass002.A03(this.A02, AnonymousClass002.A03(this.A01, AnonymousClass001.A04(this.A06, AnonymousClass002.A03(this.A07, C18N.A06(this.A00)))))))) + AnonymousClass001.A00(this.A0B)) * 31));
        Integer num = this.A05;
        return AbstractC56782gY.A01(AbstractC36440HSv.A0A(num, AbstractC40519JHm.A00(num), iA03), this.A08) + AbstractC41127Jcc.A00(this.A04);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MetaAIIconButtonTextInputAddOnModel(iconName=");
        sbA0k.append(this.A00);
        sbA0k.append(", onClick=");
        sbA0k.append(this.A07);
        sbA0k.append(", accessibilityLabel=");
        sbA0k.append(this.A06);
        sbA0k.append(", buttonBackgroundColor=");
        sbA0k.append(this.A01);
        sbA0k.append(", iconTintColor=");
        sbA0k.append(this.A02);
        sbA0k.append(", cornerRadius=");
        sbA0k.append(this.A03);
        sbA0k.append(", paddingStart=");
        sbA0k.append(this.A0D);
        sbA0k.append(", paddingEnd=");
        sbA0k.append(this.A0C);
        sbA0k.append(", width=");
        sbA0k.append(this.A0B);
        sbA0k.append(", height=");
        sbA0k.append(this.A0A);
        sbA0k.append(", isContainedInTextInput=");
        sbA0k.append(this.A09);
        sbA0k.append(", visibilityRule=");
        Integer num = this.A05;
        sbA0k.append(num != null ? AbstractC40519JHm.A00(num) : StrictModeDI.empty);
        sbA0k.append(", isEnabled=");
        sbA0k.append(this.A08);
        sbA0k.append(", verticalAlignment=");
        return AbstractC22360AkL.A0t(AbstractC41127Jcc.A01(this.A04), sbA0k);
    }
}
