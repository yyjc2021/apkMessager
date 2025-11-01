package p000X;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.HCj, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36041HCj implements Runnable {
    public static final String __redex_internal_original_name = "CallLogsDbHandlerImpl$numberOfUnseenMissedCalls$2";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C34684Gdc A01;

    public RunnableC36041HCj(FbUserSession fbUserSession, C34684Gdc c34684Gdc) {
        this.A01 = c34684Gdc;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C34684Gdc c34684Gdc = this.A01;
        AtomicBoolean atomicBoolean = c34684Gdc.A06;
        if (atomicBoolean.getAndSet(true)) {
            return;
        }
        try {
            int[] iArr = C34684Gdc.A07;
            C273418w.A07(c34684Gdc.A01).A09("Recent Calls DB accessed from UI Thread");
            SQLiteDatabase sQLiteDatabaseA00 = C34684Gdc.A00();
            if (sQLiteDatabaseA00 == null || !sQLiteDatabaseA00.isOpen()) {
                C18960nH.A02(C34684Gdc.class, "Unable to acquire db for getNumberOfUnseenOrUnplayedCallLogsInternal");
            } else {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("select count(");
                sbA0k.append("seen_or_played");
                sbA0k.append(") from ");
                sbA0k.append("user_table");
                sbA0k.append(" where ");
                sbA0k.append("( ");
                sbA0k.append("seen_or_played");
                sbA0k.append(" = 0 and ");
                sbA0k.append("(");
                sbA0k.append("call_role");
                sbA0k.append(" = ");
                sbA0k.append(2);
                sbA0k.append(" or ( ");
                sbA0k.append("call_state");
                sbA0k.append(" = ");
                sbA0k.append(2);
                AnonymousClass001.A1F(" and ", "call_role", " = ", sbA0k);
                sbA0k.append(4);
                sbA0k.append(")))");
                sbA0k.append(" and ");
                sbA0k.append("call_type");
                sbA0k.append(" in (");
                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                int i = 0;
                do {
                    sbA0k2.append(iArr[i]);
                    sbA0k2.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                    i++;
                } while (i < 3);
                sbA0k2.append(iArr[3]);
                sbA0k.append(C24750yX.A03(sbA0k2));
                Cursor cursorRawQuery = sQLiteDatabaseA00.rawQuery(AnonymousClass001.A0e(")", sbA0k), null);
                C24750yX.A0C(cursorRawQuery);
                try {
                    i = cursorRawQuery.moveToFirst() ? cursorRawQuery.getInt(0) : 0;
                } finally {
                    cursorRawQuery.close();
                }
            }
            C34684Gdc.A01(this.A00, c34684Gdc, i);
        } finally {
            atomicBoolean.set(false);
        }
    }
}
