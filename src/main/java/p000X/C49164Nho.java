package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import java.io.File;
import java.io.IOException;

/* renamed from: X.Nho */
/* loaded from: classes9.dex */
public final class C49164Nho implements InterfaceC876346d {
    public final C47P A01 = AbstractC44812L6r.A0r();
    public final Context A00 = FbInjector.A00();

    @Override // p000X.InterfaceC876346d
    public MMV getExtraFileFromWorkerThread(FbUserSession fbUserSession, File file) throws IOException {
        C2L6 c2l6A01 = N4I.A01(this.A00);
        C47P c47p = this.A01;
        C38791m0 c38791m0 = c47p._serializationConfig;
        new C82973t2(c38791m0._defaultPrettyPrinter, c47p, c38791m0).A04(file, c2l6A01);
        return LVP.A00;
    }

    @Override // p000X.InterfaceC876346d
    public String getFilename() {
        return "accessibility.txt";
    }

    @Override // p000X.InterfaceC876346d
    public boolean getShouldSendSynchronously__DO_NOT_USE_OR_YOU_WILL_GET_FIRED() {
        return true;
    }

    @Override // p000X.InterfaceC876346d
    public String getTag() {
        return "AccessibilityActivity";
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
