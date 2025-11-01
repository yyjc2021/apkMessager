package p000X;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.HCi, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36040HCi implements Runnable {
    public static final String __redex_internal_original_name = "CallLogsDbHandlerImpl$markConferenceCallEnded$1";
    public final /* synthetic */ ThreadKey A00;
    public final /* synthetic */ C34684Gdc A01;

    public RunnableC36040HCi(ThreadKey threadKey, C34684Gdc c34684Gdc) {
        this.A01 = c34684Gdc;
        this.A00 = threadKey;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C34684Gdc c34684Gdc = this.A01;
        ThreadKey threadKey = this.A00;
        SQLiteDatabase sQLiteDatabaseA00 = C34684Gdc.A00();
        ContentValues contentValuesA0A = AbstractC93734aB.A0A();
        contentValuesA0A.put("call_state", (Integer) 5);
        C101154nt c101154ntA00 = AbstractC105354x7.A00(new C38171l0("thread_key", threadKey.toString()), new EYS(new C38171l0("call_state", "2")));
        if (sQLiteDatabaseA00 == null || !sQLiteDatabaseA00.isOpen()) {
            C18960nH.A02(C34684Gdc.class, "Unable to acquire db for markConferenceCallEndedInternal");
        } else if (sQLiteDatabaseA00.update("user_table", contentValuesA0A, c101154ntA00.A01(), c101154ntA00.A02()) > 0) {
            c34684Gdc.A04.A00();
        }
    }
}
