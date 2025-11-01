package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.charset.Charset;
import java.util.Map;
import org.json.JSONException;

/* renamed from: X.Nht */
/* loaded from: classes9.dex */
public final class C49169Nht implements InterfaceC876346d {
    public Map A00;
    public final C0M4 A01 = C271918d.A00(131558);

    @Override // p000X.InterfaceC876346d
    public synchronized MMV getExtraFileFromWorkerThread(FbUserSession fbUserSession, File file) {
        MMV lvo;
        Map map = this.A00;
        if (map == null || map.isEmpty()) {
            prepareDataForWriting(fbUserSession);
        }
        try {
            FileOutputStream fileOutputStreamA0b = AbstractC44810L6p.A0b(file);
            try {
                fileOutputStreamA0b.write(AbstractC47384MhF.A00(this.A00).toString().getBytes(Charset.forName("UTF-8")));
                lvo = LVP.A00;
                fileOutputStreamA0b.close();
            } catch (Throwable th) {
                try {
                    fileOutputStreamA0b.close();
                } catch (Throwable th2) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                }
                throw th;
            }
        } catch (JSONException unused) {
            lvo = new LVO("Failed to generate BigFoot JSON data");
        }
        return lvo;
    }

    @Override // p000X.InterfaceC876346d
    public String getFilename() {
        return "bigfoot.json";
    }

    @Override // p000X.InterfaceC876346d
    public boolean getShouldSendSynchronously__DO_NOT_USE_OR_YOU_WILL_GET_FIRED() {
        return true;
    }

    @Override // p000X.InterfaceC876346d
    public String getTag() {
        return "BigFoot";
    }

    @Override // p000X.InterfaceC876346d
    public boolean isMemoryIntensive() {
        return true;
    }

    @Override // p000X.InterfaceC876346d
    public boolean isUserIdentifiable() {
        return false;
    }

    @Override // p000X.InterfaceC876346d
    public synchronized void prepareDataForWriting(FbUserSession fbUserSession) {
        this.A00 = ((NF8) this.A01.get()).A00();
    }
}
