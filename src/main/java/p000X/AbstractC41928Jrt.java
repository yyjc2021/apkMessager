package p000X;

import com.facebook.dsp.core.ColorData;

/* renamed from: X.Jrt, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41928Jrt {
    public static final float A00(InterfaceC44222Kt4 interfaceC44222Kt4, Integer num) {
        C24750yX.A0I(interfaceC44222Kt4, num);
        return S27.A00(A03(interfaceC44222Kt4)).DBZ(num);
    }

    public static final int A01(S2E s2e, InterfaceC44222Kt4 interfaceC44222Kt4) {
        C24750yX.A0I(interfaceC44222Kt4, s2e);
        ColorData colorDataAGp = S27.A00(A03(interfaceC44222Kt4)).AGp(s2e);
        if (colorDataAGp != null) {
            return interfaceC44222Kt4.BWM() ? colorDataAGp.A00 : colorDataAGp.A01;
        }
        return -1;
    }

    public static InterfaceC44598KzI A02(InterfaceC44222Kt4 interfaceC44222Kt4, Object obj, int i) {
        C24750yX.A0G(obj, i);
        return S27.A00(A03(interfaceC44222Kt4));
    }

    public static final EnumC36988Hgc A03(InterfaceC44222Kt4 interfaceC44222Kt4) {
        IFY ify;
        EnumC36988Hgc enumC36988Hgc;
        C24750yX.A0G(interfaceC44222Kt4, 0);
        return (!IFY.A00(0, interfaceC44222Kt4) || (ify = (IFY) interfaceC44222Kt4) == null || (enumC36988Hgc = (EnumC36988Hgc) ify.A00) == null) ? EnumC36988Hgc.A05 : enumC36988Hgc;
    }
}
