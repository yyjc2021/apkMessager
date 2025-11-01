package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.1pX */
/* loaded from: classes2.dex */
public final class C40371pX implements InterfaceC876346d {
    public final InterfaceC17960lN A00;
    public final ConcurrentLinkedQueue A01;
    public final C0NH A02;
    public final InterfaceC90164Io A03;

    public C40371pX() {
        InterfaceC17960lN interfaceC17960lN = (InterfaceC17960lN) C272118f.A01(131160);
        C0NH c0nh = (C0NH) C272118f.A01(65727);
        this.A00 = interfaceC17960lN;
        this.A02 = c0nh;
        this.A01 = new ConcurrentLinkedQueue();
        this.A03 = C1CO.A08();
    }

    public void A00(String str, Integer num) {
        long jNow = this.A00.now();
        C125135un c125135un = new C125135un();
        c125135un.A00 = jNow;
        c125135un.A02 = str;
        c125135un.A01 = num;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ConcurrentLinkedQueue concurrentLinkedQueue = this.A01;
        concurrentLinkedQueue.add(c125135un);
        if (concurrentLinkedQueue.size() > 50) {
            concurrentLinkedQueue.remove();
        }
    }

    @Override // p000X.InterfaceC876346d
    public MMV getExtraFileFromWorkerThread(FbUserSession fbUserSession, File file) throws JSONException, IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        String strA00;
        try {
            JSONObject jSONObjectA15 = AnonymousClass001.A15();
            Iterator it = this.A01.iterator();
            int i = 1;
            while (it.hasNext()) {
                C125135un c125135un = (C125135un) it.next();
                if (this.A00.now() - c125135un.A00 <= 900000) {
                    switch (c125135un.A01.intValue()) {
                        case 1:
                            strA00 = "Recents Tab";
                            break;
                        case 2:
                            strA00 = "Call Tab";
                            break;
                        case 3:
                            strA00 = "Groups Tab";
                            break;
                        case 4:
                            strA00 = "People Tab";
                            break;
                        case 5:
                            strA00 = "Settings Tab";
                            break;
                        case 6:
                            strA00 = "Discover Tab";
                            break;
                        case 7:
                            strA00 = "Compose Message Flow";
                            break;
                        case 8:
                            strA00 = "Create Group Flow";
                            break;
                        case 9:
                            strA00 = "Invite Flow";
                            break;
                        case 10:
                            strA00 = "QuickCam";
                            break;
                        case 11:
                            strA00 = "Media Tray";
                            break;
                        case 12:
                            strA00 = "Media Picker";
                            break;
                        case 13:
                            strA00 = "Stickers";
                            break;
                        case 14:
                            strA00 = "Composer Long Press";
                            break;
                        case 15:
                            strA00 = "Lightweight Actions";
                            break;
                        case 16:
                            strA00 = "Voice Clips";
                            break;
                        case 17:
                            strA00 = "P2P";
                            break;
                        case 18:
                            strA00 = "Platform";
                            break;
                        case 19:
                            strA00 = "Like Button";
                            break;
                        case 20:
                            strA00 = "VoIP Call";
                            break;
                        case 21:
                            strA00 = "Thread Settings";
                            break;
                        case 22:
                            strA00 = "Mute Action";
                            break;
                        case 23:
                            strA00 = "Add Contact";
                            break;
                        case 24:
                            strA00 = AbstractC76793hO.A00(53);
                            break;
                        default:
                            strA00 = "Not Inspected";
                            break;
                    }
                    jSONObjectA15.put(String.valueOf(i), AnonymousClass001.A15().put("recordTime", c125135un.A00).put("category", strA00).put("operation", c125135un.A02));
                    i++;
                }
            }
            if (jSONObjectA15.length() == 0) {
                return new LVO("No recent operation events available");
            }
            PrintWriter printWriter = new PrintWriter(file);
            try {
                printWriter.write(jSONObjectA15.toString());
                printWriter.close();
                return LVP.A00;
            } catch (Throwable th) {
                try {
                    printWriter.close();
                } catch (Throwable th2) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                }
                throw th;
            }
        } catch (IOException e) {
            this.A02.softReport("BugReportOperationLogger", e);
            throw e;
        } catch (Exception e2) {
            this.A02.softReport("BugReportOperationLogger", e2);
            throw new IOException(e2);
        }
    }

    @Override // p000X.InterfaceC876346d
    public String getFilename() {
        return "bugreport_operation_json.txt";
    }

    @Override // p000X.InterfaceC876346d
    public boolean getShouldSendSynchronously__DO_NOT_USE_OR_YOU_WILL_GET_FIRED() {
        return !C18N.A1X(this.A03, 2342153590447145591L);
    }

    @Override // p000X.InterfaceC876346d
    public String getTag() {
        return "BugReportOperationLogger";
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
