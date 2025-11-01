package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.service.model.NewMessageResult;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes7.dex */
public final class F58 extends AbstractC35722Gzq {
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        NewMessageResult newMessageResult = (NewMessageResult) bundle.getParcelable("newMessage");
        if (newMessageResult != null) {
            FbUserSession fbUserSession = this.A00;
            ((C101144ns) C1C7.A04(fbUserSession, 100319)).A0B(newMessageResult, -1L);
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putSerializable("broadcast_cause", EnumC114065Wr.MESSAGE_SENT_DELTA);
            ECF.A0e(this.A02).A08(bundleA0G, fbUserSession, newMessageResult.A01.A0V, "DeltaPageBlurredImageStatusDeltaHandler");
        }
    }
}
