package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import java.util.Map;

/* loaded from: classes7.dex */
public final class HF1 implements Runnable {
    public static final String __redex_internal_original_name = "MontageShareMessageSender$sendMessageToMontage$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ Message A01;
    public final /* synthetic */ NavigationTrigger A02;
    public final /* synthetic */ C32757Fay A03;
    public final /* synthetic */ Map A04;

    public HF1(FbUserSession fbUserSession, Message message, NavigationTrigger navigationTrigger, C32757Fay c32757Fay, Map map) {
        this.A03 = c32757Fay;
        this.A00 = fbUserSession;
        this.A01 = message;
        this.A02 = navigationTrigger;
        this.A04 = map;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x006e A[PHI: r8
      0x006e: PHI (r8v1 com.facebook.messaging.model.messages.Message) = 
      (r8v0 com.facebook.messaging.model.messages.Message)
      (r8v0 com.facebook.messaging.model.messages.Message)
      (r8v2 com.facebook.messaging.model.messages.Message)
     binds: [B:11:0x0044, B:13:0x004c, B:15:0x005c] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        C32757Fay c32757Fay = this.A03;
        GRQ grq = (GRQ) C273418w.A0D(c32757Fay.A02);
        FbUserSession fbUserSession = this.A00;
        Message message = this.A01;
        Message messageA00 = message;
        String str = message.A1b;
        if (str != null) {
            ((C57792iM) C1C7.A04(fbUserSession, 99542)).A02(str);
        }
        Fv8 fv8 = grq.A03;
        if (str != null && C24750yX.A0W("sent.", 1, str)) {
            fv8.A00.DBI("message_forward", AbstractC10760Rg.A0Z("incorrect copyMessageId: ", str));
        }
        C0M4 c0m4 = grq.A02;
        c0m4.get();
        if (!ThreadKey.A0p(message.A0V) || message.A18.isEmpty()) {
            GRQ.A01(fbUserSession, C5QV.A0Y, messageA00, grq, NavigationTrigger.A03("montage_message_forwarding"), "montage_message_forwarding");
        } else {
            c0m4.get();
            messageA00 = C34388GLh.A00(message);
            c0m4.get();
            if (!C34388GLh.A01(fbUserSession, messageA00)) {
            }
        }
        ((C1079354x) C273418w.A0D(c32757Fay.A03)).A03(message, this.A02, this.A04);
    }
}
