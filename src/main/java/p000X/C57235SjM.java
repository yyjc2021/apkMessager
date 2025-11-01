package p000X;

import android.database.sqlite.SQLiteDatabase;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.SjM, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C57235SjM {
    public UAW A00;

    public void A00(List list) {
        if (list.isEmpty()) {
            return;
        }
        UAW uaw = this.A00;
        SQLiteDatabase sQLiteDatabaseAVx = uaw.AVx();
        AbstractC058503g.A01(sQLiteDatabaseAVx, 1401505260);
        try {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                SgB sgB = (SgB) it.next();
                int iIntValue = sgB.A01.intValue();
                if (iIntValue == 0 || iIntValue == 1) {
                    uaw.DJF(sgB);
                } else {
                    if (iIntValue != 2) {
                        throw AbstractC10760Rg.A04(AbstractC44809L6o.A00(284), 3 - iIntValue != 0 ? "ADD" : OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID);
                    }
                    uaw.CpZ(sgB);
                }
            }
            sQLiteDatabaseAVx.setTransactionSuccessful();
            AbstractC058503g.A03(sQLiteDatabaseAVx, -1464550526);
        } catch (Throwable th) {
            AbstractC058503g.A03(sQLiteDatabaseAVx, 1639582680);
            throw th;
        }
    }
}
