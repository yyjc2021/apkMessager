package p000X;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Pair;
import com.facebook.locationsharing.core.models.LiveLocationSession;
import com.google.common.collect.ImmutableList;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.TfH, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58933TfH implements InterfaceC44552KyY {
    public Context A00;
    public String A01;

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0117, code lost:
    
        throw p000X.AbstractC56226RyZ.A0e(r3.A00);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.TsD] */
    /* JADX WARN: Type inference failed for: r3v2, types: [X.TsD] */
    /* JADX WARN: Type inference failed for: r3v3, types: [X.TsD] */
    /* JADX WARN: Type inference failed for: r3v4, types: [X.TsD] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Pair A00(String str) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        long j;
        C4W8 c4w8A00 = C4W8.A00(this.A00);
        String str2 = this.A01;
        boolean zIsEmpty = str2.isEmpty();
        long j2 = 0;
        ?? sAm = new Object[7];
        sAm[0] = "live_location_sessions ";
        try {
            if (zIsEmpty) {
                sAm[1] = new String[]{"_id", "start_time_millis"};
                sAm[2] = "groupish_id = ?";
                sAm[3] = new String[]{String.valueOf(str)};
                sAm[4] = 0;
                sAm[5] = 0;
                sAm[6] = 0;
                ?? r1 = sAm[5];
                SQLiteOpenHelper sQLiteOpenHelper = c4w8A00.A00;
                sAm = new SAl(r1 != 0 ? AbstractC56226RyZ.A0U(sQLiteOpenHelper, sAm) : sQLiteOpenHelper.getWritableDatabase().query((String) sAm[0], (String[]) sAm[1], (String) sAm[2], (String[]) sAm[3], null, null, (String) sAm[4]));
                j = 0;
                while (true) {
                    Cursor cursor = sAm.A01;
                    if (!cursor.isClosed()) {
                        if (!cursor.moveToNext()) {
                            break;
                        }
                        j2 = cursor.getLong(0);
                        j = cursor.getLong(1);
                    } else {
                        break;
                    }
                }
            } else {
                sAm[1] = new String[]{"_id", "start_time_millis"};
                sAm[2] = "groupish_id = ? AND user_alias_id = ?";
                sAm[3] = new String[]{String.valueOf(str), String.valueOf(str2)};
                sAm[4] = 0;
                sAm[5] = 0;
                sAm[6] = 0;
                ?? r12 = sAm[5];
                SQLiteOpenHelper sQLiteOpenHelper2 = c4w8A00.A00;
                sAm = new SAm(r12 != 0 ? AbstractC56226RyZ.A0U(sQLiteOpenHelper2, sAm) : sQLiteOpenHelper2.getWritableDatabase().query((String) sAm[0], (String[]) sAm[1], (String) sAm[2], (String[]) sAm[3], null, null, (String) sAm[4]));
                j = 0;
                while (true) {
                    Cursor cursor2 = sAm.A01;
                    if (!cursor2.isClosed()) {
                        if (!cursor2.moveToNext()) {
                            break;
                        }
                        j2 = cursor2.getLong(0);
                        j = cursor2.getLong(1);
                    } else {
                        throw AbstractC56226RyZ.A0e(sAm.A00);
                    }
                }
            }
            sAm.close();
            return Pair.create(Long.valueOf(j2), Long.valueOf(j));
        } catch (Throwable th) {
            try {
                sAm.close();
                throw th;
            } catch (Throwable th2) {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                throw th;
            }
        }
    }

    @Override // p000X.InterfaceC44552KyY
    public void ANf(InterfaceC36416HRw interfaceC36416HRw, String str) throws Throwable {
        C4W8 c4w8A00 = C4W8.A00(this.A00);
        TAN tan = new TAN();
        AbstractC11170Te.A02("DirectTransactionExecutor.startTransaction", 464807821);
        TSF tsf = new TSF(tan, c4w8A00);
        tsf.A02();
        try {
            SAs sAs = new SAs();
            QHM qhm = TSF.A00(tsf).A03.A00;
            AbstractC22359AkK.A1T(sAs.A00, qhm.A00);
            qhm.A01.add(sAs);
            SAn sAn = (SAn) AbstractC57459Snp.A00(sAs, tsf);
            InterfaceC60146UAo interfaceC60146UAo = sAn.A00;
            interfaceC60146UAo.Cvm(0L, 0);
            interfaceC60146UAo.Cvm((Long) A00(str).first, 1);
            sAn.A00.A8x();
            tsf.A01.setTransactionSuccessful();
            tsf.A00 = true;
            tsf.A01();
            interfaceC36416HRw.onSuccess();
        } catch (Throwable th) {
            tsf.A01();
            throw th;
        }
    }

    /* JADX WARN: Not initialized variable reg: 5, insn: 0x01a3: INVOKE (r5 I:android.database.Cursor) INTERFACE call: android.database.Cursor.close():void A[Catch: all -> 0x01a7, MD:():void (c), TRY_ENTER, TRY_LEAVE], block:B:47:0x01a3 */
    @Override // p000X.InterfaceC44552KyY
    public void AXS(AbstractC21115A8x abstractC21115A8x, String str) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Cursor cursorClose;
        Object obj;
        LiveLocationSession liveLocationSession;
        boolean zIsEmpty = this.A01.isEmpty();
        C4W8 c4w8A00 = C4W8.A00(this.A00);
        try {
            if (zIsEmpty) {
                obj = null;
                Object[] objArr = {"live_location_sessions ", new String[]{"_id", "user_alias_id", "session_id", "optimistic_session_id", "groupish_id", "start_time_millis", "expiration_time_millis", "message_id"}, "groupish_id = ? AND (expiration_time_millis > 0 OR expiration_time_millis = -1)", new String[]{String.valueOf(str)}, null, null, null};
                Object obj2 = objArr[5];
                SQLiteOpenHelper sQLiteOpenHelper = c4w8A00.A00;
                Cursor cursorA0U = obj2 != null ? AbstractC56226RyZ.A0U(sQLiteOpenHelper, objArr) : sQLiteOpenHelper.getWritableDatabase().query((String) objArr[0], (String[]) objArr[1], (String) objArr[2], (String[]) objArr[3], null, null, (String) objArr[4]);
                if (cursorA0U == null) {
                    throw AnonymousClass001.A0L("cursor is null");
                }
                liveLocationSession = null;
                while (!cursorA0U.isClosed()) {
                    if (cursorA0U.moveToNext()) {
                        long j = cursorA0U.getLong(6);
                        String string = cursorA0U.getString(4);
                        C2N6.A07(string, "groupishId");
                        String string2 = cursorA0U.getString(2);
                        C2N6.A07(string2, "sessionId");
                        String string3 = cursorA0U.getString(1);
                        C2N6.A07(string3, "userAliasId");
                        liveLocationSession = new LiveLocationSession(null, null, string, cursorA0U.getString(7), null, string2, string3, 0, j, cursorA0U.getLong(5), AnonymousClass001.A1N(cursorA0U.getInt(3)));
                    } else {
                        cursorA0U.close();
                    }
                }
                throw AbstractC56226RyZ.A0e(null);
            }
            obj = null;
            Object[] objArr2 = {"live_location_sessions ", new String[]{"_id", "user_alias_id", "session_id", "optimistic_session_id", "groupish_id", "start_time_millis", "expiration_time_millis", "message_id"}, "groupish_id = ? AND user_alias_id = ? AND (expiration_time_millis > 0 OR expiration_time_millis = -1)", new String[]{String.valueOf(str), String.valueOf(this.A01)}, null, null, null};
            Object obj3 = objArr2[5];
            SQLiteOpenHelper sQLiteOpenHelper2 = c4w8A00.A00;
            Cursor cursorA0U2 = obj3 != null ? AbstractC56226RyZ.A0U(sQLiteOpenHelper2, objArr2) : sQLiteOpenHelper2.getWritableDatabase().query((String) objArr2[0], (String[]) objArr2[1], (String) objArr2[2], (String[]) objArr2[3], null, null, (String) objArr2[4]);
            if (cursorA0U2 == null) {
                throw AnonymousClass001.A0L("cursor is null");
            }
            liveLocationSession = null;
            while (!cursorA0U2.isClosed()) {
                if (cursorA0U2.moveToNext()) {
                    long j2 = cursorA0U2.getLong(6);
                    String string4 = cursorA0U2.getString(4);
                    C2N6.A07(string4, "groupishId");
                    String string5 = cursorA0U2.getString(2);
                    C2N6.A07(string5, "sessionId");
                    String string6 = cursorA0U2.getString(1);
                    C2N6.A07(string6, "userAliasId");
                    liveLocationSession = new LiveLocationSession(null, null, string4, cursorA0U2.getString(7), null, string5, string6, 0, j2, cursorA0U2.getLong(5), AnonymousClass001.A1N(cursorA0U2.getInt(3)));
                } else {
                    cursorA0U2.close();
                }
            }
            throw AbstractC56226RyZ.A0e(null);
            if (liveLocationSession == null || !JDI.A00(liveLocationSession)) {
                abstractC21115A8x.A00(obj);
            } else {
                abstractC21115A8x.A00(liveLocationSession);
            }
        } catch (Throwable th) {
            try {
                cursorClose.close();
                throw th;
            } catch (Throwable th2) {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                throw th;
            }
        }
    }

    /* JADX WARN: Not initialized variable reg: 5, insn: 0x01a6: INVOKE (r5 I:android.database.Cursor) INTERFACE call: android.database.Cursor.close():void A[Catch: all -> 0x01aa, MD:():void (c), TRY_ENTER, TRY_LEAVE], block:B:43:0x01a6 */
    @Override // p000X.InterfaceC44552KyY
    public void AXT(InterfaceC36417HRx interfaceC36417HRx) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Cursor cursorClose;
        Cursor cursorA0U;
        boolean zIsEmpty = this.A01.isEmpty();
        ImmutableList.Builder builder = ImmutableList.builder();
        C4W8 c4w8A00 = C4W8.A00(this.A00);
        try {
            if (zIsEmpty) {
                Object[] objArr = {"live_location_sessions ", new String[]{"_id", "user_alias_id", "session_id", "optimistic_session_id", "groupish_id", "start_time_millis", "expiration_time_millis", "message_id"}, "expiration_time_millis > 0 OR expiration_time_millis = -1", null, null, null, null};
                Object obj = objArr[5];
                SQLiteOpenHelper sQLiteOpenHelper = c4w8A00.A00;
                cursorA0U = obj != null ? AbstractC56226RyZ.A0U(sQLiteOpenHelper, objArr) : sQLiteOpenHelper.getWritableDatabase().query((String) objArr[0], (String[]) objArr[1], (String) objArr[2], (String[]) objArr[3], null, null, (String) objArr[4]);
                if (cursorA0U == null) {
                    throw AnonymousClass001.A0L("cursor is null");
                }
                while (!cursorA0U.isClosed()) {
                    if (cursorA0U.moveToNext()) {
                        long j = cursorA0U.getLong(6);
                        String string = cursorA0U.getString(4);
                        C2N6.A07(string, "groupishId");
                        String string2 = cursorA0U.getString(2);
                        C2N6.A07(string2, "sessionId");
                        String string3 = cursorA0U.getString(1);
                        C2N6.A07(string3, "userAliasId");
                        LiveLocationSession liveLocationSession = new LiveLocationSession(null, null, string, cursorA0U.getString(7), null, string2, string3, 0, j, cursorA0U.getLong(5), AnonymousClass001.A1N(cursorA0U.getInt(3)));
                        if (JDI.A00(liveLocationSession)) {
                            builder.add((Object) liveLocationSession);
                        }
                    }
                }
                throw AbstractC56226RyZ.A0e(null);
            }
            Object[] objArr2 = {"live_location_sessions ", new String[]{"_id", "user_alias_id", "session_id", "optimistic_session_id", "groupish_id", "start_time_millis", "expiration_time_millis", "message_id"}, "user_alias_id = ? AND (expiration_time_millis > 0 OR expiration_time_millis = -1)", new String[]{String.valueOf(this.A01)}, null, null, null};
            Object obj2 = objArr2[5];
            SQLiteOpenHelper sQLiteOpenHelper2 = c4w8A00.A00;
            cursorA0U = obj2 != null ? AbstractC56226RyZ.A0U(sQLiteOpenHelper2, objArr2) : sQLiteOpenHelper2.getWritableDatabase().query((String) objArr2[0], (String[]) objArr2[1], (String) objArr2[2], (String[]) objArr2[3], null, null, (String) objArr2[4]);
            if (cursorA0U == null) {
                throw AnonymousClass001.A0L("cursor is null");
            }
            while (!cursorA0U.isClosed()) {
                if (cursorA0U.moveToNext()) {
                    long j2 = cursorA0U.getLong(6);
                    String string4 = cursorA0U.getString(4);
                    C2N6.A07(string4, "groupishId");
                    String string5 = cursorA0U.getString(2);
                    C2N6.A07(string5, "sessionId");
                    String string6 = cursorA0U.getString(1);
                    C2N6.A07(string6, "userAliasId");
                    LiveLocationSession liveLocationSession2 = new LiveLocationSession(null, null, string4, cursorA0U.getString(7), null, string5, string6, 0, j2, cursorA0U.getLong(5), AnonymousClass001.A1N(cursorA0U.getInt(3)));
                    if (JDI.A00(liveLocationSession2)) {
                        builder.add((Object) liveLocationSession2);
                    }
                }
            }
            throw AbstractC56226RyZ.A0e(null);
            cursorA0U.close();
            interfaceC36417HRx.onSuccess(builder.build());
        } catch (Throwable th) {
            try {
                cursorClose.close();
                throw th;
            } catch (Throwable th2) {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                throw th;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.TSF, int] */
    @Override // p000X.InterfaceC44552KyY
    public void DJo(InterfaceC36416HRw interfaceC36416HRw, LiveLocationSession liveLocationSession) throws Throwable {
        TSF tsf;
        Pair pairA00 = A00(liveLocationSession.A05);
        long jA07 = AnonymousClass001.A07(pairA00.first);
        long jA072 = AnonymousClass001.A07(pairA00.second);
        ?? r2 = (jA07 > 0L ? 1 : (jA07 == 0L ? 0 : -1));
        C4W8 c4w8A00 = C4W8.A00(this.A00);
        TAN tan = new TAN();
        AbstractC11170Te.A02("DirectTransactionExecutor.startTransaction", 464807821);
        try {
            if (r2 == 0) {
                tsf = new TSF(tan, c4w8A00);
                tsf.A02();
                SAq sAq = new SAq();
                QHM qhm = TSF.A00(tsf).A03.A00;
                AbstractC22359AkK.A1T(sAq.A00, qhm.A00);
                qhm.A01.add(sAq);
                tsf.A05.A00++;
                SAv sAv = new SAv(tsf.A02, tsf.A03, tsf.A04, sAq.A01);
                if (sAv.A00 != 5) {
                    throw AnonymousClass001.A0p();
                }
                sAv.Cvo(liveLocationSession.A08, 1);
                sAv.Cvo(liveLocationSession.A09, 0);
                sAv.Cvn(Boolean.valueOf(liveLocationSession.A0A));
                sAv.Cvo(liveLocationSession.A05, 3);
                sAv.Cvm(Long.valueOf(liveLocationSession.A02), 4);
                sAv.Cvm(Long.valueOf(liveLocationSession.A01), 5);
                sAv.Cvo(liveLocationSession.A06, 6);
                sAv.A8x();
                tsf.A01.setTransactionSuccessful();
            } else {
                tsf = new TSF(tan, c4w8A00);
                tsf.A02();
                SAt sAt = new SAt();
                QHM qhm2 = TSF.A00(tsf).A03.A00;
                AbstractC22359AkK.A1T(sAt.A00, qhm2.A00);
                qhm2.A01.add(sAt);
                SAo sAo = (SAo) AbstractC57459Snp.A00(sAt, tsf);
                String str = liveLocationSession.A08;
                InterfaceC60146UAo interfaceC60146UAo = sAo.A00;
                interfaceC60146UAo.Cvo(str, 1);
                interfaceC60146UAo.Cvo(liveLocationSession.A09, 0);
                interfaceC60146UAo.Cvn(Boolean.valueOf(liveLocationSession.A0A));
                interfaceC60146UAo.Cvm(Long.valueOf(Math.max(jA072, liveLocationSession.A02)), 3);
                interfaceC60146UAo.Cvm(Long.valueOf(liveLocationSession.A01), 4);
                interfaceC60146UAo.Cvo(liveLocationSession.A06, 5);
                interfaceC60146UAo.Cvm(Long.valueOf(jA07), 6);
                interfaceC60146UAo.A8x();
                tsf.A01.setTransactionSuccessful();
            }
            tsf.A00 = true;
            tsf.A01();
            interfaceC36416HRw.onSuccess();
        } catch (Throwable th) {
            r2.A01();
            throw th;
        }
    }
}
