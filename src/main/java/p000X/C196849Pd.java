package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Pd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C196849Pd extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC187048r6 A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C181488gO A03;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A04;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A05;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A06;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A07;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A08;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A09;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0A;

    public C196849Pd() {
        super("MessageAttachmentOverlayComponent");
        this.A05 = true;
        this.A06 = true;
        this.A07 = true;
        this.A08 = true;
        this.A09 = true;
        this.A0A = true;
    }

    public static C195259Iy A05(C41681s6 c41681s6) {
        C196849Pd c196849Pd = new C196849Pd();
        C195259Iy c195259Iy = new C195259Iy(c196849Pd, c41681s6, 0, 0);
        c195259Iy.A03 = new String[]{"content", "fbUserSession", "item", "theme"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(4);
        c195259Iy.A02 = bitSetA1D;
        c195259Iy.A01 = c196849Pd;
        c195259Iy.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c195259Iy;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x002d  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        boolean z;
        FbUserSession fbUserSession = this.A00;
        C1GB c1gb = this.A01;
        InterfaceC187048r6 interfaceC187048r6 = this.A02;
        C181488gO c181488gO = this.A03;
        boolean z2 = this.A09;
        boolean z3 = this.A07;
        boolean z4 = this.A08;
        boolean z5 = this.A05;
        boolean z6 = this.A06;
        boolean z7 = this.A04;
        boolean z8 = this.A0A;
        C24750yX.A0G(c41681s6, 0);
        C18Q.A0J(1, fbUserSession, c1gb, interfaceC187048r6, c181488gO);
        if (z2) {
            z = C2A7.A0H(c181488gO.A03);
        }
        return new C183448kE(fbUserSession, c1gb, interfaceC187048r6, EnumC179498c9.A03, c181488gO, null, z, z3, z4, z5, z6, z7, true, z8);
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Boolean.valueOf(this.A04), this.A01, this.A00, Boolean.valueOf(this.A05), Boolean.valueOf(this.A06), Boolean.valueOf(this.A07), Boolean.valueOf(this.A08), Boolean.valueOf(this.A09), this.A03, Boolean.valueOf(this.A0A), this.A02};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C196849Pd c196849Pd = (C196849Pd) super.makeShallowCopy();
        c196849Pd.A01 = AbstractC93754aD.A0R(c196849Pd.A01);
        return c196849Pd;
    }
}
