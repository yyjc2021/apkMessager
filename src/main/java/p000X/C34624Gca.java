package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ExecutorService;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.Gca */
/* loaded from: classes7.dex */
public final class C34624Gca implements InterfaceC876346d {
    public final C0M4 A00 = C271818c.A00(99443);

    public static final C34624Gca A00() {
        return new C34624Gca();
    }

    @Override // p000X.InterfaceC876346d
    public MMV getExtraFileFromWorkerThread(FbUserSession fbUserSession, File file) throws JSONException, IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        C100994nc c100994nc = (C100994nc) ((GI7) this.A00.get()).A00.get();
        ExecutorService executorService = (ExecutorService) C272118f.A01(16960);
        ImmutableList.m410of();
        C02M.A05(AbstractC93724aA.A00(637), -1699533584);
        try {
            C475527g c475527g = (C475527g) C1C7.A04(c100994nc.A00, 65846);
            C477928l c477928l = new C477928l(null, null, null, null, AbstractC22354AkF.A0r(), 0, null, null, null, AnonymousClass001.A0x(), false, false, false, true, false, false, false);
            if (executorService == null) {
                executorService = null;
            }
            ImmutableList immutableListA00 = C475527g.A00(c477928l, c475527g, (InterfaceC90764Lk) c475527g.A06.get(), executorService);
            C02M.A00(341121447);
            JSONObject jSONObjectA00 = GI7.A00(immutableListA00);
            PrintWriter printWriterA17 = ECK.A17(file);
            try {
                ECJ.A1E(printWriterA17, jSONObjectA00);
                printWriterA17.close();
                return LVP.A00;
            } catch (Throwable th) {
                try {
                    printWriterA17.close();
                    throw th;
                } catch (Throwable th2) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    throw th;
                }
            }
        } catch (Throwable th3) {
            C02M.A00(1276506418);
            throw th3;
        }
    }

    @Override // p000X.InterfaceC876346d
    public String getFilename() {
        return "users_db_json.txt";
    }

    @Override // p000X.InterfaceC876346d
    public boolean getShouldSendSynchronously__DO_NOT_USE_OR_YOU_WILL_GET_FIRED() {
        AbstractC93764aE.A0i();
        return ECK.A1Y();
    }

    @Override // p000X.InterfaceC876346d
    public String getTag() {
        return "UsersDb";
    }

    @Override // p000X.InterfaceC876346d
    public boolean isMemoryIntensive() {
        return false;
    }

    @Override // p000X.InterfaceC876346d
    public boolean isUserIdentifiable() {
        return true;
    }

    @Override // p000X.InterfaceC876346d
    public void prepareDataForWriting(FbUserSession fbUserSession) {
    }
}
