package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.8AY, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8AY extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.COLOR)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_TEXT)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public CharSequence A02;

    public C8AY() {
        super("TombstoneMessageComponent");
        this.A01 = -1;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        CharSequence charSequence = this.A02;
        int i = this.A00;
        int i2 = this.A01;
        C24750yX.A0G(c41681s6, 0);
        C2IM c2imA05 = C2IK.A05(c41681s6, 0);
        c2imA05.A35(true);
        c2imA05.A1G(C01882._name_removed__res_0x7f190015);
        c2imA05.A1I(C01882._name_removed__res_0x7f190015);
        c2imA05.A21(AnonymousClass277.HORIZONTAL, C01882._name_removed__res_0x7f19002c);
        c2imA05.A21(AnonymousClass277.VERTICAL, 2132344837);
        c2imA05.A39(false);
        c2imA05.A34(charSequence);
        c2imA05.A2o(i);
        c2imA05.A36(false);
        c2imA05.A2s(i2 == -1 ? c41681s6.A0C.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190017) : 0);
        c2imA05.A2u(2);
        c2imA05.A31(EnumC49722Gy.A03);
        return c2imA05.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return C18O.A1a(this.A02, Integer.valueOf(this.A00), this.A01);
    }
}
