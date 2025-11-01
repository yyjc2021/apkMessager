package p000X;

import androidx.fragment.app.FragmentActivity;
import com.facebook.messaging.professionalmode.businesstools.upsell.fullscreen.NeueNuxProfessionalModeBusinessToolsNuxFragment;
import com.facebook.messaging.professionalmode.businesstools.upsell.fullscreen.ProModeBusinessToolsAcceptanceBottomSheet;

/* renamed from: X.DPa, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28176DPa implements InterfaceC30121E9h {
    public final /* synthetic */ NeueNuxProfessionalModeBusinessToolsNuxFragment A00;
    public final /* synthetic */ ProModeBusinessToolsAcceptanceBottomSheet A01;

    public C28176DPa(NeueNuxProfessionalModeBusinessToolsNuxFragment neueNuxProfessionalModeBusinessToolsNuxFragment, ProModeBusinessToolsAcceptanceBottomSheet proModeBusinessToolsAcceptanceBottomSheet) {
        this.A01 = proModeBusinessToolsAcceptanceBottomSheet;
        this.A00 = neueNuxProfessionalModeBusinessToolsNuxFragment;
    }

    @Override // p000X.InterfaceC30121E9h
    public void BnH(C41681s6 c41681s6) {
        this.A01.A0z();
        NeueNuxProfessionalModeBusinessToolsNuxFragment neueNuxProfessionalModeBusinessToolsNuxFragment = this.A00;
        if (neueNuxProfessionalModeBusinessToolsNuxFragment.requireArguments().getBoolean("arg_nux_flow_active", true)) {
            neueNuxProfessionalModeBusinessToolsNuxFragment.A1e(null, null);
            return;
        }
        FragmentActivity activity = neueNuxProfessionalModeBusinessToolsNuxFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // p000X.InterfaceC30121E9h
    public void C12(C41681s6 c41681s6) {
        this.A01.A0z();
    }
}
