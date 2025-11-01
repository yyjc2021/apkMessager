package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.GcZ */
/* loaded from: classes7.dex */
public final class C34623GcZ implements InterfaceC876346d {
    public final C0M4 A00 = C271818c.A00(99443);

    public static final C34623GcZ A00() {
        return new C34623GcZ();
    }

    @Override // p000X.InterfaceC876346d
    public MMV getExtraFileFromWorkerThread(FbUserSession fbUserSession, File file) throws JSONException, IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        JSONObject jSONObjectA00 = GI7.A00(Collections.unmodifiableCollection(((C48332Ba) ((GI7) this.A00.get()).A01.get()).A00.values()));
        PrintWriter printWriterA17 = ECK.A17(file);
        try {
            ECJ.A1E(printWriterA17, jSONObjectA00);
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
        return "users_cache_json.txt";
    }

    @Override // p000X.InterfaceC876346d
    public boolean getShouldSendSynchronously__DO_NOT_USE_OR_YOU_WILL_GET_FIRED() {
        AbstractC93764aE.A0i();
        return ECK.A1Y();
    }

    @Override // p000X.InterfaceC876346d
    public String getTag() {
        return "UsersCache";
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
