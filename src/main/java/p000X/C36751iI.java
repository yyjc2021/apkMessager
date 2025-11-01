package p000X;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.collect.ImmutableList;

/* renamed from: X.1iI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C36751iI extends AbstractC877546r {
    public static final String[] A00;
    public static final String[] A01;
    public static final C4AK A02;
    public static final ImmutableList A03;

    static {
        C275219w c275219w = AbstractC36761iJ.A02;
        A03 = ImmutableList.m413of((Object) c275219w, (Object) AbstractC36761iJ.A00, (Object) AbstractC36761iJ.A01);
        A00 = new String[]{TraceFieldType.RequestID};
        A01 = new String[]{"request_time"};
        A02 = new C36701iC(ImmutableList.m411of((Object) c275219w));
    }

    public C36751iI() {
        super(A02, A03, "contact_scores_metadata");
    }

    @Override // p000X.AbstractC877546r
    public void A09(SQLiteDatabase sQLiteDatabase, int i, int i2) throws SQLException {
        while (i < i2) {
            int i3 = i2;
            if (i < 2) {
                super.A09(sQLiteDatabase, i, i2);
            } else {
                if (i == 6) {
                    AbstractC058503g.A00(914937861);
                    sQLiteDatabase.execSQL("ALTER TABLE contact_scores_metadata ADD request_time INTEGER");
                    AbstractC058503g.A00(956677640);
                }
                i3 = i + 1;
            }
            i = i3;
        }
    }
}
