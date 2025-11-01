package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.8i4 */
/* loaded from: classes5.dex */
public final class C182348i4 implements InterfaceC876346d {
    public final C0M4 A00 = new C271818c(131160);
    public final ConcurrentLinkedQueue A01;
    public final InterfaceC12750aj A02;
    public final InterfaceC12750aj A03;
    public final FbUserSession A04;

    public C182348i4(FbUserSession fbUserSession) {
        this.A04 = fbUserSession;
        Integer num = C1C7.A00;
        this.A02 = new C29931Lm(fbUserSession, 16671);
        this.A03 = new C29931Lm(fbUserSession, 49185);
        this.A01 = new ConcurrentLinkedQueue();
    }

    public static JSONObject A00(Message message, long j) throws JSONException {
        if (message == null) {
            return null;
        }
        JSONObject jSONObjectPut = AnonymousClass001.A15().put("recordTime", j).put("id", message.A1f).put("timestampMs", message.A05).put("sentTimestampMs", message.A04).put("senderInfo", message.A0L);
        ImmutableList immutableList = message.A10;
        JSONObject jSONObjectPut2 = jSONObjectPut.put("numAttachments", immutableList == null ? -1 : immutableList.size());
        ImmutableList immutableList2 = message.A19;
        return jSONObjectPut2.put("numShares", immutableList2 != null ? immutableList2.size() : -1).put("offlineThreadingId", message.A1q).put("isNonAuthoritative", message.A2C).put(AbstractC93724aA.A00(310), message.A02());
    }

    public void A01(Message message, EnumC182358i5 enumC182358i5) {
        if (message != null) {
            ThreadKey threadKey = message.A0V;
            if (threadKey == null) {
                C18960nH.A02(C182348i4.class, "Tried to track message without threadkey");
                return;
            }
            long jNow = ((InterfaceC17960lN) this.A00.get()).now();
            ConcurrentLinkedQueue concurrentLinkedQueue = this.A01;
            Iterator it = concurrentLinkedQueue.iterator();
            while (it.hasNext()) {
                C184538m7 c184538m7 = (C184538m7) it.next();
                if (Objects.equal(c184538m7.A00, threadKey)) {
                    c184538m7.A00(message, enumC182358i5, jNow);
                    it.remove();
                    concurrentLinkedQueue.add(c184538m7);
                    return;
                }
            }
            C184538m7 c184538m72 = new C184538m7(threadKey);
            c184538m72.A00(message, enumC182358i5, jNow);
            concurrentLinkedQueue.add(c184538m72);
            if (concurrentLinkedQueue.size() > 5) {
                concurrentLinkedQueue.remove();
            }
        }
    }

    @Override // p000X.InterfaceC876346d
    public MMV getExtraFileFromWorkerThread(FbUserSession fbUserSession, File file) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        long jA0D = C18P.A0D(this.A00);
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            PrintWriter printWriter = new PrintWriter(fileOutputStream);
            try {
                JSONObject jSONObjectA15 = AnonymousClass001.A15();
                Iterator it = this.A01.iterator();
                while (it.hasNext()) {
                    C184538m7 c184538m7 = (C184538m7) it.next();
                    JSONObject jSONObjectA152 = AnonymousClass001.A15();
                    Iterator itA10 = AnonymousClass001.A10(c184538m7.A01);
                    while (itA10.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                        C184548m8 c184548m8 = (C184548m8) entryA13.getValue();
                        jSONObjectA152.put(((EnumC182358i5) entryA13.getKey()).name(), A00(c184548m8.A01, c184548m8.A00));
                    }
                    ThreadKey threadKey = c184538m7.A00;
                    MessagesCollection messagesCollectionA04 = ((C36611i3) this.A02.get()).A04(threadKey);
                    jSONObjectA152.put("REPORT_TIME_CACHE", messagesCollectionA04 == null ? null : A00(messagesCollectionA04.A04(), jA0D));
                    MessagesCollection messagesCollection = ((C101054ni) this.A03.get()).A0G(threadKey, 1).A03;
                    jSONObjectA152.put("REPORT_TIME_DB", messagesCollection == null ? null : A00(messagesCollection.A04(), jA0D));
                    jSONObjectA15.put(threadKey.A0z(), jSONObjectA152);
                }
                printWriter.write(jSONObjectA15.toString());
                printWriter.close();
                fileOutputStream.close();
                return LVP.A00;
            } finally {
            }
        } catch (Throwable th) {
            try {
                fileOutputStream.close();
                throw th;
            } finally {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th);
            }
        }
    }

    @Override // p000X.InterfaceC876346d
    public String getFilename() {
        return "recent_messages_json.txt";
    }

    @Override // p000X.InterfaceC876346d
    public boolean getShouldSendSynchronously__DO_NOT_USE_OR_YOU_WILL_GET_FIRED() {
        return !C18N.A1X(C1CO.A08(), 36310581234958985L);
    }

    @Override // p000X.InterfaceC876346d
    public String getTag() {
        return "RecentMessagesTracker";
    }

    @Override // p000X.InterfaceC876346d
    public boolean isMemoryIntensive() {
        return false;
    }

    @Override // p000X.InterfaceC876346d
    public boolean isUserIdentifiable() {
        return false;
    }

    @Override // p000X.InterfaceC876346d
    public void prepareDataForWriting(FbUserSession fbUserSession) {
    }
}
