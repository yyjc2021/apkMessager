package p000X;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import com.meta.metaai.imagine.video.viewmodel.ImagineVideoViewModel;
import redex.C$StoreFenceHelper;

/* renamed from: X.IsM, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39632IsM extends AbstractC37436Hqc {
    public static final String __redex_internal_original_name = "ImagineVideoFragment";
    public C39010Iei A00;
    public final C0K4 A01;
    public final C0K4 A02;

    public C39632IsM() {
        C43760Kki c43760KkiA01 = C43760Kki.A01(this, 9);
        C43760Kki c43760KkiA012 = C43760Kki.A01(this, 6);
        Integer num = C0RG.A0C;
        C0K4 c0k4A00 = C43760Kki.A00(num, c43760KkiA012, 7);
        this.A02 = AbstractC22352AkD.A0C(C43760Kki.A01(c0k4A00, 8), c43760KkiA01, C43752Kka.A00(null, c0k4A00, 41), AbstractC93734aB.A1G(ImagineVideoViewModel.class));
        this.A01 = C43760Kki.A00(num, C43760Kki.A01(this, 4), 5);
    }

    public static final void A01(C39632IsM c39632IsM) {
        KKK kkkA0D = JHB.A00(c39632IsM).A0D();
        if (kkkA0D != null) {
            kkkA0D.A04(null);
        } else {
            JHB.A00(c39632IsM);
        }
    }

    public static final void A02(C39632IsM c39632IsM) {
        if (c39632IsM.getActivity() == null) {
            return;
        }
        C24750yX.A0G(c39632IsM.A03.getValue(), 1);
        throw C18O.A0T("No implementation bound to key: %s", new Object[]{"impl"});
    }

    @Override // p000X.AbstractC37436Hqc, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewOnCreateView;
        int i;
        int iA02 = C0DX.A02(174896241);
        C24750yX.A0G(layoutInflater, 0);
        if (JHB.A00(this).A09.getValue() == null) {
            C18960nH.A0E(__redex_internal_original_name, "User session not available.");
            A01(this);
            viewOnCreateView = AbstractC41938Js5.A01(requireContext(), this, AbstractC22352AkD.A0P(), EnumC39955Ixc.A03);
            i = -563854164;
        } else {
            viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
            i = -277217195;
        }
        C0DX.A08(i, iA02);
        return viewOnCreateView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int i;
        int iA02 = C0DX.A02(-500360813);
        super.onResume();
        FragmentActivity activity = getActivity();
        if (activity == null) {
            i = -1173804725;
        } else {
            Window window = activity.getWindow();
            if (window == null) {
                i = -1047903417;
            } else {
                KPS kps = new KPS(activity);
                boolean zA1W = C18O.A1W(JHB.A00(this).A0E(), EnumC39955Ixc.A03);
                int iAGo = kps.AGo(EnumC40033Iyx.A1i, zA1W);
                window.setStatusBarColor(iAGo);
                window.setNavigationBarColor(iAGo);
                if (zA1W) {
                    C11670Vf c11670Vf = new C11670Vf(window.getDecorView(), window);
                    c11670Vf.A02(false);
                    c11670Vf.A01(false);
                }
                AbstractC42681u7.A02(null, null, new C43332KdZ(this, window, null, iAGo, 10), LifecycleOwnerKt.getLifecycleScope(this), 3);
                i = -824203408;
            }
        }
        C0DX.A08(i, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        if (JHB.A00(this).A09.getValue() == null) {
            C18960nH.A0E(__redex_internal_original_name, "User session not available.");
            A01(this);
            return;
        }
        Context contextA0B = AbstractC93734aB.A0B(view);
        IntentFilter intentFilter = new IntentFilter(AbstractC10760Rg.A0Z(contextA0B.getPackageName(), ".NME_SUB_SUCCESS"));
        C43344Kdo c43344KdoA1M = AbstractC36435HSq.A1M(this.A02.getValue(), 20);
        C39010Iei c39010Iei = new C39010Iei(new InterfaceC09600Lq[0]);
        c39010Iei.A00 = c43344KdoA1M;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c39010Iei;
        AbstractC08530Ft.A05(c39010Iei, contextA0B, intentFilter, null, 4);
        requireActivity().B3B().A06(new C37352Hoa(this, 4), this);
        C43335Kdc.A04(this, LifecycleOwnerKt.getLifecycleScope(this), 43);
        C43335Kdc.A04(this, LifecycleOwnerKt.getLifecycleScope(this), 44);
        C43335Kdc.A04(this, LifecycleOwnerKt.getLifecycleScope(this), 45);
    }
}
