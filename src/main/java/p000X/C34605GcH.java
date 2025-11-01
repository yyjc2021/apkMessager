package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import org.json.JSONObject;

/* renamed from: X.GcH, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34605GcH implements InterfaceC876346d {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public Message A03;

    @Override // p000X.InterfaceC876346d
    public MMV getExtraFileFromWorkerThread(FbUserSession fbUserSession, File file) throws IOException {
        C24750yX.A0I(fbUserSession, file);
        PrintWriter printWriter = new PrintWriter(file);
        try {
            JSONObject jSONObjectA00 = ((C32923Feu) C273418w.A0D(this.A02)).A00(fbUserSession, this.A03);
            if (jSONObjectA00 != null) {
                ECJ.A1E(printWriter, jSONObjectA00);
            }
            printWriter.close();
            return LVP.A00;
        } finally {
        }
    }

    @Override // p000X.InterfaceC876346d
    public String getFilename() {
        return "message_send_fail_json.txt";
    }

    @Override // p000X.InterfaceC876346d
    public boolean getShouldSendSynchronously__DO_NOT_USE_OR_YOU_WILL_GET_FIRED() {
        return ECG.A1a(C1CO.A08(), 2342153590448325252L);
    }

    @Override // p000X.InterfaceC876346d
    public String getTag() {
        return "MessageSendFailedExtraData";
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
