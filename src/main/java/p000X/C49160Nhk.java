package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphservice.interfaces.GraphQLService;
import java.io.File;

/* renamed from: X.Nhk */
/* loaded from: classes9.dex */
public final class C49160Nhk implements InterfaceC876346d {
    public final boolean A00 = C18N.A1X(AbstractC44812L6r.A0e(AbstractC93734aB.A0b()), 36314841840886622L);

    @Override // p000X.InterfaceC876346d
    public MMV getExtraFileFromWorkerThread(FbUserSession fbUserSession, File file) {
        C24750yX.A0I(fbUserSession, file);
        if (!this.A00) {
            return new LVO("GraphQL bug report integration disabled by MobileConfig");
        }
        ((GraphQLService) C1C7.A05(fbUserSession, 131257)).consumeBugReportToFile(file);
        return LVP.A00;
    }

    @Override // p000X.InterfaceC876346d
    public String getFilename() {
        return "graphql.flipper";
    }

    @Override // p000X.InterfaceC876346d
    public /* synthetic */ boolean getShouldSendSynchronously__DO_NOT_USE_OR_YOU_WILL_GET_FIRED() {
        return false;
    }

    @Override // p000X.InterfaceC876346d
    public String getTag() {
        return "GraphQLFlipperBugReportExport";
    }

    @Override // p000X.InterfaceC876346d
    public boolean isMemoryIntensive() {
        return true;
    }

    @Override // p000X.InterfaceC876346d
    public boolean isUserIdentifiable() {
        return false;
    }

    @Override // p000X.InterfaceC876346d
    public void prepareDataForWriting(FbUserSession fbUserSession) {
    }
}
