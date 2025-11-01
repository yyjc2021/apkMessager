package p000X;

import android.os.Bundle;
import com.meta.foa.cds.bottomsheet.MsgCdsBottomSheetFragment;

/* renamed from: X.N6g */
/* loaded from: classes9.dex */
public abstract class AbstractC48466N6g {
    public static final MsgCdsBottomSheetFragment A00(Bundle bundle, EnumC46564MFr enumC46564MFr) {
        MsgCdsBottomSheetFragment msgCdsBottomSheetFragment = new MsgCdsBottomSheetFragment();
        bundle.putString("cds_platform", enumC46564MFr.name());
        msgCdsBottomSheetFragment.setArguments(bundle);
        return msgCdsBottomSheetFragment;
    }

    public static final void A01(Bundle bundle, C49946O5f c49946O5f, NH1 nh1, String str, String str2) {
        bundle.putBundle("foa_bottom_sheet_config", nh1.A00());
        Bundle bundleA0G = C18N.A0G();
        N4M.A01(bundleA0G, c49946O5f);
        bundle.putBundle("app_data_config", bundleA0G);
        if (str != null) {
            bundle.putString("app_id", str);
        }
        if (str2 != null) {
            bundle.putString("screen_id", str2);
        }
    }
}
