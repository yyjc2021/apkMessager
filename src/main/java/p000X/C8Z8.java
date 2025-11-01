package p000X;

import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.8Z8 */
/* loaded from: classes5.dex */
public final class C8Z8 {
    /* JADX WARN: Removed duplicated region for block: B:29:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final InterfaceC36394HQt A00(Message message) {
        Object aei;
        C24750yX.A0G(message, 0);
        ThreadKey threadKey = message.A0V;
        if (threadKey == null) {
            aei = new AEI();
        } else if (threadKey.A1H()) {
            aei = C272118f.A01(67846);
        } else if (threadKey.A1F() || threadKey.A1C()) {
            aei = AbstractC29061Hl.A06(((C19p) C272118f.A01(66011)).A02(), 68273);
        }
        return (InterfaceC36394HQt) aei;
    }
}
