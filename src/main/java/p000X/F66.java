package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.service.model.DeleteMessagesResult;
import com.google.common.collect.ImmutableList;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes7.dex */
public final class F66 extends F6Z {
    public Context A00;
    public FbUserSession A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        DeleteMessagesResult deleteMessagesResult = (DeleteMessagesResult) bundle.getParcelable("deleteMessagesResult");
        if (deleteMessagesResult != null) {
            FbUserSession fbUserSession = this.A01;
            C101144ns c101144ns = (C101144ns) C1C7.A04(fbUserSession, 100319);
            c101144ns.A02(EnumC28011By.A0M, deleteMessagesResult);
            C34589Gc0 c34589Gc0A0c = ECK.A0c(fbUserSession);
            c34589Gc0A0c.A04(deleteMessagesResult);
            ThreadSummary threadSummaryA0o = ECF.A0o(bundle, "updatedInboxThreadForMontage");
            if (threadSummaryA0o != null) {
                c101144ns.A03.A0c(threadSummaryA0o);
                C34589Gc0.A00(threadSummaryA0o.A0i, c34589Gc0A0c);
            }
            ThreadKey threadKey = deleteMessagesResult.A00;
            ImmutableList immutableList = (ImmutableList) bundle.getSerializable("messagesRepliedToRemovedMessage");
            if (C0DB.A01(immutableList) || threadKey == null) {
                return;
            }
            ((C101144ns) C1C7.A04(fbUserSession, 100319)).A06(threadKey, immutableList, false);
        }
    }
}
