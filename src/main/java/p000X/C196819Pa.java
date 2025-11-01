package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Pa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C196819Pa extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A03;

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A04;

    public C196819Pa() {
        super("IconWithText");
    }

    public static C195039Ia A05(C41681s6 c41681s6) {
        C196819Pa c196819Pa = new C196819Pa();
        C195039Ia c195039Ia = new C195039Ia(c196819Pa, c41681s6, 0, 0);
        c195039Ia.A03 = new String[]{"fbUserSession", "text"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c195039Ia.A02 = bitSetA1D;
        c195039Ia.A00 = c196819Pa;
        c195039Ia.A01 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c195039Ia;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C1GB c1gb = this.A04;
        int i = this.A01;
        int i2 = this.A00;
        int i3 = this.A02;
        C24750yX.A0G(c41681s6, 0);
        C195059Ic c195059IcA05 = C197029Pv.A05(c41681s6, 0);
        c195059IcA05.A00.A02 = AbstractC165627oS.A0U(c1gb);
        c195059IcA05.A02.set(0);
        c195059IcA05.A00.A00 = i3;
        if (i != 0) {
            c195059IcA05.A00.A01 = ((C45801zo) C272118f.A01(67699)).A01(i, i2);
        }
        AbstractC88894Cm.A01(c195059IcA05.A02, c195059IcA05.A03);
        c195059IcA05.A0D();
        C197029Pv c197029Pv = c195059IcA05.A00;
        C24750yX.A0C(c197029Pv);
        return c197029Pv;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, Integer.valueOf(this.A00), Integer.valueOf(this.A01), Integer.valueOf(this.A02), AbstractC93734aB.A10(), this.A04};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C196819Pa c196819Pa = (C196819Pa) super.makeShallowCopy();
        c196819Pa.A04 = AbstractC93754aD.A0R(c196819Pa.A04);
        return c196819Pa;
    }
}
