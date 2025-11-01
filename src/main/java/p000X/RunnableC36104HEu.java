package p000X;

import com.facebook.locationsharing.core.models.LiveLocationSession;
import com.facebook.messaging.model.messages.Message;

/* renamed from: X.HEu, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36104HEu implements Runnable {
    public static final String __redex_internal_original_name = "MessengerLiveLocationSendingRepository$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ InterfaceC36417HRx A01;
    public final /* synthetic */ C34965GiI A02;
    public final /* synthetic */ Message A03;
    public final /* synthetic */ String A04;

    public RunnableC36104HEu(InterfaceC36417HRx interfaceC36417HRx, C34965GiI c34965GiI, Message message, String str, long j) {
        this.A02 = c34965GiI;
        this.A01 = interfaceC36417HRx;
        this.A00 = j;
        this.A04 = str;
        this.A03 = message;
    }

    @Override // java.lang.Runnable
    public void run() {
        InterfaceC36417HRx interfaceC36417HRx = this.A01;
        long j = this.A00;
        String str = this.A04;
        C2N6.A07(str, "groupishId");
        Message message = this.A03;
        C24750yX.A0G(message, 0);
        String strA0b = AbstractC10760Rg.A0b(message.A1f, message.A1q, ':');
        C2N6.A07(strA0b, "sessionId");
        interfaceC36417HRx.onSuccess(new LiveLocationSession(null, null, str, null, null, strA0b, "", 0, j, System.currentTimeMillis(), true));
    }
}
