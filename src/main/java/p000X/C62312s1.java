package p000X;

import android.content.Context;
import com.facebook.msys.mci.Database;
import com.facebook.msys.mci.DatabaseUtils;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import com.facebook.orca.msys.OrcaDatabaseSchemaDeployer;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import java.io.File;

/* renamed from: X.2s1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C62312s1 implements Database.SchemaDeployer {

    /* renamed from: $t */
    public final int f151$t;
    public final Object A00;

    public C62312s1(Object obj, int i) {
        this.f151$t = i;
        this.A00 = obj;
    }

    @Override // com.facebook.msys.mci.Database.SchemaDeployer
    public final int upgrade(SqliteHolder sqliteHolder) {
        int iRestoreFromExistingDatabase;
        String str;
        if (this.f151$t != 0) {
            C02M.A05("InMemorySchemaDeployer.upgrade", -362784319);
            try {
                C42231tJ c42231tJ = (C42231tJ) this.A00;
                C1V8 c1v8 = c42231tJ.A01;
                c1v8.A0G();
                iRestoreFromExistingDatabase = c42231tJ.A00.Asi().upgrade(sqliteHolder);
                c1v8.A0K(iRestoreFromExistingDatabase);
                C02M.A00(-226781349);
            } catch (Throwable th) {
                C02M.A00(-1934660788);
                throw th;
            }
        } else {
            C1ST c1st = (C1ST) this.A00;
            if (c1st.A02) {
                Context context = c1st.A00;
                DatabaseUtils databaseUtils = DatabaseUtils.$redex_init_class;
                File fileA0F = AnonymousClass001.A0F(context.getCacheDir(), "PreloadedInMemoryDatabase");
                File fileA0F2 = AnonymousClass001.A0F(fileA0F, AbstractC10760Rg.A0x("PreloadedInMemoryDatabase", "-", "0c9786a90c7515", ".db"));
                if (!fileA0F2.exists()) {
                    fileA0F.delete();
                }
                if (!fileA0F.exists() && !fileA0F.mkdir()) {
                    C18960nH.A0G("com.facebook.msys.mci.DatabaseUtils", "Unable to create assets directory.");
                } else if ((fileA0F2.exists() || DatabaseUtils.copyAssetToFile(context, AbstractC10760Rg.A0Z("PreloadedInMemoryDatabase", ".db"), fileA0F2)) && (iRestoreFromExistingDatabase = DatabaseUtils.restoreFromExistingDatabase(sqliteHolder, fileA0F2.getPath())) == 0) {
                    str = "preload:success";
                }
                C18960nH.A0E("MessengerMsysInfraConfig", "Failed to deploy db scheme from an asset file.");
                C20050pB.loadLibrary("orcaDatabaseSchemaDeployer-jninovt");
                iRestoreFromExistingDatabase = OrcaDatabaseSchemaDeployer.deployInMemorySchemaNative(sqliteHolder);
                str = iRestoreFromExistingDatabase == 0 ? "fallback:success" : "fallback:failed";
            } else {
                C20050pB.loadLibrary("orcaDatabaseSchemaDeployer-jninovt");
                iRestoreFromExistingDatabase = OrcaDatabaseSchemaDeployer.deployInMemorySchemaNative(sqliteHolder);
                str = iRestoreFromExistingDatabase == 0 ? "success" : "failed";
            }
            LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = c1st.A01;
            if (lightweightQuickPerformanceLogger != null && lightweightQuickPerformanceLogger.isMarkerOn(53084161, false)) {
                lightweightQuickPerformanceLogger.markerAnnotate(53084161, "inmemory_schema_status", str);
                return iRestoreFromExistingDatabase;
            }
        }
        return iRestoreFromExistingDatabase;
    }
}
