package p000X;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteOpenHelper;
import com.facebook.location.platform.api.Location;
import com.facebook.locationsharing.core.models.LiveLocationSharer;
import com.google.common.collect.ImmutableList;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.TfI, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58934TfI implements InterfaceC22098Afg {
    public Context A00;

    @Override // p000X.InterfaceC22098Afg
    public void BDZ(InterfaceC36417HRx interfaceC36417HRx, String str) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ImmutableList.Builder builder = new ImmutableList.Builder();
        C4W8 c4w8A00 = C4W8.A00(this.A00);
        Object[] objArr = {"live_location_sharers ", new String[]{"_id", "user_id", "user_name", "groupish_id", Location.LATITUDE, "longitude", "full_address", "time_millis", "expiration_time_millis", "message_id"}, "groupish_id = ?", new String[]{String.valueOf(str)}, null, null, null};
        Object obj = objArr[5];
        SQLiteOpenHelper sQLiteOpenHelper = c4w8A00.A00;
        Cursor cursorA0U = obj != null ? AbstractC56226RyZ.A0U(sQLiteOpenHelper, objArr) : sQLiteOpenHelper.getWritableDatabase().query((String) objArr[0], (String[]) objArr[1], (String) objArr[2], (String[]) objArr[3], null, null, (String) objArr[4]);
        if (cursorA0U == null) {
            throw AnonymousClass001.A0L("cursor is null");
        }
        while (!cursorA0U.isClosed()) {
            try {
                if (!cursorA0U.moveToNext()) {
                    cursorA0U.close();
                    interfaceC36417HRx.onSuccess(builder.build());
                    return;
                }
                TDX tdx = new TDX();
                tdx.A00 = cursorA0U.getLong(8);
                tdx.A01 = new com.facebook.locationsharing.core.models.Location(AnonymousClass001.A0x(), cursorA0U.getDouble(4), cursorA0U.getDouble(5), -1, cursorA0U.getLong(7));
                String string = cursorA0U.getString(1);
                tdx.A04 = string;
                C2N6.A07(string, "userId");
                String string2 = cursorA0U.getString(2);
                tdx.A05 = string2;
                C2N6.A07(string2, "userName");
                String string3 = cursorA0U.getString(6);
                tdx.A02 = string3;
                C2N6.A07(string3, ECE.A00(68));
                tdx.A03 = cursorA0U.getString(9);
                builder.add((Object) new LiveLocationSharer(tdx));
            } catch (Throwable th) {
                try {
                    cursorA0U.close();
                    throw th;
                } catch (Throwable th2) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    throw th;
                }
            }
        }
        throw AbstractC56226RyZ.A0e(null);
    }

    @Override // p000X.InterfaceC22098Afg
    public void DJp(InterfaceC36416HRw interfaceC36416HRw, LiveLocationSharer liveLocationSharer, String str) throws Throwable {
        TSF tsf;
        String str2 = liveLocationSharer.A04;
        C4W8 c4w8A00 = C4W8.A00(this.A00);
        Object[] objArr = {"live_location_sharers ", new String[]{"_id"}, "groupish_id = ? AND user_id = ?", new String[]{String.valueOf(str), String.valueOf(str2)}, null, null, null};
        Object obj = objArr[5];
        SQLiteOpenHelper sQLiteOpenHelper = c4w8A00.A00;
        Cursor cursorA0U = obj != null ? AbstractC56226RyZ.A0U(sQLiteOpenHelper, objArr) : sQLiteOpenHelper.getWritableDatabase().query((String) objArr[0], (String[]) objArr[1], (String) objArr[2], (String[]) objArr[3], null, null, (String) objArr[4]);
        if (cursorA0U == null) {
            throw AnonymousClass001.A0L("cursor is null");
        }
        long j = 0;
        while (!cursorA0U.isClosed()) {
            try {
                if (!cursorA0U.moveToNext()) {
                    cursorA0U.close();
                    C4W8 c4w8A002 = C4W8.A00(this.A00);
                    TAN tan = new TAN();
                    AbstractC11170Te.A02("DirectTransactionExecutor.startTransaction", 464807821);
                    if (j == 0) {
                        tsf = new TSF(tan, c4w8A002);
                        tsf.A02();
                        try {
                            com.facebook.locationsharing.core.models.Location location = liveLocationSharer.A01;
                            SAr sAr = new SAr();
                            QHM qhm = TSF.A00(tsf).A03.A00;
                            AbstractC22359AkK.A1T(sAr.A00, qhm.A00);
                            qhm.A01.add(sAr);
                            tsf.A05.A00++;
                            SAv sAv = new SAv(tsf.A02, tsf.A03, tsf.A04, sAr.A01);
                            if (sAv.A00 != 5) {
                                throw AnonymousClass001.A0p();
                            }
                            sAv.Cvo(liveLocationSharer.A04, 0);
                            sAv.Cvo(liveLocationSharer.A05, 1);
                            sAv.Cvo(str, 2);
                            sAv.Cvp(Double.valueOf(location.A00), 3);
                            sAv.Cvp(Double.valueOf(location.A01), 4);
                            sAv.Cvm(Long.valueOf(location.A04), 6);
                            sAv.Cvm(Long.valueOf(liveLocationSharer.A00), 7);
                            sAv.Cvo(liveLocationSharer.A02, 5);
                            sAv.Cvo(liveLocationSharer.A03, 8);
                            sAv.A8x();
                            tsf.A01.setTransactionSuccessful();
                            tsf.A00 = true;
                            tsf.A01();
                        } finally {
                        }
                    } else {
                        tsf = new TSF(tan, c4w8A002);
                        tsf.A02();
                        try {
                            com.facebook.locationsharing.core.models.Location location2 = liveLocationSharer.A01;
                            SAu sAu = new SAu();
                            QHM qhm2 = TSF.A00(tsf).A03.A00;
                            AbstractC22359AkK.A1T(sAu.A00, qhm2.A00);
                            qhm2.A01.add(sAu);
                            SAp sAp = (SAp) AbstractC57459Snp.A00(sAu, tsf);
                            Double dValueOf = Double.valueOf(location2.A00);
                            InterfaceC60146UAo interfaceC60146UAo = sAp.A00;
                            interfaceC60146UAo.Cvp(dValueOf, 1);
                            interfaceC60146UAo.Cvp(Double.valueOf(location2.A01), 2);
                            interfaceC60146UAo.Cvm(Long.valueOf(location2.A04), 4);
                            interfaceC60146UAo.Cvm(Long.valueOf(liveLocationSharer.A00), 5);
                            interfaceC60146UAo.Cvo(liveLocationSharer.A05, 0);
                            interfaceC60146UAo.Cvo(liveLocationSharer.A02, 3);
                            interfaceC60146UAo.Cvo(liveLocationSharer.A03, 6);
                            interfaceC60146UAo.Cvm(Long.valueOf(j), 7);
                            interfaceC60146UAo.A8x();
                            tsf.A01.setTransactionSuccessful();
                            tsf.A00 = true;
                        } finally {
                        }
                    }
                    interfaceC36416HRw.onSuccess();
                    return;
                }
                j = cursorA0U.getLong(0);
            } catch (Throwable th) {
                try {
                    cursorA0U.close();
                    throw th;
                } catch (Throwable th2) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    throw th;
                }
            }
        }
        throw AbstractC56226RyZ.A0e(null);
    }
}
