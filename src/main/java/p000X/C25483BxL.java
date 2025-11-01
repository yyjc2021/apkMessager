package p000X;

import android.content.res.Resources;
import android.text.TextUtils;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.BxL, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25483BxL extends AbstractC63432tz {
    public static final InterfaceC44603KzN A0D = new C2SW().ACS();

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public AbstractC89334Eq A01;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A02;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A03;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A04;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A05;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A06;
    public C89744Gn A07;
    public C89744Gn A08;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C52082Sn A09;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC44603KzN A0A;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0B;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0C;

    public C25483BxL() {
        super("SearchCollectionComponent");
        this.A0A = A0D;
    }

    public static BWW A05(C41681s6 c41681s6) {
        C25483BxL c25483BxL = new C25483BxL();
        BWW bww = new BWW(c25483BxL, c41681s6, 0, 0);
        bww.A01 = c25483BxL;
        bww.A00 = c41681s6;
        return bww;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        c45111yWA00.A03(C53582a8.class, new C53582a8(262644498145293L));
        return c45111yWA00;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == 378110312) {
            C41681s6 c41681s6 = c89744Gn.A00.A00;
            String str = ((C26741Cio) obj).A00;
            if (c41681s6.A02 != null) {
                c41681s6.A0S(AbstractC22360AkL.A0S(str), "updateState:SearchCollectionComponent.updateSearchTerm");
                return null;
            }
        } else if (i == 853659239) {
            C41681s6 c41681s62 = c89744Gn.A00.A00;
            String str2 = ((C26741Cio) obj).A00;
            C89744Gn c89744Gn2 = (C89744Gn) c89744Gn.A03[0];
            if (c41681s62.A02 != null) {
                c41681s62.A0S(AbstractC165627oS.A0W(str2, 0), "updateState:SearchCollectionComponent.updateSearchTerm");
            }
            if (c89744Gn2 != null) {
                C26741Cio c26741Cio = new C26741Cio();
                c26741Cio.A00 = str2;
                c89744Gn2.A00(c26741Cio);
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        C1GB c1gb;
        AbstractC874845h abstractC874845h;
        C89744Gn c89744Gn;
        C25512Bxo c25512Bxo = (C25512Bxo) AbstractC165617oR.A0K(c41681s6);
        AbstractC89334Eq abstractC89334Eq = this.A01;
        boolean z = this.A0B;
        C1GB c1gb2 = this.A06;
        C1GB c1gb3 = this.A04;
        C1GB c1gb4 = this.A05;
        InterfaceC44603KzN interfaceC44603KzN = this.A0A;
        boolean z2 = this.A0C;
        C52082Sn c52082Sn = this.A09;
        int i = this.A00;
        C1GB c1gb5 = this.A02;
        C1GB c1gb6 = this.A03;
        String str = c25512Bxo.A00;
        C1GB c1gb7 = c41681s6.A02;
        if (c1gb7 == null || (c89744Gn = ((C25483BxL) c1gb7).A07) == null) {
            C38390IJn c38390IJnA05 = C38693IVi.A05(c41681s6);
            String string = AbstractC165607oQ.A09(c41681s6).getString(2132032692);
            C38693IVi c38693IVi = c38390IJnA05.A01;
            c38693IVi.A0S = string;
            c38693IVi.A0B = 1;
            c38390IJnA05.A01.A0P = c41681s6.A07(C25483BxL.class, "SearchCollectionComponent");
            C38390IJn.A06(c38390IJnA05);
            c38390IJnA05.A0D();
            c1gb = c38390IJnA05.A01;
        } else {
            C89744Gn c89744GnA07 = c41681s6.A07(C25483BxL.class, "SearchCollectionComponent");
            C26740Cin c26740Cin = new C26740Cin();
            c26740Cin.A00 = c89744GnA07;
            c1gb = (C1GB) c89744Gn.A00(c26740Cin);
        }
        C1GB c1gb8 = c41681s6.A02;
        C89744Gn c89744Gn2 = c1gb8 == null ? null : ((C25483BxL) c1gb8).A08;
        C2SV c2svA2N = null;
        if (c89744Gn2 != null) {
            C44101wk c44101wk = new C44101wk(c41681s6);
            C27094Col c27094Col = new C27094Col();
            c27094Col.A00 = c44101wk;
            c27094Col.A01 = str;
            abstractC874845h = (AbstractC874845h) c89744Gn2.A00(c27094Col);
        } else {
            abstractC874845h = null;
        }
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A0K();
        c26uA01.A2P(c1gb);
        if (c1gb5 == null) {
            c1gb5 = null;
            if (TextUtils.isEmpty(str)) {
                c1gb5 = c1gb6;
            }
        }
        c26uA01.A2P(c1gb5);
        if (abstractC874845h != null && !z2) {
            C2Sd c2SdA05 = C2SV.A05(c41681s6);
            c2SdA05.A2W(abstractC874845h);
            c2SdA05.A2R(abstractC89334Eq);
            c2SdA05.A2a(z);
            c2SdA05.A2P(null);
            c2SdA05.A2U(c1gb2);
            c2SdA05.A2S(c1gb3);
            c2SdA05.A2T(c1gb4);
            C2SV c2sv = c2SdA05.A01;
            c2sv.A0Z = false;
            c2SdA05.A0K();
            c2SdA05.A2Y(interfaceC44603KzN);
            c2sv.A0e = false;
            c2sv.A0U = false;
            c2SdA05.A2X(c52082Sn);
            c2sv.A02 = i;
            c2sv.A06 = i;
            c2svA2N = c2SdA05.A2N();
        }
        return AbstractC165607oQ.A0X(c26uA01, c2svA2N);
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25512Bxo();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        ((C25512Bxo) abstractC64162vT).A00 = "";
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        Boolean boolA0g = C18N.A0g();
        return new Object[]{boolA0g, this.A02, null, this.A03, Boolean.valueOf(this.A0B), this.A04, this.A05, this.A09, boolA0g, Integer.valueOf(this.A00), boolA0g, null, null, this.A06, this.A01, Boolean.valueOf(this.A0C), this.A0A, null, boolA0g};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C25483BxL c25483BxL = (C25483BxL) super.makeShallowCopy();
        c25483BxL.A02 = AbstractC22356AkH.A0L(c25483BxL.A02);
        c25483BxL.A03 = AbstractC22356AkH.A0L(c25483BxL.A03);
        c25483BxL.A04 = AbstractC22356AkH.A0L(c25483BxL.A04);
        c25483BxL.A05 = AbstractC22356AkH.A0L(c25483BxL.A05);
        C1GB c1gb = c25483BxL.A06;
        c25483BxL.A06 = c1gb != null ? c1gb.makeShallowCopy() : null;
        return c25483BxL;
    }
}
