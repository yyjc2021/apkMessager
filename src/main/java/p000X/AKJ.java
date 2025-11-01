package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.initparams.metadataprovider.threadviewsource.model.ThreadViewSourceMetadata;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadReopened;

/* loaded from: classes5.dex */
public final class AKJ implements InterfaceC30531Og {
    public final C273418w A00;
    public final ThreadKey A01;
    public final Context A02;
    public final FbUserSession A03;

    public AKJ(Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        C18Q.A0W(context, fbUserSession, threadKey);
        this.A02 = context;
        this.A03 = fbUserSession;
        this.A01 = threadKey;
        this.A00 = AbstractC29061Hl.A00(context, fbUserSession, 69484);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0I(interfaceC872644c, str);
        if (!str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadReopened")) {
            throw C18P.A0c(str);
        }
        OnThreadReopened onThreadReopened = (OnThreadReopened) interfaceC872644c;
        C24750yX.A0G(onThreadReopened, 0);
        ThreadViewSourceMetadata threadViewSourceMetadata = (ThreadViewSourceMetadata) onThreadReopened.A00.A00(ThreadViewSourceMetadata.A01);
        EnumC28021Bz enumC28021Bz = threadViewSourceMetadata != null ? threadViewSourceMetadata.A00 : null;
        C206769rK c206769rK = (C206769rK) C273418w.A0D(this.A00);
        ThreadKey threadKey = this.A01;
        C22408Al8 c22408Al8 = new C22408Al8(19, enumC28021Bz, c206769rK);
        if (C24750yX.areEqual(c206769rK.A01, threadKey)) {
            c22408Al8.invoke();
        }
    }
}
