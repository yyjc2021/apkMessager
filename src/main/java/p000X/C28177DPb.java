package p000X;

import androidx.fragment.app.FragmentActivity;
import com.facebook.litho.LithoView;
import com.facebook.messaging.neue.nux.NuxFragment;
import com.facebook.messaging.professionalmode.businesstools.upsell.ProModeBusinessToolsUpsellBottomSheet;
import com.facebook.messaging.professionalmode.businesstools.upsell.fullscreen.NeueNuxProfessionalModeBusinessToolsNuxFragment;
import com.facebook.messaging.professionalmode.businesstools.upsell.fullscreen.ProModeBusinessToolsAcceptanceBottomSheet;
import java.util.Map;

/* renamed from: X.DPb */
/* loaded from: classes6.dex */
public final class C28177DPb implements InterfaceC30121E9h {

    /* renamed from: $t */
    public final int f1266$t;
    public final Object A00;

    public C28177DPb(Object obj, int i) {
        this.f1266$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC30121E9h
    public void BnH(C41681s6 c41681s6) {
        switch (this.f1266$t) {
            case 0:
                ProModeBusinessToolsUpsellBottomSheet proModeBusinessToolsUpsellBottomSheet = (ProModeBusinessToolsUpsellBottomSheet) this.A00;
                proModeBusinessToolsUpsellBottomSheet.A1d().A11(((C27824D8e) AbstractC272018e.A05(82108)).A02(proModeBusinessToolsUpsellBottomSheet, proModeBusinessToolsUpsellBottomSheet.fbUserSession, c41681s6, proModeBusinessToolsUpsellBottomSheet.A01, proModeBusinessToolsUpsellBottomSheet.A1U(), "settings"));
                break;
            case 1:
                AbstractC22352AkD.A1Q(this.A00);
                break;
            default:
                NeueNuxProfessionalModeBusinessToolsNuxFragment neueNuxProfessionalModeBusinessToolsNuxFragment = (NeueNuxProfessionalModeBusinessToolsNuxFragment) this.A00;
                ProModeBusinessToolsAcceptanceBottomSheet proModeBusinessToolsAcceptanceBottomSheet = new ProModeBusinessToolsAcceptanceBottomSheet();
                proModeBusinessToolsAcceptanceBottomSheet.A00 = new C28176DPa(neueNuxProfessionalModeBusinessToolsNuxFragment, proModeBusinessToolsAcceptanceBottomSheet);
                C0X0 c0x0 = neueNuxProfessionalModeBusinessToolsNuxFragment.mFragmentManager;
                Map map = C08O.A03;
                proModeBusinessToolsAcceptanceBottomSheet.A0x(c0x0, AbstractC069208n.A01(ProModeBusinessToolsAcceptanceBottomSheet.class));
                break;
        }
    }

    @Override // p000X.InterfaceC30121E9h
    public void C12(C41681s6 c41681s6) {
        switch (this.f1266$t) {
            case 0:
                AbstractC22352AkD.A1Q(this.A00);
                break;
            case 1:
                ProModeBusinessToolsUpsellBottomSheet proModeBusinessToolsUpsellBottomSheet = (ProModeBusinessToolsUpsellBottomSheet) this.A00;
                LithoView lithoViewA1d = proModeBusinessToolsUpsellBottomSheet.A1d();
                AbstractC272018e.A05(82108);
                lithoViewA1d.A11(C27824D8e.A01(proModeBusinessToolsUpsellBottomSheet.fbUserSession, c41681s6, proModeBusinessToolsUpsellBottomSheet.A00, proModeBusinessToolsUpsellBottomSheet.A1U(), "settings"));
                break;
            default:
                NuxFragment nuxFragment = (NuxFragment) this.A00;
                if (!nuxFragment.requireArguments().getBoolean("arg_nux_flow_active", true)) {
                    FragmentActivity activity = nuxFragment.getActivity();
                    if (activity != null) {
                        activity.finish();
                        break;
                    }
                } else {
                    nuxFragment.A1e(null, null);
                    break;
                }
                break;
        }
    }
}
