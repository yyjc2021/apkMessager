package p000X;

import android.database.Cursor;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;

/* loaded from: classes9.dex */
public final class MYZ {
    public M1Z A00;

    public ImmutableList A00() {
        C02M.A05("getPaymentCardIds", -1942386628);
        try {
            Cursor cursorQuery = this.A00.get().query("payment_card_ids", null, null, null, null, null, null);
            try {
                ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                while (cursorQuery.moveToNext()) {
                    builderA0x.add((Object) LZU.A00.A01(cursorQuery));
                }
                ImmutableList immutableListBuild = builderA0x.build();
                C02M.A00(1132114478);
                return immutableListBuild;
            } finally {
                cursorQuery.close();
            }
        } catch (Throwable th) {
            C02M.A00(-249377268);
            throw th;
        }
    }

    public String A01() {
        C02M.A05("getPrimaryPaymentCardId", 1229347475);
        try {
            Cursor cursorQuery = this.A00.get().query("primary_payment_card_id", null, null, null, null, null, null);
            try {
                Preconditions.checkArgument(cursorQuery.getCount() <= 1);
                if (cursorQuery.getCount() == 0) {
                    C02M.A00(-1791850583);
                    return null;
                }
                cursorQuery.moveToFirst();
                String strA01 = LZV.A00.A01(cursorQuery);
                C02M.A00(-2028039740);
                return strA01;
            } finally {
                cursorQuery.close();
            }
        } catch (Throwable th) {
            C02M.A00(-1085637830);
            throw th;
        }
    }
}
