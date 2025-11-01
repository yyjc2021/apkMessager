package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import org.json.JSONObject;

/* renamed from: X.GcM */
/* loaded from: classes7.dex */
public final class C34610GcM implements InterfaceC876346d {
    public final GQ7 A00 = (GQ7) C272118f.A01(100301);

    @Override // p000X.InterfaceC876346d
    public MMV getExtraFileFromWorkerThread(FbUserSession fbUserSession, File file) throws IOException {
        C24750yX.A0I(fbUserSession, file);
        JSONObject jSONObjectA02 = this.A00.A02(fbUserSession, EnumC28011By.A0Q);
        if (jSONObjectA02.length() == 0) {
            return new LVO("No montage db threads data available");
        }
        PrintWriter printWriter = new PrintWriter(file);
        try {
            printWriter.println(jSONObjectA02.toString());
            printWriter.close();
            return LVP.A00;
        } finally {
        }
    }

    @Override // p000X.InterfaceC876346d
    public String getFilename() {
        return "montage_db_threads_json.txt";
    }

    @Override // p000X.InterfaceC876346d
    public boolean getShouldSendSynchronously__DO_NOT_USE_OR_YOU_WILL_GET_FIRED() {
        C1BN.A0A();
        return ECK.A1Y();
    }

    @Override // p000X.InterfaceC876346d
    public String getTag() {
        return "MontageDbThreadsExtraFileProvider";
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
