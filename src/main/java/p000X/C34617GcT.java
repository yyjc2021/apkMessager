package p000X;

import android.database.sqlite.SQLiteDatabase;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadMetadata;
import com.google.common.collect.ImmutableList;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.GcT */
/* loaded from: classes7.dex */
public final class C34617GcT implements InterfaceC876346d {
    public final C34379GKt A00 = (C34379GKt) C272118f.A01(100250);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC876346d
    public MMV getExtraFileFromWorkerThread(FbUserSession fbUserSession, File file) throws JSONException, IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        try {
            C34379GKt c34379GKt = this.A00;
            SQLiteDatabase sQLiteDatabaseA06 = AbstractC93764aE.A06(fbUserSession);
            String[] strArr = HRR.A01;
            ImmutableList immutableListA00 = C34379GKt.A00(sQLiteDatabaseA06.query("threads_metadata", strArr, null, null, null, null, null), c34379GKt, strArr);
            JSONObject jSONObjectA15 = AnonymousClass001.A15();
            for (int i = 0; i < immutableListA00.size(); i++) {
                ThreadMetadata threadMetadata = (ThreadMetadata) immutableListA00.get(i);
                C24750yX.A0G(threadMetadata, 0);
                LinkedHashMap linkedHashMapA10 = C18N.A10();
                linkedHashMapA10.put("threadKey", threadMetadata.A01);
                linkedHashMapA10.put("gameData", threadMetadata.A03);
                linkedHashMapA10.put("mentorshipData", threadMetadata.A02);
                linkedHashMapA10.put("canViewerCreateChats", Boolean.valueOf(threadMetadata.A04));
                linkedHashMapA10.put("messengerRoomsCount", Integer.valueOf(threadMetadata.A00));
                JSONObject jSONObjectA152 = AnonymousClass001.A15();
                Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
                while (itA10.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                    jSONObjectA152.put(AnonymousClass001.A0j(entryA13), entryA13.getValue());
                }
                jSONObjectA15.put(Integer.toString(i), jSONObjectA152);
            }
            if (jSONObjectA15.length() == 0) {
                return new LVO("No threads metadata available");
            }
            PrintWriter printWriter = new PrintWriter(file);
            try {
                ECJ.A1E(printWriter, jSONObjectA15);
                printWriter.close();
                return LVP.A00;
            } finally {
            }
        } catch (JSONException e) {
            C18960nH.A0K("ThreadsMetadataExtraFileProvider", "Couldn't create %s", e, "inbox_db_threads_metadata_json.txt");
            throw new IOException(e);
        }
    }

    @Override // p000X.InterfaceC876346d
    public String getFilename() {
        return "inbox_db_threads_metadata_json.txt";
    }

    @Override // p000X.InterfaceC876346d
    public boolean getShouldSendSynchronously__DO_NOT_USE_OR_YOU_WILL_GET_FIRED() {
        AbstractC93764aE.A0i();
        return ECK.A1Y();
    }

    @Override // p000X.InterfaceC876346d
    public String getTag() {
        return "ThreadsMetadata";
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
