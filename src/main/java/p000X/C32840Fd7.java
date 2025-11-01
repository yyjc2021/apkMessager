package p000X;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import com.facebook.messaging.montage.model.cards.MontageMessageReaction;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.user.model.UserKey;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.Fd7 */
/* loaded from: classes7.dex */
public final class C32840Fd7 {
    public C0M4 A00;

    public void A00(UserKey userKey, String str, Collection collection) {
        SQLiteDatabase sQLiteDatabaseA0F = AbstractC93754aD.A0F(this.A00);
        boolean zInTransaction = sQLiteDatabaseA0F.inTransaction();
        if (!zInTransaction) {
            AbstractC058503g.A01(sQLiteDatabaseA0F, 1853127484);
        }
        try {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                MontageMessageReaction montageMessageReaction = (MontageMessageReaction) it.next();
                ContentValues contentValuesA0A = AbstractC93734aB.A0A();
                contentValuesA0A.put("user_key", userKey.toString());
                contentValuesA0A.put(TraceFieldType.MsgId, str);
                contentValuesA0A.put("emoji", montageMessageReaction.A02);
                AbstractC93744aC.A15(contentValuesA0A, "offset", montageMessageReaction.A00);
                AbstractC93744aC.A15(contentValuesA0A, "timestamp", montageMessageReaction.A01);
                String strA00 = AbstractC76793hO.A00(188);
                AbstractC058503g.A00(-333265898);
                sQLiteDatabaseA0F.replaceOrThrow(strA00, null, contentValuesA0A);
                AbstractC058503g.A00(-904544970);
            }
            if (zInTransaction) {
                return;
            }
            sQLiteDatabaseA0F.setTransactionSuccessful();
            AbstractC058503g.A03(sQLiteDatabaseA0F, 1383567339);
        } catch (Throwable th) {
            if (!zInTransaction) {
                AbstractC058503g.A03(sQLiteDatabaseA0F, 1601559455);
            }
            throw th;
        }
    }
}
