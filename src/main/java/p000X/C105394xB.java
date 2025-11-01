package p000X;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.facebook.inject.FbInjector;
import com.google.common.collect.ImmutableList;

/* renamed from: X.4xB */
/* loaded from: classes4.dex */
public final class C105394xB extends AbstractC64242vb implements InterfaceC161367h0 {
    public C105394xB() {
        super(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, (InterfaceC75613dL) C272118f.A01(65820), (C99104k4) C272118f.A01(81957), ImmutableList.m411of((Object) new AbstractC88994Cz() { // from class: X.4xH
            {
                ImmutableList.m411of((Object) new C105374x9());
            }

            @Override // p000X.AbstractC88994Cz, p000X.C44x
            public void A09(SQLiteDatabase sQLiteDatabase, int i, int i2) throws SQLException {
                C24750yX.A0G(sQLiteDatabase, 0);
                if (i < 2) {
                    String strA0Z = AbstractC10760Rg.A0Z("DROP TABLE IF EXISTS ", "mutation_engine_queue");
                    AbstractC058503g.A00(-1378352477);
                    sQLiteDatabase.execSQL(strA0Z);
                    AbstractC058503g.A00(-672122937);
                }
                super.A09(sQLiteDatabase, i, i2);
            }
        }), "mutation_engine_db");
    }

    @Override // p000X.C62982t8
    public int A02() {
        return 10240;
    }
}
