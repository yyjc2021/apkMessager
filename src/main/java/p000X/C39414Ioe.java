package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.litho.LithoView;
import java.util.Arrays;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ioe, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39414Ioe extends AbstractC37438Hqe {
    public static final String __redex_internal_original_name = "LoginFragment";

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        KKJ kkj;
        InterfaceC50855OfR interfaceC50855OfR;
        int iA02 = C0DX.A02(263635224);
        try {
            InterfaceC30062E6z interfaceC30062E6zA07 = A07();
            C0K4 c0k4 = this.A07;
            String str = (String) c0k4.getValue();
            if (str == null) {
                IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
                C0DX.A08(1611499715, iA02);
                throw illegalStateExceptionA0O;
            }
            C40301J8w c40301J8w = new C40301J8w();
            c40301J8w.A00 = str;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            HUP hupA00 = HUP.A00(interfaceC30062E6zA07, c40301J8w, 30);
            InterfaceC44164Ks8 interfaceC44164Ks8A08 = A08();
            if (!(interfaceC44164Ks8A08 instanceof KKJ) || (kkj = (KKJ) interfaceC44164Ks8A08) == null) {
                throw AnonymousClass001.A0P("No FoaCdsContainer found!");
            }
            C03R[] c03rArrA1b = AbstractC93754aD.A1b(C2Y9.A00(InterfaceC44222Kt4.class), new IFY(EnumC36988Hgc.A0E, kkj.A00.A05));
            InterfaceC44164Ks8 interfaceC44164Ks8A082 = A08();
            if (!(interfaceC44164Ks8A082 instanceof InterfaceC50855OfR) || (interfaceC50855OfR = (InterfaceC50855OfR) interfaceC44164Ks8A082) == null) {
                throw AnonymousClass001.A0P("No FoaContainer found!");
            }
            C41681s6 c41681s6A0I = AbstractC22357AkI.A0I(this);
            C03R[] c03rArr = (C03R[]) Arrays.copyOf(c03rArrA1b, 1);
            Arrays.copyOf(c03rArr, c03rArr.length);
            String str2 = (String) c0k4.getValue();
            if (str2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            interfaceC50855OfR.AUM(str2);
            AnonymousClass473 anonymousClass473A09 = A09();
            LithoView lithoViewA04 = LithoView.A04(AbstractC36437HSs.A0j(this), AbstractC41194Jdi.A00(this, AbstractC22352AkD.A0V((C1GB) new C22534AnD(35, hupA00, interfaceC50855OfR, c03rArrA1b, this, null).invoke(), AbstractC22356AkH.A1b(AnonymousClass473.class, anonymousClass473A09, C18N.A17(InterfaceC44164Ks8.class, interfaceC50855OfR)), null), c41681s6A0I));
            C0DX.A08(1470827814, iA02);
            return lithoViewA04;
        } catch (IllegalStateException e) {
            C18960nH.A0H(AbstractC37438Hqe.__redex_internal_original_name, "Props: null. Finishing all activities with the same affinity to avoid crash.", e);
            requireActivity().finishAffinity();
            C0DX.A08(-1898317725, iA02);
            return null;
        }
    }
}
