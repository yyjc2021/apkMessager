package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.LinkedHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.GcN */
/* loaded from: classes7.dex */
public final class C34611GcN implements InterfaceC876346d {
    public final C273418w A00 = AbstractC93754aD.A0Q(100396);

    @Override // p000X.InterfaceC876346d
    public MMV getExtraFileFromWorkerThread(FbUserSession fbUserSession, File file) throws JSONException, IOException {
        C24750yX.A0I(fbUserSession, file);
        C101054ni c101054ni = (C101054ni) C1C7.A05(fbUserSession, 49185);
        EnumC28011By enumC28011By = EnumC28011By.A0Q;
        C0M4 c0m4 = c101054ni.A06;
        ((C1NX) c0m4.get()).A00(AbstractC93724aA.A00(347));
        C02M.A05(AbstractC93724aA.A00(243), 1174087239);
        try {
            C101154nt c101154nt = new C101154nt();
            AbstractC93744aC.A1C(c101154nt, "folder", enumC28011By.dbName);
            LinkedHashMap linkedHashMap = C101054ni.A01(c101154nt, c101054ni, AbstractC10760Rg.A0Z("timestamp_ms", " DESC"), 20, " DESC".contains(" ASC")).A00;
            AbstractC93754aD.A1D(c0m4);
            C02M.A00(-802817603);
            C24750yX.A0C(linkedHashMap);
            JSONObject jSONObjectA15 = AnonymousClass001.A15();
            Iterator itA11 = AnonymousClass001.A11(linkedHashMap);
            int i = 0;
            while (itA11.hasNext()) {
                i++;
                jSONObjectA15.put(String.valueOf(i), ((C32923Feu) C273418w.A0D(this.A00)).A00(fbUserSession, AbstractC93734aB.A0h(itA11)));
            }
            if (jSONObjectA15.length() == 0) {
                return new LVO("No recent montage messages available");
            }
            PrintWriter printWriter = new PrintWriter(file);
            try {
                ECJ.A1E(printWriter, jSONObjectA15);
                printWriter.close();
                return LVP.A00;
            } finally {
            }
        } catch (Throwable th) {
            AbstractC93754aD.A1D(c0m4);
            C02M.A00(-1948812743);
            throw th;
        }
    }

    @Override // p000X.InterfaceC876346d
    public String getFilename() {
        return "recent_db_montage_messages_json.txt";
    }

    @Override // p000X.InterfaceC876346d
    public boolean getShouldSendSynchronously__DO_NOT_USE_OR_YOU_WILL_GET_FIRED() {
        C1BN.A0A();
        return ECG.A1a(C1CO.A08(), 36310581235417742L);
    }

    @Override // p000X.InterfaceC876346d
    public String getTag() {
        return "RecentMontageMessagesDbExtraFileProvider";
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
