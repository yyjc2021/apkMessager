package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.io.File;
import java.util.Map;
import java.util.TreeMap;

/* renamed from: X.Nhp */
/* loaded from: classes9.dex */
public final class C49165Nhp implements InterfaceC876346d {
    public final C273418w A00 = C273518x.A00(98421);
    public final Map A01 = AnonymousClass001.A0w();

    @Override // p000X.InterfaceC876346d
    public synchronized MMV getExtraFileFromWorkerThread(FbUserSession fbUserSession, File file) {
        MMV lvo;
        C24750yX.A0G(file, 1);
        Map map = this.A01;
        if (map.isEmpty()) {
            lvo = new LVO("No story viewer data available");
        } else {
            C47P c47p = (C47P) C273418w.A0D(this.A00);
            C38791m0 c38791m0 = c47p._serializationConfig;
            new C82973t2(c38791m0._defaultPrettyPrinter, c47p, c38791m0).A04(file, new TreeMap(map));
            lvo = LVP.A00;
        }
        return lvo;
    }

    @Override // p000X.InterfaceC876346d
    public String getFilename() {
        return "story_viewer_info.txt";
    }

    @Override // p000X.InterfaceC876346d
    public boolean getShouldSendSynchronously__DO_NOT_USE_OR_YOU_WILL_GET_FIRED() {
        return false;
    }

    @Override // p000X.InterfaceC876346d
    public String getTag() {
        return "StoryViewerBugReportFileProvider";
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
    public synchronized void prepareDataForWriting(FbUserSession fbUserSession) {
    }
}
