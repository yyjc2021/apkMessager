package p000X;

import android.view.View;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.wellbeing.safetyinterventionplatform.p119ui.bottomsheet.SafetyInterventionBottomSheetFragment;

/* renamed from: X.FqV, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33492FqV {
    public static final void A00(View.OnClickListener onClickListener, View.OnClickListener onClickListener2, View.OnClickListener onClickListener3, C0X0 c0x0, BTI bti, UserKey userKey, Integer num, Integer num2, Integer num3, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, boolean z, boolean z2) {
        String str9 = str7;
        C24750yX.A0G(c0x0, 0);
        C18Q.A0W(str, str2, str3);
        C24750yX.A0G(num3, 17);
        if (C0A8.A01(c0x0)) {
            if (str7 == null) {
                str9 = "";
            }
            C9AG c9ag = new C9AG(onClickListener, onClickListener2, onClickListener3, bti, userKey, num, num2, num3, str, str2, str3, str4, str5, str6, str9, str8, z, z2);
            SafetyInterventionBottomSheetFragment safetyInterventionBottomSheetFragment = new SafetyInterventionBottomSheetFragment();
            safetyInterventionBottomSheetFragment.A01 = c9ag;
            safetyInterventionBottomSheetFragment.A02 = str8;
            safetyInterventionBottomSheetFragment.A0x(c0x0, AbstractC93724aA.A00(275));
        }
    }
}
