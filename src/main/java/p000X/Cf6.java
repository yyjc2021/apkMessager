package p000X;

import android.os.Bundle;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.wellbeing.selfremediation.restrict.bottomsheet.RestrictUserBottomSheetFragment;
import com.facebook.messaging.wellbeing.selfremediation.restrict.bottomsheet.data.RestrictUserBottomSheetFragmentParams;
import com.facebook.messaging.wellbeing.selfremediation.restrict.bottomsheet.data.RestrictUserBottomSheetUserModel;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public abstract class Cf6 {
    public static final void A00(C0X0 c0x0, InterfaceC875145m interfaceC875145m, ThreadKey threadKey, FNA fna, EnumC32502FMu enumC32502FMu, E8M e8m, RestrictUserBottomSheetUserModel restrictUserBottomSheetUserModel, Long l) {
        C24750yX.A0J(restrictUserBottomSheetUserModel, fna);
        RestrictUserBottomSheetFragmentParams restrictUserBottomSheetFragmentParams = new RestrictUserBottomSheetFragmentParams();
        restrictUserBottomSheetFragmentParams.A03 = restrictUserBottomSheetUserModel;
        restrictUserBottomSheetFragmentParams.A01 = fna;
        restrictUserBottomSheetFragmentParams.A02 = enumC32502FMu;
        restrictUserBottomSheetFragmentParams.A00 = threadKey;
        restrictUserBottomSheetFragmentParams.A04 = l;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        RestrictUserBottomSheetFragment restrictUserBottomSheetFragment = new RestrictUserBottomSheetFragment();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("restrict_user_bottom_sheet_params_key", restrictUserBottomSheetFragmentParams);
        restrictUserBottomSheetFragment.setArguments(bundleA0G);
        if (interfaceC875145m != null) {
            restrictUserBottomSheetFragment.A00 = interfaceC875145m;
        }
        if (e8m != null) {
            restrictUserBottomSheetFragment.A01 = e8m;
        }
        if (c0x0 != null) {
            restrictUserBottomSheetFragment.A0x(c0x0, RestrictUserBottomSheetFragment.class.getName());
        } else if (interfaceC875145m != null) {
            interfaceC875145m.D9d(restrictUserBottomSheetFragment, "restrict_bottomsheet_fragment");
        }
    }
}
