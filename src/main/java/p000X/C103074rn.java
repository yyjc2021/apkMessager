package p000X;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import android.database.sqlite.SQLiteStatement;
import android.text.TextUtils;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.4rn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C103074rn implements InterfaceC165557oC {
    public static final C0K4 A01;
    public static final C0K4 A02;
    public static final String[] A03 = {"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};
    public static final String[] A04 = new String[0];
    public final SQLiteDatabase A00;

    static {
        Integer num = C0RG.A0C;
        A02 = AnonymousClass016.A00(num, new C50875OgC(1));
        A01 = AnonymousClass016.A00(num, new C50875OgC(2));
    }

    public C103074rn(SQLiteDatabase sQLiteDatabase) {
        this.A00 = sQLiteDatabase;
    }

    @Override // p000X.InterfaceC165557oC
    public void ABP() {
        AbstractC058503g.A01(this.A00, 688438778);
    }

    @Override // p000X.InterfaceC165557oC
    public void ABQ() {
        AbstractC058503g.A02(this.A00, 532084787);
    }

    @Override // p000X.InterfaceC165557oC
    public void ABR() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C0K4 c0k4 = A01;
        if (c0k4.getValue() != null) {
            C0K4 c0k42 = A02;
            if (c0k42.getValue() != null) {
                Method method = (Method) c0k4.getValue();
                C24750yX.A0F(method);
                Method method2 = (Method) c0k42.getValue();
                C24750yX.A0F(method2);
                Object objInvoke = method2.invoke(this.A00, null);
                if (objInvoke == null) {
                    throw AnonymousClass001.A0O();
                }
                Integer numA10 = AbstractC93734aB.A10();
                method.invoke(objInvoke, numA10, null, numA10, null);
                return;
            }
        }
        ABP();
    }

    @Override // p000X.InterfaceC165557oC
    public InterfaceC165227nZ AH5(String str) throws SQLException {
        C24750yX.A0G(str, 0);
        SQLiteStatement sQLiteStatementCompileStatement = this.A00.compileStatement(str);
        C24750yX.A0C(sQLiteStatementCompileStatement);
        return new C4rw(sQLiteStatementCompileStatement);
    }

    @Override // p000X.InterfaceC165557oC
    public void ARY() {
        AbstractC058503g.A03(this.A00, 1333384080);
    }

    @Override // p000X.InterfaceC165557oC
    public void ASS(String str) throws SQLException {
        C24750yX.A0G(str, 0);
        SQLiteDatabase sQLiteDatabase = this.A00;
        AbstractC058503g.A00(-173499278);
        sQLiteDatabase.execSQL(str);
        AbstractC058503g.A00(-2047116047);
    }

    @Override // p000X.InterfaceC165557oC
    public void AST(Object[] objArr) throws SQLException {
        C24750yX.A0G(objArr, 1);
        SQLiteDatabase sQLiteDatabase = this.A00;
        AbstractC058503g.A00(1890838778);
        sQLiteDatabase.execSQL("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", objArr);
        AbstractC058503g.A00(1803905865);
    }

    @Override // p000X.InterfaceC165557oC
    public boolean BSy() {
        return this.A00.inTransaction();
    }

    @Override // p000X.InterfaceC165557oC
    public boolean Bcj() {
        return this.A00.isWriteAheadLoggingEnabled();
    }

    @Override // p000X.InterfaceC165557oC
    public Cursor CkJ(final InterfaceC163417kQ interfaceC163417kQ) {
        final C08Q c08q = new C08Q() { // from class: X.4rr
            @Override // p000X.C08Q
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                InterfaceC163417kQ interfaceC163417kQ2 = interfaceC163417kQ;
                SQLiteCursorDriver sQLiteCursorDriver = (SQLiteCursorDriver) obj2;
                String str = (String) obj3;
                SQLiteQuery sQLiteQuery = (SQLiteQuery) obj4;
                String[] strArr = C103074rn.A03;
                if (sQLiteQuery == null) {
                    C24750yX.A0F(sQLiteQuery);
                }
                interfaceC163417kQ2.ABz(new C103124rt(sQLiteQuery));
                return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
            }
        };
        Cursor cursorRawQueryWithFactory = this.A00.rawQueryWithFactory(new SQLiteDatabase.CursorFactory() { // from class: X.4rs
            @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
            public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                C08Q c08q2 = c08q;
                String[] strArr = C103074rn.A03;
                return (Cursor) c08q2.invoke(sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
            }
        }, interfaceC163417kQ.BF5(), A04, null);
        C24750yX.A0C(cursorRawQueryWithFactory);
        return cursorRawQueryWithFactory;
    }

    @Override // p000X.InterfaceC165557oC
    public Cursor CkK(String str) {
        C24750yX.A0G(str, 0);
        C48910NdB c48910NdB = new C48910NdB();
        c48910NdB.A00 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return CkJ(c48910NdB);
    }

    @Override // p000X.InterfaceC165557oC
    public void D5i() {
        this.A00.setTransactionSuccessful();
    }

    @Override // p000X.InterfaceC165557oC
    public int DHS(ContentValues contentValues, Object[] objArr) throws SQLException {
        double dA00;
        long jA07;
        int iA01;
        C24750yX.A0G(contentValues, 2);
        if (contentValues.size() == 0) {
            throw AnonymousClass001.A0L("Empty values");
        }
        int size = contentValues.size();
        Object[] objArr2 = new Object[size];
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(AbstractC56223RyW.A00(29));
        sbA0k.append(A03[3]);
        sbA0k.append("WorkSpec");
        sbA0k.append(" SET ");
        Iterator<String> it = contentValues.keySet().iterator();
        int i = 0;
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            sbA0k.append(i > 0 ? InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1 : "");
            sbA0k.append(strA0h);
            objArr2[i] = contentValues.get(strA0h);
            sbA0k.append("=?");
            i++;
        }
        for (int i2 = size; i2 < size; i2++) {
            objArr2[i2] = objArr[i2 - size];
        }
        if (!TextUtils.isEmpty("last_enqueue_time = 0 AND interval_duration <> 0 ")) {
            sbA0k.append(" WHERE ");
            sbA0k.append("last_enqueue_time = 0 AND interval_duration <> 0 ");
        }
        InterfaceC165227nZ interfaceC165227nZAH5 = AH5(sbA0k.toString());
        int i3 = 0;
        while (i3 < size) {
            Object obj = objArr2[i3];
            i3++;
            if (obj == null) {
                interfaceC165227nZAH5.ABs(i3);
            } else if (obj instanceof byte[]) {
                interfaceC165227nZAH5.ABk(i3, (byte[]) obj);
            } else {
                if (obj instanceof Float) {
                    dA00 = C18N.A00(obj);
                } else if (obj instanceof Double) {
                    dA00 = ((Number) obj).doubleValue();
                } else {
                    if (obj instanceof Long) {
                        jA07 = AnonymousClass001.A07(obj);
                    } else {
                        if (obj instanceof Integer) {
                            iA01 = AnonymousClass001.A01(obj);
                        } else if (obj instanceof Short) {
                            iA01 = ((Number) obj).shortValue();
                        } else if (obj instanceof Byte) {
                            iA01 = ((Number) obj).byteValue();
                        } else if (obj instanceof String) {
                            interfaceC165227nZAH5.ABw(i3, (String) obj);
                        } else {
                            if (!(obj instanceof Boolean)) {
                                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                                sbA0k2.append("Cannot bind ");
                                sbA0k2.append(obj);
                                sbA0k2.append(AbstractC50862Ofx.A00(50));
                                sbA0k2.append(i3);
                                throw AnonymousClass001.A0M(" Supported types: Null, ByteArray, Float, Double, Long, Int, Short, Byte, String", sbA0k2);
                            }
                            jA07 = AbstractC93754aD.A07(AnonymousClass001.A1U(obj) ? 1 : 0);
                        }
                        jA07 = iA01;
                    }
                    interfaceC165227nZAH5.ABr(i3, jA07);
                }
                interfaceC165227nZAH5.ABm(i3, dA00);
            }
        }
        SQLiteStatement sQLiteStatement = ((C4rw) interfaceC165227nZAH5).A00;
        AbstractC058503g.A00(-959512267);
        int iExecuteUpdateDelete = sQLiteStatement.executeUpdateDelete();
        AbstractC058503g.A00(1643129917);
        return iExecuteUpdateDelete;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.A00.close();
    }

    @Override // p000X.InterfaceC165557oC
    public boolean isOpen() {
        return this.A00.isOpen();
    }
}
