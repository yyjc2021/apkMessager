package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import java.io.File;
import java.io.IOException;

/* renamed from: X.Nhj, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49159Nhj implements InterfaceC876346d {
    @Override // p000X.InterfaceC876346d
    public MMV getExtraFileFromWorkerThread(FbUserSession fbUserSession, File file) throws IOException {
        C24750yX.A0I(fbUserSession, file);
        C0KJ.A01(file, AbstractC10760Rg.A0t("Sample bug report attachment data\nThis is an example of how to implement the BugReportExtraFileProvider interface\nUser ID: ", ((FbUserSessionImpl) fbUserSession).A02, "\nTimestamp: ", System.currentTimeMillis()), AnonymousClass062.A05);
        return LVP.A00;
    }

    @Override // p000X.InterfaceC876346d
    public String getFilename() {
        return "sample_attachment.txt";
    }

    @Override // p000X.InterfaceC876346d
    public boolean getShouldSendSynchronously__DO_NOT_USE_OR_YOU_WILL_GET_FIRED() {
        return false;
    }

    @Override // p000X.InterfaceC876346d
    public String getTag() {
        return "SampleProvider";
    }

    @Override // p000X.InterfaceC876346d
    public boolean isMemoryIntensive() {
        return false;
    }

    @Override // p000X.InterfaceC876346d
    public boolean isUserIdentifiable() {
        return true;
    }

    @Override // p000X.InterfaceC876346d
    public void prepareDataForWriting(FbUserSession fbUserSession) {
    }
}
