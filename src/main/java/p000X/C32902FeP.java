package p000X;

import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.FeP */
/* loaded from: classes7.dex */
public final class C32902FeP {
    public int A00;
    public C34084G3x A01;
    public MessagesCollection A02;
    public String A03;

    public final void A00(HP8 hp8, ThreadKey threadKey) {
        G5r g5rA00;
        int i;
        MessagesCollection messagesCollection = this.A02;
        if (messagesCollection != null) {
            hp8.CCj(messagesCollection);
            return;
        }
        C34084G3x c34084G3x = this.A01;
        c34084G3x.A04.add(new C35172Glm(hp8, this, 0));
        String str = this.A03;
        if (str == null || (i = this.A00) <= 0) {
            g5rA00 = C34084G3x.A00(c34084G3x, threadKey);
        } else {
            g5rA00 = C34084G3x.A00(c34084G3x, threadKey);
            g5rA00.A00 = i;
            g5rA00.A07 = str;
        }
        c34084G3x.A03.A0K(new GKV(g5rA00));
    }
}
