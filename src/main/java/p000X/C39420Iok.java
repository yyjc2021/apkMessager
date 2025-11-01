package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.litho.LithoView;
import java.io.IOException;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.Iok, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39420Iok extends AbstractC37438Hqe {
    public static final String __redex_internal_original_name = "MetaAiBottomSheetFragment";

    @Override // p000X.AbstractC37438Hqe
    public boolean A0C() {
        Function0 function0 = ((C42777KKy) A07()).A02;
        if (function0 != null) {
            return AbstractC165627oS.A1a(function0);
        }
        return false;
    }

    @Override // p000X.AbstractC37438Hqe, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws IOException {
        C42777KKy c42777KKy;
        int iA02 = C0DX.A02(-28332577);
        super.onCreate(bundle);
        InterfaceC44164Ks8 interfaceC44164Ks8A08 = A08();
        if (interfaceC44164Ks8A08 != null && (c42777KKy = (C42777KKy) ((InterfaceC30062E6z) this.A08.getValue())) != null) {
            c42777KKy.A04.invoke(interfaceC44164Ks8A08);
        }
        C0DX.A08(-771631803, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        IllegalStateException illegalStateExceptionA0P;
        int i;
        int iA02 = C0DX.A02(1251194180);
        C42777KKy c42777KKy = (C42777KKy) A07();
        InterfaceC44164Ks8 interfaceC44164Ks8A08 = A08();
        if (interfaceC44164Ks8A08 != null) {
            String str = (String) this.A07.getValue();
            if (str != null) {
                C40301J8w c40301J8w = new C40301J8w();
                c40301J8w.A00 = str;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C03R[] c03rArr = {C18N.A17(InterfaceC44164Ks8.class, interfaceC44164Ks8A08), C18N.A17(C40301J8w.class, c40301J8w), C18N.A17(AnonymousClass473.class, this.A09.getValue())};
                C43754Kkc c43754KkcA00 = C43754Kkc.A00(c42777KKy, interfaceC44164Ks8A08, 32);
                C2YA c2yaA0V = AbstractC22352AkD.A0V(AbstractC22352AkD.A0V((C1GB) c43754KkcA00.invoke(), AbstractC93754aD.A1b(JAC.class, AbstractC33121bL.A05("IMPLEMENTATION")), null), c03rArr, null);
                c42777KKy.A00.A00(requireContext());
                C41681s6 c41681s6A0I = AbstractC22357AkI.A0I(this);
                LithoView lithoViewA04 = LithoView.A04(c41681s6A0I, AbstractC41194Jdi.A00(this, c2yaA0V, c41681s6A0I));
                C0DX.A08(-494855052, iA02);
                return lithoViewA04;
            }
            illegalStateExceptionA0P = AnonymousClass001.A0O();
            i = -1903899540;
        } else {
            illegalStateExceptionA0P = AnonymousClass001.A0P("Container should not be null");
            i = 1579738449;
        }
        C0DX.A08(i, iA02);
        throw illegalStateExceptionA0P;
    }
}
