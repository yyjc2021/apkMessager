package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

/* renamed from: X.Nhs, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49168Nhs implements InterfaceC876346d {
    public final C1ZI A00;
    public final C1ZH A01;

    public C49168Nhs() {
        C1ZH c1zh = (C1ZH) C272118f.A01(16645);
        this.A01 = c1zh;
        this.A00 = c1zh.A00(C18M.A00(1909));
    }

    @Override // p000X.InterfaceC876346d
    public MMV getExtraFileFromWorkerThread(FbUserSession fbUserSession, File file) throws IOException {
        C24750yX.A0I(fbUserSession, file);
        C1ZI c1zi = this.A00;
        c1zi.A02();
        ArrayList arrayListA01 = c1zi.A01();
        if (arrayListA01.isEmpty()) {
            return new LVO("No notification trace log files available");
        }
        AbstractC47371Mh1.A00(file, arrayListA01);
        return LVP.A00;
    }

    @Override // p000X.InterfaceC876346d
    public String getFilename() {
        return "notification_traces.txt";
    }

    @Override // p000X.InterfaceC876346d
    public /* synthetic */ boolean getShouldSendSynchronously__DO_NOT_USE_OR_YOU_WILL_GET_FIRED() {
        return false;
    }

    @Override // p000X.InterfaceC876346d
    public String getTag() {
        return "NotificationTraces";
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
