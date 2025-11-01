package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.bugreporter.send.SendFailuresDataRecorder$SendFailureData;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import org.json.JSONObject;

/* renamed from: X.GcK */
/* loaded from: classes7.dex */
public final class C34608GcK implements InterfaceC876346d {
    @Override // p000X.InterfaceC876346d
    public MMV getExtraFileFromWorkerThread(FbUserSession fbUserSession, File file) throws IOException {
        C24750yX.A0I(fbUserSession, file);
        C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 100393);
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            C34096G4s c34096G4s = (C34096G4s) c29931LmA0L.get();
            PrintWriter printWriter = new PrintWriter(fileOutputStream);
            try {
                JSONObject jSONObjectA15 = AnonymousClass001.A15();
                List<SendFailuresDataRecorder$SendFailureData> list = c34096G4s.A05;
                C24750yX.A0F(list);
                int i = 0;
                for (SendFailuresDataRecorder$SendFailureData sendFailuresDataRecorder$SendFailureData : list) {
                    C104144ty c104144ty = c34096G4s.A03;
                    String str = sendFailuresDataRecorder$SendFailureData.offlineThreadingId;
                    ELR elr = c104144ty.A00;
                    C104194u3 c104194u3 = (C104194u3) (!ELR.A01(elr) ? null : (C34102G5i) elr.A03.get(str));
                    if (c104194u3 == null) {
                        c104194u3 = new C104194u3();
                        c104194u3.A00 = "";
                        c104194u3.A07 = -1L;
                        c104194u3.A00 = "Unknown";
                    }
                    String strValueOf = String.valueOf(i);
                    JSONObject jSONObjectA152 = AnonymousClass001.A15();
                    jSONObjectA152.put("thread_key", sendFailuresDataRecorder$SendFailureData.threadKey);
                    jSONObjectA152.put("offline_threading_id", sendFailuresDataRecorder$SendFailureData.offlineThreadingId);
                    jSONObjectA152.put(AbstractC76793hO.A00(645), sendFailuresDataRecorder$SendFailureData.sendChannel);
                    jSONObjectA152.put("error_type", sendFailuresDataRecorder$SendFailureData.errorType);
                    jSONObjectA152.put("error_number", sendFailuresDataRecorder$SendFailureData.errorNumber);
                    jSONObjectA152.put("error_timestamp", sendFailuresDataRecorder$SendFailureData.errorTimestamp);
                    jSONObjectA152.put(AbstractC93724aA.A00(1128), sendFailuresDataRecorder$SendFailureData.errorDetail);
                    jSONObjectA152.put("error_message", sendFailuresDataRecorder$SendFailureData.errorMessage);
                    jSONObjectA152.put("exception", sendFailuresDataRecorder$SendFailureData.originalException);
                    jSONObjectA152.put("message_type", c104194u3.A00);
                    jSONObjectA152.put(AbstractC50862Ofx.A00(11), c104194u3.A07);
                    jSONObjectA152.put("mqtt_attempts", c104194u3.A03);
                    jSONObjectA152.put("graph_attempts", c104194u3.A01);
                    jSONObjectA15.put(strValueOf, jSONObjectA152);
                    i++;
                }
                ECJ.A1E(printWriter, jSONObjectA15);
                printWriter.close();
                fileOutputStream.close();
                return LVP.A00;
            } finally {
            }
        } finally {
        }
    }

    @Override // p000X.InterfaceC876346d
    public String getFilename() {
        return "send_failures_json.txt";
    }

    @Override // p000X.InterfaceC876346d
    public boolean getShouldSendSynchronously__DO_NOT_USE_OR_YOU_WILL_GET_FIRED() {
        C1BN.A0A();
        return ECK.A1Y();
    }

    @Override // p000X.InterfaceC876346d
    public String getTag() {
        return "SendFailuresExtraFileProvider";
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
