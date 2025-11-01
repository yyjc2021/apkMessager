package p000X;

import android.content.Context;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.notify.replyreminder.plugins.replyreminderprocessor.impl.MessengerE2EEMessageReminderProcessorImplementation;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.push.constants.PushProperty;
import java.util.List;
import java.util.concurrent.Executor;

/* renamed from: X.H8s, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35954H8s implements C4LW {
    public final /* synthetic */ long A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ Context A02;
    public final /* synthetic */ ThreadKey A03;
    public final /* synthetic */ EnumC32484FMc A04;
    public final /* synthetic */ MessengerE2EEMessageReminderProcessorImplementation A05;
    public final /* synthetic */ PushProperty A06;
    public final /* synthetic */ C5Y9 A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ List A09;
    public final /* synthetic */ Executor A0A;

    public C35954H8s(Context context, ThreadKey threadKey, EnumC32484FMc enumC32484FMc, MessengerE2EEMessageReminderProcessorImplementation messengerE2EEMessageReminderProcessorImplementation, PushProperty pushProperty, C5Y9 c5y9, String str, List list, Executor executor, long j, long j2) {
        this.A05 = messengerE2EEMessageReminderProcessorImplementation;
        this.A07 = c5y9;
        this.A09 = list;
        this.A03 = threadKey;
        this.A00 = j;
        this.A06 = pushProperty;
        this.A04 = enumC32484FMc;
        this.A02 = context;
        this.A0A = executor;
        this.A01 = j2;
        this.A08 = str;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        MessengerE2EEMessageReminderProcessorImplementation messengerE2EEMessageReminderProcessorImplementation = this.A05;
        Context context = this.A02;
        C5Y9 c5y9 = this.A07;
        Executor executor = this.A0A;
        List list = this.A09;
        long j = this.A01;
        MessengerE2EEMessageReminderProcessorImplementation.A00(context, this.A03, this.A04, messengerE2EEMessageReminderProcessorImplementation, this.A06, c5y9, this.A08, list, executor, j, this.A00);
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        if (AnonymousClass001.A1U(obj)) {
            MessengerE2EEMessageReminderProcessorImplementation messengerE2EEMessageReminderProcessorImplementation = this.A05;
            Context context = this.A02;
            C5Y9 c5y9 = this.A07;
            Executor executor = this.A0A;
            List list = this.A09;
            long j = this.A01;
            MessengerE2EEMessageReminderProcessorImplementation.A00(context, this.A03, this.A04, messengerE2EEMessageReminderProcessorImplementation, this.A06, c5y9, this.A08, list, executor, j, this.A00);
            return;
        }
        C5Y9 c5y92 = this.A07;
        List list2 = this.A09;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c5y92.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new EDN(48, mailboxFutureImplA04, c5y92, list2), false);
        mailboxFutureImplA04.addResultCallback(AbstractC22358AkJ.A10(), ECr.A00(list2, 80));
        ((C5JT) AbstractC272018e.A05(100515)).A06(this.A03, "not_ongoing_conversation", String.valueOf(this.A00), String.valueOf(this.A04), this.A06.A0C, null);
    }
}
