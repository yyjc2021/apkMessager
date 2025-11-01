package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.core.MsysFetchThreadOperation;
import com.facebook.messaging.service.model.FetchThreadResult;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;

/* renamed from: X.28P */
/* loaded from: classes2.dex */
public final class C28P implements InterfaceC76373fA {
    public final C273418w A00;
    public final C273418w A01;
    public final FbUserSession A02;

    public C28P(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A02 = fbUserSession;
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 16581);
        this.A00 = AbstractC29061Hl.A02(fbUserSession, 67236);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC76373fA
    public Message Az9(ThreadKey threadKey, String str) {
        Message message;
        MessagesCollection messagesCollection;
        ImmutableList immutableList;
        MsysFetchThreadOperation msysFetchThreadOperation;
        Message message2;
        if (!threadKey.A1T() && !ThreadKey.A0i(threadKey)) {
            C83303te c83303te = (C83303te) ((C30401Np) C273418w.A0D(this.A01)).A00.get();
            synchronized (c83303te.A01) {
                msysFetchThreadOperation = c83303te.A00;
            }
            if (msysFetchThreadOperation == null) {
                return null;
            }
            synchronized (msysFetchThreadOperation.A09) {
                message2 = (Message) msysFetchThreadOperation.A04.get(str);
            }
            return message2;
        }
        C83313tf c83313tf = (C83313tf) C273418w.A0D(this.A00);
        synchronized (c83313tf) {
            C83323tg c83323tgA00 = C83313tf.A00(threadKey, c83313tf);
            if (c83323tgA00 != null) {
                synchronized (c83323tgA00) {
                    C60P c60p = (C60P) c83323tgA00.A0Q.get();
                    message = null;
                    if (c60p != null && (messagesCollection = c60p.A01) != null && (immutableList = messagesCollection.A01) != null) {
                        Iterator<E> it = immutableList.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            if (str.equals(((Message) next).A1f)) {
                                message = next;
                                break;
                            }
                        }
                        message = message;
                    }
                }
            } else {
                message = null;
            }
        }
        return message;
    }

    @Override // p000X.InterfaceC76373fA
    public MessagesCollection BJ1(ThreadKey threadKey) {
        MessagesCollection messagesCollection;
        MessagesCollection messagesCollectionA02;
        if (!threadKey.A1T() && !ThreadKey.A0i(threadKey)) {
            MsysFetchThreadOperation msysFetchThreadOperationA01 = ((C30401Np) this.A01.A00.get()).A01(threadKey);
            if (msysFetchThreadOperationA01 == null) {
                return null;
            }
            synchronized (msysFetchThreadOperationA01) {
                FetchThreadResult fetchThreadResult = msysFetchThreadOperationA01.A01;
                messagesCollectionA02 = fetchThreadResult != null ? fetchThreadResult.A03 : MessagesCollection.A02(msysFetchThreadOperationA01.A07);
            }
            return messagesCollectionA02;
        }
        C83313tf c83313tf = (C83313tf) this.A00.A00.get();
        synchronized (c83313tf) {
            C83323tg c83323tgA00 = C83313tf.A00(threadKey, c83313tf);
            if (c83323tgA00 != null) {
                synchronized (c83323tgA00) {
                    C60P c60p = (C60P) c83323tgA00.A0Q.get();
                    messagesCollection = c60p != null ? c60p.A01 : null;
                }
            } else {
                messagesCollection = null;
            }
        }
        return messagesCollection;
    }

    @Override // p000X.InterfaceC76373fA
    public MessagesCollection BJ2(ThreadKey threadKey) {
        return null;
    }

    @Override // p000X.InterfaceC76373fA
    public boolean BZE(Message message) {
        throw AnonymousClass001.A0q("isMessageRead is not supported!");
    }
}
