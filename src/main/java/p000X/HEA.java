package p000X;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes7.dex */
public final class HEA implements Runnable {
    public static final String __redex_internal_original_name = "CallLogsDbHandlerImpl$markLatestCallAsMissed$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ ThreadKey A01;
    public final /* synthetic */ C34684Gdc A02;

    public HEA(FbUserSession fbUserSession, ThreadKey threadKey, C34684Gdc c34684Gdc) {
        this.A02 = c34684Gdc;
        this.A00 = fbUserSession;
        this.A01 = threadKey;
    }

    @Override // java.lang.Runnable
    public final void run() throws SQLException {
        C34684Gdc c34684Gdc = this.A02;
        ThreadKey threadKey = this.A01;
        SQLiteDatabase sQLiteDatabaseA00 = C34684Gdc.A00();
        if (sQLiteDatabaseA00 == null || !sQLiteDatabaseA00.isOpen()) {
            C18960nH.A02(C34684Gdc.class, "Unable to acquire db for markConferenceCallMissedInternal");
            return;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("update ");
        sbA0k.append("user_table");
        sbA0k.append(" set ");
        sbA0k.append("call_state");
        sbA0k.append(" = ");
        sbA0k.append(2);
        sbA0k.append(" where ");
        sbA0k.append("log_id");
        sbA0k.append(" = ");
        sbA0k.append(" (select ");
        sbA0k.append(" max( ");
        sbA0k.append("log_id");
        sbA0k.append(" ) ");
        AnonymousClass001.A1F(" from ", "user_table", " where ", sbA0k);
        sbA0k.append("thread_key");
        sbA0k.append(" = ");
        sbA0k.append("'");
        sbA0k.append(threadKey);
        String strA0n = C18P.A0n("'", " ) ", sbA0k);
        AbstractC058503g.A00(-209732182);
        sQLiteDatabaseA00.execSQL(strA0n);
        AbstractC058503g.A00(-1836520241);
        c34684Gdc.A04.A00();
        C34684Gdc.A03(c34684Gdc);
    }
}
