package p000X;

import com.facebook.messaging.accountswitch.model.MessengerAccountInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;

/* renamed from: X.GBp */
/* loaded from: classes7.dex */
public final class C34188GBp {
    public final C273418w A00 = C18N.A0L();

    public final ArrayList A00() {
        MessengerAccountInfo messengerAccountInfoA02;
        String str;
        String str2;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        synchronized (this) {
            Iterator itA10 = AnonymousClass001.A10(C273418w.A0B(this.A00).AmS(C30721Ph.A0E));
            while (itA10.hasNext()) {
                Object value = ((Map.Entry) C18N.A0o(itA10)).getValue();
                C24750yX.A0K(value, "null cannot be cast to non-null type kotlin.String");
                try {
                    messengerAccountInfoA02 = AbstractC85433yQ.A02((String) value);
                } catch (JSONException unused) {
                    messengerAccountInfoA02 = null;
                }
                if (messengerAccountInfoA02 != null && (str = messengerAccountInfoA02.A05) != null && str.length() != 0 && (str2 = messengerAccountInfoA02.A0A) != null && str2.length() != 0) {
                    arrayListA0t.add(messengerAccountInfoA02);
                }
            }
        }
        return arrayListA0t;
    }

    public final synchronized void A01() {
        C48c c48cA0A = C273418w.A0A(this.A00);
        c48cA0A.Cph(C30721Ph.A0E);
        c48cA0A.commitImmediately();
    }
}
