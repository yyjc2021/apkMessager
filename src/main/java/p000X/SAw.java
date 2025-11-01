package p000X;

import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;

/* loaded from: classes11.dex */
public final class SAw extends AbstractC58893TeZ {
    @Override // p000X.AbstractC58893TeZ
    public /* bridge */ /* synthetic */ void A00(int i) {
        super.A00(i);
    }

    @Override // p000X.InterfaceC60146UAo
    public void A8x() {
        SQLiteStatement sQLiteStatementCompileStatement;
        SQLiteDatabase sQLiteDatabaseAVx = this.A06.AVx();
        TDF tdf = this.A04;
        String strA0n = this.A07;
        synchronized (tdf) {
            C58394TCv c58394TCvA00 = TDF.A00(sQLiteDatabaseAVx, tdf);
            sQLiteStatementCompileStatement = c58394TCvA00.A02;
            if (sQLiteStatementCompileStatement == null) {
                if (strA0n == null) {
                    String str = tdf.A00;
                    String[] strArr = tdf.A03;
                    String str2 = tdf.A01;
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("UPDATE ");
                    sbA0k.append(str);
                    sbA0k.append(" SET ");
                    int i = 0;
                    while (i < strArr.length) {
                        sbA0k.append(i > 0 ? InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1 : "");
                        sbA0k.append(strArr[i]);
                        sbA0k.append("=?");
                        i++;
                    }
                    strA0n = C18P.A0n(" WHERE ", str2, sbA0k);
                }
                sQLiteStatementCompileStatement = sQLiteDatabaseAVx.compileStatement(strA0n);
                c58394TCvA00.A02 = sQLiteStatementCompileStatement;
            }
        }
        Object[] objArr = this.A02;
        int length = objArr.length;
        int i2 = 0;
        while (i2 < length) {
            int i3 = i2 + 1;
            DatabaseUtils.bindObjectToProgram(sQLiteStatementCompileStatement, i3, objArr[i2]);
            i2 = i3;
        }
        try {
            C24750yX.A0G(sQLiteStatementCompileStatement, 0);
            AbstractC058503g.A00(-1224059165);
            sQLiteStatementCompileStatement.executeUpdateDelete();
            AbstractC058503g.A00(1913163113);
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
