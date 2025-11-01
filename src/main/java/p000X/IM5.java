package p000X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* loaded from: classes8.dex */
public final class IM5 extends C1H4 {
    public EnumC40032Iyw A00;
    public CharSequence A01;
    public CharSequence A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        InterfaceC44803L6i interfaceC44803L6iA00 = C41837JqI.A00(AbstractC41986JtH.A02(c479229a));
        Drawable drawableA00 = AbstractC41132Jch.A00(c479229a, C43763Kkl.A00(c479229a, this, 17), new Object[]{this.A00});
        C29Y c29y = C29X.A02;
        IQY iqy = null;
        C29X c29xA0Z = AbstractC22362AkN.A0Z(null, AbstractC165607oQ.A0s(C0RG.A0G, 0, AbstractC22352AkD.A04(interfaceC44803L6iA00.DBW(EnumC40030Iyu.A1E))), 0, AbstractC165627oS.A0B());
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        long jA0D = AbstractC165627oS.A0D();
        Integer num = C0RG.A00;
        c2h4A0V.A00(new C25269BtP(drawableA00, ImageView.ScaleType.CENTER_INSIDE, AbstractC165647oU.A0P(null, num, 0, jA0D)));
        C29X c29xA01 = C61692qy.A01(C61682qx.A00(null, C0RG.A0E, 0, AbstractC165627oS.A0G()), num, C28u.CENTER, 1);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        CharSequence charSequence = this.A02;
        if (charSequence != null) {
            EnumC40028Iys enumC40028Iys = EnumC40028Iys.A0U;
            iqy = new IQY(null, null, EnumC65342xb.TEXT_START, null, EnumC40033Iyx.A06, enumC40028Iys, C39688ItG.A00(AbstractC165627oS.A0F()), charSequence, null, null, null, 0, 0, false);
        }
        c2h4A0V2.A00(iqy);
        CharSequence charSequence2 = this.A01;
        EnumC40028Iys enumC40028Iys2 = EnumC40028Iys.A0B;
        AbstractC165627oS.A1I(new IQY(null, null, EnumC65342xb.TEXT_START, null, EnumC40033Iyx.A06, enumC40028Iys2, C39688ItG.A00(AbstractC165627oS.A0F()), charSequence2, null, null, null, 0, 0, false), c41681s62, c2h4A0V2, c2h4A0V, c29xA01);
        return C2H5.A0Y(c41681s6, c2h4A0V, c29xA0Z);
    }
}
