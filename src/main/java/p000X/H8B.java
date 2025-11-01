package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.base.Objects;

/* loaded from: classes7.dex */
public final class H8B implements C4LW {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ GK5 A01;

    public H8B(FbUserSession fbUserSession, GK5 gk5) {
        this.A01 = gk5;
        this.A00 = fbUserSession;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        OperationResult operationResult = (OperationResult) obj;
        if (!Objects.equal(operationResult != null ? operationResult.resultDataString : null, "ephemeral_media_view_state_updated") || operationResult == null) {
            return;
        }
        Object objA0C = operationResult.A0C("thread_key");
        if (objA0C == null) {
            throw new C36180HHt();
        }
        ThreadKey threadKey = (ThreadKey) objA0C;
        if (threadKey != null) {
            ((C1OF) C273418w.A0D(this.A01.A01)).A09(this.A00, threadKey, AnonymousClass001.A0Y(this));
        }
    }
}
