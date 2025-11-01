package p000X;

import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.typingattribution.TypingAttributionData;
import java.util.List;

/* renamed from: X.8gE */
/* loaded from: classes5.dex */
public final class C181398gE {
    /* JADX WARN: Removed duplicated region for block: B:65:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A00(C181248fy c181248fy) {
        String str;
        List list = c181248fy.A0B;
        ThreadSummary threadSummary = c181248fy.A03;
        C24750yX.A0G(list, 0);
        C24750yX.A0G(threadSummary, 1);
        if (!AbstractC77633j9.A00(threadSummary) && !list.isEmpty() && !C2P5.A0G(threadSummary)) {
            TypingAttributionData typingAttributionData = ((C201399h5) list.get(0)).A02;
            if (typingAttributionData != null) {
                String str2 = typingAttributionData.A02;
                if (str2 == null || str2.length() == 0) {
                    str = typingAttributionData.A03;
                    if (str != null) {
                    }
                } else {
                    str = str2;
                }
                if (str.equals("CANCEL")) {
                    if (typingAttributionData.A01 == -1) {
                        if (str2 == null || str2.length() == 0) {
                            str2 = typingAttributionData.A03;
                        }
                        InterfaceC22275Aiv interfaceC22275AivA00 = AbstractC203339kc.A00(str2);
                        if (interfaceC22275AivA00 == null || interfaceC22275AivA00.As4() == -1) {
                        }
                    }
                }
            }
        } else if (c181248fy.A08.isEmpty()) {
            return false;
        }
        return true;
    }
}
