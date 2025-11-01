package p000X;

import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.KeI, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43370KeI extends C0RQ implements Function0 {
    public final /* synthetic */ boolean $layeredDesign;
    public final /* synthetic */ long $sizeConstraints;
    public final /* synthetic */ C81583qW $this_RenderWithConstraints;
    public final /* synthetic */ List $userAccounts;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43370KeI(C81583qW c81583qW, List list, long j, boolean z) {
        super(0);
        this.$sizeConstraints = j;
        this.$layeredDesign = z;
        this.$userAccounts = list;
        this.$this_RenderWithConstraints = c81583qW;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0020  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        Integer num;
        int iA00 = C49502Gb.A00(this.$sizeConstraints);
        boolean z = this.$layeredDesign;
        int size = this.$userAccounts.size();
        InterfaceC44222Kt4 interfaceC44222Kt4A03 = AbstractC41986JtH.A03(this.$this_RenderWithConstraints);
        C24750yX.A0G(interfaceC44222Kt4A03, 3);
        if (iA00 == 0) {
            num = size == 1 ? C0RG.A01 : C0RG.A00;
        } else if (iA00 < 812) {
            if (iA00 < 667) {
                num = C0RG.A0C;
            }
        }
        int iIntValue = num.intValue();
        if (size != 1) {
            if (!z) {
                Integer num2 = (iIntValue == 0 || iIntValue == 1) ? C0RG.A01 : C0RG.A00;
                return new C39410Ioa(interfaceC44222Kt4A03, new JR2(null, num2), num2, C0RG.A0j, (-1.0f) * AbstractC41928Jrt.A00(interfaceC44222Kt4A03, C0RG.A0P), size, 3, Double.doubleToRawLongBits(55.0d), AbstractC165627oS.A0G(), AbstractC165617oR.A03());
            }
            if (iIntValue != 0) {
                Integer num3 = C0RG.A00;
                return new C39410Ioa(interfaceC44222Kt4A03, new JR2(AbstractC36437HSs.A0n(65.0d), num3), num3, C0RG.A0j, (-1.0f) * AbstractC41928Jrt.A00(interfaceC44222Kt4A03, C0RG.A0P) * 2.0f, size, 2, Double.doubleToRawLongBits(55.0d), AbstractC165627oS.A0B(), AbstractC165627oS.A0F());
            }
            Integer num4 = C0RG.A01;
            long jDoubleToRawLongBits = Double.doubleToRawLongBits(65.0d);
            return new C39410Ioa(interfaceC44222Kt4A03, new JR2(AbstractC22352AkD.A0f(jDoubleToRawLongBits), num4), C0RG.A00, C0RG.A0j, 2.0f * (-1.0f) * AbstractC41928Jrt.A00(interfaceC44222Kt4A03, C0RG.A0P), size, 2, jDoubleToRawLongBits, AbstractC165627oS.A0G(), AbstractC165617oR.A03());
        }
        if (!z) {
            if (iIntValue == 0) {
                long jA0D = AbstractC165627oS.A0D();
                long jA0O = AbstractC36437HSs.A0O();
                long jA07 = AbstractC22357AkI.A07();
                Integer num5 = C0RG.A01;
                JR2 jr2 = new JR2(null, num5);
                Integer num6 = C0RG.A15;
                long jA06 = AbstractC165617oR.A06();
                long jA0B = AbstractC165627oS.A0B();
                return new C39411Iob(interfaceC44222Kt4A03, jr2, num5, num6, C0RG.A0C, num5, jA0D, jA0O, jA07, jA06, jA0B, jA0B, AbstractC165627oS.A0F(), AbstractC165627oS.A0E());
            }
            long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(8.0d);
            if (iIntValue != 1) {
                long jA0C = AbstractC165627oS.A0C();
                long jA0A = AbstractC22357AkI.A0A();
                Integer num7 = C0RG.A00;
                return new C39411Iob(interfaceC44222Kt4A03, new JR2(null, num7), num7, C0RG.A0u, C0RG.A0C, num7, jDoubleToRawLongBits2, jA0C, jA0A, jDoubleToRawLongBits2, jDoubleToRawLongBits2, jDoubleToRawLongBits2, AbstractC165617oR.A04(), AbstractC165617oR.A06());
            }
            long jA05 = AbstractC165617oR.A05();
            long jA072 = AbstractC22357AkI.A07();
            Integer num8 = C0RG.A01;
            return new C39411Iob(interfaceC44222Kt4A03, new JR2(null, num8), num8, C0RG.A15, C0RG.A0C, num8, jDoubleToRawLongBits2, jA05, jA072, AbstractC165627oS.A0G(), jDoubleToRawLongBits2, jDoubleToRawLongBits2, AbstractC165617oR.A04(), AbstractC165617oR.A06());
        }
        if (iIntValue == 0) {
            long jA0D2 = AbstractC165627oS.A0D();
            long jA0O2 = AbstractC36437HSs.A0O();
            long jA073 = AbstractC22357AkI.A07();
            Integer num9 = C0RG.A01;
            JR2 jr22 = new JR2(AbstractC36437HSs.A0n(55.0d), num9);
            Integer num10 = C0RG.A15;
            long jA0F = AbstractC165627oS.A0F();
            long jA0B2 = AbstractC165627oS.A0B();
            return new C39411Iob(interfaceC44222Kt4A03, jr22, num9, num10, C0RG.A0C, num9, jA0D2, jA0O2, jA073, jA0F, jA0B2, jA0B2, jA0F, AbstractC165627oS.A0E());
        }
        long jDoubleToRawLongBits3 = Double.doubleToRawLongBits(8.0d);
        if (iIntValue == 1) {
            long jA052 = AbstractC165617oR.A05();
            long jA074 = AbstractC22357AkI.A07();
            Integer num11 = C0RG.A00;
            return new C39411Iob(interfaceC44222Kt4A03, new JR2(AbstractC36437HSs.A0n(55.0d), num11), num11, C0RG.A15, C0RG.A0C, num11, jDoubleToRawLongBits3, jA052, jA074, AbstractC165627oS.A0F(), jDoubleToRawLongBits3, jDoubleToRawLongBits3, AbstractC165617oR.A04(), jDoubleToRawLongBits3);
        }
        long jA0C2 = AbstractC165627oS.A0C();
        long jA0A2 = AbstractC22357AkI.A0A();
        Integer num12 = C0RG.A00;
        JR2 jr23 = new JR2(AbstractC36437HSs.A0n(55.0d), num12);
        Integer num13 = C0RG.A0j;
        long jA0H = AbstractC165627oS.A0H();
        long jA0F2 = AbstractC165627oS.A0F();
        return new C39411Iob(interfaceC44222Kt4A03, jr23, num12, num13, C0RG.A0Y, num12, jDoubleToRawLongBits3, jA0C2, jA0A2, jA0H, jA0F2, jA0F2, AbstractC165617oR.A04(), jA0F2);
    }
}
