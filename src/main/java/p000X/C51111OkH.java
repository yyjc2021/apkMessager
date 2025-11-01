package p000X;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.google.common.collect.ImmutableList;

/* renamed from: X.OkH, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51111OkH extends AbstractC877546r {
    public static final C4AK A00;
    public static final ImmutableList A01;

    static {
        C275219w c275219w = AbstractC51112OkI.A07;
        A00 = new C36701iC(ImmutableList.m411of((Object) c275219w));
        A01 = ImmutableList.m418of((Object) c275219w, (Object) AbstractC51112OkI.A04, (Object) AbstractC51112OkI.A05, (Object) AbstractC51112OkI.A00, (Object) AbstractC51112OkI.A03, (Object) AbstractC51112OkI.A06, (Object) AbstractC51112OkI.A01, (Object) AbstractC51112OkI.A02);
    }

    public C51111OkH() {
        super(A00, A01, "saved_video_stories");
    }

    @Override // p000X.AbstractC877546r
    public void A09(SQLiteDatabase sQLiteDatabase, int i, int i2) throws SQLException {
        C24750yX.A0G(sQLiteDatabase, 0);
        if (i >= 2) {
            if (i >= 3) {
                if (i >= 4) {
                    if (i >= 5) {
                        if (i >= 6) {
                            return;
                        }
                    }
                    super.A09(sQLiteDatabase, i, i2);
                }
                AbstractC058503g.A00(493466688);
                sQLiteDatabase.execSQL("ALTER TABLE saved_video_stories ADD COLUMN ranking_time LONG");
                AbstractC058503g.A00(1134156694);
                AbstractC058503g.A00(-2005441709);
                sQLiteDatabase.execSQL("ALTER TABLE saved_video_stories ADD COLUMN ranking_weight DOUBLE");
                AbstractC058503g.A00(2078782528);
                super.A09(sQLiteDatabase, i, i2);
            }
            AbstractC058503g.A00(-2139073908);
            sQLiteDatabase.execSQL("ALTER TABLE saved_video_stories ADD COLUMN tracking_code TEXT");
            AbstractC058503g.A00(585530762);
            AbstractC058503g.A00(493466688);
            sQLiteDatabase.execSQL("ALTER TABLE saved_video_stories ADD COLUMN ranking_time LONG");
            AbstractC058503g.A00(1134156694);
            AbstractC058503g.A00(-2005441709);
            sQLiteDatabase.execSQL("ALTER TABLE saved_video_stories ADD COLUMN ranking_weight DOUBLE");
            AbstractC058503g.A00(2078782528);
            super.A09(sQLiteDatabase, i, i2);
        }
        AbstractC058503g.A00(-428741114);
        sQLiteDatabase.execSQL("ALTER TABLE saved_video_stories ADD COLUMN last_updated LONG");
        AbstractC058503g.A00(-418729584);
        AbstractC058503g.A00(-1833568603);
        sQLiteDatabase.execSQL("ALTER TABLE saved_video_stories ADD COLUMN seen_state TEXT");
        AbstractC058503g.A00(649416150);
        AbstractC058503g.A00(-2139073908);
        sQLiteDatabase.execSQL("ALTER TABLE saved_video_stories ADD COLUMN tracking_code TEXT");
        AbstractC058503g.A00(585530762);
        AbstractC058503g.A00(493466688);
        sQLiteDatabase.execSQL("ALTER TABLE saved_video_stories ADD COLUMN ranking_time LONG");
        AbstractC058503g.A00(1134156694);
        AbstractC058503g.A00(-2005441709);
        sQLiteDatabase.execSQL("ALTER TABLE saved_video_stories ADD COLUMN ranking_weight DOUBLE");
        AbstractC058503g.A00(2078782528);
        super.A09(sQLiteDatabase, i, i2);
    }
}
