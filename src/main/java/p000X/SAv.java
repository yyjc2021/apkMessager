package p000X;

import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.util.SparseArray;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public final class SAv extends AbstractC58893TeZ {
    @Override // p000X.AbstractC58893TeZ
    public /* bridge */ /* synthetic */ void A00(int i) {
        super.A00(i);
    }

    @Override // p000X.InterfaceC60146UAo
    public void A8x() {
        boolean z;
        SQLiteStatement sQLiteStatementCompileStatement;
        int i;
        int length;
        String strA0e;
        U82 u82 = this.A06;
        SQLiteDatabase sQLiteDatabaseAVx = u82.AVx();
        int length2 = this.A03.length;
        String[] strArr = new String[length2];
        Object[] objArr = this.A02;
        int[] iArr = this.A01;
        for (int i2 = 0; i2 < length2; i2++) {
            Object obj = objArr[iArr[i2]];
            strArr[i2] = obj != null ? obj.toString() : null;
        }
        TDF tdf = this.A04;
        long j = -1;
        if (length2 > 0) {
            synchronized (tdf) {
                C58394TCv c58394TCvA00 = TDF.A00(sQLiteDatabaseAVx, tdf);
                int i3 = 0;
                int i4 = 0;
                do {
                    if (strArr[i3] == null) {
                        i4 |= 1 << i3;
                    }
                    i3++;
                } while (i3 < length2);
                SparseArray sparseArray = c58394TCvA00.A03;
                strA0e = (String) sparseArray.get(i4);
                if (strA0e == null) {
                    String str = tdf.A00;
                    String[] strArr2 = tdf.A04;
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("SELECT ");
                    sbA0k.append("_id");
                    sbA0k.append(" FROM ");
                    sbA0k.append(str);
                    sbA0k.append(" WHERE ");
                    for (int i5 = 0; i5 < strArr2.length; i5++) {
                        if (i5 > 0) {
                            sbA0k.append(" AND ");
                        }
                        sbA0k.append(strArr2[i5]);
                        sbA0k.append(strArr[i5] == null ? " IS NULL" : "=?");
                    }
                    strA0e = AnonymousClass001.A0e(" LIMIT 1", sbA0k);
                    sparseArray.put(i4, strA0e);
                }
            }
            ArrayList arrayListA0u = AnonymousClass001.A0u(length2);
            int i6 = 0;
            do {
                String str2 = strArr[i6];
                if (str2 != null) {
                    arrayListA0u.add(str2);
                }
                i6++;
            } while (i6 < length2);
            Cursor cursorRawQuery = sQLiteDatabaseAVx.rawQuery(strA0e, (String[]) arrayListA0u.toArray(new String[arrayListA0u.size()]));
            try {
                int columnCount = cursorRawQuery.getColumnCount();
                if (columnCount > 1) {
                    throw AbstractC10760Rg.A03("Expected 1 column, got ", columnCount);
                }
                j = cursorRawQuery.moveToFirst() ? cursorRawQuery.getLong(0) : -1L;
            } finally {
                cursorRawQuery.close();
            }
        }
        int i7 = 0;
        if (j == -1) {
            z = true;
            SQLiteDatabase sQLiteDatabaseAVx2 = u82.AVx();
            synchronized (tdf) {
                C58394TCv c58394TCvA002 = TDF.A00(sQLiteDatabaseAVx2, tdf);
                sQLiteStatementCompileStatement = c58394TCvA002.A00;
                if (sQLiteStatementCompileStatement == null) {
                    StringBuilder sbA0k2 = AnonymousClass001.A0k();
                    sbA0k2.append("INSERT");
                    sbA0k2.append(" INTO ");
                    sbA0k2.append(tdf.A00);
                    sbA0k2.append('(');
                    int i8 = 0;
                    int i9 = 0;
                    while (true) {
                        String[] strArr3 = tdf.A03;
                        length = strArr3.length;
                        if (i9 >= length) {
                            break;
                        }
                        sbA0k2.append(i9 > 0 ? InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1 : "");
                        sbA0k2.append(strArr3[i9]);
                        i9++;
                    }
                    sbA0k2.append(')');
                    sbA0k2.append(" VALUES (");
                    while (i8 < length) {
                        sbA0k2.append(i8 > 0 ? ",?" : "?");
                        i8++;
                    }
                    sQLiteStatementCompileStatement = sQLiteDatabaseAVx2.compileStatement(AnonymousClass001.A0g(sbA0k2, ')'));
                    c58394TCvA002.A00 = sQLiteStatementCompileStatement;
                }
            }
        } else {
            z = false;
            SQLiteDatabase sQLiteDatabaseAVx3 = u82.AVx();
            synchronized (tdf) {
                C58394TCv c58394TCvA003 = TDF.A00(sQLiteDatabaseAVx3, tdf);
                sQLiteStatementCompileStatement = c58394TCvA003.A01;
                if (sQLiteStatementCompileStatement == null) {
                    StringBuilder sbA0k3 = AnonymousClass001.A0k();
                    sbA0k3.append("UPDATE ");
                    sbA0k3.append(tdf.A00);
                    sbA0k3.append(" SET ");
                    int i10 = 0;
                    while (true) {
                        String[] strArr4 = tdf.A03;
                        if (i10 >= strArr4.length) {
                            break;
                        }
                        sbA0k3.append(i10 > 0 ? InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1 : "");
                        sbA0k3.append(strArr4[i10]);
                        sbA0k3.append("=?");
                        i10++;
                    }
                    sbA0k3.append(" WHERE ");
                    sbA0k3.append("_id");
                    sQLiteStatementCompileStatement = sQLiteDatabaseAVx3.compileStatement(AnonymousClass001.A0e("=?", sbA0k3));
                    c58394TCvA003.A01 = sQLiteStatementCompileStatement;
                }
            }
            sQLiteStatementCompileStatement.bindLong(this.A08.length + 1, j);
        }
        int length3 = objArr.length;
        while (i7 < length3) {
            int i11 = i7 + 1;
            DatabaseUtils.bindObjectToProgram(sQLiteStatementCompileStatement, i11, objArr[i7]);
            i7 = i11;
        }
        try {
            if (z) {
                AbstractC058503g.A00(-2038690264);
                sQLiteStatementCompileStatement.executeInsert();
                i = 123914462;
            } else {
                AbstractC058503g.A00(1426615759);
                sQLiteStatementCompileStatement.execute();
                i = 1848906915;
            }
            AbstractC058503g.A00(i);
            TAL tal = this.A05;
            if (tal != null) {
                tal.A00.A06.A00++;
            }
        } finally {
            sQLiteStatementCompileStatement.clearBindings();
        }
    }

    @Override // p000X.AbstractC58893TeZ, p000X.InterfaceC60146UAo
    public /* bridge */ /* synthetic */ void Cvm(Long l, int i) {
        super.Cvm(l, i);
    }

    @Override // p000X.AbstractC58893TeZ, p000X.InterfaceC60146UAo
    public /* bridge */ /* synthetic */ void Cvn(Boolean bool) {
        super.Cvn(bool);
    }

    @Override // p000X.AbstractC58893TeZ, p000X.InterfaceC60146UAo
    public /* bridge */ /* synthetic */ void Cvo(String str, int i) {
        super.Cvo(str, i);
    }

    @Override // p000X.AbstractC58893TeZ, p000X.InterfaceC60146UAo
    public /* bridge */ /* synthetic */ void Cvp(Double d, int i) {
        super.Cvp(d, i);
    }
}
