package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* renamed from: X.6X4 */
/* loaded from: classes4.dex */
public final class C6X4 implements InterfaceC876346d {
    public final List A01 = new LinkedList();
    public final C273418w A00 = C273518x.A00(131160);

    @Override // p000X.InterfaceC876346d
    public MMV getExtraFileFromWorkerThread(FbUserSession fbUserSession, File file) throws IOException {
        C24750yX.A0G(file, 1);
        List list = this.A01;
        if (list.isEmpty()) {
            return new LVO("No lifecycle events available");
        }
        PrintWriter printWriter = new PrintWriter(file);
        try {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                printWriter.println(AnonymousClass001.A0h(it));
            }
            printWriter.close();
            return LVP.A00;
        } finally {
        }
    }

    @Override // p000X.InterfaceC876346d
    public String getFilename() {
        return "thread_view_lifecycle_events.txt";
    }

    @Override // p000X.InterfaceC876346d
    public boolean getShouldSendSynchronously__DO_NOT_USE_OR_YOU_WILL_GET_FIRED() {
        return true;
    }

    @Override // p000X.InterfaceC876346d
    public String getTag() {
        return "ThreadLifecycle";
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
