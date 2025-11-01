package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.GcP */
/* loaded from: classes7.dex */
public final class C34613GcP implements InterfaceC876346d {
    public final C0M4 A00 = C271818c.A00(49187);

    @Override // p000X.InterfaceC876346d
    public MMV getExtraFileFromWorkerThread(FbUserSession fbUserSession, File file) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        String strA03 = C101084nm.A03((C101084nm) this.A00.get());
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            PrintWriter printWriter = new PrintWriter(fileOutputStream);
            try {
                printWriter.write(strA03);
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
        return "messaging_debug_events.txt";
    }

    @Override // p000X.InterfaceC876346d
    public /* synthetic */ boolean getShouldSendSynchronously__DO_NOT_USE_OR_YOU_WILL_GET_FIRED() {
        return false;
    }

    @Override // p000X.InterfaceC876346d
    public String getTag() {
        return "MessagingDebugEvents";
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
