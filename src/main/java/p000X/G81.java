package p000X;

import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.Set;

/* loaded from: classes7.dex */
public final class G81 {
    public final Set A00;

    public G81() {
        Set setA0A = AbstractC272018e.A0A(329);
        C24750yX.A0C(setA0A);
        this.A00 = setA0A;
    }

    public final void A00(Message message) {
        for (C33913Fy2 c33913Fy2 : this.A00) {
            ThreadKey threadKey = message.A0V;
            if (threadKey != null && !AbstractC165607oQ.A1a(message.A10)) {
                ((C1738689x) C273418w.A0D(c33913Fy2.A00)).A03(threadKey);
            }
        }
    }
}
