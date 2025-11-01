package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import java.util.List;

/* loaded from: classes9.dex */
public abstract class NHF {
    public static final void A00(MHM mhm, NG9 ng9, BTP btp, List list) {
        C24750yX.A0G(btp, 1);
        Integer num = C0RG.A0N;
        C99544kt c99544ktA00 = AbstractC47035MbF.A00(ng9, num, C0RG.A07, C0RG.A01, num);
        AbstractC47037MbH.A00(ng9, c99544ktA00, btp);
        AbstractC47036MbG.A00(ng9, c99544ktA00, btp, null);
        AbstractC47038MbI.A00(c99544ktA00, btp);
        String string = list.toString();
        if (list.isEmpty()) {
            string = null;
        }
        c99544ktA00.A01("edited_fields", string);
        c99544ktA00.A01("selected_billing_address", mhm != null ? mhm.value : null);
        NG9.A01(ng9, c99544ktA00);
    }

    public static final void A01(NG9 ng9, BTK btk, BTP btp, Integer num) {
        C18P.A1I(btp, num);
        Integer num2 = C0RG.A00;
        C99544kt c99544ktA00 = AbstractC47035MbF.A00(ng9, num2, C0RG.A07, num2, num2);
        AbstractC47037MbH.A00(ng9, c99544ktA00, btp);
        AbstractC47036MbG.A00(ng9, c99544ktA00, btp, null);
        AbstractC47038MbI.A00(c99544ktA00, btp);
        AbstractC47039MbJ.A00(c99544ktA00, btk, null, null);
        c99544ktA00.A01("upsert_type", num.intValue() != 0 ? "edit" : "add_new");
        NG9.A01(ng9, c99544ktA00);
    }

    public static final void A02(NG9 ng9, BTP btp, Integer num) {
        String str;
        C24750yX.A0G(btp, 1);
        C99544kt c99544ktA00 = AbstractC47035MbF.A00(ng9, C0RG.A0Y, C0RG.A07, C0RG.A01, C0RG.A0N);
        AbstractC47037MbH.A00(ng9, c99544ktA00, btp);
        AbstractC47036MbG.A00(ng9, c99544ktA00, btp, null);
        AbstractC47038MbI.A00(c99544ktA00, btp);
        switch (num.intValue()) {
            case 1:
                str = "not_selected_in_hybrid_prompt";
                break;
            case 2:
                str = "swipe_down";
                break;
            case 3:
                str = "device_back_button";
                break;
            case 4:
                str = "tap_outside";
                break;
            case 5:
                str = "other";
                break;
            case 6:
                str = XplatRemoteAsset.UNKNOWN;
                break;
            case 7:
                str = "ui_back_button";
                break;
            default:
                str = "not_now_button";
                break;
        }
        c99544ktA00.A01("decline_method", str);
        NG9.A01(ng9, c99544ktA00);
    }
}
