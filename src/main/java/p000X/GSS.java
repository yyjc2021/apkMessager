package p000X;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQueryBuilder;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class GSS {
    public static final String[] A00 = {"thread_key", "user_key", "sms_participant_fbid", "type", "is_admin", "admin_type", "is_pending_member", "last_read_receipt_time", "last_read_receipt_watermark_time", "last_delivered_receipt_time", "last_delivered_receipt_id", "request_timestamp_ms", "can_viewer_message_participant", "inviter_user_key", "request_source"};

    /* JADX WARN: Multi-variable type inference failed */
    public static String A00(ImmutableList immutableList) {
        String[] strArr = A00;
        StringBuilder sb = new StringBuilder(100);
        sb.append("thread_key");
        sb.append(" IN (");
        int size = immutableList.size();
        for (int i = 0; i < size; i++) {
            ThreadKey threadKey = (ThreadKey) immutableList.get(i);
            sb.append('\'');
            sb.append(threadKey.A0z());
            sb.append("',");
        }
        if (!immutableList.isEmpty()) {
            sb.deleteCharAt(sb.length() - 1);
        }
        return AbstractC10760Rg.A12("((", SQLiteQueryBuilder.buildQueryString(false, "thread_participants", strArr, C18P.A0o(sb), null, null, null, null), ") NATURAL LEFT JOIN ", "thread_users", " )");
    }

    public static void A01(ContentValues contentValues, ThreadKey threadKey, ThreadParticipant threadParticipant, Integer num) {
        contentValues.put("thread_key", threadKey.A0z());
        contentValues.put("user_key", C2NN.A00(threadParticipant).A04());
        C24750yX.A0G(threadParticipant, 0);
        contentValues.put("sms_participant_fbid", threadParticipant.A05.A0K);
        contentValues.put("last_read_receipt_time", Long.valueOf(threadParticipant.A02));
        contentValues.put("last_read_receipt_watermark_time", Long.valueOf(threadParticipant.A03));
        contentValues.put("last_delivered_receipt_time", Long.valueOf(threadParticipant.A01));
        contentValues.put("last_delivered_receipt_id", threadParticipant.A0B);
        contentValues.put("type", AbstractC33081Fjd.A00(num));
        contentValues.put("is_admin", Boolean.valueOf(threadParticipant.A0F));
        contentValues.put("admin_type", Integer.valueOf(threadParticipant.A00().dbValue));
        contentValues.put("is_pending_member", Boolean.valueOf(threadParticipant.A0I));
        contentValues.put("can_viewer_message_participant", Boolean.valueOf(threadParticipant.A0E));
        UserKey userKey = threadParticipant.A08;
        if (userKey != null) {
            contentValues.put("inviter_user_key", userKey.A04());
            contentValues.put("request_source", Integer.valueOf(threadParticipant.A00));
        }
    }

    public static void A02(ContentValues contentValues, ThreadKey threadKey, UserKey userKey, UserKey userKey2, Integer num, long j) {
        contentValues.put("thread_key", threadKey.A0z());
        contentValues.put("user_key", userKey.A04());
        contentValues.put("type", AbstractC33081Fjd.A00(C0RG.A0C));
        AbstractC93744aC.A15(contentValues, "request_timestamp_ms", j);
        if (userKey2 != null) {
            contentValues.put("inviter_user_key", userKey2.A04());
        }
        if (num != null) {
            contentValues.put("request_source", num);
        }
    }

    public static void A03(SQLiteDatabase sQLiteDatabase, ThreadKey threadKey, Integer num, Collection collection) {
        ContentValues contentValuesA0A = AbstractC93734aB.A0A();
        AbstractC058503g.A01(sQLiteDatabase, -1365934489);
        try {
            sQLiteDatabase.delete("thread_participants", AbstractC93724aA.A00(1639), new String[]{threadKey.A0z(), AbstractC33081Fjd.A00(num)});
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                A01(contentValuesA0A, threadKey, AbstractC93734aB.A0j(it), num);
                AbstractC058503g.A00(-688578539);
                sQLiteDatabase.replaceOrThrow("thread_participants", null, contentValuesA0A);
                AbstractC058503g.A00(1390324830);
                contentValuesA0A.clear();
            }
            sQLiteDatabase.setTransactionSuccessful();
            AbstractC058503g.A03(sQLiteDatabase, -503543487);
        } catch (Throwable th) {
            AbstractC058503g.A03(sQLiteDatabase, -625478761);
            throw th;
        }
    }
}
