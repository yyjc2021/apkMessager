package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.LinkedHashMultimap;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.GcY */
/* loaded from: classes7.dex */
public final class C34622GcY implements InterfaceC876346d {
    public final FWV A00;
    public final GPU A01 = (GPU) C272118f.A01(100306);

    public C34622GcY() {
        int i = 5;
        int i2 = 10;
        if (AbstractC272018e.A05(66263) == TriState.YES) {
            i = 20;
            i2 = 20;
        }
        EnumC28011By enumC28011By = EnumC28011By.A0M;
        FWV fwv = new FWV();
        fwv.A02 = enumC28011By;
        fwv.A01 = i;
        fwv.A00 = i2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = fwv;
    }

    @Override // p000X.InterfaceC876346d
    public MMV getExtraFileFromWorkerThread(FbUserSession fbUserSession, File file) throws JSONException, IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        GPU gpu = this.A01;
        FWV fwv = this.A00;
        EnumC28011By enumC28011By = fwv.A02;
        int i = fwv.A01;
        int i2 = fwv.A00;
        C101054ni c101054niA0W = ECK.A0W(fbUserSession);
        ImmutableList immutableListA00 = C100914nU.A00((C100914nU) C1C7.A04(fbUserSession, 49389), enumC28011By, i);
        LinkedHashMultimap linkedHashMultimapA00 = LinkedHashMultimap.A00();
        C4GG it = immutableListA00.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            ThreadSummary threadSummaryA0M = C18N.A0M(it);
            int i4 = i3 + 1;
            if (i3 >= i) {
                break;
            }
            ThreadKey threadKey = threadSummaryA0M.A0i;
            ImmutableList immutableList = c101054niA0W.A0C(threadSummaryA0M, i2).A01;
            if (immutableList != null) {
                C4GG it2 = immutableList.iterator();
                int i5 = 0;
                while (it2.hasNext()) {
                    Object next = it2.next();
                    int i6 = i5 + 1;
                    if (i5 >= i2) {
                        break;
                    }
                    linkedHashMultimapA00.Cjv(threadKey, next);
                    i5 = i6;
                }
            } else {
                linkedHashMultimapA00.Cjv(threadKey, null);
            }
            C101154nt c101154nt = new C101154nt();
            AbstractC93744aC.A1C(c101154nt, "thread_key", threadKey.A0z());
            LinkedHashMap linkedHashMap = C101054ni.A01(c101154nt, c101054niA0W, "timestamp_ms ASC", 1, true).A00;
            linkedHashMultimapA00.Cjv(threadKey, linkedHashMap.values().isEmpty() ? null : AnonymousClass001.A11(linkedHashMap).next());
            i3 = i4;
        }
        JSONObject jSONObjectA00 = GPU.A00(fbUserSession, gpu, linkedHashMultimapA00);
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
    }

    @Override // p000X.InterfaceC876346d
    public String getFilename() {
        return "db_messages_json.txt";
    }

    @Override // p000X.InterfaceC876346d
    public boolean getShouldSendSynchronously__DO_NOT_USE_OR_YOU_WILL_GET_FIRED() {
        return true;
    }

    @Override // p000X.InterfaceC876346d
    public String getTag() {
        return "DbMessages";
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
