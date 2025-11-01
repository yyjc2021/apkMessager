package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.util.concurrent.SettableFuture;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* renamed from: X.Nhm */
/* loaded from: classes9.dex */
public final class C49162Nhm implements InterfaceC876346d {
    public final SettableFuture A00 = C18N.A0f();

    @Override // p000X.InterfaceC876346d
    public MMV getExtraFileFromWorkerThread(FbUserSession fbUserSession, File file) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        String string;
        if (!C18N.A1X(C1CO.A08(), 36325360215808313L)) {
            return new LVO("Lightweight channel health check is disabled");
        }
        PrintWriter printWriter = new PrintWriter(file);
        try {
            Map map = (Map) this.A00.get(10L, TimeUnit.SECONDS);
            if (map != null) {
                Boolean bool = (Boolean) AbstractC93744aC.A0h(map, AbstractC47243Meq.A00(C0RG.A00));
                if (bool != null) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    AbstractC93744aC.A1N(bool, "Is MQTT connected: ", "\n", sbA0k);
                    ECJ.A1E(printWriter, sbA0k);
                }
                Boolean bool2 = (Boolean) AbstractC93744aC.A0h(map, AbstractC47243Meq.A00(C0RG.A01));
                if (bool2 != null) {
                    StringBuilder sbA0k2 = AnonymousClass001.A0k();
                    AbstractC93744aC.A1N(bool2, "Is DGW Connected: ", "\n", sbA0k2);
                    ECJ.A1E(printWriter, sbA0k2);
                }
                Boolean bool3 = (Boolean) AbstractC93744aC.A0h(map, AbstractC47243Meq.A00(C0RG.A0C));
                if (bool3 != null) {
                    StringBuilder sbA0k3 = AnonymousClass001.A0k();
                    AbstractC93744aC.A1N(bool3, "Is ACT Connected: ", "\n", sbA0k3);
                    ECJ.A1E(printWriter, sbA0k3);
                }
                Boolean bool4 = (Boolean) AbstractC93744aC.A0h(map, AbstractC47243Meq.A00(C0RG.A0N));
                if (bool4 != null) {
                    StringBuilder sbA0k4 = AnonymousClass001.A0k();
                    AbstractC93744aC.A1N(bool4, "Is http Connected: ", "\n", sbA0k4);
                    string = sbA0k4.toString();
                }
                printWriter.close();
                return LVP.A00;
            }
            string = "Lightweight channel health check result is null";
            printWriter.write(string);
            printWriter.close();
            return LVP.A00;
        } catch (Throwable th) {
            try {
                printWriter.close();
                throw th;
            } catch (Throwable th2) {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                throw th;
            }
        }
    }

    @Override // p000X.InterfaceC876346d
    public String getFilename() {
        return "channel_health.txt";
    }

    @Override // p000X.InterfaceC876346d
    public boolean getShouldSendSynchronously__DO_NOT_USE_OR_YOU_WILL_GET_FIRED() {
        return true;
    }

    @Override // p000X.InterfaceC876346d
    public String getTag() {
        return "MsysChannelHealthBugReporter";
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
        C4GJ c4gj = (C4GJ) C1C7.A04(fbUserSession, 16585);
        c4gj.A09(new L8H(c4gj, 23));
        if (C18N.A1X(C1CO.A08(), 36325360215808313L)) {
            c4gj.A09(new L7P(this, fbUserSession, 15));
        }
    }
}
