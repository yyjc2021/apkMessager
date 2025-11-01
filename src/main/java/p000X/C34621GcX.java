package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.LinkedHashMultimap;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.GcX */
/* loaded from: classes7.dex */
public final class C34621GcX implements InterfaceC876346d {
    public final FWV A00;
    public final GPU A01 = (GPU) C272118f.A01(100306);

    public C34621GcX() {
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
        ImmutableList immutableList;
        GPU gpu = this.A01;
        FWV fwv = this.A00;
        EnumC28011By enumC28011By = fwv.A02;
        int i = fwv.A01;
        int i2 = fwv.A00;
        C36611i3 c36611i3A0I = ECH.A0I(fbUserSession);
        ImmutableList immutableList2 = c36611i3A0I.A06(fbUserSession, enumC28011By, EnumC28201Db.A02).A01;
        LinkedHashMultimap linkedHashMultimapA00 = LinkedHashMultimap.A00();
        C4GG it = immutableList2.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            ThreadSummary threadSummaryA0M = C18N.A0M(it);
            int i4 = i3 + 1;
            if (i3 >= i) {
                break;
            }
            ThreadKey threadKey = threadSummaryA0M.A0i;
            MessagesCollection messagesCollectionA04 = c36611i3A0I.A04(threadKey);
            if (messagesCollectionA04 != null && (immutableList = messagesCollectionA04.A01) != null) {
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
                if (messagesCollectionA04 != null) {
                }
                i3 = i4;
            }
            if (messagesCollectionA04.A02) {
                C5QF c5qf = new C5QF();
                c5qf.A0D(threadKey.A0z());
                c5qf.A0V = threadKey;
                c5qf.A05(C2A9.A05);
                c5qf.A05 = 0L;
                linkedHashMultimapA00.Cjv(threadKey, AbstractC93734aB.A0g(c5qf));
            }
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
        return "cache_messages_json.txt";
    }

    @Override // p000X.InterfaceC876346d
    public boolean getShouldSendSynchronously__DO_NOT_USE_OR_YOU_WILL_GET_FIRED() {
        AbstractC93764aE.A0i();
        return ECK.A1Y();
    }

    @Override // p000X.InterfaceC876346d
    public String getTag() {
        return "CacheMessages";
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
