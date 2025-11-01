package p000X;

import android.content.Context;
import android.util.ArrayMap;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.share.SentShareAttachment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mci.TraceLogger;
import java.util.ArrayList;

/* renamed from: X.FgB */
/* loaded from: classes7.dex */
public final class C32967FgB {
    public Context A00;
    public C0M4 A01;

    public Integer A00(Message message) {
        int i;
        SentShareAttachment sentShareAttachment;
        ThreadKey threadKey = message.A0V;
        if (threadKey == null) {
            return null;
        }
        boolean zA15 = threadKey.A15();
        boolean z = C2A7.A0G(message) || C2A7.A0F(message) || (C2A7.A0c(message) && !C2A7.A0b(message)) || C2A7.A0E(message) || ((sentShareAttachment = message.A0S) != null && sentShareAttachment.A01 == FLS.A03);
        if (zA15) {
            i = 13;
            if (z) {
                i = 15;
            }
        } else {
            i = 1;
            if (z) {
                i = 4;
            }
        }
        return Integer.valueOf(i);
    }

    public String A01(Message message) {
        Integer numA00 = A00(message);
        if (numA00 == null) {
            return null;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ThreadKey threadKey = message.A0V;
        C18N.A1R(arrayListA0t, C5QO.A00(threadKey).intValue());
        C0M4 c0m4 = this.A01;
        C105094wT c105094wT = (C105094wT) c0m4.get();
        int iIntValue = numA00.intValue();
        String strA02 = c105094wT.A02(message.A1q, arrayListA0t, iIntValue);
        if (strA02 == null) {
            return strA02;
        }
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put(4L, Long.valueOf(threadKey != null ? threadKey.A01 : 0L));
        c0m4.get();
        TraceLogger.logWithLabeledTags(null, iIntValue, null, 2222, strA02, null, 0, C5QP.A01(this.A00, C0RG.A0Y), arrayMap, null);
        return strA02;
    }
}
