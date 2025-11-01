package p000X;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.collect.ImmutableList;

/* renamed from: X.1i9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C36671i9 extends AbstractC877546r {
    public static final String A00;
    public static final String[] A01;
    public static final String[] A02;
    public static final C4AK A03;
    public static final ImmutableList A04;
    public static final ImmutableList A05;

    static {
        C275219w c275219w = AbstractC36691iB.A05;
        C275219w c275219w2 = AbstractC36691iB.A04;
        C275219w c275219w3 = AbstractC36691iB.A06;
        C275219w c275219w4 = AbstractC36691iB.A00;
        A04 = ImmutableList.m417of((Object) c275219w, (Object) c275219w2, (Object) c275219w3, (Object) c275219w4, (Object) AbstractC36691iB.A02, (Object) AbstractC36691iB.A03, (Object) AbstractC36691iB.A01);
        ImmutableList immutableListM414of = ImmutableList.m414of((Object) c275219w, (Object) c275219w4, (Object) c275219w2, (Object) c275219w3);
        A05 = immutableListM414of;
        A01 = new String[]{"user_fbid"};
        A02 = new String[]{"user_fbid", "score", "ranking_index", TraceFieldType.RequestID, "entity_type"};
        A03 = new C36701iC(ImmutableList.m412of((Object) c275219w, (Object) c275219w3));
        A00 = AbstractC877546r.A03(immutableListM414of, "contact_scores", "score_index");
    }

    public C36671i9() {
        super(A03, A04, "contact_scores");
    }

    @Override // p000X.AbstractC877546r
    public void A07(SQLiteDatabase sQLiteDatabase) throws SQLException {
        super.A07(sQLiteDatabase);
        String str = A00;
        AbstractC058503g.A00(-1105530678);
        sQLiteDatabase.execSQL(str);
        AbstractC058503g.A00(959416074);
    }

    @Override // p000X.AbstractC877546r
    public void A09(SQLiteDatabase sQLiteDatabase, int i, int i2) throws SQLException {
        int i3;
        while (i < i2) {
            int i4 = i2;
            if (i < 2) {
                super.A09(sQLiteDatabase, i, i2);
            } else {
                if (i == 2) {
                    AbstractC058503g.A00(-920569101);
                    sQLiteDatabase.execSQL("ALTER TABLE contact_scores ADD entity_type INTEGER");
                    i3 = 753651948;
                } else if (i == 3) {
                    AbstractC058503g.A00(-450684598);
                    sQLiteDatabase.execSQL("ALTER TABLE contact_scores ADD request_id TEXT");
                    AbstractC058503g.A00(1398100684);
                    AbstractC058503g.A00(-1655480616);
                    sQLiteDatabase.execSQL("ALTER TABLE contact_scores ADD request_time LONG");
                    i3 = 1480587294;
                } else if (i != 4) {
                    if (i == 5) {
                        AbstractC058503g.A00(2074364120);
                        sQLiteDatabase.execSQL("ALTER TABLE contact_scores ADD ranking_index INTEGER DEFAULT -1");
                        i3 = 1249637623;
                    }
                    i4 = i + 1;
                } else {
                    String str = A00;
                    AbstractC058503g.A00(-1883315001);
                    sQLiteDatabase.execSQL(str);
                    i3 = 1059800454;
                }
                AbstractC058503g.A00(i3);
                i4 = i + 1;
            }
            i = i4;
        }
    }
}
