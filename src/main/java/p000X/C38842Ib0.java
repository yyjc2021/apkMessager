package p000X;

import android.os.Bundle;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.professionalservices.appointmentreminder.shared.AppointmentReminderExtensionParams;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ib0, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38842Ib0 extends AbstractC39202Ij8 {
    public ViewerContext A00;

    public static void A00(Message message, C38842Ib0 c38842Ib0) {
        InterfaceC22304AjR interfaceC22304AjR;
        C118265hN c118265hNBG0;
        I8V i8vBHs;
        I8K i8kA0w;
        TreeJNI treeJNIA0L;
        TreeJNI treeJNIA0L2;
        if (message == null || (interfaceC22304AjR = message.A09) == null || (c118265hNBG0 = interfaceC22304AjR.BG0()) == null || (i8vBHs = c118265hNBG0.BHs()) == null || (i8kA0w = i8vBHs.A0w()) == null || (treeJNIA0L = i8kA0w.A0L(1524250898, C58462jc.class, -1146141995)) == null || (treeJNIA0L2 = i8kA0w.A0L(-338933785, C58462jc.class, 2105074997)) == null) {
            return;
        }
        long timeValue = treeJNIA0L2.getTimeValue(109757538);
        ThreadKey threadKey = message.A0V;
        String strA0m = i8kA0w.A0m();
        String strA0t = i8kA0w.A0t(628709103);
        int intValue = treeJNIA0L.getIntValue(1381308429);
        AppointmentReminderExtensionParams appointmentReminderExtensionParams = new AppointmentReminderExtensionParams();
        appointmentReminderExtensionParams.A01 = timeValue;
        appointmentReminderExtensionParams.A02 = threadKey;
        appointmentReminderExtensionParams.A07 = true;
        appointmentReminderExtensionParams.A08 = false;
        appointmentReminderExtensionParams.A06 = strA0m;
        appointmentReminderExtensionParams.A03 = strA0t;
        appointmentReminderExtensionParams.A00 = intValue;
        appointmentReminderExtensionParams.A04 = null;
        appointmentReminderExtensionParams.A05 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Bundle bundleA0G = C18N.A0G();
        String strA00 = AbstractC93724aA.A00(502);
        bundleA0G.putParcelable(strA00, appointmentReminderExtensionParams);
        C209359xQ c209359xQ = new C209359xQ(bundleA0G, null, strA00);
        InterfaceC187018r0 interfaceC187018r0 = ((AbstractC39202Ij8) c38842Ib0).A00;
        if (interfaceC187018r0 != null) {
            interfaceC187018r0.Ch1(c38842Ib0, c209359xQ);
        }
    }

    public static boolean A01(Message message, C38842Ib0 c38842Ib0) {
        I8V i8vBHs;
        InterfaceC22304AjR interfaceC22304AjR;
        C118265hN c118265hNBG0;
        if (message == null || (interfaceC22304AjR = message.A09) == null || (c118265hNBG0 = interfaceC22304AjR.BG0()) == null || (i8vBHs = c118265hNBG0.BHs()) == null || i8vBHs.A0w() == null) {
            i8vBHs = null;
        }
        boolean z = false;
        if (i8vBHs != null) {
            I8K i8kA0w = i8vBHs.A0w();
            if (JEV.A00(i8kA0w) && (i8kA0w == null || ((EnumC40011Iya) i8kA0w.A0h(EnumC40011Iya.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1833804136)) == EnumC40011Iya.CONFIRMED)) {
                z = true;
                if (c38842Ib0.A00 != null) {
                    return !r0.mIsPageContext;
                }
            }
        }
        return z;
    }
}
