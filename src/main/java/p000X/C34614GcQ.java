package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import org.json.JSONObject;

/* renamed from: X.GcQ */
/* loaded from: classes7.dex */
public final class C34614GcQ implements InterfaceC876346d {
    public final C32923Feu A00 = (C32923Feu) AbstractC93744aC.A0b(100396);

    @Override // p000X.InterfaceC876346d
    public MMV getExtraFileFromWorkerThread(FbUserSession fbUserSession, File file) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        PrintWriter printWriterA17 = ECK.A17(file);
        try {
            C101054ni c101054niA0W = ECK.A0W(fbUserSession);
            C0M4 c0m4 = c101054niA0W.A06;
            ((C1NX) c0m4.get()).A00(AbstractC93724aA.A00(347));
            C02M.A05(AbstractC93724aA.A00(243), 1174087239);
            try {
                LinkedHashMap linkedHashMap = C101054ni.A01(new C101154nt(), c101054niA0W, AbstractC10760Rg.A0Z("timestamp_ms", " DESC"), 20, " DESC".contains(" ASC")).A00;
                AbstractC93754aD.A1D(c0m4);
                C02M.A00(-802817603);
                JSONObject jSONObjectA15 = AnonymousClass001.A15();
                Iterator itA11 = AnonymousClass001.A11(linkedHashMap);
                int i = 0;
                while (itA11.hasNext()) {
                    i++;
                    jSONObjectA15.put(Integer.toString(i), this.A00.A00(fbUserSession, AbstractC93734aB.A0h(itA11)));
                }
                ECJ.A1E(printWriterA17, jSONObjectA15);
                printWriterA17.close();
                return LVP.A00;
            } catch (Throwable th) {
                AbstractC93754aD.A1D(c0m4);
                C02M.A00(-1948812743);
                throw th;
            }
        } catch (Throwable th2) {
            try {
                printWriterA17.close();
                throw th2;
            } catch (Throwable th3) {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                throw th2;
            }
        }
    }

    @Override // p000X.InterfaceC876346d
    public String getFilename() {
        return "recent_db_messages_json.txt";
    }

    @Override // p000X.InterfaceC876346d
    public boolean getShouldSendSynchronously__DO_NOT_USE_OR_YOU_WILL_GET_FIRED() {
        AbstractC93764aE.A0i();
        return ECG.A1a(C1CO.A08(), 36310581234565763L);
    }

    @Override // p000X.InterfaceC876346d
    public String getTag() {
        return "RecentMessagesDb";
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
