package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbtrace.FbTraceNode;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.notify.type.NewMessageNotification;
import com.facebook.messaging.service.model.DeleteMessagesResult;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gc0 */
/* loaded from: classes7.dex */
public final class C34589Gc0 implements C4H3 {
    public FbUserSession A00;
    public C0M4 A01;
    public C1OF A02;
    public Map A03;
    public Map A04;
    public Map A05;
    public Map A06;
    public Map A07;
    public Set A08;

    public static List A00(ThreadKey threadKey, C34589Gc0 c34589Gc0) {
        if (threadKey == null) {
            C18960nH.A0G("DeltaUiChangesCache", "Thread key is null");
            return AnonymousClass001.A0t();
        }
        Map map = c34589Gc0.A05;
        List list = (List) map.get(threadKey);
        if (list != null) {
            return list;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        map.put(threadKey, arrayListA0t);
        return arrayListA0t;
    }

    public void A01() {
        this.A03.clear();
        this.A05.clear();
        this.A08.clear();
        this.A06.clear();
        this.A04.clear();
        this.A07.clear();
    }

    public void A02(Message message, long j) {
        Map map = this.A07;
        ThreadKey threadKey = message.A0V;
        Bundle bundleA00 = C1OF.A00(FbTraceNode.A03, EnumC114065Wr.MESSAGE_SENT_DELTA, threadKey, -1L, j);
        bundleA00.putString("offline_threading_id", message.A1q);
        bundleA00.putLong("message_timestamp", message.A05);
        map.put(threadKey, bundleA00);
    }

    public void A03(ThreadKey threadKey, NewMessageNotification newMessageNotification) {
        List listA00 = A00(threadKey, this);
        if (!((C2AO) this.A01.get()).A0B()) {
            listA00.add(newMessageNotification);
        }
        this.A06.remove(threadKey);
        this.A04.remove(threadKey);
    }

    public void A04(DeleteMessagesResult deleteMessagesResult) {
        ThreadKey threadKey = deleteMessagesResult.A00;
        if (threadKey != null) {
            Map map = this.A03;
            C32716Fa1 c32716Fa1 = (C32716Fa1) map.get(threadKey);
            if (c32716Fa1 == null) {
                c32716Fa1 = new C32716Fa1();
                c32716Fa1.A01 = AnonymousClass001.A0t();
                c32716Fa1.A02 = AnonymousClass001.A0t();
                c32716Fa1.A03 = AnonymousClass001.A0x();
                c32716Fa1.A00 = threadKey;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                map.put(threadKey, c32716Fa1);
            }
            c32716Fa1.A01.addAll(deleteMessagesResult.A03);
            c32716Fa1.A02.addAll(deleteMessagesResult.A02.values());
            ThreadSummary threadSummary = deleteMessagesResult.A01;
            if (threadSummary != null) {
                c32716Fa1.A03.add(threadSummary.A0c);
            }
        }
    }

    @Override // p000X.C4H3
    public void AG0() {
        A01();
    }
}
