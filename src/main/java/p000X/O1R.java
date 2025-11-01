package p000X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.facebookpay.expresscheckout.handler.ECPHandler;
import com.facebookpay.offsite.models.message.GsonUtils;
import com.facebookpay.offsite.models.message.MessageHandler;
import com.facebookpay.offsite.models.message.MessageType$Companion;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes9.dex */
public abstract class O1R implements MessageHandler {
    public static final AtomicLong A07 = new AtomicLong(System.currentTimeMillis());
    public FragmentActivity A00;
    public MutableLiveData A01;
    public C47902MqC A02;
    public C47912MqN A03;
    public AbstractC46719MMz A04;
    public C0K4 A05;
    public C0K4 A06;

    @Override // com.facebookpay.offsite.models.message.MessageHandler
    public ECPHandler getEcpHandler() {
        return (ECPHandler) this.A06.getValue();
    }

    @Override // com.facebookpay.offsite.models.message.MessageHandler
    public void handleMessage(String str, String str2) {
        String str3;
        C24750yX.A0G(str, 0);
        byte[] bArrA1b = AbstractC44810L6p.A1b(str, 0);
        Charset charset = StandardCharsets.UTF_8;
        C24750yX.A0D(charset);
        String str4 = new String(bArrA1b, charset);
        GsonUtils gsonUtils = GsonUtils.INSTANCE;
        String messageType = gsonUtils.getMessageType(str4);
        int iHashCode = messageType.hashCode();
        if (iHashCode != -1184061039) {
            if (iHashCode == 654320949) {
                str3 = MessageType$Companion.CHECKOUT_EVENT_RESPONSE;
            } else if (iHashCode == 776789173) {
                str3 = MessageType$Companion.PAYMENT_EVENT_RESPONSE;
            }
            if (messageType.equals(str3)) {
                this.A01.postValue(str4);
                return;
            }
        } else if (messageType.equals(MessageType$Companion.INJECT)) {
            C47902MqC c47902MqC = this.A02;
            FragmentActivity activity = c47902MqC.A01.getActivity();
            if (activity != null) {
                activity.runOnUiThread(new O7Q(c47902MqC.A00));
                return;
            }
            return;
        }
        throw C18O.A0X("Unexpected message type ", gsonUtils.getMessageType(str4), " received");
    }
}
