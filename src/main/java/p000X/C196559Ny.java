package p000X;

import android.graphics.Color;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.memories.model.MemoryViewModel;

/* renamed from: X.9Ny, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C196559Ny extends C1H4 {
    public static final int A01 = Color.parseColor("#E6CEECDE");
    public static final CallerContext A02 = CallerContext.A0B("MemoryViewerTemplatesRetroForeground");
    public MemoryViewModel A00;

    public static final C2RZ A05(InterfaceC881248q interfaceC881248q) {
        int i = A01;
        C29Y c29y = C29X.A02;
        C29X c29xA0J = AbstractC165637oT.A0J(C61682qx.A00(null, C0RG.A00, 0, Double.doubleToRawLongBits(30.0d)), 90.0d, 0);
        C51762Ra c51762RaA05 = C2RZ.A05(interfaceC881248q.AgU());
        c51762RaA05.A2P(i);
        AbstractC49322Fi.A00(c51762RaA05, c29xA0J);
        return c51762RaA05.A2N();
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        float f = r1.widthPixels / C18O.A08(c41681s6.A0C).density;
        C200399eH c200399eH = EnumC198219Yb.A03.imageConfig;
        MemoryViewModel memoryViewModel = this.A00;
        float f2 = (f * ((memoryViewModel.A0N ? c200399eH.A01 : c200399eH.A02) / 100.0f)) / memoryViewModel.A00;
        C29Y c29y = C29X.A02;
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(r4 + 90.0f);
        Integer num = C0RG.A00;
        C29X c29xA00 = C61682qx.A00(null, num, 0, jDoubleToRawLongBits);
        long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(f2 + 60.0f);
        Integer num2 = C0RG.A0C;
        C29X c29xA002 = C80U.A00(C61682qx.A00(C61692qy.A01(C61682qx.A00(c29xA00, num2, 0, jDoubleToRawLongBits2), C0RG.A0Y, C2GD.ABSOLUTE, 1), C0RG.A06, 0, AbstractC165627oS.A0G()), C0RG.A1O, C18O.A05(EnumC45451zD.A04));
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        long jDoubleToRawLongBits3 = Double.doubleToRawLongBits(90.0d);
        C29X c29xA003 = C61682qx.A00(null, num2, 0, jDoubleToRawLongBits3);
        long jDoubleToRawLongBits4 = Double.doubleToRawLongBits(30.0d);
        C29X c29xA004 = C61682qx.A00(C61692qy.A01(C61682qx.A00(c29xA003, num, 0, jDoubleToRawLongBits4), num, C28u.FLEX_START, 1), C0RG.A09, 0, jDoubleToRawLongBits4);
        Integer num3 = C0RG.A01;
        C29X c29xA005 = C61672qw.A00(c29xA004, num3, 50.0f, 2);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        AbstractC165627oS.A1H(A05(c2h4A0V2), c41681s62, c2h4A0V2, c2h4A0V, c29xA005);
        C29X c29xA006 = C61672qw.A00(AbstractC165637oT.A0M(C61682qx.A00(C61682qx.A00(null, num2, 0, jDoubleToRawLongBits3), num, 0, jDoubleToRawLongBits4), AbstractC165607oQ.A0t(num, C28u.FLEX_END, 1), 0, jDoubleToRawLongBits4), num3, 50.0f, 2);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        AbstractC165627oS.A1H(A05(c2h4A0V3), c41681s62, c2h4A0V3, c2h4A0V, c29xA006);
        return C2H5.A0A(c41681s6, c2h4A0V, c29xA002);
    }
}
