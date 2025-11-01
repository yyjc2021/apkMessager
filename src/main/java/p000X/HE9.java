package p000X;

import android.content.ContentValues;
import android.database.DatabaseUtils;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.rtc.calllog.database.api.RtcCallLogInfo;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.Arrays;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class HE9 implements Runnable {
    public static final String __redex_internal_original_name = "CallLogsDbHandlerImpl$insertCall$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ RtcCallLogInfo A01;
    public final /* synthetic */ C34684Gdc A02;

    public HE9(FbUserSession fbUserSession, RtcCallLogInfo rtcCallLogInfo, C34684Gdc c34684Gdc) {
        this.A02 = c34684Gdc;
        this.A00 = fbUserSession;
        this.A01 = rtcCallLogInfo;
    }

    @Override // java.lang.Runnable
    public final void run() throws SQLException {
        int i;
        C34684Gdc c34684Gdc = this.A02;
        RtcCallLogInfo rtcCallLogInfo = this.A01;
        SQLiteDatabase sQLiteDatabaseA00 = C34684Gdc.A00();
        ContentValues contentValuesA0A = AbstractC93734aB.A0A();
        ThreadKey threadKey = rtcCallLogInfo.A06;
        if (threadKey == null) {
            throw AnonymousClass001.A0O();
        }
        contentValuesA0A.put("thread_key", threadKey.toString());
        contentValuesA0A.put("message_id", rtcCallLogInfo.A07);
        contentValuesA0A.put("call_type", Integer.valueOf(rtcCallLogInfo.A02));
        contentValuesA0A.put("call_role", Integer.valueOf(rtcCallLogInfo.A00));
        contentValuesA0A.put("call_state", Integer.valueOf(rtcCallLogInfo.A01));
        contentValuesA0A.put("call_time", Long.valueOf(rtcCallLogInfo.A05));
        contentValuesA0A.put(TraceFieldType.Duration, Long.valueOf(rtcCallLogInfo.A03));
        contentValuesA0A.put("seen_or_played", Boolean.valueOf(rtcCallLogInfo.A08));
        if (sQLiteDatabaseA00 == null || !sQLiteDatabaseA00.isOpen()) {
            C18960nH.A02(C34684Gdc.class, "Unable to acquire db for insertCall");
            return;
        }
        AbstractC058503g.A00(1701533266);
        long jInsert = sQLiteDatabaseA00.insert("user_table", null, contentValuesA0A);
        AbstractC058503g.A00(2126463900);
        if (jInsert >= 0) {
            if (sQLiteDatabaseA00.isOpen()) {
                long jQueryNumEntries = DatabaseUtils.queryNumEntries(sQLiteDatabaseA00, "user_table");
                if (jQueryNumEntries > 100) {
                    String strA0S = AbstractC10760Rg.A0S("delete from user_table where ROWID IN (SELECT ROWID FROM user_table ORDER BY call_time ASC LIMIT ", ')', jQueryNumEntries - 100);
                    AbstractC058503g.A00(897890966);
                    sQLiteDatabaseA00.execSQL(strA0S);
                    AbstractC058503g.A00(430172699);
                }
            } else {
                C18960nH.A02(C34684Gdc.class, "Unable to acquire db for cleanupOldRecords");
            }
            if (rtcCallLogInfo.A01 == 1 || (i = rtcCallLogInfo.A00) == 1 || i == 3) {
                ThreadKey threadKey2 = rtcCallLogInfo.A06;
                int[] iArr = C34684Gdc.A07;
                SQLiteDatabase sQLiteDatabaseA002 = C34684Gdc.A00();
                ContentValues contentValuesA0A2 = AbstractC93734aB.A0A();
                C18N.A1B(contentValuesA0A2, "seen_or_played", 1);
                C101154nt c101154nt = new C101154nt();
                AbstractC93744aC.A1C(c101154nt, "seen_or_played", ConstantsKt.CAMERA_ID_FRONT);
                if (threadKey2 != null) {
                    AbstractC93744aC.A1C(c101154nt, "thread_key", threadKey2.toString());
                }
                int[] iArrCopyOf = Arrays.copyOf(iArr, 4);
                c101154nt.A03(new C6GI("call_type", iArrCopyOf.length == 0 ? Collections.emptyList() : new C96594fk(iArrCopyOf)));
                if (sQLiteDatabaseA002 == null || !sQLiteDatabaseA002.isOpen()) {
                    C18960nH.A02(C34684Gdc.class, "Unable to acquire db for markCallLogSeenOrPlayedInternal");
                } else {
                    ECI.A1B(contentValuesA0A2, sQLiteDatabaseA002, c101154nt, "user_table");
                }
            }
            C34684Gdc.A03(c34684Gdc);
            c34684Gdc.A04.A00();
        }
    }
}
