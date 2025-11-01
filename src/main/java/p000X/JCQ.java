package p000X;

import android.content.Context;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;

/* loaded from: classes8.dex */
public abstract class JCQ {
    public static final void A00(Context context, Integer num, int i) {
        Boolean bool;
        String str;
        C24750yX.A0G(num, 1);
        Object objBMb = C18P.A0W().BMb(AbstractC29191Ia.A0U);
        if ((objBMb instanceof Boolean) && (bool = (Boolean) objBMb) != null && bool.booleanValue()) {
            String str2 = i != 0 ? i != 1 ? i != 3 ? i != 4 ? i != 6 ? i != 25 ? i != 16 ? i != 17 ? i != 21 ? i != 22 ? OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID : "TOGGLE_OFF" : "TOGGLE_ON" : "REJECT" : "CONFIRM" : "DRAG_START" : "CONTEXT_CLICK" : "CLOCK_TICK" : "KEYBOARD_TAP" : "HAPTIC_FEEDBACK" : "LONG_PRESS";
            switch (num.intValue()) {
                case 0:
                    str = "Toggle On";
                    break;
                case 1:
                    str = "Toggle Off";
                    break;
                case 2:
                    str = "Drag to Dismiss";
                    break;
                case 3:
                    str = "Paginated Swipe";
                    break;
                case 4:
                    str = "Pull to Refresh";
                    break;
                case 5:
                    str = "Selection";
                    break;
                case 6:
                    str = "Long Press";
                    break;
                case 7:
                    str = "Drag Boundary";
                    break;
                case 8:
                    str = "Drag to Navigate";
                    break;
                case 9:
                    str = "Error";
                    break;
                case 10:
                    str = "Success";
                    break;
                case 11:
                    str = "Warning";
                    break;
                default:
                    str = "Non-FDS";
                    break;
            }
            AbstractC165607oQ.A1G(context, AbstractC10760Rg.A0x("Haptic Triggered - type: ", str, ", \n value: ", str2), 0);
        }
    }
}
