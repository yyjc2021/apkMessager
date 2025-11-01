package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.BvD, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25351BvD extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C26967CmV A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A04;

    public C25351BvD() {
        super("ActiveStatusRadioButtonGroupLayout");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1, types: [X.5Cj, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v4, types: [X.5Ct] */
    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        ?? c109665Cj;
        C25531By7 c25531By7 = (C25531By7) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A01;
        MigColorScheme migColorScheme = this.A03;
        ImmutableList immutableList = this.A04;
        C26967CmV c26967CmV = this.A02;
        int i = c25531By7.A00;
        C18Q.A0W(fbUserSession, migColorScheme, immutableList);
        C24750yX.A0G(c26967CmV, 4);
        C27808D5i c27808D5i = new C27808D5i();
        c27808D5i.A01 = Integer.valueOf(i);
        C27808D5i.A00(c27808D5i, c41681s6, 4);
        int size = immutableList.size();
        for (int i2 = 0; i2 < size; i2++) {
            c27808D5i.A06(((InterfaceC30120E9g) immutableList.get(i2)).B3U(), Integer.valueOf(i2));
        }
        C26116CSn c26116CSnA01 = c27808D5i.A01();
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        ImmutableList immutableList2 = c26116CSnA01.A01;
        E89 e89 = c26116CSnA01.A00;
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        int size2 = immutableList2.size();
        for (int i3 = 0; i3 < size2; i3++) {
            C27312CsS c27312CsS = (C27312CsS) immutableList2.get(i3);
            C58H c58hA05 = C58G.A05(c41681s6);
            C24750yX.A0F(c27312CsS);
            Integer numB3V = ((InterfaceC30120E9g) immutableList.get(i3)).B3V();
            DRI dri = new DRI(7, c27312CsS, e89, c26967CmV, immutableList);
            C24750yX.A0G(c27312CsS, 0);
            boolean zA1Z = AbstractC22357AkI.A1Z(numB3V);
            DAl dAlA01 = DAl.A01();
            dAlA01.A07 = migColorScheme;
            if (numB3V != C0RG.A00) {
                c109665Cj = Cf0.A00(migColorScheme, c27312CsS.A03);
            } else {
                Integer num = C0RG.A01;
                C24750yX.A0G(num, 0);
                c109665Cj = new C109665Cj();
                c109665Cj.A00 = num;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            dAlA01.A03 = (E7D) c109665Cj;
            CharSequence charSequence = c27312CsS.A01;
            dAlA01.A08(charSequence);
            dAlA01.A06(C5Z0.A00(dri, null, migColorScheme, charSequence, null, "android.widget.RadioButton", zA1Z, c27312CsS.A03));
            InterfaceC163557ke interfaceC163557keA05 = dAlA01.A05();
            C24750yX.A0C(interfaceC163557keA05);
            c58hA05.A2P(interfaceC163557keA05);
            c26uA012.A2O(c58hA05);
            C18O.A13(c26uA012, EnumC45451zD.A09, AnonymousClass277.START);
        }
        AbstractC22352AkD.A1G(c26uA012, c26uA01);
        C18O.A13(c26uA01, EnumC45451zD.A09, AnonymousClass277.START);
        AbstractC165617oR.A1D(c26uA01, EnumC45451zD.A04);
        return c26uA01.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25531By7();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        ((C25531By7) abstractC64162vT).A00 = Integer.valueOf(this.A00).intValue();
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, Integer.valueOf(this.A00), this.A01, this.A04, this.A02};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
