package p000X;

import android.content.Context;
import com.facebook.acra.asyncbroadcastreceiver.AsyncBroadcastReceiverObserver;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.wellbeing.ixt.model.MessengerIXTDialogueInputType;
import java.util.Locale;

/* loaded from: classes9.dex */
public final class MXF {
    public C1Ae A00;
    public C273418w A01;
    public C5Rw A02;

    public final void A00(Context context, ThreadSummary threadSummary, Integer num) {
        C24750yX.A0G(num, 3);
        C48264MyG c48264MyG = (C48264MyG) C273418w.A0D(this.A01);
        String str = num == C0RG.A00 ? AsyncBroadcastReceiverObserver.RECEIVER : "sender";
        ThreadKey threadKey = threadSummary.A0i;
        EnumC77263iL enumC77263iLA00 = AbstractC77253iK.A00(threadKey);
        int iA00 = AbstractC33114FkD.A00(threadSummary);
        String strA0g = C18O.A0g(threadKey);
        long j = threadKey.A02;
        C24750yX.A0G(enumC77263iLA00, 3);
        if (AbstractC46744MNy.A00 != null) {
            Locale locale = Locale.ROOT;
            String strA1B = AbstractC93734aB.A1B(locale, "MESSENGER");
            C2N6.A07(strA1B, "location");
            C2N6.A07(strA0g, "threadId");
            long j2 = enumC77263iLA00.mValue;
            if (AbstractC46744MNy.A01 == null) {
                AbstractC46744MNy.A01 = new C47237Mek();
            }
            String strA1B2 = AbstractC93734aB.A1B(locale, "DIRECT_OPEN_UNSEND_NUX");
            C2N6.A07(strA1B2, "triggerEventType");
            String strA0e = C18O.A0e();
            C2N6.A07(strA0e, "triggerSessionId");
            c48264MyG.A00(context, new MessengerIXTDialogueInputType(strA1B, str, strA0g, strA1B2, strA0e, iA00, j, j2), 719983200);
            return;
        }
        if (AbstractC46744MNy.A00 == null) {
            AbstractC46744MNy.A00 = new C47237Mek();
        }
        Locale locale2 = Locale.ROOT;
        String strA1B3 = AbstractC93734aB.A1B(locale2, "MESSENGER");
        C2N6.A07(strA1B3, "location");
        C2N6.A07(strA0g, "threadId");
        long j22 = enumC77263iLA00.mValue;
        if (AbstractC46744MNy.A01 == null && AbstractC46744MNy.A01 == null) {
            AbstractC46744MNy.A01 = new C47237Mek();
        }
        String strA1B22 = AbstractC93734aB.A1B(locale2, "DIRECT_OPEN_UNSEND_NUX");
        C2N6.A07(strA1B22, "triggerEventType");
        String strA0e2 = C18O.A0e();
        C2N6.A07(strA0e2, "triggerSessionId");
        c48264MyG.A00(context, new MessengerIXTDialogueInputType(strA1B3, str, strA0g, strA1B22, strA0e2, iA00, j, j22), 719983200);
        return;
    }
}
