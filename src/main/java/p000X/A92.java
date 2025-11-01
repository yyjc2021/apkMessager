package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.io.File;

/* loaded from: classes5.dex */
public final class A92 implements InterfaceC876346d {
    public final GPU A00 = (GPU) C272118f.A01(100306);

    @Override // p000X.InterfaceC876346d
    public MMV getExtraFileFromWorkerThread(FbUserSession fbUserSession, File file) {
        C1C7.A04(fbUserSession, 164251);
        return new LVO("No uncommitted messages available to report");
    }

    @Override // p000X.InterfaceC876346d
    public String getFilename() {
        return "ui_uncommitted_messages_json.txt";
    }

    @Override // p000X.InterfaceC876346d
    public boolean getShouldSendSynchronously__DO_NOT_USE_OR_YOU_WILL_GET_FIRED() {
        AbstractC93764aE.A0i();
        return !C18N.A1X(C1CO.A08(), 2342153590447604348L);
    }

    @Override // p000X.InterfaceC876346d
    public String getTag() {
        return "UncommittedMessages";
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
