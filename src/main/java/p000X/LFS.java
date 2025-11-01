package p000X;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.base.fragment.AbstractNavigableFragment;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.business.informationidentify.activity.PIIActivity;
import com.facebook.messaging.neue.nux.messenger.NeueNuxContactImportFragment;
import com.facebook.runtimepermissions.RequestPermissionsConfig;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.base.Preconditions;

/* loaded from: classes9.dex */
public final class LFS implements InterfaceC36401HRb {

    /* renamed from: $t */
    public final int f2702$t;
    public final Object A00;

    public LFS(Object obj, int i) {
        this.f2702$t = i;
        this.A00 = obj;
    }

    public static void A00(C93934aX c93934aX, Object obj, int i) {
        c93934aX.A2V(new LFS(obj, i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC36401HRb
    public final void CcD() {
        String str;
        LDW ldw;
        switch (this.f2702$t) {
            case 0:
                LFR lfr = (LFR) this.A00;
                LD7 ld7 = lfr.A01;
                if (ld7 == null) {
                    str = ConstantsKt.DEVICE_ID_HOST;
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                InterfaceC875145m interfaceC875145mA02 = ld7.A02();
                C24750yX.A0K(interfaceC875145mA02, "null cannot be cast to non-null type com.facebook.contentviewmanager.MainContentViewManager");
                ldw = lfr;
                if (((C41161r5) interfaceC875145mA02).A07()) {
                    return;
                }
                ldw.mFragmentManager.A0v();
                return;
            case 1:
                LDW ldw2 = (LDW) this.A00;
                LD7 ld72 = ldw2.A04;
                if (ld72 == null) {
                    str = "bloksHost";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                C41161r5 c41161r5 = (C41161r5) ld72.A02();
                ldw = ldw2;
                if (c41161r5 != null) {
                    ldw = ldw2;
                    if (c41161r5.A07()) {
                        return;
                    }
                }
                ldw.mFragmentManager.A0v();
                return;
            case 2:
                C46193Lt3 c46193Lt3 = (C46193Lt3) this.A00;
                FragmentActivity activity = c46193Lt3.getActivity();
                if (activity != null) {
                    activity.onBackPressed();
                    C28051Cd c28051Cd = C46193Lt3.A0x;
                    NPK npkA0J = AbstractC44810L6p.A0J(c46193Lt3.A0S);
                    Preconditions.checkNotNull(c46193Lt3.A03);
                    EnumC46611MHt enumC46611MHt = EnumC46611MHt.A0C;
                    C62112rg c62112rgA01 = NPK.A01(npkA0J);
                    if (c62112rgA01.isSampled()) {
                        AbstractC44811L6q.A0x(c62112rgA01, enumC46611MHt.name);
                        return;
                    }
                    return;
                }
                return;
            case 3:
            case 6:
                ((AbstractC39182Ii6) this.A00).A0f();
                return;
            case 4:
                PIIActivity.A1C((PIIActivity) this.A00);
                return;
            case 5:
                ((C09Z) this.A00).A10();
                return;
            case 7:
                NeueNuxContactImportFragment neueNuxContactImportFragment = (NeueNuxContactImportFragment) this.A00;
                RequestPermissionsConfig requestPermissionsConfig = NeueNuxContactImportFragment.A0N;
                AbstractC44811L6q.A11(neueNuxContactImportFragment, neueNuxContactImportFragment.A05);
                AbstractC44813L6s.A19(AbstractC93754aD.A0K(), "friend_finder_legal_backpress", AbstractC47219MeS.A00(neueNuxContactImportFragment.A08));
                neueNuxContactImportFragment.A1e(null, "nux_contact_import_soft_back");
                return;
            case 8:
                ((FbFragmentActivity) this.A00).finish();
                return;
            case 9:
                C0X0 parentFragmentManager = ((Fragment) this.A00).getParentFragmentManager();
                Fragment fragmentA0a = parentFragmentManager.A0a(C46420Lzq.__redex_internal_original_name);
                if (fragmentA0a != null) {
                    AbstractC22359AkK.A1D(fragmentA0a, parentFragmentManager);
                    return;
                }
                return;
            case 10:
            case 11:
            case 12:
                InterfaceC50504OVv interfaceC50504OVv = ((AbstractNavigableFragment) this.A00).A01;
                if (interfaceC50504OVv != null) {
                    interfaceC50504OVv.COa();
                    return;
                }
                return;
            case 13:
                ((C09Z) this.A00).A0z();
                return;
            case 14:
                Fragment fragment = (Fragment) this.A00;
                CallerContext callerContext = LTN.A09;
                Activity activityA07 = AbstractC44812L6r.A07(fragment.getContext());
                if (activityA07 != null) {
                    activityA07.onBackPressed();
                    return;
                }
                return;
            default:
                return;
        }
    }
}
