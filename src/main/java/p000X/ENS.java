package p000X;

import com.facebook.messaging.accountswitch.model.MessengerAccountInfo;
import java.util.Collection;
import java.util.List;

/* loaded from: classes7.dex */
public final class ENS {
    public final C273418w A00 = C273518x.A00(98432);

    public final boolean A00(String str) {
        if (str != null && str.length() != 0) {
            List<MessengerAccountInfo> listAX6 = ((InterfaceC36412HRm) C273418w.A0D(this.A00)).AX6();
            if (!(listAX6 instanceof Collection) || !listAX6.isEmpty()) {
                for (MessengerAccountInfo messengerAccountInfo : listAX6) {
                    if (messengerAccountInfo.A0D && str.equals(messengerAccountInfo.A0A)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
