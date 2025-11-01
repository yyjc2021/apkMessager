package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.http.debug.NetworkStats;
import com.google.common.collect.ImmutableMap;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import org.json.JSONObject;

/* renamed from: X.Nhl */
/* loaded from: classes9.dex */
public final class C49161Nhl implements InterfaceC876346d {
    public final NetworkStats A00 = (NetworkStats) C272118f.A01(131384);

    @Override // p000X.InterfaceC876346d
    public MMV getExtraFileFromWorkerThread(FbUserSession fbUserSession, File file) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        ImmutableMap immutableMapA0y;
        long j;
        long jNow;
        NetworkStats networkStats = this.A00;
        synchronized (networkStats) {
            immutableMapA0y = AbstractC165607oQ.A0y(networkStats.A02);
        }
        ArrayList arrayListA0v = AnonymousClass001.A0v(immutableMapA0y.values());
        Collections.sort(arrayListA0v, new LAc(this, 4));
        PrintWriter printWriter = new PrintWriter(AbstractC44810L6p.A0b(file));
        try {
            JSONObject jSONObjectA15 = AnonymousClass001.A15();
            String strA00 = AbstractC165597oP.A00(725);
            synchronized (networkStats) {
                try {
                    j = networkStats.A00;
                } catch (Throwable th) {
                    throw th;
                }
            }
            jSONObjectA15.put(strA00, j);
            synchronized (networkStats) {
                try {
                    jNow = networkStats.A01.now() - j;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            jSONObjectA15.put("session_period_ms", jNow);
            Iterator it = arrayListA0v.iterator();
            if (it.hasNext()) {
                it.next();
                throw AnonymousClass001.A0R("requestName");
            }
            ECJ.A1E(printWriter, jSONObjectA15);
            printWriter.flush();
            printWriter.close();
            return LVP.A00;
        } catch (Throwable th3) {
            try {
                printWriter.close();
                throw th3;
            } catch (Throwable th4) {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th3, th4);
                throw th3;
            }
        }
    }

    @Override // p000X.InterfaceC876346d
    public String getFilename() {
        return "messenger_network_stats_json.txt";
    }

    @Override // p000X.InterfaceC876346d
    public boolean getShouldSendSynchronously__DO_NOT_USE_OR_YOU_WILL_GET_FIRED() {
        C1BN.A0B();
        return !C18N.A1X(C1CO.A08(), 2342153590448063104L);
    }

    @Override // p000X.InterfaceC876346d
    public String getTag() {
        return "MessengerNetworkStats";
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
