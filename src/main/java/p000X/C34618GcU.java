package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadsCollection;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.GcU */
/* loaded from: classes7.dex */
public final class C34618GcU implements InterfaceC876346d {
    public final C0M4 A00 = C271818c.A00(100301);

    @Override // p000X.InterfaceC876346d
    public MMV getExtraFileFromWorkerThread(FbUserSession fbUserSession, File file) throws JSONException, IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        GQ7 gq7 = (GQ7) this.A00.get();
        ECH.A0I(fbUserSession).A00.get();
        JSONObject jSONObjectA01 = GQ7.A01(GQ7.A00(fbUserSession, gq7, ThreadsCollection.A03.A01));
        if (jSONObjectA01.length() == 0) {
            return new LVO("No pinned threads data available from cache");
        }
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            PrintWriter printWriter = new PrintWriter(fileOutputStream);
            try {
                ECJ.A1E(printWriter, jSONObjectA01);
                printWriter.close();
                fileOutputStream.close();
                return LVP.A00;
            } finally {
            }
        } catch (Throwable th) {
            try {
                fileOutputStream.close();
                throw th;
            } finally {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th);
            }
        }
    }

    @Override // p000X.InterfaceC876346d
    public String getFilename() {
        return "pinned_virtual_folder_cache_threads_json.txt";
    }

    @Override // p000X.InterfaceC876346d
    public boolean getShouldSendSynchronously__DO_NOT_USE_OR_YOU_WILL_GET_FIRED() {
        AbstractC93764aE.A0i();
        return ECK.A1Y();
    }

    @Override // p000X.InterfaceC876346d
    public String getTag() {
        return "VirtualFoldersPinnedCacheThreadsFileProvider";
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
