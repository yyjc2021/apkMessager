package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import org.json.JSONObject;

/* renamed from: X.GcS */
/* loaded from: classes7.dex */
public final class C34616GcS implements InterfaceC876346d {
    public final C0M4 A00 = C271818c.A00(100301);

    @Override // p000X.InterfaceC876346d
    public MMV getExtraFileFromWorkerThread(FbUserSession fbUserSession, File file) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        JSONObject jSONObjectA02 = ((GQ7) this.A00.get()).A02(fbUserSession, EnumC28011By.A0M);
        if (jSONObjectA02.length() == 0) {
            return new LVO("No threads data available from database");
        }
        PrintWriter printWriterA17 = ECK.A17(file);
        try {
            ECJ.A1E(printWriterA17, jSONObjectA02);
            printWriterA17.close();
            return LVP.A00;
        } catch (Throwable th) {
            try {
                printWriterA17.close();
                throw th;
            } catch (Throwable th2) {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                throw th;
            }
        }
    }

    @Override // p000X.InterfaceC876346d
    public String getFilename() {
        return "inbox_db_threads_json.txt";
    }

    @Override // p000X.InterfaceC876346d
    public boolean getShouldSendSynchronously__DO_NOT_USE_OR_YOU_WILL_GET_FIRED() {
        AbstractC93764aE.A0i();
        return ECK.A1Y();
    }

    @Override // p000X.InterfaceC876346d
    public String getTag() {
        return "ThreadsDb";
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
