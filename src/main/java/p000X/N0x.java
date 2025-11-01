package p000X;

import android.content.ContentValues;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphservice.interfaces.Tree;
import com.facebook.payments.p2p.model.CommerceOrder;
import com.facebook.payments.p2p.model.PaymentTransaction;
import com.google.common.collect.ImmutableList;

/* loaded from: classes9.dex */
public final class N0x {
    public FbUserSession A00;
    public C0NH A01;
    public LZQ A02;
    public M1Z A03;
    public C47952Mr3 A04;
    public C48380N1i A05;
    public C47953Mr4 A06;
    public C48381N1j A07;
    public MPF A08;

    public static void A00(N0x n0x, PaymentTransaction paymentTransaction, String str) {
        C02M.A05("insertOrUpdateTransactionInRecentAll", -2013826391);
        try {
            SQLiteDatabase sQLiteDatabase = n0x.A03.get();
            AbstractC058503g.A01(sQLiteDatabase, -2141181812);
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put("creation_time", C18O.A0c(paymentTransaction.A0A));
                String str2 = paymentTransaction.A0B;
                contentValues.put("transaction_id", str2);
                if (sQLiteDatabase.update(str, contentValues, AbstractC10760Rg.A0Z("transaction_id", " = ? "), new String[]{str2}) == 0) {
                    AbstractC44812L6r.A1E(contentValues, sQLiteDatabase, str, -1574608863);
                    AbstractC058503g.A00(1847365428);
                }
                sQLiteDatabase.setTransactionSuccessful();
                AbstractC058503g.A03(sQLiteDatabase, -801148128);
                C02M.A00(108179687);
            } catch (Throwable th) {
                AbstractC058503g.A03(sQLiteDatabase, -360839941);
                throw th;
            }
        } catch (Throwable th2) {
            C02M.A00(706543175);
            throw th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0182 A[Catch: SQLException -> 0x01b0, all -> 0x01c7, TryCatch #5 {SQLException -> 0x01b0, blocks: (B:72:0x0017, B:73:0x0091, B:75:0x00a3, B:76:0x00b9, B:78:0x00f0, B:80:0x00f6, B:81:0x0101, B:91:0x0134, B:94:0x0148, B:96:0x015b, B:99:0x016f, B:101:0x0182, B:102:0x018e, B:98:0x0169, B:113:0x01ac, B:114:0x01af, B:93:0x0142, B:82:0x010a, B:84:0x010e, B:86:0x0114, B:88:0x0127), top: B:127:0x0017, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x013c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0163 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0134 A[Catch: SQLException -> 0x01b0, all -> 0x01c7, TRY_LEAVE, TryCatch #5 {SQLException -> 0x01b0, blocks: (B:72:0x0017, B:73:0x0091, B:75:0x00a3, B:76:0x00b9, B:78:0x00f0, B:80:0x00f6, B:81:0x0101, B:91:0x0134, B:94:0x0148, B:96:0x015b, B:99:0x016f, B:101:0x0182, B:102:0x018e, B:98:0x0169, B:113:0x01ac, B:114:0x01af, B:93:0x0142, B:82:0x010a, B:84:0x010e, B:86:0x0114, B:88:0x0127), top: B:127:0x0017, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x015b A[Catch: SQLException -> 0x01b0, all -> 0x01c7, TRY_LEAVE, TryCatch #5 {SQLException -> 0x01b0, blocks: (B:72:0x0017, B:73:0x0091, B:75:0x00a3, B:76:0x00b9, B:78:0x00f0, B:80:0x00f6, B:81:0x0101, B:91:0x0134, B:94:0x0148, B:96:0x015b, B:99:0x016f, B:101:0x0182, B:102:0x018e, B:98:0x0169, B:113:0x01ac, B:114:0x01af, B:93:0x0142, B:82:0x010a, B:84:0x010e, B:86:0x0114, B:88:0x0127), top: B:127:0x0017, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A01(PaymentTransaction paymentTransaction) {
        int i;
        C45678LiJ c45678LiJ;
        int i2;
        String strA0T;
        CommerceOrder commerceOrder;
        String strA0T2;
        C64Z c64z;
        C02M.A05("insertOrUpdatePaymentTransaction", -1804728498);
        try {
            SQLiteDatabase sQLiteDatabase = this.A03.get();
            AbstractC058503g.A01(sQLiteDatabase, 1283711654);
            try {
                try {
                    ContentValues contentValues = new ContentValues();
                    ImmutableList immutableList = LZb.A0H;
                    String str = paymentTransaction.A0B;
                    contentValues.put("transaction_id", str);
                    contentValues.put("sender_id", paymentTransaction.A06.mId);
                    contentValues.put("receiver_id", paymentTransaction.A05.mId);
                    contentValues.put("transfer_status", paymentTransaction.A07.toString());
                    contentValues.put("creation_time", paymentTransaction.A0A);
                    contentValues.put("updated_time", paymentTransaction.A0D);
                    contentValues.put("completed_time", paymentTransaction.A09);
                    C18N.A1B(contentValues, "raw_amount", paymentTransaction.A01.mAmountWithOffset);
                    C18N.A1B(contentValues, "amount_offset", paymentTransaction.A01.mOffset);
                    contentValues.put("currency", paymentTransaction.A01.mCurrency);
                    C18N.A1B(contentValues, "raw_amount_fb_discount", paymentTransaction.A02.mAmountWithOffset);
                    contentValues.put("memo_text", paymentTransaction.A00.A0t(1708924178));
                    ImmutableList.Builder builder = ImmutableList.builder();
                    for (int i3 = 0; i3 < paymentTransaction.A00.A1K(1290401053, 1129561912).size(); i3++) {
                        builder.add((Object) C58462jc.A04((C58462jc) paymentTransaction.A00.A1K(1290401053, 1129561912).get(i3)));
                    }
                    contentValues.put("memo_image_list", this.A05.A01(builder.build()));
                    contentValues.put("theme", this.A07.A01(C45908LmE.A00((C45908LmE) paymentTransaction.A00.A0L(1992012917, C45908LmE.class, -685673103))));
                    C47953Mr4 c47953Mr4 = this.A06;
                    C45678LiJ c45678LiJ2 = paymentTransaction.A08;
                    if (c45678LiJ2 == null) {
                        c45678LiJ = null;
                        C02M.A05("serializePlatformItem", -557937400);
                        try {
                            if (c45678LiJ != null) {
                                C02M.A00(-1922250305);
                                strA0T = null;
                            } else {
                                try {
                                    strA0T = c47953Mr4.A01.A0T(c45678LiJ);
                                    C02M.A00(-2146709061);
                                } catch (AbstractC79203mA e) {
                                    throw new IllegalArgumentException(e);
                                }
                            }
                            contentValues.put("platform_item", strA0T);
                            C47952Mr3 c47952Mr3 = this.A04;
                            commerceOrder = paymentTransaction.A03;
                            C02M.A05("serializeCommerceOrder", 441888130);
                            try {
                                if (commerceOrder != null) {
                                    C02M.A00(1409679905);
                                    strA0T2 = null;
                                } else {
                                    try {
                                        strA0T2 = c47952Mr3.A01.A0T(commerceOrder);
                                        C02M.A00(-1698713863);
                                    } catch (AbstractC79203mA e2) {
                                        throw new IllegalArgumentException(e2);
                                    }
                                }
                                contentValues.put("commerce_order", strA0T2);
                                if (sQLiteDatabase.update("transactions", contentValues, AbstractC10760Rg.A0Z("transaction_id", " = ? "), new String[]{str}) == 0) {
                                    AbstractC44812L6r.A1E(contentValues, sQLiteDatabase, "transactions", -2127830068);
                                    AbstractC058503g.A00(-1144780275);
                                }
                                sQLiteDatabase.setTransactionSuccessful();
                                i = 476026612;
                            } catch (Throwable th) {
                                th = th;
                                i2 = 960282027;
                                C02M.A00(i2);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            i2 = -318230480;
                        }
                    } else {
                        if (c45678LiJ2.isValidGraphServicesJNIModel()) {
                            c45678LiJ = (C45678LiJ) c45678LiJ2.reinterpret(C45678LiJ.class, 1180209620);
                        } else if ((c45678LiJ2 instanceof Tree) && c45678LiJ2.isValidGraphServicesJNIModel() && (c64z = (C64Z) C58482jf.A00().newTreeBuilder("PeerToPeerPlatformSoldItemDetail", C64Z.class, 1180209620, c45678LiJ2)) != null) {
                            c45678LiJ = (C45678LiJ) c64z.getResult(C45678LiJ.class, 1180209620);
                        }
                        C02M.A05("serializePlatformItem", -557937400);
                        if (c45678LiJ != null) {
                        }
                        contentValues.put("platform_item", strA0T);
                        C47952Mr3 c47952Mr32 = this.A04;
                        commerceOrder = paymentTransaction.A03;
                        C02M.A05("serializeCommerceOrder", 441888130);
                        if (commerceOrder != null) {
                        }
                        contentValues.put("commerce_order", strA0T2);
                        if (sQLiteDatabase.update("transactions", contentValues, AbstractC10760Rg.A0Z("transaction_id", " = ? "), new String[]{str}) == 0) {
                        }
                        sQLiteDatabase.setTransactionSuccessful();
                        i = 476026612;
                    }
                } catch (SQLException e3) {
                    this.A01.DBS("DbInsertPaymentTransactionsHandler", "A SQLException occurred when trying to insert into the database", e3);
                    i = 1237788216;
                }
                AbstractC058503g.A03(sQLiteDatabase, i);
                C02M.A00(-357219143);
            } catch (Throwable th3) {
                AbstractC058503g.A03(sQLiteDatabase, 682104198);
                throw th3;
            }
        } catch (Throwable th4) {
            C02M.A00(-1521439309);
            throw th4;
        }
    }
}
