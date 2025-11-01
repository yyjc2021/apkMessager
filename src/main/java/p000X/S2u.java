package p000X;

import android.os.Handler;
import android.os.Message;
import com.facebook.chatheads.view.ChatHeadCloseTargetView;
import java.lang.ref.WeakReference;

/* loaded from: classes11.dex */
public final class S2u extends Handler {
    public WeakReference A00;

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        C56319S0n c56319S0n = (C56319S0n) this.A00.get();
        if (c56319S0n == null || message.what != 12) {
            return;
        }
        int i = C56319S0n.A1m;
        ChatHeadCloseTargetView chatHeadCloseTargetViewA0S = AbstractC56224RyX.A0S(c56319S0n);
        if (!chatHeadCloseTargetViewA0S.A04) {
            ChatHeadCloseTargetView.A00(chatHeadCloseTargetViewA0S);
        }
        ChatHeadCloseTargetView.A02(chatHeadCloseTargetViewA0S, chatHeadCloseTargetViewA0S.getWidth() / 2, 0.0f);
    }
}
