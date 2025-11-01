package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

@Deprecated
/* renamed from: X.Bul, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25323Bul extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public E8O A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A04;

    public C25323Bul() {
        super("MigBottomSheetContentComponent");
        this.A04 = true;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        MigColorScheme migColorScheme = this.A03;
        C1GB c1gb = this.A01;
        E8O e8o = this.A02;
        boolean z = this.A04;
        C24750yX.A0H(c41681s6, 0, migColorScheme);
        C25281Bti c25281Bti = null;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        if (z) {
            C25281Bti c25281Bti2 = new C25281Bti();
            BY8 by8 = new BY8(c25281Bti2, c41681s6, 0, 0);
            by8.A03 = new String[]{"colorScheme"};
            BitSet bitSetA1D = AbstractC93734aB.A1D(1);
            by8.A02 = bitSetA1D;
            by8.A01 = c25281Bti2;
            by8.A00 = c41681s6;
            bitSetA1D.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c25281Bti2.A00 = migColorScheme;
            bitSetA1D.set(0);
            AbstractC165617oR.A1G(by8, EnumC45451zD.A07);
            by8.A0G();
            AbstractC88894Cm.A05(by8.A02, by8.A03, 1);
            by8.A0D();
            c25281Bti = by8.A01;
        }
        c26uA01.A2P(c25281Bti);
        c26uA01.A2P(e8o != null ? e8o.AJi(c41681s6, migColorScheme) : null);
        c26uA01.A2P(c1gb);
        AbstractC165617oR.A1D(c26uA01, EnumC45451zD.A05);
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, this.A01, this.A00, this.A02, Boolean.valueOf(this.A04)};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C25323Bul c25323Bul = (C25323Bul) super.makeShallowCopy();
        c25323Bul.A01 = AbstractC93754aD.A0R(c25323Bul.A01);
        return c25323Bul;
    }
}
