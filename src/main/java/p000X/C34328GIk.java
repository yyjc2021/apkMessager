package p000X;

import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessageRepliedTo;

/* renamed from: X.GIk, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34328GIk {
    public Integer A00;
    public Integer A01;
    public String A02;
    public String A03;

    public static C34328GIk A00(Message message) {
        Integer numValueOf;
        int i;
        int iIntValue;
        C34328GIk c34328GIk = new C34328GIk();
        c34328GIk.A02 = message.A1t;
        MessageRepliedTo messageRepliedTo = message.A0G;
        if (messageRepliedTo != null) {
            c34328GIk.A03 = messageRepliedTo.A09;
            c34328GIk.A00 = 1;
            Integer num = message.A1Q;
            boolean z = false;
            if (num != null && ((iIntValue = num.intValue()) == 7 || iIntValue == 12 || iIntValue == 16 || iIntValue == 28)) {
                z = true;
            }
            if (Boolean.valueOf(z).booleanValue()) {
                c34328GIk.A00 = num;
            }
            numValueOf = Integer.valueOf(messageRepliedTo.A05.value);
        } else {
            String str = message.A1k;
            numValueOf = null;
            if (str == null) {
                String str2 = message.A1Y;
                if (str2 != null) {
                    c34328GIk.A03 = str2;
                    i = 17;
                }
                return c34328GIk;
            }
            c34328GIk.A03 = str;
            i = 2;
            c34328GIk.A00 = Integer.valueOf(i);
        }
        c34328GIk.A01 = numValueOf;
        return c34328GIk;
    }
}
