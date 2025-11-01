package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.service.model.NewMessageResult;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.F5e */
/* loaded from: classes7.dex */
public final class C32199F5e extends F6Z {
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ThreadKey threadKey;
        NewMessageResult newMessageResult = (NewMessageResult) bundle.getParcelable("hidden_for_messenger_kids");
        if (newMessageResult != null) {
            FbUserSession fbUserSession = this.A00;
            ((C101144ns) C1C7.A04(fbUserSession, 100319)).A0B(newMessageResult, c34199GCc.A00);
            Message message = newMessageResult.A01;
            if (message == null || (threadKey = message.A0V) == null) {
                return;
            }
            C34589Gc0.A00(threadKey, ECK.A0c(fbUserSession));
        }
    }
}
