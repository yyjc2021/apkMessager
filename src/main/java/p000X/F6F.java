package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.notify.type.NewMessageNotification;
import com.facebook.messaging.service.model.DeleteMessagesResult;
import com.facebook.messaging.service.model.NewMessageResult;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes7.dex */
public final class F6F extends F6Z {
    public Context A00;
    public FbUserSession A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;

    /* JADX WARN: Removed duplicated region for block: B:36:0x001f  */
    @Override // p000X.InterfaceC36357HPi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BQA(Bundle bundle, C34199GCc c34199GCc) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        boolean z;
        Message messageA0g;
        ThreadKey threadKey;
        C32393FEv c32393FEv = (C32393FEv) c34199GCc.A02;
        if (((C35847H4l) C32393FEv.A00(c32393FEv, 67)).shouldHideTombstone != null) {
            z = ((C35847H4l) C32393FEv.A00(c32393FEv, 67)).shouldHideTombstone.booleanValue() ? false : true;
        }
        FbUserSession fbUserSession = this.A01;
        C34589Gc0 c34589Gc0 = (C34589Gc0) C1C7.A04(fbUserSession, 100344);
        C101144ns c101144nsA0V = ECK.A0V(fbUserSession);
        if (z) {
            NewMessageResult newMessageResult = (NewMessageResult) bundle.getParcelable("unsent_message_result");
            if (newMessageResult == null || (threadKey = (messageA0g = newMessageResult.A01).A0V) == null) {
                return;
            }
            c101144nsA0V.A0B(newMessageResult, c34199GCc.A00);
            C34589Gc0.A00(threadKey, c34589Gc0);
        } else {
            C1C7.A04(fbUserSession, 100353);
            DeleteMessagesResult deleteMessagesResult = (DeleteMessagesResult) bundle.getParcelable("deleteMessagesResult");
            if (deleteMessagesResult == null) {
                return;
            }
            C35847H4l c35847H4l = (C35847H4l) C32393FEv.A00(c32393FEv, 67);
            C5QF c5qf = new C5QF();
            c5qf.A0D(c35847H4l.messageID);
            c5qf.A0V = ECJ.A0O(this.A07).A01(c35847H4l.threadKey);
            long jLongValue = c35847H4l.messageTimestamp.longValue();
            c5qf.A05 = jLongValue;
            c5qf.A04 = jLongValue;
            C79113lz c79113lzA0l = ECF.A0l();
            c79113lzA0l.A0A = UserKey.A00(c35847H4l.senderID);
            c79113lzA0l.A0E = null;
            c5qf.A0L = c79113lzA0l.A00();
            c5qf.A06 = c35847H4l.deletionTimestamp.longValue();
            ECH.A1O(c5qf, null);
            messageA0g = AbstractC93734aB.A0g(c5qf);
            c101144nsA0V.A02(EnumC28011By.A0M, deleteMessagesResult);
            c34589Gc0.A04(deleteMessagesResult);
        }
        ThreadKey threadKey2 = messageA0g.A0V;
        if (threadKey2 != null) {
            C45E c45e = (C45E) AbstractC272018e.A07(this.A00, 66317);
            NewMessageNotification newMessageNotificationA01 = ((C90254Jb) C1C7.A04(fbUserSession, 98374)).A01(messageA0g);
            c45e.AFi(messageA0g);
            c45e.BmW(newMessageNotificationA01);
        }
        ((C208639vl) this.A08.get()).A00(fbUserSession, messageA0g);
        ImmutableList immutableList = (ImmutableList) bundle.getSerializable("messages_replied_to_recalled_message");
        if (!C0DB.A00(immutableList) || threadKey2 == null) {
            return;
        }
        c101144nsA0V.A06(threadKey2, immutableList, z);
    }
}
