package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

/* renamed from: X.GcJ */
/* loaded from: classes7.dex */
public final class C34607GcJ implements InterfaceC876346d {
    @Override // p000X.InterfaceC876346d
    public MMV getExtraFileFromWorkerThread(FbUserSession fbUserSession, File file) throws IOException {
        ArrayList arrayList;
        ImmutableList immutableListA0d;
        ImmutableList immutableListA0d2;
        C24750yX.A0I(fbUserSession, file);
        Object objA05 = C1C7.A05(fbUserSession, 98459);
        C100454mZ c100454mZ = (C100454mZ) objA05;
        synchronized (objA05) {
            arrayList = c100454mZ.A03;
            immutableListA0d = C18N.A0d(arrayList);
        }
        if (immutableListA0d.isEmpty()) {
            return new LVO("No search debug events available");
        }
        PrintWriter printWriter = new PrintWriter(file);
        try {
            synchronized (objA05) {
                immutableListA0d2 = C18N.A0d(arrayList);
            }
            C4GG c4ggA0e = C18N.A0e(immutableListA0d2);
            while (c4ggA0e.hasNext()) {
                printWriter.write(AbstractC10760Rg.A0M(AnonymousClass001.A0h(c4ggA0e), '\n'));
            }
            printWriter.close();
            return LVP.A00;
        } finally {
        }
    }

    @Override // p000X.InterfaceC876346d
    public String getFilename() {
        return "search_events_debug.txt";
    }

    @Override // p000X.InterfaceC876346d
    public /* synthetic */ boolean getShouldSendSynchronously__DO_NOT_USE_OR_YOU_WILL_GET_FIRED() {
        return false;
    }

    @Override // p000X.InterfaceC876346d
    public String getTag() {
        return "MessagingSearchExtraFileProvider";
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
