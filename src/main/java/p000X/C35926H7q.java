package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.service.model.FetchMessagesContextResult;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.H7q, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35926H7q implements InterfaceC878647k {
    public final /* synthetic */ long A00;
    public final /* synthetic */ ThreadKey A01;
    public final /* synthetic */ String A02;

    public C35926H7q(ThreadKey threadKey, String str, long j) {
        this.A02 = str;
        this.A00 = j;
        this.A01 = threadKey;
    }

    @Override // p000X.InterfaceC878647k
    public /* bridge */ /* synthetic */ ListenableFuture A8o(Object obj) throws ServiceException {
        OperationResult operationResult = (OperationResult) obj;
        if (operationResult == null) {
            throw AnonymousClass001.A0O();
        }
        FetchMessagesContextResult fetchMessagesContextResult = (FetchMessagesContextResult) operationResult.A09();
        MessagesCollection messagesCollection = fetchMessagesContextResult.A02;
        String str = this.A02;
        long j = this.A00;
        if (!C2A7.A10(messagesCollection, str, j)) {
            if (str != null && str.length() != 0) {
                String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("FETCH_MESSAGES_CONTEXT operation could not found message id: %s, in thread %s", str, this.A01);
                C24750yX.A0C(strLocaleSafe);
                throw ServiceException.A00(new FQ8(strLocaleSafe));
            }
            if (j > 0 && messagesCollection.A01.isEmpty()) {
                String strLocaleSafe2 = StringFormatUtil.formatStrLocaleSafe("FETCH_MESSAGES_CONTEXT operation could not find timestamp: %s, in thread %s", Long.valueOf(j), this.A01);
                C24750yX.A0C(strLocaleSafe2);
                throw ServiceException.A00(new FQ8(strLocaleSafe2));
            }
        }
        return new C1FJ(fetchMessagesContextResult);
    }
}
