package p000X;

import android.database.sqlite.SQLiteDatabase;
import com.google.common.base.Preconditions;
import java.util.WeakHashMap;

/* loaded from: classes11.dex */
public final class TSF {
    public static final ThreadLocal A07 = new C59889TzM();
    public boolean A00;
    public final SQLiteDatabase A01;
    public final TAL A02;
    public final TAN A03;
    public final U82 A04;
    public final Se0 A05;
    public final Se0 A06;

    public TSF(TAN tan, U82 u82) {
        Se0 se0 = new Se0();
        se0.A00 = 0;
        this.A05 = se0;
        Se0 se02 = new Se0();
        se02.A00 = 0;
        this.A06 = se02;
        this.A02 = new TAL(this);
        this.A04 = u82;
        this.A03 = tan;
        this.A01 = u82.AVx();
    }

    public static QOC A00(TSF tsf) {
        Object obj = A07.get();
        Preconditions.checkNotNull(obj);
        SQLiteDatabase sQLiteDatabase = tsf.A01;
        WeakHashMap weakHashMap = ((TAM) obj).A00;
        QOC qoc = (QOC) weakHashMap.get(sQLiteDatabase);
        if (qoc != null) {
            return qoc;
        }
        QOC qoc2 = new QOC();
        weakHashMap.put(sQLiteDatabase, qoc2);
        return qoc2;
    }

    public void A01() throws Throwable {
        int i;
        SQLiteDatabase sQLiteDatabase;
        try {
            sQLiteDatabase = this.A01;
            AbstractC058503g.A03(sQLiteDatabase, -1768553881);
        } catch (Throwable th) {
            th = th;
            try {
                boolean zInTransaction = this.A01.inTransaction();
                int iA00 = A00(this).A00(false);
                if (zInTransaction && iA00 <= 0) {
                    C18960nH.A0P("DirectTransaction", "push/popTransaction state imbalance: newDepth=%d", Integer.valueOf(iA00));
                }
                i = -398557115;
            } catch (Throwable th2) {
                th = th2;
                i = 1823735658;
            }
        }
        try {
            boolean zInTransaction2 = sQLiteDatabase.inTransaction();
            int iA002 = A00(this).A00(this.A00);
            if (zInTransaction2 && iA002 <= 0) {
                C18960nH.A0P("DirectTransaction", "push/popTransaction state imbalance: newDepth=%d", Integer.valueOf(iA002));
            }
            AbstractC11170Te.A00(925232199);
        } catch (Throwable th3) {
            th = th3;
            i = -180753045;
            AbstractC11170Te.A00(i);
            throw th;
        }
    }

    public void A02() {
        AbstractC058503g.A01(this.A01, -744652577);
        QOC qocA00 = A00(this);
        qocA00.A00++;
        if (qocA00.A01 == null) {
            qocA00.A01 = this;
        }
    }
}
